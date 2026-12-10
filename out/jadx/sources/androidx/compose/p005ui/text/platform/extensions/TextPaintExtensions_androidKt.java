package androidx.compose.p005ui.text.platform.extensions;

import android.graphics.Typeface;
import android.os.Build;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.text.SpanStyle;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.font.FontStyle;
import androidx.compose.p005ui.text.font.FontSynthesis;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.text.intl.Locale;
import androidx.compose.p005ui.text.intl.LocaleList;
import androidx.compose.p005ui.text.platform.AndroidTextPaint;
import androidx.compose.p005ui.text.style.BaselineShift;
import androidx.compose.p005ui.text.style.TextGeometricTransform;
import androidx.compose.p005ui.text.style.TextMotion;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.TextUnit;
import androidx.compose.p005ui.unit.TextUnitType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.impl.C23480G2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\u001aW\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012&\u0010\t\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a6\u0010\u0016\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u001b\u001a\u00020\u001a*\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001d\u001a\u00020\f*\u00020\u0001H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m150671d2 = {"Landroidx/compose/ui/text/platform/AndroidTextPaint;", "Landroidx/compose/ui/text/SpanStyle;", TtmlNode.TAG_STYLE, "Lkotlin/Function4;", "Landroidx/compose/ui/text/font/FontFamily;", "Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/FontStyle;", "Landroidx/compose/ui/text/font/FontSynthesis;", "Landroid/graphics/Typeface;", "resolveTypeface", "Landroidx/compose/ui/unit/Density;", "density", "", "requiresLetterSpacing", "a", "(Landroidx/compose/ui/text/platform/AndroidTextPaint;Landroidx/compose/ui/text/SpanStyle;Lkotlin/jvm/functions/Function4;Landroidx/compose/ui/unit/Density;Z)Landroidx/compose/ui/text/SpanStyle;", "Landroidx/compose/ui/unit/TextUnit;", "letterSpacing", "Landroidx/compose/ui/graphics/Color;", C23480G2.f163257g, "Landroidx/compose/ui/text/style/BaselineShift;", "baselineShift", "c", "(JZJLandroidx/compose/ui/text/style/BaselineShift;)Landroidx/compose/ui/text/SpanStyle;", "Landroidx/compose/ui/text/style/TextMotion;", "textMotion", "", "e", "(Landroidx/compose/ui/text/platform/AndroidTextPaint;Landroidx/compose/ui/text/style/TextMotion;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/text/SpanStyle;)Z", "", "blurRadius", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)F", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextPaintExtensions_androidKt {
    /* JADX INFO: renamed from: a */
    public static final SpanStyle m23278a(AndroidTextPaint androidTextPaint, SpanStyle spanStyle, Function4 function4, Density density, boolean z2) {
        long jM23656g = TextUnit.m23656g(spanStyle.getFontSize());
        TextUnitType.Companion companion = TextUnitType.INSTANCE;
        if (TextUnitType.m23677g(jM23656g, companion.m23682b())) {
            androidTextPaint.setTextSize(density.mo4392f1(spanStyle.getFontSize()));
        } else if (TextUnitType.m23677g(jM23656g, companion.m23681a())) {
            androidTextPaint.setTextSize(androidTextPaint.getTextSize() * TextUnit.m23657h(spanStyle.getFontSize()));
        }
        if (m23281d(spanStyle)) {
            FontFamily fontFamily = spanStyle.getFontFamily();
            FontWeight fontWeight = spanStyle.getFontWeight();
            if (fontWeight == null) {
                fontWeight = FontWeight.INSTANCE.m22885d();
            }
            FontStyle fontStyle = spanStyle.getFontStyle();
            FontStyle fontStyleM22842c = FontStyle.m22842c(fontStyle != null ? fontStyle.getValue() : FontStyle.INSTANCE.m22850b());
            FontSynthesis fontSynthesis = spanStyle.getFontSynthesis();
            androidTextPaint.setTypeface((Typeface) function4.mo2346z(fontFamily, fontWeight, fontStyleM22842c, FontSynthesis.m22855e(fontSynthesis != null ? fontSynthesis.getValue() : FontSynthesis.INSTANCE.m22864a())));
        }
        if (spanStyle.getLocaleList() != null && !Intrinsics.m151739e(spanStyle.getLocaleList(), LocaleList.INSTANCE.m23191a())) {
            if (Build.VERSION.SDK_INT >= 24) {
                LocaleListHelperMethods.f30502a.m23247b(androidTextPaint, spanStyle.getLocaleList());
            } else {
                androidTextPaint.setTextLocale((spanStyle.getLocaleList().isEmpty() ? Locale.INSTANCE.m23185a() : spanStyle.getLocaleList().m23188f(0)).getPlatformLocale());
            }
        }
        if (spanStyle.getFontFeatureSettings() != null && !Intrinsics.m151739e(spanStyle.getFontFeatureSettings(), "")) {
            androidTextPaint.setFontFeatureSettings(spanStyle.getFontFeatureSettings());
        }
        if (spanStyle.getTextGeometricTransform() != null && !Intrinsics.m151739e(spanStyle.getTextGeometricTransform(), TextGeometricTransform.INSTANCE.m23469a())) {
            androidTextPaint.setTextScaleX(androidTextPaint.getTextScaleX() * spanStyle.getTextGeometricTransform().getScaleX());
            androidTextPaint.setTextSkewX(androidTextPaint.getTextSkewX() + spanStyle.getTextGeometricTransform().getSkewX());
        }
        androidTextPaint.m23227f(spanStyle.m22277g());
        androidTextPaint.m23226e(spanStyle.m22276f(), Size.INSTANCE.m17542a(), spanStyle.m22273c());
        androidTextPaint.m23229h(spanStyle.getShadow());
        androidTextPaint.m23230i(spanStyle.getTextDecoration());
        androidTextPaint.m23228g(spanStyle.getDrawStyle());
        if (TextUnitType.m23677g(TextUnit.m23656g(spanStyle.getLetterSpacing()), companion.m23682b()) && TextUnit.m23657h(spanStyle.getLetterSpacing()) != 0.0f) {
            float textSize = androidTextPaint.getTextSize() * androidTextPaint.getTextScaleX();
            float fMo4392f1 = density.mo4392f1(spanStyle.getLetterSpacing());
            if (textSize != 0.0f) {
                androidTextPaint.setLetterSpacing(fMo4392f1 / textSize);
            }
        } else if (TextUnitType.m23677g(TextUnit.m23656g(spanStyle.getLetterSpacing()), companion.m23681a())) {
            androidTextPaint.setLetterSpacing(TextUnit.m23657h(spanStyle.getLetterSpacing()));
        }
        return m23280c(spanStyle.getLetterSpacing(), z2, spanStyle.getBackground(), spanStyle.getBaselineShift());
    }

    /* JADX INFO: renamed from: b */
    public static final float m23279b(float f3) {
        if (f3 == 0.0f) {
            return Float.MIN_VALUE;
        }
        return f3;
    }

    /* JADX INFO: renamed from: c */
    private static final SpanStyle m23280c(long j3, boolean z2, long j4, BaselineShift baselineShift) {
        long jM17842f = j4;
        boolean z3 = false;
        boolean z4 = z2 && TextUnitType.m23677g(TextUnit.m23656g(j3), TextUnitType.INSTANCE.m23682b()) && TextUnit.m23657h(j3) != 0.0f;
        Color.Companion companion = Color.INSTANCE;
        boolean z5 = (Color.m17828n(jM17842f, companion.m17842f()) || Color.m17828n(jM17842f, companion.m17841e())) ? false : true;
        if (baselineShift != null) {
            if (!BaselineShift.m23297e(baselineShift.getMultiplier(), BaselineShift.INSTANCE.m23301a())) {
                z3 = true;
            }
        }
        if (!z4 && !z5 && !z3) {
            return null;
        }
        long jM23661a = z4 ? j3 : TextUnit.INSTANCE.m23661a();
        if (!z5) {
            jM17842f = companion.m17842f();
        }
        return new SpanStyle(0L, 0L, null, null, null, null, null, jM23661a, z3 ? baselineShift : null, null, null, jM17842f, null, null, null, null, 63103, null);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m23281d(SpanStyle spanStyle) {
        return (spanStyle.getFontFamily() == null && spanStyle.getFontStyle() == null && spanStyle.getFontWeight() == null) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public static final void m23282e(AndroidTextPaint androidTextPaint, TextMotion textMotion) {
        if (textMotion == null) {
            textMotion = TextMotion.INSTANCE.m23479a();
        }
        androidTextPaint.setFlags(textMotion.getSubpixelTextPositioning() ? androidTextPaint.getFlags() | 128 : androidTextPaint.getFlags() & (-129));
        int linearity = textMotion.getLinearity();
        TextMotion.Linearity.Companion companion = TextMotion.Linearity.INSTANCE;
        if (TextMotion.Linearity.m23485f(linearity, companion.m23490b())) {
            androidTextPaint.setFlags(androidTextPaint.getFlags() | 64);
            androidTextPaint.setHinting(0);
        } else if (TextMotion.Linearity.m23485f(linearity, companion.m23489a())) {
            androidTextPaint.getFlags();
            androidTextPaint.setHinting(1);
        } else if (!TextMotion.Linearity.m23485f(linearity, companion.m23491c())) {
            androidTextPaint.getFlags();
        } else {
            androidTextPaint.getFlags();
            androidTextPaint.setHinting(0);
        }
    }
}
