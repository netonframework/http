#!/usr/bin/env bash
# Only replay Maven Central throttling before Gradle starts any task.
set -euo pipefail
log=$(mktemp)
trap 'rm "$log"' EXIT
for attempt in 1 2 3; do
  if ./gradlew --console=plain "$@" 2>&1 | tee "$log"; then
    exit 0
  else
    status=$?
  fi
  if (( attempt == 3 )) || grep -Eq '^[[:space:]]*> Task ' "$log" ||
     ! grep -Eq "Could not (GET|HEAD) 'https://repo\.maven\.apache\.org/maven2/[^']+'\. Received status code 429 from server" "$log"; then
    exit "$status"
  fi
  sleep "$((attempt * 30))"
done
