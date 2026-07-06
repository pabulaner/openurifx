#!/bin/zsh

# You can probably also use version 17 or 21 here,
# but I tested it with 25
export JAVA_HOME=$(/usr/libexec/java_home -v 25)
mvn clean install jpackage:jpackage

echo Opening url...
open openurifx://test