package androidx.compose.p005ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ2\u0010\u0010\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\fJ\"\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J<\u0010\u001b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m150671d2 = {"Landroidx/compose/ui/text/font/PlatformTypefacesApi;", "Landroidx/compose/ui/text/font/PlatformTypefaces;", "<init>", "()V", "", "familyName", "Landroidx/compose/ui/text/font/FontWeight;", "weight", "Landroidx/compose/ui/text/font/FontStyle;", TtmlNode.TAG_STYLE, "Landroid/graphics/Typeface;", "e", "(Ljava/lang/String;Landroidx/compose/ui/text/font/FontWeight;I)Landroid/graphics/Typeface;", "genericFontFamily", TtmlNode.ATTR_TTS_FONT_WEIGHT, TtmlNode.ATTR_TTS_FONT_STYLE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/font/FontWeight;I)Landroid/graphics/Typeface;", "Landroidx/compose/ui/text/font/GenericFontFamily;", "name", "a", "(Landroidx/compose/ui/text/font/GenericFontFamily;Landroidx/compose/ui/text/font/FontWeight;I)Landroid/graphics/Typeface;", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "variationSettings", "Landroid/content/Context;", "context", "c", "(Ljava/lang/String;Landroidx/compose/ui/text/font/FontWeight;ILandroidx/compose/ui/text/font/FontVariation$Settings;Landroid/content/Context;)Landroid/graphics/Typeface;", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@VisibleForTesting
final class PlatformTypefacesApi implements PlatformTypefaces {
    /* JADX INFO: renamed from: d */
    private final Typeface m22899d(String genericFontFamily, FontWeight fontWeight, int fontStyle) {
        if (FontStyle.m22845f(fontStyle, FontStyle.INSTANCE.m22850b()) && Intrinsics.m151739e(fontWeight, FontWeight.INSTANCE.m22885d()) && (genericFontFamily == null || genericFontFamily.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iM22759c = AndroidFontUtils_androidKt.m22759c(fontWeight, fontStyle);
        return (genericFontFamily == null || genericFontFamily.length() == 0) ? Typeface.defaultFromStyle(iM22759c) : Typeface.create(genericFontFamily, iM22759c);
    }

    /* JADX INFO: renamed from: e */
    private final Typeface m22900e(String familyName, FontWeight weight, int style) {
        if (familyName.length() == 0) {
            return null;
        }
        Typeface typefaceM22899d = m22899d(familyName, weight, style);
        if (Intrinsics.m151739e(typefaceM22899d, Typeface.create(Typeface.DEFAULT, AndroidFontUtils_androidKt.m22759c(weight, style))) || Intrinsics.m151739e(typefaceM22899d, m22899d(null, weight, style))) {
            return null;
        }
        return typefaceM22899d;
    }

    @Override // androidx.compose.p005ui.text.font.PlatformTypefaces
    /* JADX INFO: renamed from: a */
    public Typeface mo22896a(GenericFontFamily name, FontWeight fontWeight, int fontStyle) {
        Typeface typefaceM22900e = m22900e(PlatformTypefaces_androidKt.m22904b(name.getName(), fontWeight), fontWeight, fontStyle);
        return typefaceM22900e == null ? m22899d(name.getName(), fontWeight, fontStyle) : typefaceM22900e;
    }

    @Override // androidx.compose.p005ui.text.font.PlatformTypefaces
    /* JADX INFO: renamed from: b */
    public Typeface mo22897b(FontWeight fontWeight, int fontStyle) {
        return m22899d(null, fontWeight, fontStyle);
    }

    @Override // androidx.compose.p005ui.text.font.PlatformTypefaces
    /* JADX INFO: renamed from: c */
    public Typeface mo22898c(String familyName, FontWeight weight, int style, FontVariation.Settings variationSettings, Context context) {
        Typeface typefaceMo22896a;
        FontFamily.Companion companion = FontFamily.INSTANCE;
        if (Intrinsics.m151739e(familyName, companion.m22795d().getName())) {
            typefaceMo22896a = mo22896a(companion.m22795d(), weight, style);
        } else if (Intrinsics.m151739e(familyName, companion.m22796e().getName())) {
            typefaceMo22896a = mo22896a(companion.m22796e(), weight, style);
        } else if (Intrinsics.m151739e(familyName, companion.m22794c().getName())) {
            typefaceMo22896a = mo22896a(companion.m22794c(), weight, style);
        } else {
            typefaceMo22896a = Intrinsics.m151739e(familyName, companion.m22792a().getName()) ? mo22896a(companion.m22792a(), weight, style) : m22900e(familyName, weight, style);
        }
        return PlatformTypefaces_androidKt.m22905c(typefaceMo22896a, variationSettings, context);
    }
}
