# OpenUriFx

This is a test for a fixed version of the JDK and JFX to support both a native menu and an open url handler.

### Usage:

First run the setup.sh script to install the JDK and JFX for both the faulty and fixed version.

Then run the test-error.sh and test-ok.sh to test the erroneous version and the fixed version respectively.

### Scripts:

#### clean.sh

Cleans everything.

#### setup.sh

Clones, builds and installs the JDK and JFX both for the faulty and the fixed version.

#### test-error.sh

Tests the old jdk and jfx which won't work.
It should not display any URL.

#### test-ok.sh

Tests the new jdk and jfx which work.
It should display the url: "openurifx://test"

