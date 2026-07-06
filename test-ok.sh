#!/bin/zsh

export JAVA_HOME=./jdk/jdk-first-url

mvn clean install jpackage:jpackage -Djfx.version=jfx-first-url
open openurifx://test