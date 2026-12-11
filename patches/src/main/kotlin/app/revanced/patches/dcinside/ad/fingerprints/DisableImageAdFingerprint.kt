package app.revanced.patches.dcinside.ad.fingerprints

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

internal object PostReadImageAdViewFingerprint : Fingerprint(
    definingClass = "Lcom/dcinside/app/view/PostReadImageAdView;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.CONSTRUCTOR),
    parameters = listOf("Landroid/content/Context;", "Landroid/util/AttributeSet;", "I"),
    returnType = "V"
)

internal object RefreshImageAdFingerprint : Fingerprint(
    classFingerprint = PostReadImageAdViewFingerprint,
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "V",
    filters = listOf(string("and_ad_banner_read_img")),
)
