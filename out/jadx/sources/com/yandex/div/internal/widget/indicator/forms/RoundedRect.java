package com.yandex.div.internal.widget.indicator.forms;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.widget.indicator.IndicatorParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JG\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/forms/RoundedRect;", "Lcom/yandex/div/internal/widget/indicator/forms/SingleIndicatorDrawer;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;", "params", "<init>", "(Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;)V", "Landroid/graphics/Canvas;", "canvas", "", "x", "y", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;", "itemSize", "", "color", "strokeWidth", "strokeColor", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Canvas;FFLcom/yandex/div/internal/widget/indicator/IndicatorParams$ItemSize;IFI)V", "Landroid/graphics/RectF;", "rect", "a", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;)V", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", "c", "strokePaint", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/graphics/RectF;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class RoundedRect implements SingleIndicatorDrawer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final IndicatorParams.Style params;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Paint paint;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Paint strokePaint;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final RectF rect;

    public RoundedRect(IndicatorParams.Style params) {
        Intrinsics.m151744j(params, "params");
        this.params = params;
        this.paint = new Paint();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        this.strokePaint = paint;
        this.rect = new RectF();
    }

    @Override // com.yandex.div.internal.widget.indicator.forms.SingleIndicatorDrawer
    /* JADX INFO: renamed from: a */
    public void mo123861a(Canvas canvas, RectF rect) {
        Intrinsics.m151744j(canvas, "canvas");
        Intrinsics.m151744j(rect, "rect");
        IndicatorParams.Shape activeShape = this.params.getActiveShape();
        Intrinsics.m151742h(activeShape, "null cannot be cast to non-null type com.yandex.div.internal.widget.indicator.IndicatorParams.Shape.RoundedRect");
        IndicatorParams.Shape.RoundedRect roundedRect = (IndicatorParams.Shape.RoundedRect) activeShape;
        IndicatorParams.ItemSize.RoundedRect roundedRectMo123798d = roundedRect.mo123798d();
        this.paint.setColor(this.params.getActiveShape().getColor());
        canvas.drawRoundRect(rect, roundedRectMo123798d.getCornerRadius(), roundedRectMo123798d.getCornerRadius(), this.paint);
        if (roundedRect.getStrokeColor() == 0 || roundedRect.getStrokeWidth() == 0.0f) {
            return;
        }
        Paint paint = this.strokePaint;
        paint.setColor(roundedRect.getStrokeColor());
        paint.setStrokeWidth(roundedRect.getStrokeWidth());
        canvas.drawRoundRect(rect, roundedRectMo123798d.getCornerRadius(), roundedRectMo123798d.getCornerRadius(), this.strokePaint);
    }

    @Override // com.yandex.div.internal.widget.indicator.forms.SingleIndicatorDrawer
    /* JADX INFO: renamed from: b */
    public void mo123862b(Canvas canvas, float x2, float y2, IndicatorParams.ItemSize itemSize, int color, float strokeWidth, int strokeColor) {
        Intrinsics.m151744j(canvas, "canvas");
        Intrinsics.m151744j(itemSize, "itemSize");
        IndicatorParams.ItemSize.RoundedRect roundedRect = (IndicatorParams.ItemSize.RoundedRect) itemSize;
        this.paint.setColor(color);
        RectF rectF = this.rect;
        rectF.left = (float) Math.ceil(x2 - (roundedRect.getItemWidth() / 2.0f));
        rectF.top = (float) Math.ceil(y2 - (roundedRect.getItemHeight() / 2.0f));
        rectF.right = (float) Math.ceil(x2 + (roundedRect.getItemWidth() / 2.0f));
        float fCeil = (float) Math.ceil(y2 + (roundedRect.getItemHeight() / 2.0f));
        rectF.bottom = fCeil;
        if (strokeWidth > 0.0f) {
            float f3 = strokeWidth / 2.0f;
            rectF.left += f3;
            rectF.top += f3;
            rectF.right -= f3;
            rectF.bottom = fCeil - f3;
        }
        canvas.drawRoundRect(this.rect, roundedRect.getCornerRadius(), roundedRect.getCornerRadius(), this.paint);
        if (strokeColor == 0 || strokeWidth == 0.0f) {
            return;
        }
        Paint paint = this.strokePaint;
        paint.setColor(strokeColor);
        paint.setStrokeWidth(strokeWidth);
        canvas.drawRoundRect(this.rect, roundedRect.getCornerRadius(), roundedRect.getCornerRadius(), this.strokePaint);
    }
}
