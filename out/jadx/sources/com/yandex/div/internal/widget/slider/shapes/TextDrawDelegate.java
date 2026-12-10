package com.yandex.div.internal.widget.slider.shapes;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.widget.slider.SliderTextStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R.\u0010\u001e\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u0010\u0010\u001dR\u0016\u0010!\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 ¨\u0006$"}, m150671d2 = {"Lcom/yandex/div/internal/widget/slider/shapes/TextDrawDelegate;", "", "Lcom/yandex/div/internal/widget/slider/SliderTextStyle;", "textStyle", "<init>", "(Lcom/yandex/div/internal/widget/slider/SliderTextStyle;)V", "Landroid/graphics/Canvas;", "canvas", "", "centerX", "centerY", "", "a", "(Landroid/graphics/Canvas;FF)V", "Lcom/yandex/div/internal/widget/slider/SliderTextStyle;", "Landroid/graphics/Rect;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/graphics/Rect;", "textRect", "Landroid/graphics/Paint;", "c", "Landroid/graphics/Paint;", "textPaint", "", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "text", "e", "F", "halfTextWidth", "f", "halfTextHeight", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class TextDrawDelegate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SliderTextStyle textStyle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Rect textRect;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Paint textPaint;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String text;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private float halfTextWidth;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private float halfTextHeight;

    public TextDrawDelegate(SliderTextStyle textStyle) {
        Intrinsics.m151744j(textStyle, "textStyle");
        this.textStyle = textStyle;
        this.textRect = new Rect();
        Paint paint = new Paint(1);
        paint.setTextSize(textStyle.getFontSize());
        paint.setColor(textStyle.getTextColor());
        paint.setTypeface(textStyle.getFontWeight());
        paint.setStyle(Paint.Style.FILL);
        this.textPaint = paint;
    }

    /* JADX INFO: renamed from: a */
    public final void m123958a(Canvas canvas, float centerX, float centerY) {
        Intrinsics.m151744j(canvas, "canvas");
        String str = this.text;
        if (str != null) {
            canvas.drawText(str, (centerX - this.halfTextWidth) + this.textStyle.getOffsetX(), centerY + this.halfTextHeight + this.textStyle.getOffsetY(), this.textPaint);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m123959b(String str) {
        this.text = str;
        this.textPaint.getTextBounds(str, 0, str != null ? str.length() : 0, this.textRect);
        this.halfTextWidth = this.textPaint.measureText(this.text) / 2.0f;
        this.halfTextHeight = this.textRect.height() / 2.0f;
    }
}
