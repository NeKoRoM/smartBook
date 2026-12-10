package androidx.compose.p005ui.text;

import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.graphics.Shadow;
import androidx.compose.p005ui.graphics.ShadowKt;
import androidx.compose.p005ui.graphics.drawscope.DrawStyle;
import androidx.compose.p005ui.graphics.drawscope.Fill;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.font.FontStyle;
import androidx.compose.p005ui.text.font.FontSynthesis;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.text.font.FontWeightKt;
import androidx.compose.p005ui.text.intl.LocaleList;
import androidx.compose.p005ui.text.style.BaselineShift;
import androidx.compose.p005ui.text.style.BaselineShiftKt;
import androidx.compose.p005ui.text.style.TextDecoration;
import androidx.compose.p005ui.text.style.TextDrawStyleKt;
import androidx.compose.p005ui.text.style.TextForegroundStyle;
import androidx.compose.p005ui.text.style.TextGeometricTransform;
import androidx.compose.p005ui.text.style.TextGeometricTransformKt;
import androidx.compose.p005ui.unit.TextUnit;
import androidx.compose.p005ui.unit.TextUnitKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.impl.C23480G2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aÀ\u0001\u0010\u0002\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020\u00162\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010\u00102\b\u00104\u001a\u0004\u0018\u000103H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u00105\u001a\u001f\u00107\u001a\u0004\u0018\u00010\u0010*\u00020\u000b2\b\u00106\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b7\u00108\"\u0014\u0010:\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u00109\"\u0014\u0010;\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u00109\"\u0014\u0010<\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00109\"\u0014\u0010=\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109\"\u0014\u0010@\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010?\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A"}, m150671d2 = {"Landroidx/compose/ui/unit/TextUnit;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "t", "f", "(JJF)J", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "fraction", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;Ljava/lang/Object;F)Ljava/lang/Object;", "Landroidx/compose/ui/text/SpanStyle;", "start", "stop", "c", "(Landroidx/compose/ui/text/SpanStyle;Landroidx/compose/ui/text/SpanStyle;F)Landroidx/compose/ui/text/SpanStyle;", "Landroidx/compose/ui/text/PlatformSpanStyle;", "e", "(Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/text/PlatformSpanStyle;F)Landroidx/compose/ui/text/PlatformSpanStyle;", TtmlNode.TAG_STYLE, "h", "(Landroidx/compose/ui/text/SpanStyle;)Landroidx/compose/ui/text/SpanStyle;", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/Brush;", "brush", "alpha", TtmlNode.ATTR_TTS_FONT_SIZE, "Landroidx/compose/ui/text/font/FontWeight;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "Landroidx/compose/ui/text/font/FontStyle;", TtmlNode.ATTR_TTS_FONT_STYLE, "Landroidx/compose/ui/text/font/FontSynthesis;", "fontSynthesis", "Landroidx/compose/ui/text/font/FontFamily;", TtmlNode.ATTR_TTS_FONT_FAMILY, "", "fontFeatureSettings", "letterSpacing", "Landroidx/compose/ui/text/style/BaselineShift;", "baselineShift", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "textGeometricTransform", "Landroidx/compose/ui/text/intl/LocaleList;", "localeList", C23480G2.f163257g, "Landroidx/compose/ui/text/style/TextDecoration;", TtmlNode.ATTR_TTS_TEXT_DECORATION, "Landroidx/compose/ui/graphics/Shadow;", "shadow", "platformStyle", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "drawStyle", "(Landroidx/compose/ui/text/SpanStyle;JLandroidx/compose/ui/graphics/Brush;FJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/graphics/drawscope/DrawStyle;)Landroidx/compose/ui/text/SpanStyle;", "other", "g", "(Landroidx/compose/ui/text/SpanStyle;Landroidx/compose/ui/text/PlatformSpanStyle;)Landroidx/compose/ui/text/PlatformSpanStyle;", "J", "DefaultFontSize", "DefaultLetterSpacing", "DefaultBackgroundColor", "DefaultColor", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "DefaultColorForegroundStyle", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SpanStyleKt {

    /* JADX INFO: renamed from: a */
    private static final long f29850a = TextUnitKt.m23667f(14);

    /* JADX INFO: renamed from: b */
    private static final long f29851b = TextUnitKt.m23667f(0);

    /* JADX INFO: renamed from: c */
    private static final long f29852c;

    /* JADX INFO: renamed from: d */
    private static final long f29853d;

    /* JADX INFO: renamed from: e */
    private static final TextForegroundStyle f29854e;

    static {
        Color.Companion companion = Color.INSTANCE;
        f29852c = companion.m17841e();
        long jM17837a = companion.m17837a();
        f29853d = jM17837a;
        f29854e = TextForegroundStyle.INSTANCE.m23463b(jM17837a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0033  */
    /* JADX INFO: renamed from: b */
    public static final SpanStyle m22297b(SpanStyle spanStyle, long j3, Brush brush, float f3, long j4, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j5, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j6, TextDecoration textDecoration, Shadow shadow, PlatformSpanStyle platformSpanStyle, DrawStyle drawStyle) {
        TextGeometricTransform textGeometricTransform2;
        long background;
        PlatformSpanStyle platformSpanStyle2;
        DrawStyle drawStyle2;
        FontWeight fontWeight2 = fontWeight;
        FontStyle fontStyle2 = fontStyle;
        FontSynthesis fontSynthesis2 = fontSynthesis;
        String fontFeatureSettings = str;
        BaselineShift baselineShift2 = baselineShift;
        if (!TextUnitKt.m23668g(j4) && !TextUnit.m23654e(j4, spanStyle.getFontSize())) {
            textGeometricTransform2 = textGeometricTransform;
            background = j6;
            platformSpanStyle2 = platformSpanStyle;
            drawStyle2 = drawStyle;
        } else if ((brush != null || j3 == 16 || Color.m17828n(j3, spanStyle.getTextForegroundStyle().getValue())) && ((fontStyle2 == null || Intrinsics.m151739e(fontStyle2, spanStyle.getFontStyle())) && ((fontWeight2 == null || Intrinsics.m151739e(fontWeight2, spanStyle.getFontWeight())) && ((fontFamily == null || fontFamily == spanStyle.getFontFamily()) && (TextUnitKt.m23668g(j5) || TextUnit.m23654e(j5, spanStyle.getLetterSpacing())))))) {
            if ((textDecoration == null || Intrinsics.m151739e(textDecoration, spanStyle.getTextDecoration())) && Intrinsics.m151739e(brush, spanStyle.getTextForegroundStyle().mo23307e()) && ((brush == null || f3 == spanStyle.getTextForegroundStyle().mo23303a()) && ((fontSynthesis2 == null || Intrinsics.m151739e(fontSynthesis2, spanStyle.getFontSynthesis())) && ((fontFeatureSettings == null || Intrinsics.m151739e(fontFeatureSettings, spanStyle.getFontFeatureSettings())) && (baselineShift2 == null || Intrinsics.m151739e(baselineShift2, spanStyle.getBaselineShift())))))) {
                textGeometricTransform2 = textGeometricTransform;
                if ((textGeometricTransform2 == null || Intrinsics.m151739e(textGeometricTransform2, spanStyle.getTextGeometricTransform())) && (localeList == null || Intrinsics.m151739e(localeList, spanStyle.getLocaleList()))) {
                    background = j6;
                    if ((background == 16 || Color.m17828n(background, spanStyle.getBackground())) && (shadow == null || Intrinsics.m151739e(shadow, spanStyle.getShadow()))) {
                        platformSpanStyle2 = platformSpanStyle;
                        if (platformSpanStyle2 == null || Intrinsics.m151739e(platformSpanStyle2, spanStyle.getPlatformStyle())) {
                            drawStyle2 = drawStyle;
                            if (drawStyle2 == null || Intrinsics.m151739e(drawStyle2, spanStyle.getDrawStyle())) {
                                return spanStyle;
                            }
                            spanStyle = spanStyle;
                        } else {
                            spanStyle = spanStyle;
                            drawStyle2 = drawStyle;
                        }
                    } else {
                        spanStyle = spanStyle;
                        platformSpanStyle2 = platformSpanStyle;
                        drawStyle2 = drawStyle;
                    }
                }
            } else {
                textGeometricTransform2 = textGeometricTransform;
            }
            background = j6;
            platformSpanStyle2 = platformSpanStyle;
            drawStyle2 = drawStyle;
        } else {
            textGeometricTransform2 = textGeometricTransform;
            background = j6;
            platformSpanStyle2 = platformSpanStyle;
            drawStyle2 = drawStyle;
        }
        TextForegroundStyle textForegroundStyleMo23306d = spanStyle.getTextForegroundStyle().mo23306d(brush != null ? TextForegroundStyle.INSTANCE.m23462a(brush, f3) : TextForegroundStyle.INSTANCE.m23463b(j3));
        FontFamily fontFamily2 = fontFamily == null ? spanStyle.getFontFamily() : fontFamily;
        long fontSize = !TextUnitKt.m23668g(j4) ? j4 : spanStyle.getFontSize();
        if (fontWeight2 == null) {
            fontWeight2 = spanStyle.getFontWeight();
        }
        if (fontStyle2 == null) {
            fontStyle2 = spanStyle.getFontStyle();
        }
        if (fontSynthesis2 == null) {
            fontSynthesis2 = spanStyle.getFontSynthesis();
        }
        if (fontFeatureSettings == null) {
            fontFeatureSettings = spanStyle.getFontFeatureSettings();
        }
        long letterSpacing = !TextUnitKt.m23668g(j5) ? j5 : spanStyle.getLetterSpacing();
        if (baselineShift2 == null) {
            baselineShift2 = spanStyle.getBaselineShift();
        }
        if (textGeometricTransform2 == null) {
            textGeometricTransform2 = spanStyle.getTextGeometricTransform();
        }
        LocaleList localeList2 = localeList == null ? spanStyle.getLocaleList() : localeList;
        if (background == 16) {
            background = spanStyle.getBackground();
        }
        TextDecoration textDecoration2 = textDecoration == null ? spanStyle.getTextDecoration() : textDecoration;
        Shadow shadow2 = shadow == null ? spanStyle.getShadow() : shadow;
        PlatformSpanStyle platformSpanStyleM22302g = m22302g(spanStyle, platformSpanStyle2);
        if (drawStyle2 == null) {
            drawStyle2 = spanStyle.getDrawStyle();
        }
        return new SpanStyle(textForegroundStyleMo23306d, fontSize, fontWeight2, fontStyle2, fontSynthesis2, fontFamily2, fontFeatureSettings, letterSpacing, baselineShift2, textGeometricTransform2, localeList2, background, textDecoration2, shadow2, platformSpanStyleM22302g, drawStyle2, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: c */
    public static final SpanStyle m22298c(SpanStyle spanStyle, SpanStyle spanStyle2, float f3) {
        TextForegroundStyle textForegroundStyleM23457b = TextDrawStyleKt.m23457b(spanStyle.getTextForegroundStyle(), spanStyle2.getTextForegroundStyle(), f3);
        FontFamily fontFamily = (FontFamily) m22299d(spanStyle.getFontFamily(), spanStyle2.getFontFamily(), f3);
        long jM22301f = m22301f(spanStyle.getFontSize(), spanStyle2.getFontSize(), f3);
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.INSTANCE.m22885d();
        }
        FontWeight fontWeight2 = spanStyle2.getFontWeight();
        if (fontWeight2 == null) {
            fontWeight2 = FontWeight.INSTANCE.m22885d();
        }
        FontWeight fontWeightM22891a = FontWeightKt.m22891a(fontWeight, fontWeight2, f3);
        FontStyle fontStyle = (FontStyle) m22299d(spanStyle.getFontStyle(), spanStyle2.getFontStyle(), f3);
        FontSynthesis fontSynthesis = (FontSynthesis) m22299d(spanStyle.getFontSynthesis(), spanStyle2.getFontSynthesis(), f3);
        String str = (String) m22299d(spanStyle.getFontFeatureSettings(), spanStyle2.getFontFeatureSettings(), f3);
        long jM22301f2 = m22301f(spanStyle.getLetterSpacing(), spanStyle2.getLetterSpacing(), f3);
        BaselineShift baselineShift = spanStyle.getBaselineShift();
        float multiplier = baselineShift != null ? baselineShift.getMultiplier() : BaselineShift.m23295c(0.0f);
        BaselineShift baselineShift2 = spanStyle2.getBaselineShift();
        float fM23302a = BaselineShiftKt.m23302a(multiplier, baselineShift2 != null ? baselineShift2.getMultiplier() : BaselineShift.m23295c(0.0f), f3);
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = TextGeometricTransform.INSTANCE.m23469a();
        }
        TextGeometricTransform textGeometricTransform2 = spanStyle2.getTextGeometricTransform();
        if (textGeometricTransform2 == null) {
            textGeometricTransform2 = TextGeometricTransform.INSTANCE.m23469a();
        }
        TextGeometricTransform textGeometricTransformM23470a = TextGeometricTransformKt.m23470a(textGeometricTransform, textGeometricTransform2, f3);
        LocaleList localeList = (LocaleList) m22299d(spanStyle.getLocaleList(), spanStyle2.getLocaleList(), f3);
        long jM17854h = ColorKt.m17854h(spanStyle.getBackground(), spanStyle2.getBackground(), f3);
        TextDecoration textDecoration = (TextDecoration) m22299d(spanStyle.getTextDecoration(), spanStyle2.getTextDecoration(), f3);
        Shadow shadow = spanStyle.getShadow();
        if (shadow == null) {
            shadow = new Shadow(0L, 0L, 0.0f, 7, null);
        }
        Shadow shadow2 = spanStyle2.getShadow();
        if (shadow2 == null) {
            shadow2 = new Shadow(0L, 0L, 0.0f, 7, null);
        }
        return new SpanStyle(textForegroundStyleM23457b, jM22301f, fontWeightM22891a, fontStyle, fontSynthesis, fontFamily, str, jM22301f2, BaselineShift.m23294b(fM23302a), textGeometricTransformM23470a, localeList, jM17854h, textDecoration, ShadowKt.m18120a(shadow, shadow2, f3), m22300e(spanStyle.getPlatformStyle(), spanStyle2.getPlatformStyle(), f3), (DrawStyle) m22299d(spanStyle.getDrawStyle(), spanStyle2.getDrawStyle(), f3), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: d */
    public static final Object m22299d(Object obj, Object obj2, float f3) {
        return ((double) f3) < 0.5d ? obj : obj2;
    }

    /* JADX INFO: renamed from: e */
    private static final PlatformSpanStyle m22300e(PlatformSpanStyle platformSpanStyle, PlatformSpanStyle platformSpanStyle2, float f3) {
        if (platformSpanStyle == null && platformSpanStyle2 == null) {
            return null;
        }
        if (platformSpanStyle == null) {
            platformSpanStyle = PlatformSpanStyle.INSTANCE.m22195a();
        }
        if (platformSpanStyle2 == null) {
            platformSpanStyle2 = PlatformSpanStyle.INSTANCE.m22195a();
        }
        return AndroidTextStyle_androidKt.m21988c(platformSpanStyle, platformSpanStyle2, f3);
    }

    /* JADX INFO: renamed from: f */
    public static final long m22301f(long j3, long j4, float f3) {
        return (TextUnitKt.m23668g(j3) || TextUnitKt.m23668g(j4)) ? ((TextUnit) m22299d(TextUnit.m23651b(j3), TextUnit.m23651b(j4), f3)).getPackedValue() : TextUnitKt.m23669h(j3, j4, f3);
    }

    /* JADX INFO: renamed from: g */
    private static final PlatformSpanStyle m22302g(SpanStyle spanStyle, PlatformSpanStyle platformSpanStyle) {
        if (spanStyle.getPlatformStyle() == null) {
            return platformSpanStyle;
        }
        return platformSpanStyle == null ? spanStyle.getPlatformStyle() : spanStyle.getPlatformStyle().m22194b(platformSpanStyle);
    }

    /* JADX INFO: renamed from: h */
    public static final SpanStyle m22303h(SpanStyle spanStyle) {
        TextForegroundStyle textForegroundStyleMo23305c = spanStyle.getTextForegroundStyle().mo23305c(new Function0<TextForegroundStyle>() { // from class: androidx.compose.ui.text.SpanStyleKt$resolveSpanStyleDefaults$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextForegroundStyle invoke() {
                return SpanStyleKt.f29854e;
            }
        });
        long fontSize = TextUnitKt.m23668g(spanStyle.getFontSize()) ? f29850a : spanStyle.getFontSize();
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.INSTANCE.m22885d();
        }
        FontWeight fontWeight2 = fontWeight;
        FontStyle fontStyle = spanStyle.getFontStyle();
        FontStyle fontStyleM22842c = FontStyle.m22842c(fontStyle != null ? fontStyle.getValue() : FontStyle.INSTANCE.m22850b());
        FontSynthesis fontSynthesis = spanStyle.getFontSynthesis();
        FontSynthesis fontSynthesisM22855e = FontSynthesis.m22855e(fontSynthesis != null ? fontSynthesis.getValue() : FontSynthesis.INSTANCE.m22864a());
        FontFamily fontFamily = spanStyle.getFontFamily();
        if (fontFamily == null) {
            fontFamily = FontFamily.INSTANCE.m22793b();
        }
        FontFamily fontFamily2 = fontFamily;
        String fontFeatureSettings = spanStyle.getFontFeatureSettings();
        if (fontFeatureSettings == null) {
            fontFeatureSettings = "";
        }
        String str = fontFeatureSettings;
        long letterSpacing = TextUnitKt.m23668g(spanStyle.getLetterSpacing()) ? f29851b : spanStyle.getLetterSpacing();
        BaselineShift baselineShift = spanStyle.getBaselineShift();
        BaselineShift baselineShiftM23294b = BaselineShift.m23294b(baselineShift != null ? baselineShift.getMultiplier() : BaselineShift.INSTANCE.m23301a());
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = TextGeometricTransform.INSTANCE.m23469a();
        }
        TextGeometricTransform textGeometricTransform2 = textGeometricTransform;
        LocaleList localeList = spanStyle.getLocaleList();
        if (localeList == null) {
            localeList = LocaleList.INSTANCE.m23191a();
        }
        LocaleList localeList2 = localeList;
        long background = spanStyle.getBackground();
        if (background == 16) {
            background = f29852c;
        }
        long j3 = background;
        TextDecoration textDecoration = spanStyle.getTextDecoration();
        if (textDecoration == null) {
            textDecoration = TextDecoration.INSTANCE.m23435c();
        }
        TextDecoration textDecoration2 = textDecoration;
        Shadow shadow = spanStyle.getShadow();
        if (shadow == null) {
            shadow = Shadow.INSTANCE.m18119a();
        }
        Shadow shadow2 = shadow;
        PlatformSpanStyle platformStyle = spanStyle.getPlatformStyle();
        DrawStyle drawStyle = spanStyle.getDrawStyle();
        if (drawStyle == null) {
            drawStyle = Fill.f26874a;
        }
        return new SpanStyle(textForegroundStyleMo23305c, fontSize, fontWeight2, fontStyleM22842c, fontSynthesisM22855e, fontFamily2, str, letterSpacing, baselineShiftM23294b, textGeometricTransform2, localeList2, j3, textDecoration2, shadow2, platformStyle, drawStyle, (DefaultConstructorMarker) null);
    }
}
