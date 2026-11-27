package dev.lsposed.template.patch

/**
 * Patch registry: maps host package names to the patches to apply inside them.
 *
 * To target your own app, change [TARGET_PACKAGE], update
 * `app/src/main/resources/META-INF/xposed/scope.list`, and list your patches.
 */
object Patches {
    /** Package name of the target application. */
    const val TARGET_PACKAGE = "com.example.app"

    private val registry: Map<String, List<Patch>> = mapOf(
        TARGET_PACKAGE to listOf(
            SamplePatch,
        ),
    )

    fun forPackage(packageName: String): List<Patch>? = registry[packageName]
}
