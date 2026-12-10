package androidx.compose.p005ui.text.platform.extensions;

import android.graphics.Typeface;
import android.os.Build;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.LocaleSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.graphics.ShaderBrush;
import androidx.compose.p005ui.graphics.Shadow;
import androidx.compose.p005ui.graphics.SolidColor;
import androidx.compose.p005ui.graphics.drawscope.DrawStyle;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.AnnotatedStringKt;
import androidx.compose.p005ui.text.SpanStyle;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.android.style.BaselineShiftSpan;
import androidx.compose.p005ui.text.android.style.FontFeatureSpan;
import androidx.compose.p005ui.text.android.style.LetterSpacingSpanEm;
import androidx.compose.p005ui.text.android.style.LetterSpacingSpanPx;
import androidx.compose.p005ui.text.android.style.LineHeightSpan;
import androidx.compose.p005ui.text.android.style.LineHeightStyleSpan;
import androidx.compose.p005ui.text.android.style.ShadowSpan;
import androidx.compose.p005ui.text.android.style.SkewXSpan;
import androidx.compose.p005ui.text.android.style.TextDecorationSpan;
import androidx.compose.p005ui.text.android.style.TypefaceSpan;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.font.FontStyle;
import androidx.compose.p005ui.text.font.FontSynthesis;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.text.intl.Locale;
import androidx.compose.p005ui.text.intl.LocaleList;
import androidx.compose.p005ui.text.platform.style.DrawStyleSpan;
import androidx.compose.p005ui.text.platform.style.ShaderBrushSpan;
import androidx.compose.p005ui.text.style.BaselineShift;
import androidx.compose.p005ui.text.style.LineHeightStyle;
import androidx.compose.p005ui.text.style.TextDecoration;
import androidx.compose.p005ui.text.style.TextGeometricTransform;
import androidx.compose.p005ui.text.style.TextIndent;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.TextUnit;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.p005ui.unit.TextUnitType;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000f\u001a\u00020\u0006*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a6\u0010\u0015\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a.\u0010\u0017\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a*\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a_\u0010+\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 2\u0006\u0010\u000e\u001a\u00020\r2&\u0010*\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0$H\u0000¢\u0006\u0004\b+\u0010,\u001a)\u0010.\u001a\u00020\u0006*\u00020\u00002\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010/\u001aW\u00100\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 2&\u0010*\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0$H\u0002¢\u0006\u0004\b0\u00101\u001aM\u00105\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u00010\"2\u0012\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 2\u001e\u00104\u001a\u001a\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000603H\u0000¢\u0006\u0004\b5\u00106\u001a$\u00109\u001a\u0004\u0018\u0001082\u0006\u00107\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b9\u0010:\u001a-\u0010=\u001a\u00020\u0006*\u00020\u00002\b\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b=\u0010>\u001a-\u0010A\u001a\u00020\u0006*\u00020\u00002\b\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bA\u0010B\u001a.\u0010E\u001a\u00020\u0006*\u00020\u00002\u0006\u0010D\u001a\u00020C2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\bE\u0010F\u001a-\u0010I\u001a\u00020\u0006*\u00020\u00002\b\u0010H\u001a\u0004\u0018\u00010G2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\bI\u0010J\u001a-\u0010M\u001a\u00020\u0006*\u00020\u00002\b\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bM\u0010N\u001a-\u0010Q\u001a\u00020\u0006*\u00020\u00002\b\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bQ\u0010R\u001a6\u0010T\u001a\u00020\u0006*\u00020\u00002\u0006\u0010S\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\bT\u0010U\u001a-\u0010X\u001a\u00020\u0006*\u00020\u00002\b\u0010W\u001a\u0004\u0018\u00010V2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\bX\u0010Y\u001a.\u0010Z\u001a\u00020\u0006*\u00020\u00002\u0006\u0010D\u001a\u00020C2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\bZ\u0010F\u001a0\u0010]\u001a\u00020\u0006*\u00020\u00002\b\u0010\\\u001a\u0004\u0018\u00010[2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b]\u0010^\u001a5\u0010b\u001a\u00020\u0006*\u00020\u00002\b\u0010`\u001a\u0004\u0018\u00010_2\u0006\u0010a\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bb\u0010c\u001a\u0013\u0010d\u001a\u00020\u001b*\u00020\u001eH\u0002¢\u0006\u0004\bd\u0010e\u001a\u001d\u0010g\u001a\u00020\"*\u0004\u0018\u00010\"2\u0006\u0010f\u001a\u00020\"H\u0002¢\u0006\u0004\bg\u0010h\"\u0018\u0010k\u001a\u00020\u001b*\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010j\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006l"}, m150671d2 = {"Landroid/text/Spannable;", "", TtmlNode.TAG_SPAN, "", "start", TtmlNode.END, "", "u", "(Landroid/text/Spannable;Ljava/lang/Object;II)V", "Landroidx/compose/ui/text/style/TextIndent;", "textIndent", "", "contextFontSize", "Landroidx/compose/ui/unit/Density;", "density", "y", "(Landroid/text/Spannable;Landroidx/compose/ui/text/style/TextIndent;FLandroidx/compose/ui/unit/Density;)V", "Landroidx/compose/ui/unit/TextUnit;", "lineHeight", "Landroidx/compose/ui/text/style/LineHeightStyle;", "lineHeightStyle", CampaignEx.JSON_KEY_AD_Q, "(Landroid/text/Spannable;JFLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/style/LineHeightStyle;)V", "r", "(Landroid/text/Spannable;JFLandroidx/compose/ui/unit/Density;)V", "g", "(JFLandroidx/compose/ui/unit/Density;)F", "", "e", "(Landroidx/compose/ui/unit/Density;)Z", "Landroidx/compose/ui/text/TextStyle;", "contextTextStyle", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "spanStyles", "Lkotlin/Function4;", "Landroidx/compose/ui/text/font/FontFamily;", "Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/FontStyle;", "Landroidx/compose/ui/text/font/FontSynthesis;", "Landroid/graphics/Typeface;", "resolveTypeface", "w", "(Landroid/text/Spannable;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Landroidx/compose/ui/unit/Density;Lkotlin/jvm/functions/Function4;)V", "spanStyleRange", "v", "(Landroid/text/Spannable;Landroidx/compose/ui/text/AnnotatedString$Range;Landroidx/compose/ui/unit/Density;)V", "m", "(Landroid/text/Spannable;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Lkotlin/jvm/functions/Function4;)V", "contextFontSpanStyle", "Lkotlin/Function3;", "block", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/SpanStyle;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V", "letterSpacing", "Landroid/text/style/MetricAffectingSpan;", "a", "(JLandroidx/compose/ui/unit/Density;)Landroid/text/style/MetricAffectingSpan;", "Landroidx/compose/ui/graphics/Shadow;", "shadow", "t", "(Landroid/text/Spannable;Landroidx/compose/ui/graphics/Shadow;II)V", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "drawStyle", "l", "(Landroid/text/Spannable;Landroidx/compose/ui/graphics/drawscope/DrawStyle;II)V", "Landroidx/compose/ui/graphics/Color;", "color", "h", "(Landroid/text/Spannable;JII)V", "Landroidx/compose/ui/text/intl/LocaleList;", "localeList", "s", "(Landroid/text/Spannable;Landroidx/compose/ui/text/intl/LocaleList;II)V", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "textGeometricTransform", TtmlNode.TAG_P, "(Landroid/text/Spannable;Landroidx/compose/ui/text/style/TextGeometricTransform;II)V", "", "fontFeatureSettings", C13832nb.f102296q, "(Landroid/text/Spannable;Ljava/lang/String;II)V", TtmlNode.ATTR_TTS_FONT_SIZE, "o", "(Landroid/text/Spannable;JLandroidx/compose/ui/unit/Density;II)V", "Landroidx/compose/ui/text/style/TextDecoration;", TtmlNode.ATTR_TTS_TEXT_DECORATION, "x", "(Landroid/text/Spannable;Landroidx/compose/ui/text/style/TextDecoration;II)V", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/ui/text/style/BaselineShift;", "baselineShift", "i", "(Landroid/text/Spannable;Landroidx/compose/ui/text/style/BaselineShift;II)V", "Landroidx/compose/ui/graphics/Brush;", "brush", "alpha", "j", "(Landroid/text/Spannable;Landroidx/compose/ui/graphics/Brush;FII)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/text/TextStyle;)Z", "spanStyle", "f", "(Landroidx/compose/ui/text/SpanStyle;Landroidx/compose/ui/text/SpanStyle;)Landroidx/compose/ui/text/SpanStyle;", "c", "(Landroidx/compose/ui/text/SpanStyle;)Z", "needsLetterSpacingSpan", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SpannableExtensions_androidKt {
    /* JADX INFO: renamed from: a */
    private static final MetricAffectingSpan m23252a(long j3, Density density) {
        long jM23656g = TextUnit.m23656g(j3);
        TextUnitType.Companion companion = TextUnitType.INSTANCE;
        if (TextUnitType.m23677g(jM23656g, companion.m23682b())) {
            return new LetterSpacingSpanPx(density.mo4392f1(j3));
        }
        if (TextUnitType.m23677g(jM23656g, companion.m23681a())) {
            return new LetterSpacingSpanEm(TextUnit.m23657h(j3));
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final void m23253b(SpanStyle spanStyle, List list, Function3 function3) {
        if (list.size() <= 1) {
            if (list.isEmpty()) {
                return;
            }
            function3.invoke(m23257f(spanStyle, (SpanStyle) ((AnnotatedString.Range) list.get(0)).m22021e()), Integer.valueOf(((AnnotatedString.Range) list.get(0)).m22022f()), Integer.valueOf(((AnnotatedString.Range) list.get(0)).m22020d()));
            return;
        }
        int size = list.size();
        int i3 = size * 2;
        Integer[] numArr = new Integer[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            numArr[i4] = 0;
        }
        int size2 = list.size();
        for (int i5 = 0; i5 < size2; i5++) {
            AnnotatedString.Range range = (AnnotatedString.Range) list.get(i5);
            numArr[i5] = Integer.valueOf(range.m22022f());
            numArr[i5 + size] = Integer.valueOf(range.m22020d());
        }
        ArraysKt.m150860O(numArr);
        int iIntValue = ((Number) ArraysKt.m150994p0(numArr)).intValue();
        for (int i6 = 0; i6 < i3; i6++) {
            Integer num = numArr[i6];
            int iIntValue2 = num.intValue();
            if (iIntValue2 != iIntValue) {
                int size3 = list.size();
                SpanStyle spanStyleM23257f = spanStyle;
                for (int i7 = 0; i7 < size3; i7++) {
                    AnnotatedString.Range range2 = (AnnotatedString.Range) list.get(i7);
                    if (range2.m22022f() != range2.m22020d() && AnnotatedStringKt.m22035l(iIntValue, iIntValue2, range2.m22022f(), range2.m22020d())) {
                        spanStyleM23257f = m23257f(spanStyleM23257f, (SpanStyle) range2.m22021e());
                    }
                }
                if (spanStyleM23257f != null) {
                    function3.invoke(spanStyleM23257f, Integer.valueOf(iIntValue), num);
                }
                iIntValue = iIntValue2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m23254c(SpanStyle spanStyle) {
        long jM23656g = TextUnit.m23656g(spanStyle.getLetterSpacing());
        TextUnitType.Companion companion = TextUnitType.INSTANCE;
        return TextUnitType.m23677g(jM23656g, companion.m23682b()) || TextUnitType.m23677g(TextUnit.m23656g(spanStyle.getLetterSpacing()), companion.m23681a());
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m23255d(TextStyle textStyle) {
        return TextPaintExtensions_androidKt.m23281d(textStyle.getSpanStyle()) || textStyle.m22433n() != null;
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m23256e(Density density) {
        return ((double) density.getFontScale()) > 1.05d;
    }

    /* JADX INFO: renamed from: f */
    private static final SpanStyle m23257f(SpanStyle spanStyle, SpanStyle spanStyle2) {
        return spanStyle == null ? spanStyle2 : spanStyle.m22295y(spanStyle2);
    }

    /* JADX INFO: renamed from: g */
    private static final float m23258g(long j3, float f3, Density density) {
        float fM23657h;
        long jM23656g = TextUnit.m23656g(j3);
        TextUnitType.Companion companion = TextUnitType.INSTANCE;
        if (TextUnitType.m23677g(jM23656g, companion.m23682b())) {
            if (!m23256e(density)) {
                return density.mo4392f1(j3);
            }
            fM23657h = TextUnit.m23657h(j3) / TextUnit.m23657h(density.mo4390U(f3));
        } else {
            if (!TextUnitType.m23677g(jM23656g, companion.m23681a())) {
                return Float.NaN;
            }
            fM23657h = TextUnit.m23657h(j3);
        }
        return fM23657h * f3;
    }

    /* JADX INFO: renamed from: h */
    public static final void m23259h(Spannable spannable, long j3, int i3, int i4) {
        if (j3 != 16) {
            m23272u(spannable, new BackgroundColorSpan(ColorKt.m17856j(j3)), i3, i4);
        }
    }

    /* JADX INFO: renamed from: i */
    private static final void m23260i(Spannable spannable, BaselineShift baselineShift, int i3, int i4) {
        if (baselineShift != null) {
            m23272u(spannable, new BaselineShiftSpan(baselineShift.getMultiplier()), i3, i4);
        }
    }

    /* JADX INFO: renamed from: j */
    private static final void m23261j(Spannable spannable, Brush brush, float f3, int i3, int i4) {
        if (brush != null) {
            if (brush instanceof SolidColor) {
                m23262k(spannable, ((SolidColor) brush).getValue(), i3, i4);
            } else if (brush instanceof ShaderBrush) {
                m23272u(spannable, new ShaderBrushSpan((ShaderBrush) brush, f3), i3, i4);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m23262k(Spannable spannable, long j3, int i3, int i4) {
        if (j3 != 16) {
            m23272u(spannable, new ForegroundColorSpan(ColorKt.m17856j(j3)), i3, i4);
        }
    }

    /* JADX INFO: renamed from: l */
    private static final void m23263l(Spannable spannable, DrawStyle drawStyle, int i3, int i4) {
        if (drawStyle != null) {
            m23272u(spannable, new DrawStyleSpan(drawStyle), i3, i4);
        }
    }

    /* JADX INFO: renamed from: m */
    private static final void m23264m(final Spannable spannable, TextStyle textStyle, List list, final Function4 function4) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            AnnotatedString.Range range = (AnnotatedString.Range) obj;
            if (TextPaintExtensions_androidKt.m23281d((SpanStyle) range.m22021e()) || ((SpanStyle) range.m22021e()).getFontSynthesis() != null) {
                arrayList.add(obj);
            }
        }
        m23253b(m23255d(textStyle) ? new SpanStyle(0L, 0L, textStyle.m22434o(), textStyle.m22432m(), textStyle.m22433n(), textStyle.m22429j(), null, 0L, null, null, null, 0L, null, null, null, null, 65475, null) : null, arrayList, new Function3<SpanStyle, Integer, Integer, Unit>() { // from class: androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt$setFontAttributes$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final void m23277b(SpanStyle spanStyle, int i4, int i5) {
                Spannable spannable2 = spannable;
                Function4 function5 = function4;
                FontFamily fontFamily = spanStyle.getFontFamily();
                FontWeight fontWeight = spanStyle.getFontWeight();
                if (fontWeight == null) {
                    fontWeight = FontWeight.INSTANCE.m22885d();
                }
                FontStyle fontStyle = spanStyle.getFontStyle();
                FontStyle fontStyleM22842c = FontStyle.m22842c(fontStyle != null ? fontStyle.getValue() : FontStyle.INSTANCE.m22850b());
                FontSynthesis fontSynthesis = spanStyle.getFontSynthesis();
                spannable2.setSpan(new TypefaceSpan((Typeface) function5.mo2346z(fontFamily, fontWeight, fontStyleM22842c, FontSynthesis.m22855e(fontSynthesis != null ? fontSynthesis.getValue() : FontSynthesis.INSTANCE.m22864a()))), i4, i5, 33);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                m23277b((SpanStyle) obj2, ((Number) obj3).intValue(), ((Number) obj4).intValue());
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: n */
    private static final void m23265n(Spannable spannable, String str, int i3, int i4) {
        if (str != null) {
            m23272u(spannable, new FontFeatureSpan(str), i3, i4);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final void m23266o(Spannable spannable, long j3, Density density, int i3, int i4) {
        long jM23656g = TextUnit.m23656g(j3);
        TextUnitType.Companion companion = TextUnitType.INSTANCE;
        if (TextUnitType.m23677g(jM23656g, companion.m23682b())) {
            m23272u(spannable, new AbsoluteSizeSpan(MathKt.m151831d(density.mo4392f1(j3)), false), i3, i4);
        } else if (TextUnitType.m23677g(jM23656g, companion.m23681a())) {
            m23272u(spannable, new RelativeSizeSpan(TextUnit.m23657h(j3)), i3, i4);
        }
    }

    /* JADX INFO: renamed from: p */
    private static final void m23267p(Spannable spannable, TextGeometricTransform textGeometricTransform, int i3, int i4) {
        if (textGeometricTransform != null) {
            m23272u(spannable, new ScaleXSpan(textGeometricTransform.getScaleX()), i3, i4);
            m23272u(spannable, new SkewXSpan(textGeometricTransform.getSkewX()), i3, i4);
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m23268q(Spannable spannable, long j3, float f3, Density density, LineHeightStyle lineHeightStyle) {
        float fM23258g = m23258g(j3, f3, density);
        if (Float.isNaN(fM23258g)) {
            return;
        }
        m23272u(spannable, new LineHeightStyleSpan(fM23258g, 0, (spannable.length() == 0 || StringsKt.m158065A1(spannable) == '\n') ? spannable.length() + 1 : spannable.length(), LineHeightStyle.Trim.m23400g(lineHeightStyle.getTrim()), LineHeightStyle.Trim.m23401h(lineHeightStyle.getTrim()), lineHeightStyle.getAlignment()), 0, spannable.length());
    }

    /* JADX INFO: renamed from: r */
    public static final void m23269r(Spannable spannable, long j3, float f3, Density density) {
        float fM23258g = m23258g(j3, f3, density);
        if (Float.isNaN(fM23258g)) {
            return;
        }
        m23272u(spannable, new LineHeightSpan(fM23258g), 0, spannable.length());
    }

    /* JADX INFO: renamed from: s */
    public static final void m23270s(Spannable spannable, LocaleList localeList, int i3, int i4) {
        Object localeSpan;
        if (localeList != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                localeSpan = LocaleListHelperMethods.f30502a.m23246a(localeList);
            } else {
                localeSpan = new LocaleSpan((localeList.isEmpty() ? Locale.INSTANCE.m23185a() : localeList.m23188f(0)).getPlatformLocale());
            }
            m23272u(spannable, localeSpan, i3, i4);
        }
    }

    /* JADX INFO: renamed from: t */
    private static final void m23271t(Spannable spannable, Shadow shadow, int i3, int i4) {
        if (shadow != null) {
            m23272u(spannable, new ShadowSpan(ColorKt.m17856j(shadow.getColor()), Offset.m17462m(shadow.getOffset()), Offset.m17463n(shadow.getOffset()), TextPaintExtensions_androidKt.m23279b(shadow.getBlurRadius())), i3, i4);
        }
    }

    /* JADX INFO: renamed from: u */
    public static final void m23272u(Spannable spannable, Object obj, int i3, int i4) {
        spannable.setSpan(obj, i3, i4, 33);
    }

    /* JADX INFO: renamed from: v */
    private static final void m23273v(Spannable spannable, AnnotatedString.Range range, Density density) {
        int iM22022f = range.m22022f();
        int iM22020d = range.m22020d();
        SpanStyle spanStyle = (SpanStyle) range.m22021e();
        m23260i(spannable, spanStyle.getBaselineShift(), iM22022f, iM22020d);
        m23262k(spannable, spanStyle.m22277g(), iM22022f, iM22020d);
        m23261j(spannable, spanStyle.m22276f(), spanStyle.m22273c(), iM22022f, iM22020d);
        m23275x(spannable, spanStyle.getTextDecoration(), iM22022f, iM22020d);
        m23266o(spannable, spanStyle.getFontSize(), density, iM22022f, iM22020d);
        m23265n(spannable, spanStyle.getFontFeatureSettings(), iM22022f, iM22020d);
        m23267p(spannable, spanStyle.getTextGeometricTransform(), iM22022f, iM22020d);
        m23270s(spannable, spanStyle.getLocaleList(), iM22022f, iM22020d);
        m23259h(spannable, spanStyle.getBackground(), iM22022f, iM22020d);
        m23271t(spannable, spanStyle.getShadow(), iM22022f, iM22020d);
        m23263l(spannable, spanStyle.getDrawStyle(), iM22022f, iM22020d);
    }

    /* JADX INFO: renamed from: w */
    public static final void m23274w(Spannable spannable, TextStyle textStyle, List list, Density density, Function4 function4) {
        MetricAffectingSpan metricAffectingSpanM23252a;
        m23264m(spannable, textStyle, list, function4);
        int size = list.size();
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            AnnotatedString.Range range = (AnnotatedString.Range) list.get(i3);
            int iM22022f = range.m22022f();
            int iM22020d = range.m22020d();
            if (iM22022f >= 0 && iM22022f < spannable.length() && iM22020d > iM22022f && iM22020d <= spannable.length()) {
                m23273v(spannable, range, density);
                if (m23254c((SpanStyle) range.m22021e())) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            int size2 = list.size();
            for (int i4 = 0; i4 < size2; i4++) {
                AnnotatedString.Range range2 = (AnnotatedString.Range) list.get(i4);
                int iM22022f2 = range2.m22022f();
                int iM22020d2 = range2.m22020d();
                SpanStyle spanStyle = (SpanStyle) range2.m22021e();
                if (iM22022f2 >= 0 && iM22022f2 < spannable.length() && iM22020d2 > iM22022f2 && iM22020d2 <= spannable.length() && (metricAffectingSpanM23252a = m23252a(spanStyle.getLetterSpacing(), density)) != null) {
                    m23272u(spannable, metricAffectingSpanM23252a, iM22022f2, iM22020d2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public static final void m23275x(Spannable spannable, TextDecoration textDecoration, int i3, int i4) {
        if (textDecoration != null) {
            TextDecoration.Companion companion = TextDecoration.INSTANCE;
            m23272u(spannable, new TextDecorationSpan(textDecoration.m23431d(companion.m23436d()), textDecoration.m23431d(companion.m23434b())), i3, i4);
        }
    }

    /* JADX INFO: renamed from: y */
    public static final void m23276y(Spannable spannable, TextIndent textIndent, float f3, Density density) {
        float fM23657h;
        if (textIndent != null) {
            if ((TextUnit.m23654e(textIndent.getFirstLine(), TextUnitKt.m23667f(0)) && TextUnit.m23654e(textIndent.getRestLine(), TextUnitKt.m23667f(0))) || TextUnitKt.m23668g(textIndent.getFirstLine()) || TextUnitKt.m23668g(textIndent.getRestLine())) {
                return;
            }
            long jM23656g = TextUnit.m23656g(textIndent.getFirstLine());
            TextUnitType.Companion companion = TextUnitType.INSTANCE;
            float fM23657h2 = 0.0f;
            if (TextUnitType.m23677g(jM23656g, companion.m23682b())) {
                fM23657h = density.mo4392f1(textIndent.getFirstLine());
            } else {
                fM23657h = TextUnitType.m23677g(jM23656g, companion.m23681a()) ? TextUnit.m23657h(textIndent.getFirstLine()) * f3 : 0.0f;
            }
            long jM23656g2 = TextUnit.m23656g(textIndent.getRestLine());
            if (TextUnitType.m23677g(jM23656g2, companion.m23682b())) {
                fM23657h2 = density.mo4392f1(textIndent.getRestLine());
            } else if (TextUnitType.m23677g(jM23656g2, companion.m23681a())) {
                fM23657h2 = TextUnit.m23657h(textIndent.getRestLine()) * f3;
            }
            m23272u(spannable, new LeadingMarginSpan.Standard((int) Math.ceil(fM23657h), (int) Math.ceil(fM23657h2)), 0, spannable.length());
        }
    }
}
