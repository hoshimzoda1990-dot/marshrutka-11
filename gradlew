#!/bin/sh
set -e

APP_HOME="$(cd "$(dirname "$0")" && pwd)"
GRADLE_OPTS="${GRADLE_OPTS:-} -Dfile.encoding=UTF-8"

if command -v gradle >/dev/null 2>&1; then
  exec gradle "$@"
fi

WRAPPER_PROPS="$APP_HOME/gradle/wrapper/gradle-wrapper.properties"
DIST_URL="$(grep -E '^distributionUrl=' "$WRAPPER_PROPS" | cut -d'=' -f2- | sed 's/\\:/:/g')"
GRADLE_HOME_CACHE="$APP_HOME/.gradle-wrapper-dist"
ZIP_FILE="$GRADLE_HOME_CACHE/gradle.zip"
UNPACK_DIR="$GRADLE_HOME_CACHE/unpacked"

if [ ! -d "$UNPACK_DIR" ]; then
  mkdir -p "$UNPACK_DIR"
  curl -fsSL "$DIST_URL" -o "$ZIP_FILE"
  unzip -q "$ZIP_FILE" -d "$UNPACK_DIR"
fi

GRADLE_BIN="$(find "$UNPACK_DIR" -maxdepth 3 -name gradle -type f | head -n 1)"
chmod +x "$GRADLE_BIN"
exec "$GRADLE_BIN" "$@"
