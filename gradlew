#!/usr/bin/env sh
set -e
APP_NAME="Gradle"
APP_BASE_NAME=`basename "$0"`
CLASSPATH=`dirname "$0"`/gradle/wrapper/gradle-wrapper.jar
JAVA_OPTS="${JAVA_OPTS} -Dorg.gradle.appname=$APP_NAME"
exec java $JAVA_OPTS -classpath "$CLASSPATH" org.gradle.wrapper.GradleWrapperMain "$@"
