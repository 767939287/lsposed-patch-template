package dev.lsposed.template

import android.app.Activity
import android.os.Bundle
import android.widget.ScrollView
import android.widget.TextView
import dev.lsposed.template.patch.Patches

/**
 * Minimal settings screen so the module shows up in the LSPosed manager.
 * Replace it with a real settings UI when needed.
 */
class SettingsActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val text = buildString {
            appendLine("LSPosed Patch Template")
            appendLine()
            appendLine("Target package: ${Patches.TARGET_PACKAGE}")
            appendLine("Version: ${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
            appendLine()
            appendLine("1. Change the package name in app/build.gradle.kts")
            appendLine("2. Update META-INF/xposed/scope.list")
            appendLine("3. Add your patches to patch/Patches.kt")
        }

        val view = TextView(this).apply {
            this.text = text
            setPadding(64, 120, 64, 64)
            textSize = 15f
            setTextIsSelectable(true)
        }

        setContentView(ScrollView(this).apply { addView(view) })
    }
}
