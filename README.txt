Crystal Optimizer (Fabric 1.21.11) - source files only.

1. Generate a project from the Fabric template (fabricmc.net/develop) for Minecraft 1.21.11.
2. Copy the contents of src/ from this zip into the template's src/ (merge, replace fabric.mod.json).
3. Run ./gradlew build - the jar will be in build/libs/.

Note: if a method name doesn't resolve, check it against the Yarn mappings version in gradle.properties.
Using this on a server may violate its rules.
