#!/usr/bin/env bash
# One-line verification for a ticket. Usage: scripts/verify.sh [module ...]
#   e.g. scripts/verify.sh domain data feature/booking     (default: domain data)
# Builds the app (Android + iOS compile), runs detekt, runs each module's host AND iOS tests from
# clean results, prints real per-module counts, and greps for the project's red flags.
# Ends in RESULT: OK, RESULT: PARTIAL (no Xcode, so iOS was not built or tested; exit 3) or
# RESULT: FAILED. A module with test sources that runs 0 tests is a failure. Needs network for Gradle (agents: dangerouslyDisableSandbox).
set -uo pipefail
cd "$(git rev-parse --show-toplevel)"
mods=("$@"); [ ${#mods[@]} -eq 0 ] && mods=(domain data)
ios=0; [ "$(uname)" = Darwin ] && xcrun --find simctl >/dev/null 2>&1 && ios=1
log=$(mktemp "${TMPDIR:-/tmp}/verify-gradle.XXXXXX"); status=0; tasks=()
for m in "${mods[@]}"; do
  [ -d "$m" ] || { echo "unknown module dir: $m"; exit 2; }
  rm -rf "$m/build/test-results"; g=":${m//\//:}"
  # --rerun only applies to the task right before it, so each test task needs its own
  tasks+=("$g:testAndroidHostTest" --rerun); [ $ios -eq 1 ] && tasks+=("$g:iosSimulatorArm64Test" --rerun)
done
build=(:androidApp:assembleDebug detekt); [ $ios -eq 1 ] && build+=(:shared:compileKotlinIosSimulatorArm64)
echo "== gradle: ${mods[*]} (tests --rerun) + ${build[*]}"
if ! ./gradlew "${tasks[@]}" "${build[@]}" --continue >"$log" 2>&1; then
  echo "GRADLE FAILED — log: $log"; grep -E "^e: |FAILED|What went wrong" -A3 "$log" | head -40; status=1
fi
echo "== tests (real counts from XML)"
python3 - $ios "${mods[@]}" <<'PY' || status=1
import glob, re, sys
bad = False
sources = {"testAndroidHostTest": ("commonTest", "androidHostTest"),
           "iosSimulatorArm64Test": ("commonTest", "iosTest", "iosSimulatorArm64Test")}
targets = list(sources) if sys.argv[1] == "1" else ["testAndroidHostTest"]
for m in sys.argv[2:]:
    for t in targets:
        expected = any("@Test" in open(p).read() for d in sources[t]
                       for p in glob.glob(f"{m}/src/{d}/**/*.kt", recursive=True))
        fs = glob.glob(f"{m}/build/test-results/{t}/TEST-*.xml")
        n = f = e = 0
        for p in fs:
            x = re.search(r'tests="(\d+)" skipped="\d+" failures="(\d+)" errors="(\d+)"', open(p).read())
            n += int(x[1]); f += int(x[2]); e += int(x[3])
        flag = "" if (n and not f and not e) else "  <-- CHECK"
        bad |= bool(f or e or (expected and not n))
        print(f"{m:20} {t:22} {n:5} tests  {f} failures  {e} errors{flag}")
sys.exit(1 if bad else 0)
PY
echo "== red flags (vs the merge base with origin/main)"
base=$(git merge-base origin/main HEAD)
untracked=$(git ls-files --others --exclude-standard -- '*.kt')
hard=$(grep -rnE 'Color\(0x|[0-9]\.(dp|sp)\b' feature core/designsystem/src --include='*.kt' 2>/dev/null | grep -v '/build/' | grep -v 'designsystem/theme/' || true)
[ -n "$hard" ] && { echo "hardcoded design values:"; echo "$hard" | head; status=1; } || echo "hardcoded design values: none"
sup=$( { git diff "$base" -- '*.kt' | grep '^+.*@Suppress'; [ -n "$untracked" ] && echo "$untracked" | tr '\n' '\0' | xargs -0 grep -h '@Suppress'; } | wc -l | tr -d ' ')
echo "new @Suppress lines: $sup (each needs a written justification)"
echo "shared files changed (one issue at a time): $(git diff --name-only "$base" | grep -E 'App\.kt|InitKoin\.kt|Destination\.kt|SampleData\.kt|settings\.gradle\.kts|shared/build\.gradle\.kts' | tr '\n' ' ')"
if [ $status -ne 0 ]; then echo "RESULT: FAILED"
elif [ $ios -eq 0 ]; then echo "RESULT: PARTIAL (iOS not built or tested)"; status=3
else echo "RESULT: OK"; fi
exit $status
