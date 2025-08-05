#!/usr/bin/env bash
while true; do
    ./gradlew test && xmllint --noout build/test-results/test/open-test-report.xml
    exit_code=$?
    if [ $exit_code -ne 0 ]; then
        break
    fi
done
