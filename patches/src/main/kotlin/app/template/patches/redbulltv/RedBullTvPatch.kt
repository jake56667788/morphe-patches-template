package app.template.patches.redbulltv

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.template.patches.shared.Constants.COMPATIBILITY_REDBULLTV

@Suppress("unused")
val enableDeveloperSettingsPatch = patch(
    name = "Enable developer settings",
    description = "Unlocks the hidden Dev Settings screen (environment/brand switchers and debug options).",
    default = true
) {
    compatibleWith(COMPATIBILITY_REDBULLTV)

    execute {
        val alwaysTrue = """
            const/4 v0, 0x1
            return v0
        """

        EnableDeveloperSettingsFingerprint.method.addInstructions(0, alwaysTrue)
        AppConfigEnableDeveloperSettingsFingerprint.method.addInstructions(0, alwaysTrue)
    }
}
