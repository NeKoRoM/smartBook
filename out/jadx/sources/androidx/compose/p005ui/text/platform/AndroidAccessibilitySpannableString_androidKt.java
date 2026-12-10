package androidx.compose.p005ui.text.platform;

import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.LinkAnnotation;
import androidx.compose.p005ui.text.SpanStyle;
import androidx.compose.p005ui.text.TtsAnnotation;
import androidx.compose.p005ui.text.UrlAnnotation;
import androidx.compose.p005ui.text.font.AbstractC1816a;
import androidx.compose.p005ui.text.font.AndroidFontUtils_androidKt;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.font.FontStyle;
import androidx.compose.p005ui.text.font.FontSynthesis;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.text.font.GenericFontFamily;
import androidx.compose.p005ui.text.platform.extensions.SpannableExtensions_androidKt;
import androidx.compose.p005ui.text.platform.extensions.TtsAnnotationExtensions_androidKt;
import androidx.compose.p005ui.text.style.TextDecoration;
import androidx.compose.p005ui.unit.Density;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a;\u0010\u0010\u001a\u00020\u000f*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012*\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/ui/text/AnnotatedString;", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontFamilyResolver", "Landroidx/compose/ui/text/platform/URLSpanCache;", "urlSpanCache", "Landroid/text/SpannableString;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;Landroidx/compose/ui/text/platform/URLSpanCache;)Landroid/text/SpannableString;", "Landroidx/compose/ui/text/SpanStyle;", "spanStyle", "", "start", TtmlNode.END, "", "a", "(Landroid/text/SpannableString;Landroidx/compose/ui/text/SpanStyle;IILandroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;)V", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/LinkAnnotation;", "Landroidx/compose/ui/text/LinkAnnotation$Url;", "c", "(Landroidx/compose/ui/text/AnnotatedString$Range;)Landroidx/compose/ui/text/AnnotatedString$Range;", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidAccessibilitySpannableString_androidKt {
    /* JADX INFO: renamed from: a */
    private static final void m23196a(SpannableString spannableString, SpanStyle spanStyle, int i3, int i4, Density density, FontFamily.Resolver resolver) {
        SpannableExtensions_androidKt.m23262k(spannableString, spanStyle.m22277g(), i3, i4);
        SpannableExtensions_androidKt.m23266o(spannableString, spanStyle.getFontSize(), density, i3, i4);
        if (spanStyle.getFontWeight() != null || spanStyle.getFontStyle() != null) {
            FontWeight fontWeight = spanStyle.getFontWeight();
            if (fontWeight == null) {
                fontWeight = FontWeight.INSTANCE.m22885d();
            }
            FontStyle fontStyle = spanStyle.getFontStyle();
            spannableString.setSpan(new StyleSpan(AndroidFontUtils_androidKt.m22759c(fontWeight, fontStyle != null ? fontStyle.getValue() : FontStyle.INSTANCE.m22850b())), i3, i4, 33);
        }
        if (spanStyle.getFontFamily() != null) {
            if (spanStyle.getFontFamily() instanceof GenericFontFamily) {
                spannableString.setSpan(new TypefaceSpan(((GenericFontFamily) spanStyle.getFontFamily()).getName()), i3, i4, 33);
            } else if (Build.VERSION.SDK_INT >= 28) {
                FontFamily fontFamily = spanStyle.getFontFamily();
                FontSynthesis fontSynthesis = spanStyle.getFontSynthesis();
                Object value = AbstractC1816a.m22928a(resolver, fontFamily, null, 0, fontSynthesis != null ? fontSynthesis.getValue() : FontSynthesis.INSTANCE.m22864a(), 6, null).getValue();
                Intrinsics.m151742h(value, "null cannot be cast to non-null type android.graphics.Typeface");
                spannableString.setSpan(Api28Impl.f30485a.m23233a((Typeface) value), i3, i4, 33);
            }
        }
        if (spanStyle.getTextDecoration() != null) {
            TextDecoration textDecoration = spanStyle.getTextDecoration();
            TextDecoration.Companion companion = TextDecoration.INSTANCE;
            if (textDecoration.m23431d(companion.m23436d())) {
                spannableString.setSpan(new UnderlineSpan(), i3, i4, 33);
            }
            if (spanStyle.getTextDecoration().m23431d(companion.m23434b())) {
                spannableString.setSpan(new StrikethroughSpan(), i3, i4, 33);
            }
        }
        if (spanStyle.getTextGeometricTransform() != null) {
            spannableString.setSpan(new ScaleXSpan(spanStyle.getTextGeometricTransform().getScaleX()), i3, i4, 33);
        }
        SpannableExtensions_androidKt.m23270s(spannableString, spanStyle.getLocaleList(), i3, i4);
        SpannableExtensions_androidKt.m23259h(spannableString, spanStyle.getBackground(), i3, i4);
    }

    /* JADX INFO: renamed from: b */
    public static final SpannableString m23197b(AnnotatedString annotatedString, Density density, FontFamily.Resolver resolver, URLSpanCache uRLSpanCache) {
        SpannableString spannableString = new SpannableString(annotatedString.getText());
        List spanStylesOrNull = annotatedString.getSpanStylesOrNull();
        if (spanStylesOrNull != null) {
            int size = spanStylesOrNull.size();
            for (int i3 = 0; i3 < size; i3++) {
                AnnotatedString.Range range = (AnnotatedString.Range) spanStylesOrNull.get(i3);
                SpanStyle spanStyle = (SpanStyle) range.getItem();
                m23196a(spannableString, spanStyle.m22272a((65503 & 1) != 0 ? spanStyle.m22277g() : 0L, (65503 & 2) != 0 ? spanStyle.fontSize : 0L, (65503 & 4) != 0 ? spanStyle.fontWeight : null, (65503 & 8) != 0 ? spanStyle.fontStyle : null, (65503 & 16) != 0 ? spanStyle.fontSynthesis : null, (65503 & 32) != 0 ? spanStyle.fontFamily : null, (65503 & 64) != 0 ? spanStyle.fontFeatureSettings : null, (65503 & 128) != 0 ? spanStyle.letterSpacing : 0L, (65503 & 256) != 0 ? spanStyle.baselineShift : null, (65503 & 512) != 0 ? spanStyle.textGeometricTransform : null, (65503 & 1024) != 0 ? spanStyle.localeList : null, (65503 & C13781a.f101803n) != 0 ? spanStyle.background : 0L, (65503 & 4096) != 0 ? spanStyle.textDecoration : null, (65503 & Segment.SIZE) != 0 ? spanStyle.shadow : null, (65503 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? spanStyle.platformStyle : null, (65503 & 32768) != 0 ? spanStyle.drawStyle : null), range.getStart(), range.getEnd(), density, resolver);
            }
        }
        List listM21999k = annotatedString.m21999k(0, annotatedString.length());
        int size2 = listM21999k.size();
        for (int i4 = 0; i4 < size2; i4++) {
            AnnotatedString.Range range2 = (AnnotatedString.Range) listM21999k.get(i4);
            TtsAnnotation ttsAnnotation = (TtsAnnotation) range2.getItem();
            spannableString.setSpan(TtsAnnotationExtensions_androidKt.m23283a(ttsAnnotation), range2.getStart(), range2.getEnd(), 33);
        }
        List listM22000l = annotatedString.m22000l(0, annotatedString.length());
        int size3 = listM22000l.size();
        for (int i5 = 0; i5 < size3; i5++) {
            AnnotatedString.Range range3 = (AnnotatedString.Range) listM22000l.get(i5);
            UrlAnnotation urlAnnotation = (UrlAnnotation) range3.getItem();
            spannableString.setSpan(uRLSpanCache.m23245c(urlAnnotation), range3.getStart(), range3.getEnd(), 33);
        }
        List listM21992d = annotatedString.m21992d(0, annotatedString.length());
        int size4 = listM21992d.size();
        for (int i6 = 0; i6 < size4; i6++) {
            AnnotatedString.Range range4 = (AnnotatedString.Range) listM21992d.get(i6);
            LinkAnnotation linkAnnotation = (LinkAnnotation) range4.m22021e();
            if ((linkAnnotation instanceof LinkAnnotation.Url) && linkAnnotation.getLinkInteractionListener() == null) {
                spannableString.setSpan(uRLSpanCache.m23244b(m23198c(range4)), range4.m22022f(), range4.m22020d(), 33);
            } else {
                spannableString.setSpan(uRLSpanCache.m23243a(range4), range4.m22022f(), range4.m22020d(), 33);
            }
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: c */
    private static final AnnotatedString.Range m23198c(AnnotatedString.Range range) {
        Object objM22021e = range.m22021e();
        Intrinsics.m151742h(objM22021e, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
        return new AnnotatedString.Range((LinkAnnotation.Url) objM22021e, range.m22022f(), range.m22020d());
    }
}
