package androidx.compose.p005ui.text.android;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import androidx.compose.p005ui.text.android.style.LineHeightStyleSpan;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r*\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001d\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\"\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 \"\u0014\u0010$\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m150671d2 = {"", "textDirectionHeuristic", "Landroid/text/TextDirectionHeuristic;", CampaignEx.JSON_KEY_AD_K, "(I)Landroid/text/TextDirectionHeuristic;", "topPadding", "bottomPadding", "Landroidx/compose/ui/text/android/VerticalPaddings;", "a", "(II)J", "Landroidx/compose/ui/text/android/TextLayout;", "l", "(Landroidx/compose/ui/text/android/TextLayout;)J", "", "Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;", "i", "([Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;)J", "Landroid/text/TextPaint;", "textPaint", "frameworkTextDir", "lineHeightSpans", "Landroid/graphics/Paint$FontMetricsInt;", "h", "(Landroidx/compose/ui/text/android/TextLayout;Landroid/text/TextPaint;Landroid/text/TextDirectionHeuristic;[Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;)Landroid/graphics/Paint$FontMetricsInt;", "j", "(Landroidx/compose/ui/text/android/TextLayout;)[Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;", "Landroid/text/Layout;", "lineIndex", "", "m", "(Landroid/text/Layout;I)Z", "Landroidx/compose/ui/text/android/TextAndroidCanvas;", "Landroidx/compose/ui/text/android/TextAndroidCanvas;", "SharedTextAndroidCanvas", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "ZeroVerticalPadding", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextLayout_androidKt {

    /* JADX INFO: renamed from: a */
    private static final TextAndroidCanvas f29996a = new TextAndroidCanvas();

    /* JADX INFO: renamed from: b */
    private static final long f29997b = m22609a(0, 0);

    /* JADX INFO: renamed from: a */
    public static final long m22609a(int i3, int i4) {
        return VerticalPaddings.m22622a((((long) i4) & 4294967295L) | (((long) i3) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Paint.FontMetricsInt m22616h(TextLayout textLayout, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, LineHeightStyleSpan[] lineHeightStyleSpanArr) {
        int iM22588m = textLayout.m22588m() - 1;
        if (textLayout.m22585i().getLineStart(iM22588m) != textLayout.m22585i().getLineEnd(iM22588m) || lineHeightStyleSpanArr == null || lineHeightStyleSpanArr.length == 0) {
            return null;
        }
        SpannableString spannableString = new SpannableString("\u200b");
        LineHeightStyleSpan lineHeightStyleSpan = (LineHeightStyleSpan) ArraysKt.m150994p0(lineHeightStyleSpanArr);
        spannableString.setSpan(lineHeightStyleSpan.m22698b(0, spannableString.length(), (iM22588m == 0 || !lineHeightStyleSpan.getTrimLastLineBottom()) ? lineHeightStyleSpan.getTrimLastLineBottom() : false), 0, spannableString.length(), 33);
        StaticLayout staticLayoutM22527a = StaticLayoutFactory.f29944a.m22527a(spannableString, textPaint, Integer.MAX_VALUE, (2072512 & 8) != 0 ? 0 : 0, (2072512 & 16) != 0 ? spannableString.length() : spannableString.length(), (2072512 & 32) != 0 ? LayoutCompat.f29923a.m22495b() : textDirectionHeuristic, (2072512 & 64) != 0 ? LayoutCompat.f29923a.m22494a() : null, (2072512 & 128) != 0 ? Integer.MAX_VALUE : 0, (2072512 & 256) != 0 ? null : null, (2072512 & 512) != 0 ? Integer.MAX_VALUE : 0, (2072512 & 1024) != 0 ? 1.0f : 0.0f, (2072512 & C13781a.f101803n) != 0 ? 0.0f : 0.0f, (2072512 & 4096) != 0 ? 0 : 0, (2072512 & Segment.SIZE) != 0 ? false : textLayout.m22584h(), (2072512 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? true : textLayout.m22582e(), (32768 & 2072512) != 0 ? 0 : 0, (65536 & 2072512) != 0 ? 0 : 0, (131072 & 2072512) != 0 ? 0 : 0, (262144 & 2072512) != 0 ? 0 : 0, (524288 & 2072512) != 0 ? null : null, (2072512 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? null : null);
        Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
        fontMetricsInt.ascent = staticLayoutM22527a.getLineAscent(0);
        fontMetricsInt.descent = staticLayoutM22527a.getLineDescent(0);
        fontMetricsInt.top = staticLayoutM22527a.getLineTop(0);
        fontMetricsInt.bottom = staticLayoutM22527a.getLineBottom(0);
        return fontMetricsInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final long m22617i(LineHeightStyleSpan[] lineHeightStyleSpanArr) {
        int iMax = 0;
        int iMax2 = 0;
        for (LineHeightStyleSpan lineHeightStyleSpan : lineHeightStyleSpanArr) {
            if (lineHeightStyleSpan.getFirstAscentDiff() < 0) {
                iMax = Math.max(iMax, Math.abs(lineHeightStyleSpan.getFirstAscentDiff()));
            }
            if (lineHeightStyleSpan.getLastDescentDiff() < 0) {
                iMax2 = Math.max(iMax, Math.abs(lineHeightStyleSpan.getLastDescentDiff()));
            }
        }
        return (iMax == 0 && iMax2 == 0) ? f29997b : m22609a(iMax, iMax2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final LineHeightStyleSpan[] m22618j(TextLayout textLayout) {
        if (!(textLayout.m22572G() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceM22572G = textLayout.m22572G();
        Intrinsics.m151742h(charSequenceM22572G, "null cannot be cast to non-null type android.text.Spanned");
        if (!SpannedExtensions_androidKt.m22524a((Spanned) charSequenceM22572G, LineHeightStyleSpan.class) && textLayout.m22572G().length() > 0) {
            return null;
        }
        CharSequence charSequenceM22572G2 = textLayout.m22572G();
        Intrinsics.m151742h(charSequenceM22572G2, "null cannot be cast to non-null type android.text.Spanned");
        return (LineHeightStyleSpan[]) ((Spanned) charSequenceM22572G2).getSpans(0, textLayout.m22572G().length(), LineHeightStyleSpan.class);
    }

    /* JADX INFO: renamed from: k */
    public static final TextDirectionHeuristic m22619k(int i3) {
        if (i3 == 0) {
            return TextDirectionHeuristics.LTR;
        }
        if (i3 == 1) {
            return TextDirectionHeuristics.RTL;
        }
        if (i3 == 2) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (i3 == 3) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (i3 != 4) {
            return i3 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE;
        }
        return TextDirectionHeuristics.ANYRTL_LTR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final long m22620l(TextLayout textLayout) {
        if (textLayout.m22584h() || textLayout.m22575J()) {
            return f29997b;
        }
        TextPaint paint = textLayout.m22585i().getPaint();
        CharSequence text = textLayout.m22585i().getText();
        Rect rectM22522c = PaintExtensions_androidKt.m22522c(paint, text, textLayout.m22585i().getLineStart(0), textLayout.m22585i().getLineEnd(0));
        int lineAscent = textLayout.m22585i().getLineAscent(0);
        int i3 = rectM22522c.top;
        int topPadding = i3 < lineAscent ? lineAscent - i3 : textLayout.m22585i().getTopPadding();
        if (textLayout.m22588m() != 1) {
            int iM22588m = textLayout.m22588m() - 1;
            rectM22522c = PaintExtensions_androidKt.m22522c(paint, text, textLayout.m22585i().getLineStart(iM22588m), textLayout.m22585i().getLineEnd(iM22588m));
        }
        int lineDescent = textLayout.m22585i().getLineDescent(textLayout.m22588m() - 1);
        int i4 = rectM22522c.bottom;
        int bottomPadding = i4 > lineDescent ? i4 - lineDescent : textLayout.m22585i().getBottomPadding();
        return (topPadding == 0 && bottomPadding == 0) ? f29997b : m22609a(topPadding, bottomPadding);
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m22621m(Layout layout, int i3) {
        return layout.getEllipsisCount(i3) > 0;
    }
}
