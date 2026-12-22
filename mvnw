#!/bin/sh
# Unix/macOS helper: download Maven locally if missing, then run it.
MAVEN_VERSION=3.9.11
BASE_DIR="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"
MAVEN_HOME="$BASE_DIR/.mvn/wrapper/apache-maven-$MAVEN_VERSION"
ZIP="$BASE_DIR/.mvn/wrapper/apache-maven-$MAVEN_VERSION-bin.zip"
if [ ! -x "$MAVEN_HOME/bin/mvn" ]; then
  echo "Downloading Maven $MAVEN_VERSION locally..."
  mkdir -p "$BASE_DIR/.mvn/wrapper"
  curl -fL "https://dlcdn.apache.org/maven/maven-3/$MAVEN_VERSION/binaries/apache-maven-$MAVEN_VERSION-bin.zip" -o "$ZIP" || exit 1
  unzip -q -o "$ZIP" -d "$BASE_DIR/.mvn/wrapper" || exit 1
  rm -f "$ZIP"
fi
exec "$MAVEN_HOME/bin/mvn" "$@"
