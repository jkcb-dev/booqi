#!/usr/bin/env bash
# Publishes the approved code of one issue as a single commit and opens (or updates) its PR.
# Usage: scripts/publish.sh <issue> <approved-sha> <type> "<what changed>" <pr-body-file>
# Refuses if the code differs from the approved commit. Never touches main and never merges.
set -euo pipefail
cd "$(git rev-parse --show-toplevel)"
fail() { echo "NOT PUBLISHED: $*" >&2; exit 1; }
[ $# -eq 5 ] || fail 'usage: scripts/publish.sh <issue> <approved-sha> <type> "<what changed>" <pr-body-file>'
issue=$1 approved=$2 type=$3 summary=$4 body=$5
owner=${BOOQI_GH_USER:-jkcb-dev}

branch=$(git rev-parse --abbrev-ref HEAD)
case "$branch" in feature/"$issue"-*) ;; *) fail "branch '$branch' is not feature/$issue-*" ;; esac
case "$type" in feat|fix|test|ui|refactor|docs|chore|ci) ;; *) fail "unknown type '$type'" ;; esac
[ -z "$(git status --porcelain)" ] || fail "there are uncommitted or untracked files"
sha=$(git rev-parse --verify -q "$approved^{commit}") || fail "unknown commit $approved"
[ "$(git rev-parse 'HEAD^{tree}')" = "$(git rev-parse "$sha^{tree}")" ] || fail "the code changed after $approved was approved"
[ -f "$body" ] && grep -q 'RESULT: OK' "$body" || fail "the PR body has no 'RESULT: OK' line"
login=$(gh api user --jq .login) || fail "gh is not signed in"
[ "$login" = "$owner" ] || fail "gh is using '$login'; run: gh auth switch --user $owner"

git fetch -q origin main
base=$(git merge-base origin/main HEAD)
[ "$(git rev-parse 'HEAD^{tree}')" != "$(git rev-parse "$base^{tree}")" ] || fail "nothing to publish"
title="[#$issue][$type] $summary"
trailers=$(git log --format='%(trailers:key=Co-Authored-By)' "$base..HEAD" | grep . | sort -u || true)
git reset -q --soft "$base"
git commit -q -m "$title" ${trailers:+-m "$trailers"}
git push -q --force-with-lease -u origin "$branch"
url=$(gh pr list --head "$branch" --state open --json url --jq '.[0].url // ""')
if [ -n "$url" ]; then
  gh pr edit "$url" --title "$title" --body-file "$body" >/dev/null
else
  url=$(gh pr create --base main --head "$branch" --title "$title" --body-file "$body")
fi
echo "PUBLISHED: $url"
