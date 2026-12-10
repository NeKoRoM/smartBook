package androidx.compose.p005ui.text.platform;

import android.graphics.Typeface;
import android.os.Build;
import androidx.compose.p005ui.text.font.AndroidFontUtils_androidKt;
import androidx.compose.p005ui.text.font.FontStyle;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.text.font.TypefaceHelperMethodsApi28;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Deprecated
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001J*\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ*\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/ui/text/platform/AndroidGenericFontFamilyTypeface;", "Landroidx/compose/ui/text/platform/AndroidTypeface;", "Landroidx/compose/ui/text/font/FontWeight;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "Landroidx/compose/ui/text/font/FontStyle;", TtmlNode.ATTR_TTS_FONT_STYLE, "Landroid/graphics/Typeface;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/font/FontWeight;I)Landroid/graphics/Typeface;", "Landroidx/compose/ui/text/font/FontSynthesis;", "synthesis", "a", "(Landroidx/compose/ui/text/font/FontWeight;II)Landroid/graphics/Typeface;", "Landroid/graphics/Typeface;", "nativeTypeface", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidGenericFontFamilyTypeface implements AndroidTypeface {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Typeface nativeTypeface;

    /* JADX INFO: renamed from: b */
    private final Typeface m23200b(FontWeight fontWeight, int fontStyle) {
        return Build.VERSION.SDK_INT < 28 ? Typeface.create(this.nativeTypeface, AndroidFontUtils_androidKt.m22759c(fontWeight, fontStyle)) : TypefaceHelperMethodsApi28.f30267a.m22915a(this.nativeTypeface, fontWeight.m22881j(), FontStyle.m22845f(fontStyle, FontStyle.INSTANCE.m22849a()));
    }

    @Override // androidx.compose.p005ui.text.platform.AndroidTypeface
    /* JADX INFO: renamed from: a */
    public Typeface mo23199a(FontWeight fontWeight, int fontStyle, int synthesis) {
        return m23200b(fontWeight, fontStyle);
    }
}
