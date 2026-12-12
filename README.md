# Crystal Optimizer (Fabric 1.21.11)

Client-side Fabric mod that removes an end crystal on your client immediately when you attack it.

## Get the jar with GitHub (no local setup)
1. Create a new GitHub repo and upload everything in this folder (keep the `.github` folder).
2. Open the **Actions** tab -> **Build jar** (it runs on every push, or click **Run workflow**).
3. When it finishes, open the run and download the **crystaloptimizerclaude-jar** artifact (a zip containing the .jar).
4. Put the .jar in your `.minecraft/mods` folder with Fabric Loader 0.18.1+ for 1.21.11.

## Build locally
Install JDK 21 and Gradle 9.2+, then run `gradle build`. The jar is in `build/libs/`.

## If the build fails
- A dependency version "does not exist": update `yarn_mappings` / `loader_version` in `gradle.properties` to the latest from fabricmc.net/develop.
- A method name doesn't resolve: check it against your Yarn mappings version.

Using this on a server may violate its rules.
