package app.template.patches.redbulltv

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

/**
 * ClientAppDataModel.getEnableDeveloperSettings().
 * The flag is a build-time constant that hides the Dev Settings screen in release builds.
 * Kotlin data class getter, so it is public final.
 */
object EnableDeveloperSettingsFingerprint : Fingerprint(
    definingClass = "Lrbak/dtv/foundation/android/models/shared/ClientAppDataModel;",
    name = "getEnableDeveloperSettings",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf()
)

/**
 * AppConfigManager.getEnableDeveloperSettings().
 * Wraps the model getter; patched too in case it gets inlined differently.
 */
object AppConfigEnableDeveloperSettingsFingerprint : Fingerprint(
    definingClass = "Lrbak/dtv/foundation/android/managers/AppConfigManager;",
    name = "getEnableDeveloperSettings",
    accessFlags = listOf(AccessFlags.PUBLIC),
    returnType = "Z",
    parameters = listOf()
)
