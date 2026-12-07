package app.template.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_REDBULLTV = Compatibility(
        name = "Red Bull TV",
        packageName = "com.nousguide.android.rbtv",
        apkFileType = ApkFileType.APKM,
        appIconColor = 0xDB0A40,
        targets = listOf(
            AppTarget(
                version = "8.0.0.1"
            )
        )
    )
}
