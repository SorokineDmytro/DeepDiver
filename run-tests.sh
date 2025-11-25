#!/bin/bash

# Stop the script on first error
set -e

# Run Gradle tests
./gradlew test --no-daemon
