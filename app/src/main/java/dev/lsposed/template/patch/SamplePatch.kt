package dev.lsposed.template.patch

import android.app.Application
import dev.lsposed.template.PatchEngine
import dev.lsposed.template.util.Logger
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge

/**
 * Example patch. It hooks Application.onCreate of the host app and logs the
 * package name and version. It changes no behaviour, so it is safe to keep while
 * developing your own patches.
 */
object SamplePatch : Patch(
    name = "Sample patch",
    description = "Logs host package and version at process start.",
) {
    override fun applyTo(engine: PatchEngine) {
        val hostClass = engine.classLoader.loadClass(engine.hostClassName)
        val onCreate = hostClass.getMethod("onCreate")

        XposedBridge.hookMethod(onCreate, object : XC_MethodHook() {
            override fun afterHookedMethod(param: MethodHookParam) {
                val app = param.thisObject as Application
                val info = runCatching {
                    app.packageManager.getPackageInfo(app.packageName, 0)
                }.getOrNull()

                Logger.i(
                    "active in ${app.packageName} " +
                        "version=${info?.versionName} code=${info?.longVersionCode}"
                )
            }
        })

        Logger.i("sample patch installed")
    }
}
