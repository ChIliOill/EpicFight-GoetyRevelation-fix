#!/bin/sh
# Rebuild: sh build.sh  (needs JDK 17 and Git Bash on Windows)
#
# Settings (environment variables, or put them in build.local.sh next to this file):
#   MODS_DIR         (required) mods folder holding the jars listed in README.md
#   JAVA_HOME        JDK 17; if unset, javac and jar are taken from PATH
#   MC_LIBRARIES     launcher "libraries" folder (default: Prism Launcher's)
#   MIXINEXTRAS_MOD  jar in MODS_DIR that bundles mixinextras-forge (default: EndingLibrary)
set -e
cd "$(dirname "$0")"
if [ -f build.local.sh ]; then . ./build.local.sh; fi
: "${MODS_DIR:?set MODS_DIR to your mods folder (see README.md)}"
M="$MODS_DIR"
L="${MC_LIBRARIES:-$APPDATA/PrismLauncher/libraries}"
JDK="${JAVA_HOME:+$JAVA_HOME/bin/}"
MIXINEXTRAS_MOD="${MIXINEXTRAS_MOD:-EndingLibrary-1.20.1-2.2.3-all.jar}"
rm -rf build && mkdir -p build/classes build/rf build/deps
unzip -q -j "$M/GoetyRevelation-2.3.5.jar" 'META-INF/jarjar/*RevelationFix*' -d build/deps
unzip -q -j "$M/$MIXINEXTRAS_MOD" 'META-INF/jarjar/mixinextras-forge-*.jar' -d build/deps
unzip -q -j build/deps/mixinextras-forge-*.jar 'META-INF/jars/*.jar' -d build/deps
CP="libs/mixinsquared-common-0.3.9.jar"
for j in build/deps/*.jar "$M/epic-fight-20.15.2-mc1.20.1-forge.jar" "$M/EndingLibrary-1.20.1-2.2.3-all.jar" "$L/net/minecraftforge/mergetool/1.1.5/mergetool-1.1.5-api.jar" \
  "$L/net/minecraftforge/forge/1.20.1-47.4.28/forge-1.20.1-47.4.28-universal.jar" \
  "$L/net/minecraft/client/1.20.1-20230612.114412/client-1.20.1-20230612.114412-srg.jar" \
  "$L/org/spongepowered/mixin/0.8.5/mixin-0.8.5.jar" "$L/org/ow2/asm/asm-tree/9.7.1/asm-tree-9.7.1.jar" \
  "$L/org/ow2/asm/asm/9.7.1/asm-9.7.1.jar" "$L/org/joml/joml/1.10.5/joml-1.10.5.jar" \
  "$L/com/mojang/datafixerupper/6.0.8/datafixerupper-6.0.8.jar"; do CP="$CP;$j"; done
"${JDK}javac" -encoding UTF-8 -proc:none --release 17 -cp "$CP" -d build/classes $(find src/main/java -name '*.java')
cp -r src/main/resources/. build/classes/
cp LICENSE LICENSE_MixinSquared build/classes/
"${JDK}jar" --create --file build/efgrfix-1.0.2.jar --manifest manifest.txt -C build/classes .
