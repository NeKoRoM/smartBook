package androidx.compose.p005ui.text.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.compose.p005ui.text.android.selection.WordIterator;
import androidx.compose.p005ui.text.android.style.BaselineShiftSpan;
import androidx.compose.p005ui.text.android.style.IndentationFixSpan_androidKt;
import androidx.compose.p005ui.text.android.style.LineHeightStyleSpan;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001BÅ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010!J\u0015\u0010$\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b$\u0010!J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b%\u0010!J\u0015\u0010&\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b&\u0010!J\u0015\u0010'\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b'\u0010!J\u0015\u0010(\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b(\u0010!J\u0015\u0010)\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b+\u0010*J\u0015\u0010,\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b,\u0010*J\u0015\u0010-\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b-\u0010*J\u0015\u0010.\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b.\u0010*J\u0015\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b¢\u0006\u0004\b0\u0010*J\u001d\u00102\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u00101\u001a\u00020\u0004¢\u0006\u0004\b2\u00103J\u001f\u00106\u001a\u00020\u00042\u0006\u00104\u001a\u00020\b2\b\b\u0002\u00105\u001a\u00020\u000f¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u00020\u00042\u0006\u00104\u001a\u00020\b2\b\b\u0002\u00105\u001a\u00020\u000f¢\u0006\u0004\b8\u00107J\u0015\u00109\u001a\u00020\b2\u0006\u00104\u001a\u00020\b¢\u0006\u0004\b9\u0010*J\u0015\u0010:\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\b¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b<\u0010*J%\u0010B\u001a\u00020A2\u0006\u0010=\u001a\u00020\b2\u0006\u0010>\u001a\u00020\b2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bB\u0010CJ9\u0010I\u001a\u0004\u0018\u00010\u00182\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u00020\b2\u0018\u0010H\u001a\u0014\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\u000f0G¢\u0006\u0004\bI\u0010JJ\u001f\u0010M\u001a\u00020A2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010L\u001a\u00020KH\u0000¢\u0006\u0004\bM\u0010NJ-\u0010R\u001a\u00020A2\u0006\u0010O\u001a\u00020\b2\u0006\u0010P\u001a\u00020\b2\u0006\u0010L\u001a\u00020K2\u0006\u0010Q\u001a\u00020\b¢\u0006\u0004\bR\u0010SJ\u0015\u0010T\u001a\u00020D2\u0006\u00104\u001a\u00020\b¢\u0006\u0004\bT\u0010UJ\u0015\u0010X\u001a\u00020A2\u0006\u0010W\u001a\u00020V¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u000fH\u0000¢\u0006\u0004\bZ\u0010[R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bR\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bM\u0010_\u001a\u0004\b`\u0010[R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bT\u0010_\u001a\u0004\ba\u0010[R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u0017\u0010f\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\ba\u0010_\u001a\u0004\bb\u0010[R\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR \u0010q\u001a\u00020k8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010l\u0012\u0004\bo\u0010p\u001a\u0004\bm\u0010nR\u0017\u0010u\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b`\u0010r\u001a\u0004\bs\u0010tR \u0010x\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bm\u0010r\u0012\u0004\bw\u0010p\u001a\u0004\bv\u0010tR \u0010|\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\by\u0010r\u0012\u0004\b{\u0010p\u001a\u0004\bz\u0010tR\u0014\u0010}\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010BR\u0014\u0010~\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010BR\u0014\u0010\u007f\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010_R\u0019\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b.\u0010\u0081\u0001R\u0015\u0010\u0083\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010rR \u0010\u0087\u0001\u001a\f\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\u0084\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010\u0086\u0001R\u0016\u0010E\u001a\u00030\u0088\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b9\u0010\u0089\u0001R\u001b\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b0\u0010\u008b\u0001R\u0017\u0010\u008e\u0001\u001a\u00030\u008a\u00018BX\u0082\u0004¢\u0006\u0007\u001a\u0005\by\u0010\u008d\u0001R\u0013\u0010\u0090\u0001\u001a\u00020g8F¢\u0006\u0007\u001a\u0005\br\u0010\u008f\u0001R\u0014\u0010\u0093\u0001\u001a\u00020\u00028F¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0012\u0010\u0094\u0001\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bh\u0010t¨\u0006\u0095\u0001"}, m150671d2 = {"Landroidx/compose/ui/text/android/TextLayout;", "", "", "charSequence", "", "width", "Landroid/text/TextPaint;", "textPaint", "", "alignment", "Landroid/text/TextUtils$TruncateAt;", "ellipsize", "textDirectionHeuristic", "lineSpacingMultiplier", "lineSpacingExtra", "", "includePadding", "fallbackLineSpacing", "maxLines", "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "hyphenationFrequency", "justificationMode", "", "leftIndents", "rightIndents", "Landroidx/compose/ui/text/android/LayoutIntrinsics;", "layoutIntrinsics", "<init>", "(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IFFZZIIIIII[I[ILandroidx/compose/ui/text/android/LayoutIntrinsics;)V", "line", "g", "(I)F", "lineIndex", "t", "u", "w", "l", CampaignEx.JSON_KEY_AD_K, "s", "v", "(I)I", TtmlNode.TAG_P, "x", "o", C13832nb.f102296q, "vertical", "r", "horizontal", "y", "(IF)I", "offset", "upstream", "A", "(IZ)F", "D", CampaignEx.JSON_KEY_AD_Q, "K", "(I)Z", "z", "start", TtmlNode.END, "Landroid/graphics/Path;", "dest", "", "F", "(IILandroid/graphics/Path;)V", "Landroid/graphics/RectF;", "rect", "granularity", "Lkotlin/Function2;", "inclusionStrategy", "C", "(Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I", "", "array", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I[F)V", "startOffset", "endOffset", "arrayStart", "a", "(II[FI)V", "c", "(I)Landroid/graphics/RectF;", "Landroid/graphics/Canvas;", "canvas", "L", "(Landroid/graphics/Canvas;)V", "J", "()Z", "Landroid/text/TextPaint;", "H", "()Landroid/text/TextPaint;", "Z", "h", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/text/android/LayoutIntrinsics;", "getLayoutIntrinsics", "()Landroidx/compose/ui/text/android/LayoutIntrinsics;", "didExceedMaxLines", "Landroidx/compose/ui/text/android/selection/WordIterator;", "f", "Landroidx/compose/ui/text/android/selection/WordIterator;", "backingWordIterator", "Landroid/text/Layout;", "Landroid/text/Layout;", "i", "()Landroid/text/Layout;", "getLayout$annotations", "()V", TtmlNode.TAG_LAYOUT, "I", "m", "()I", "lineCount", "getTopPadding$ui_text_release", "getTopPadding$ui_text_release$annotations", "topPadding", "j", "getBottomPadding$ui_text_release", "getBottomPadding$ui_text_release$annotations", "bottomPadding", "leftPadding", "rightPadding", "isBoringLayout", "Landroid/graphics/Paint$FontMetricsInt;", "Landroid/graphics/Paint$FontMetricsInt;", "lastLineFontMetrics", "lastLineExtra", "", "Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;", "[Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;", "lineHeightSpans", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "Landroidx/compose/ui/text/android/LayoutHelper;", "Landroidx/compose/ui/text/android/LayoutHelper;", "backingLayoutHelper", "()Landroidx/compose/ui/text/android/LayoutHelper;", "layoutHelper", "()Landroidx/compose/ui/text/android/selection/WordIterator;", "wordIterator", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Ljava/lang/CharSequence;", "text", "height", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TextPaint textPaint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean includePadding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean fallbackLineSpacing;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final LayoutIntrinsics layoutIntrinsics;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean didExceedMaxLines;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private WordIterator backingWordIterator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Layout layout;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int lineCount;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int topPadding;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final int bottomPadding;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final float leftPadding;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final float rightPadding;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final boolean isBoringLayout;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Paint.FontMetricsInt lastLineFontMetrics;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final int lastLineExtra;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final LineHeightStyleSpan[] lineHeightSpans;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final Rect rect;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private LayoutHelper backingLayoutHelper;

    public TextLayout(CharSequence charSequence, float f3, TextPaint textPaint, int i3, TextUtils.TruncateAt truncateAt, int i4, float f4, float f5, boolean z2, boolean z3, int i5, int i6, int i7, int i8, int i9, int i10, int[] iArr, int[] iArr2, LayoutIntrinsics layoutIntrinsics) {
        TextDirectionHeuristic textDirectionHeuristic;
        Layout layoutM22527a;
        this.textPaint = textPaint;
        this.includePadding = z2;
        this.fallbackLineSpacing = z3;
        this.layoutIntrinsics = layoutIntrinsics;
        this.rect = new Rect();
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicM22619k = TextLayout_androidKt.m22619k(i4);
        Layout.Alignment alignmentM22562a = TextAlignmentAdapter.f29974a.m22562a(i3);
        boolean z4 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, BaselineShiftSpan.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsM22511a = layoutIntrinsics.m22511a();
            double d3 = f3;
            int iCeil = (int) Math.ceil(d3);
            if (metricsM22511a == null || layoutIntrinsics.m22512b() > f3 || z4) {
                this.isBoringLayout = false;
                textDirectionHeuristic = textDirectionHeuristicM22619k;
                layoutM22527a = StaticLayoutFactory.f29944a.m22527a(charSequence, textPaint, iCeil, 0, charSequence.length(), textDirectionHeuristicM22619k, alignmentM22562a, i5, truncateAt, (int) Math.ceil(d3), f4, f5, i10, z2, z3, i6, i7, i8, i9, iArr, iArr2);
            } else {
                this.isBoringLayout = true;
                layoutM22527a = BoringLayoutFactory.f29908a.m22459a(charSequence, textPaint, iCeil, metricsM22511a, alignmentM22562a, z2, z3, truncateAt, iCeil);
                textDirectionHeuristic = textDirectionHeuristicM22619k;
            }
            this.layout = layoutM22527a;
            Trace.endSection();
            int iMin = Math.min(layoutM22527a.getLineCount(), i5);
            this.lineCount = iMin;
            int i11 = iMin - 1;
            this.didExceedMaxLines = iMin >= i5 && (layoutM22527a.getEllipsisCount(i11) > 0 || layoutM22527a.getLineEnd(i11) != charSequence.length());
            long jM22620l = TextLayout_androidKt.m22620l(this);
            LineHeightStyleSpan[] lineHeightStyleSpanArrM22618j = TextLayout_androidKt.m22618j(this);
            this.lineHeightSpans = lineHeightStyleSpanArrM22618j;
            long jM22617i = lineHeightStyleSpanArrM22618j != null ? TextLayout_androidKt.m22617i(lineHeightStyleSpanArrM22618j) : TextLayout_androidKt.f29997b;
            this.topPadding = Math.max(VerticalPaddings.m22625d(jM22620l), VerticalPaddings.m22625d(jM22617i));
            this.bottomPadding = Math.max(VerticalPaddings.m22624c(jM22620l), VerticalPaddings.m22624c(jM22617i));
            Paint.FontMetricsInt fontMetricsIntM22616h = TextLayout_androidKt.m22616h(this, textPaint, textDirectionHeuristic, lineHeightStyleSpanArrM22618j);
            this.lastLineExtra = fontMetricsIntM22616h != null ? fontMetricsIntM22616h.bottom - ((int) m22594s(i11)) : 0;
            this.lastLineFontMetrics = fontMetricsIntM22616h;
            this.leftPadding = IndentationFixSpan_androidKt.m22693b(layoutM22527a, i11, null, 2, null);
            this.rightPadding = IndentationFixSpan_androidKt.m22695d(layoutM22527a, i11, null, 2, null);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextLayout(CharSequence charSequence, float f3, TextPaint textPaint, int i3, TextUtils.TruncateAt truncateAt, int i4, float f4, float f5, boolean z2, boolean z3, int i5, int i6, int i7, int i8, int i9, int i10, int[] iArr, int[] iArr2, LayoutIntrinsics layoutIntrinsics, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        int i12 = (i11 & 8) != 0 ? 0 : i3;
        TextUtils.TruncateAt truncateAt2 = (i11 & 16) != 0 ? null : truncateAt;
        int i13 = (i11 & 32) != 0 ? 2 : i4;
        this(charSequence, f3, textPaint, i12, truncateAt2, i13, (i11 & 64) != 0 ? 1.0f : f4, (i11 & 128) != 0 ? 0.0f : f5, (i11 & 256) != 0 ? false : z2, (i11 & 512) != 0 ? true : z3, (i11 & 1024) != 0 ? Integer.MAX_VALUE : i5, (i11 & C13781a.f101803n) != 0 ? 0 : i6, (i11 & 4096) != 0 ? 0 : i7, (i11 & Segment.SIZE) != 0 ? 0 : i8, (i11 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? 0 : i9, (32768 & i11) != 0 ? 0 : i10, (65536 & i11) != 0 ? null : iArr, (131072 & i11) != 0 ? null : iArr2, (i11 & 262144) != 0 ? new LayoutIntrinsics(charSequence, textPaint, i13) : layoutIntrinsics);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ float m22564B(TextLayout textLayout, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z2 = false;
        }
        return textLayout.m22568A(i3, z2);
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ float m22565E(TextLayout textLayout, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z2 = false;
        }
        return textLayout.m22570D(i3, z2);
    }

    /* JADX INFO: renamed from: g */
    private final float m22566g(int line) {
        if (line == this.lineCount - 1) {
            return this.leftPadding + this.rightPadding;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: j */
    private final LayoutHelper m22567j() {
        LayoutHelper layoutHelper = this.backingLayoutHelper;
        if (layoutHelper != null) {
            Intrinsics.m151741g(layoutHelper);
            return layoutHelper;
        }
        LayoutHelper layoutHelper2 = new LayoutHelper(this.layout);
        this.backingLayoutHelper = layoutHelper2;
        return layoutHelper2;
    }

    /* JADX INFO: renamed from: A */
    public final float m22568A(int offset, boolean upstream) {
        return m22567j().m22501c(offset, true, upstream) + m22566g(m22592q(offset));
    }

    /* JADX INFO: renamed from: C */
    public final int[] m22569C(RectF rect, int granularity, Function2 inclusionStrategy) {
        return Build.VERSION.SDK_INT >= 34 ? AndroidLayoutApi34.f29907a.m22458c(this, rect, granularity, inclusionStrategy) : TextLayoutGetRangeForRectExtensions_androidKt.m22605d(this, this.layout, m22567j(), rect, granularity, inclusionStrategy);
    }

    /* JADX INFO: renamed from: D */
    public final float m22570D(int offset, boolean upstream) {
        return m22567j().m22501c(offset, false, upstream) + m22566g(m22592q(offset));
    }

    /* JADX INFO: renamed from: F */
    public final void m22571F(int start, int end, Path dest) {
        this.layout.getSelectionPath(start, end, dest);
        if (this.topPadding == 0 || dest.isEmpty()) {
            return;
        }
        dest.offset(0.0f, this.topPadding);
    }

    /* JADX INFO: renamed from: G */
    public final CharSequence m22572G() {
        return this.layout.getText();
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final TextPaint getTextPaint() {
        return this.textPaint;
    }

    /* JADX INFO: renamed from: I */
    public final WordIterator m22574I() {
        WordIterator wordIterator = this.backingWordIterator;
        if (wordIterator != null) {
            return wordIterator;
        }
        WordIterator wordIterator2 = new WordIterator(this.layout.getText(), 0, this.layout.getText().length(), this.textPaint.getTextLocale());
        this.backingWordIterator = wordIterator2;
        return wordIterator2;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m22575J() {
        if (this.isBoringLayout) {
            BoringLayoutFactory boringLayoutFactory = BoringLayoutFactory.f29908a;
            Layout layout = this.layout;
            Intrinsics.m151742h(layout, "null cannot be cast to non-null type android.text.BoringLayout");
            return boringLayoutFactory.m22460b((BoringLayout) layout);
        }
        StaticLayoutFactory staticLayoutFactory = StaticLayoutFactory.f29944a;
        Layout layout2 = this.layout;
        Intrinsics.m151742h(layout2, "null cannot be cast to non-null type android.text.StaticLayout");
        return staticLayoutFactory.m22528c((StaticLayout) layout2, this.fallbackLineSpacing);
    }

    /* JADX INFO: renamed from: K */
    public final boolean m22576K(int offset) {
        return this.layout.isRtlCharAt(offset);
    }

    /* JADX INFO: renamed from: L */
    public final void m22577L(Canvas canvas) {
        if (canvas.getClipBounds(this.rect)) {
            int i3 = this.topPadding;
            if (i3 != 0) {
                canvas.translate(0.0f, i3);
            }
            TextAndroidCanvas textAndroidCanvas = TextLayout_androidKt.f29996a;
            textAndroidCanvas.m22563a(canvas);
            this.layout.draw(textAndroidCanvas);
            int i4 = this.topPadding;
            if (i4 != 0) {
                canvas.translate(0.0f, (-1) * i4);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m22578a(int startOffset, int endOffset, float[] array, int arrayStart) {
        float fM22492d;
        float fM22493e;
        int length = m22572G().length();
        if (startOffset < 0) {
            throw new IllegalArgumentException("startOffset must be > 0");
        }
        if (startOffset >= length) {
            throw new IllegalArgumentException("startOffset must be less than text length");
        }
        if (endOffset <= startOffset) {
            throw new IllegalArgumentException("endOffset must be greater than startOffset");
        }
        if (endOffset > length) {
            throw new IllegalArgumentException("endOffset must be smaller or equal to text length");
        }
        if (array.length - arrayStart < (endOffset - startOffset) * 4) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
        }
        int iM22592q = m22592q(startOffset);
        int iM22592q2 = m22592q(endOffset - 1);
        HorizontalPositionCache horizontalPositionCache = new HorizontalPositionCache(this);
        if (iM22592q > iM22592q2) {
            return;
        }
        while (true) {
            int iM22597v = m22597v(iM22592q);
            int iM22591p = m22591p(iM22592q);
            int iMin = Math.min(endOffset, iM22591p);
            float fM22598w = m22598w(iM22592q);
            float fM22587l = m22587l(iM22592q);
            boolean z2 = m22601z(iM22592q) == 1;
            for (int iMax = Math.max(startOffset, iM22597v); iMax < iMin; iMax++) {
                boolean zM22576K = m22576K(iMax);
                if (z2 && !zM22576K) {
                    fM22492d = horizontalPositionCache.m22490b(iMax);
                    fM22493e = horizontalPositionCache.m22491c(iMax + 1);
                } else if (z2 && zM22576K) {
                    fM22493e = horizontalPositionCache.m22492d(iMax);
                    fM22492d = horizontalPositionCache.m22493e(iMax + 1);
                } else if (z2 || !zM22576K) {
                    fM22492d = horizontalPositionCache.m22492d(iMax);
                    fM22493e = horizontalPositionCache.m22493e(iMax + 1);
                } else {
                    fM22493e = horizontalPositionCache.m22490b(iMax);
                    fM22492d = horizontalPositionCache.m22491c(iMax + 1);
                }
                array[arrayStart] = fM22492d;
                array[arrayStart + 1] = fM22598w;
                array[arrayStart + 2] = fM22493e;
                array[arrayStart + 3] = fM22587l;
                arrayStart += 4;
            }
            if (iM22592q == iM22592q2) {
                return;
            } else {
                iM22592q++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m22579b(int lineIndex, float[] array) {
        float fM22492d;
        float fM22493e;
        int iM22597v = m22597v(lineIndex);
        int iM22591p = m22591p(lineIndex);
        if (array.length < (iM22591p - iM22597v) * 2) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        HorizontalPositionCache horizontalPositionCache = new HorizontalPositionCache(this);
        int i3 = 0;
        boolean z2 = m22601z(lineIndex) == 1;
        while (iM22597v < iM22591p) {
            boolean zM22576K = m22576K(iM22597v);
            if (z2 && !zM22576K) {
                fM22492d = horizontalPositionCache.m22490b(iM22597v);
                fM22493e = horizontalPositionCache.m22491c(iM22597v + 1);
            } else if (z2 && zM22576K) {
                fM22493e = horizontalPositionCache.m22492d(iM22597v);
                fM22492d = horizontalPositionCache.m22493e(iM22597v + 1);
            } else if (zM22576K) {
                fM22493e = horizontalPositionCache.m22490b(iM22597v);
                fM22492d = horizontalPositionCache.m22491c(iM22597v + 1);
            } else {
                fM22492d = horizontalPositionCache.m22492d(iM22597v);
                fM22493e = horizontalPositionCache.m22493e(iM22597v + 1);
            }
            array[i3] = fM22492d;
            array[i3 + 1] = fM22493e;
            i3 += 2;
            iM22597v++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final RectF m22580c(int offset) {
        float fM22570D;
        float fM22570D2;
        float fM22568A;
        float fM22568A2;
        int iM22592q = m22592q(offset);
        float fM22598w = m22598w(iM22592q);
        float fM22587l = m22587l(iM22592q);
        boolean z2 = m22601z(iM22592q) == 1;
        boolean zIsRtlCharAt = this.layout.isRtlCharAt(offset);
        if (!z2 || zIsRtlCharAt) {
            if (z2 && zIsRtlCharAt) {
                fM22568A = m22570D(offset, false);
                fM22568A2 = m22570D(offset + 1, true);
            } else if (zIsRtlCharAt) {
                fM22568A = m22568A(offset, false);
                fM22568A2 = m22568A(offset + 1, true);
            } else {
                fM22570D = m22570D(offset, false);
                fM22570D2 = m22570D(offset + 1, true);
            }
            float f3 = fM22568A;
            fM22570D = fM22568A2;
            fM22570D2 = f3;
        } else {
            fM22570D = m22568A(offset, false);
            fM22570D2 = m22568A(offset + 1, true);
        }
        return new RectF(fM22570D, fM22598w, fM22570D2, fM22587l);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getDidExceedMaxLines() {
        return this.didExceedMaxLines;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getFallbackLineSpacing() {
        return this.fallbackLineSpacing;
    }

    /* JADX INFO: renamed from: f */
    public final int m22583f() {
        return (this.didExceedMaxLines ? this.layout.getLineBottom(this.lineCount - 1) : this.layout.getHeight()) + this.topPadding + this.bottomPadding + this.lastLineExtra;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIncludePadding() {
        return this.includePadding;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Layout getLayout() {
        return this.layout;
    }

    /* JADX INFO: renamed from: k */
    public final float m22586k(int line) {
        return this.topPadding + ((line != this.lineCount + (-1) || this.lastLineFontMetrics == null) ? this.layout.getLineBaseline(line) : m22598w(line) - this.lastLineFontMetrics.ascent);
    }

    /* JADX INFO: renamed from: l */
    public final float m22587l(int line) {
        if (line != this.lineCount - 1 || this.lastLineFontMetrics == null) {
            return this.topPadding + this.layout.getLineBottom(line) + (line == this.lineCount + (-1) ? this.bottomPadding : 0);
        }
        return this.layout.getLineBottom(line - 1) + this.lastLineFontMetrics.bottom;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getLineCount() {
        return this.lineCount;
    }

    /* JADX INFO: renamed from: n */
    public final int m22589n(int lineIndex) {
        return this.layout.getEllipsisCount(lineIndex);
    }

    /* JADX INFO: renamed from: o */
    public final int m22590o(int lineIndex) {
        return this.layout.getEllipsisStart(lineIndex);
    }

    /* JADX INFO: renamed from: p */
    public final int m22591p(int lineIndex) {
        return this.layout.getEllipsisStart(lineIndex) == 0 ? this.layout.getLineEnd(lineIndex) : this.layout.getText().length();
    }

    /* JADX INFO: renamed from: q */
    public final int m22592q(int offset) {
        return this.layout.getLineForOffset(offset);
    }

    /* JADX INFO: renamed from: r */
    public final int m22593r(int vertical) {
        return this.layout.getLineForVertical(vertical - this.topPadding);
    }

    /* JADX INFO: renamed from: s */
    public final float m22594s(int lineIndex) {
        return m22587l(lineIndex) - m22598w(lineIndex);
    }

    /* JADX INFO: renamed from: t */
    public final float m22595t(int lineIndex) {
        return this.layout.getLineLeft(lineIndex) + (lineIndex == this.lineCount + (-1) ? this.leftPadding : 0.0f);
    }

    /* JADX INFO: renamed from: u */
    public final float m22596u(int lineIndex) {
        return this.layout.getLineRight(lineIndex) + (lineIndex == this.lineCount + (-1) ? this.rightPadding : 0.0f);
    }

    /* JADX INFO: renamed from: v */
    public final int m22597v(int lineIndex) {
        return this.layout.getLineStart(lineIndex);
    }

    /* JADX INFO: renamed from: w */
    public final float m22598w(int line) {
        return this.layout.getLineTop(line) + (line == 0 ? 0 : this.topPadding);
    }

    /* JADX INFO: renamed from: x */
    public final int m22599x(int lineIndex) {
        if (this.layout.getEllipsisStart(lineIndex) == 0) {
            return m22567j().m22503e(lineIndex);
        }
        return this.layout.getEllipsisStart(lineIndex) + this.layout.getLineStart(lineIndex);
    }

    /* JADX INFO: renamed from: y */
    public final int m22600y(int line, float horizontal) {
        return this.layout.getOffsetForHorizontal(line, horizontal + ((-1) * m22566g(line)));
    }

    /* JADX INFO: renamed from: z */
    public final int m22601z(int line) {
        return this.layout.getParagraphDirection(line);
    }
}
