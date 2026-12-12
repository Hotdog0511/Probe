#!/bin/sh
echo "Downloading Gradle..."
curl -sL https://services.gradle.org/distributions/gradle-8.0-bin.zip -o gradle.zip
unzip -q gradle.zip
./gradle-8.0/bin/gradle "$@"
