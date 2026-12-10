package com.kursx.smartbook.reader.span;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/reader/span/FontSpan;", "Landroid/text/style/MetricAffectingSpan;", "Landroid/graphics/Typeface;", "typeface", "", "color", "<init>", "(Landroid/graphics/Typeface;Ljava/lang/Integer;)V", "Landroid/text/TextPaint;", TtmlNode.TAG_P, "", "updateMeasureState", "(Landroid/text/TextPaint;)V", "tp", "updateDrawState", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/graphics/Typeface;", "c", "Ljava/lang/Integer;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FontSpan extends MetricAffectingSpan {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Typeface typeface;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Integer color;

    public FontSpan(Typeface typeface, Integer num) {
        Intrinsics.m151744j(typeface, "typeface");
        this.typeface = typeface;
        this.color = num;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint tp) {
        if (tp != null) {
            tp.setTypeface(this.typeface);
        }
        Integer num = this.color;
        if (num == null || tp == null) {
            return;
        }
        tp.setColor(num.intValue());
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint p2) {
        Intrinsics.m151744j(p2, "p");
        p2.setTypeface(this.typeface);
    }
}
