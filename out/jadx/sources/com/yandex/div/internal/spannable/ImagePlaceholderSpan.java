package com.yandex.div.internal.spannable;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016JW\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010!R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006$"}, m150671d2 = {"Lcom/yandex/div/internal/spannable/ImagePlaceholderSpan;", "Lcom/yandex/div/internal/spannable/PositionAwareReplacementSpan;", "", "width", "height", "lineHeight", TtmlNode.ATTR_TTS_FONT_SIZE, "<init>", "(IIII)V", "imageHeight", "Landroid/graphics/Paint;", "paint", "", "c", "(ILandroid/graphics/Paint;)F", "", "text", "start", TtmlNode.END, "Landroid/graphics/Paint$FontMetricsInt;", "fm", "a", "(Landroid/graphics/Paint;Ljava/lang/CharSequence;IILandroid/graphics/Paint$FontMetricsInt;)I", "Landroid/graphics/Canvas;", "canvas", "x", "top", "y", "bottom", "", "draw", "(Landroid/graphics/Canvas;Ljava/lang/CharSequence;IIFIIILandroid/graphics/Paint;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ImagePlaceholderSpan extends PositionAwareReplacementSpan {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int width;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int height;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int lineHeight;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int fontSize;

    public ImagePlaceholderSpan(int i3, int i4, int i5, int i6) {
        this.width = i3;
        this.height = i4;
        this.lineHeight = i5;
        this.fontSize = i6;
    }

    /* JADX INFO: renamed from: c */
    private final float m123503c(int imageHeight, Paint paint) {
        int i3 = this.fontSize;
        return (((paint.ascent() + paint.descent()) / 2.0f) * (i3 > 0 ? i3 / paint.getTextSize() : 1.0f)) - ((-imageHeight) / 2.0f);
    }

    @Override // com.yandex.div.internal.spannable.PositionAwareReplacementSpan
    /* JADX INFO: renamed from: a */
    public int mo123494a(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm) {
        Intrinsics.m151744j(paint, "paint");
        Intrinsics.m151744j(text, "text");
        if (fm == null || this.lineHeight > 0) {
            return this.width;
        }
        int iD = MathKt.m151831d(m123503c(this.height, paint));
        int i3 = this.height;
        int i4 = (-i3) + iD;
        int i5 = fm.top;
        int i6 = fm.ascent;
        int i7 = fm.bottom - fm.descent;
        fm.ascent = Math.min(i4, i6);
        int iMax = Math.max(i3 + i4, fm.descent);
        fm.descent = iMax;
        fm.top = fm.ascent + (i5 - i6);
        fm.bottom = iMax + i7;
        return this.width;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x2, int top, int y2, int bottom, Paint paint) {
        Intrinsics.m151744j(canvas, "canvas");
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(paint, "paint");
    }
}
