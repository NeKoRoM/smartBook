package com.yandex.div.core.view2.spannable;

import android.graphics.Paint;
import android.text.Spanned;
import android.text.style.LineHeightSpan;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\fJA\u0010\u0016\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u0016\u0010 \u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R\u0016\u0010\"\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0018R\u0016\u0010$\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0018¨\u0006%"}, m150671d2 = {"Lcom/yandex/div/core/view2/spannable/LineHeightWithTopOffsetSpan;", "Landroid/text/style/LineHeightSpan;", "", "topOffset", "lineHeight", "textLineHeight", "<init>", "(III)V", "Landroid/graphics/Paint$FontMetricsInt;", "fm", "", "a", "(Landroid/graphics/Paint$FontMetricsInt;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "", "text", "start", TtmlNode.END, "spanstartv", "lh", "chooseHeight", "(Ljava/lang/CharSequence;IIIILandroid/graphics/Paint$FontMetricsInt;)V", "I", "", "f", "Z", "fontMetricsSaved", "g", "savedTop", "h", "savedAscent", "i", "savedDescent", "j", "savedBottom", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class LineHeightWithTopOffsetSpan implements LineHeightSpan {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int topOffset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int lineHeight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int textLineHeight;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean fontMetricsSaved;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int savedTop = -1;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int savedAscent = -1;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int savedDescent = -1;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int savedBottom = -1;

    public LineHeightWithTopOffsetSpan(int i3, int i4, int i5) {
        this.topOffset = i3;
        this.lineHeight = i4;
        this.textLineHeight = i5;
    }

    /* JADX INFO: renamed from: a */
    private final void m122548a(Paint.FontMetricsInt fm) {
        int i3 = this.lineHeight;
        if (i3 <= 0) {
            return;
        }
        int i4 = fm.descent;
        int i5 = fm.ascent;
        int i6 = i4 - i5;
        int i7 = fm.top - i5;
        int i8 = fm.bottom - i4;
        if (i6 >= 0) {
            int iD = MathKt.m151831d(i4 * ((i3 * 1.0f) / i6));
            fm.descent = iD;
            int i9 = iD - i3;
            fm.ascent = i9;
            fm.top = i9 + i7;
            fm.bottom = iD + i8;
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m122549b(Paint.FontMetricsInt fm) {
        int i3 = this.topOffset;
        if (i3 <= 0) {
            return;
        }
        fm.top -= i3;
        fm.ascent -= i3;
    }

    /* JADX INFO: renamed from: c */
    private final void m122550c(Paint.FontMetricsInt fm) {
        fm.top = this.savedTop;
        fm.ascent = this.savedAscent;
        fm.descent = this.savedDescent;
        fm.bottom = this.savedBottom;
    }

    /* JADX INFO: renamed from: d */
    private final void m122551d(Paint.FontMetricsInt fm) {
        this.savedTop = fm.top;
        this.savedAscent = fm.ascent;
        this.savedDescent = fm.descent;
        this.savedBottom = fm.bottom;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence text, int start, int end, int spanstartv, int lh, Paint.FontMetricsInt fm) {
        Intrinsics.m151744j(fm, "fm");
        Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
        if (spanned == null) {
            return;
        }
        int spanStart = spanned.getSpanStart(this);
        int spanEnd = spanned.getSpanEnd(this);
        if (this.fontMetricsSaved) {
            m122550c(fm);
        } else if (start >= spanStart) {
            this.fontMetricsSaved = true;
            m122551d(fm);
        }
        if (start <= spanEnd && spanStart <= end && ((start >= spanStart && end <= spanEnd) || this.lineHeight > this.textLineHeight)) {
            m122548a(fm);
        }
        if (start <= spanStart && spanStart <= end) {
            m122549b(fm);
        }
        if (StringsKt.m158007W(text.subSequence(start, end).toString(), "\n", false, 2, null)) {
            this.fontMetricsSaved = false;
        }
    }
}
