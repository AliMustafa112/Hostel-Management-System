#!/usr/bin/env bash
set -euo pipefail

project_root="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$project_root"

java_command=java
javac_command=javac
if [[ -n "${JAVA_HOME:-}" ]]; then
    java_command="$JAVA_HOME/bin/java"
    javac_command="$JAVA_HOME/bin/javac"
fi
if ! command -v "$java_command" >/dev/null || ! command -v "$javac_command" >/dev/null; then
    echo "A JDK 17+ is required. Add its bin directory to PATH or set JAVA_HOME." >&2
    exit 1
fi

build_dir="$(mktemp -d "${TMPDIR:-/tmp}/hostel-verify.XXXXXX")"
trap 'rm -rf -- "$build_dir"' EXIT

# These applications share package names and must have separate classpaths.
"$javac_command" --release 17 -d "$build_dir/console" src/model/*.java src/main/*.java tests/*.java
for test_class in PaymentTest RoomTest ConsoleTest; do
    "$java_command" -cp "$build_dir/console" "$test_class"
done

"$javac_command" --release 17 -d "$build_dir/reference" study-reference/src/model/*.java \
    study-reference/src/service/*.java study-reference/src/ui/*.java \
    study-reference/src/main/*.java study-reference/tests/*.java
"$java_command" -cp "$build_dir/reference" ServiceTest
echo "All console and reference service tests passed. GUI screenshot test requires a display."
