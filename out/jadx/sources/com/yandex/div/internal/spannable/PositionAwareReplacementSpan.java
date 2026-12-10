package com.yandex.div.internal.spannable;

import android.graphics.Paint;
import android.os.Build;
import android.text.style.ReplacementSpan;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0006\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J9\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lcom/yandex/div/internal/spannable/PositionAwareReplacementSpan;", "Landroid/text/style/ReplacementSpan;", "<init>", "()V", "", "start", "Landroid/graphics/Paint$FontMetricsInt;", "fm", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILandroid/graphics/Paint$FontMetricsInt;)V", "Landroid/graphics/Paint;", "paint", "", "text", TtmlNode.END, "getSize", "(Landroid/graphics/Paint;Ljava/lang/CharSequence;IILandroid/graphics/Paint$FontMetricsInt;)I", "a", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class PositionAwareReplacementSpan extends ReplacementSpan {
    /* JADX INFO: renamed from: b */
    private final void m123505b(int start, Paint.FontMetricsInt fm) {
        if (fm == null || start != 0 || Build.VERSION.SDK_INT >= 28) {
            return;
        }
        fm.top = 0;
        fm.ascent = 0;
        fm.bottom = 0;
        fm.descent = 0;
        fm.leading = 0;
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo123494a(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm);

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm) {
        Intrinsics.m151744j(paint, "paint");
        Intrinsics.m151744j(text, "text");
        m123505b(start, fm);
        return mo123494a(paint, text, start, end, fm);
    }
}
