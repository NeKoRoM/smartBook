package com.yandex.div.core.util.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.view2.divs.widgets.DivBorderDrawerKt;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivSolidBackground;
import com.yandex.div2.DivStroke;
import com.yandex.div2.DivTextRangeBackground;
import com.yandex.div2.DivTextRangeBorder;
import io.appmetrica.analytics.impl.C23480G2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0016\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u0018\u001a\u00020\u00152\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J!\u0010\u001c\u001a\u00020\u001b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010 \u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b \u0010\u001fJ-\u0010!\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b!\u0010\u001fJ-\u0010\"\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010$R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010'R\u0017\u0010,\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b\u0018\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001c\u0010-\u001a\u0004\b.\u0010/¨\u00060"}, m150671d2 = {"Lcom/yandex/div/core/util/text/BackgroundDrawer;", "", "Landroid/util/DisplayMetrics;", "metrics", "Lcom/yandex/div2/DivTextRangeBorder;", "border", "Lcom/yandex/div2/DivTextRangeBackground;", C23480G2.f163257g, "Landroid/graphics/Canvas;", "canvas", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "<init>", "(Landroid/util/DisplayMetrics;Lcom/yandex/div2/DivTextRangeBorder;Lcom/yandex/div2/DivTextRangeBackground;Landroid/graphics/Canvas;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "", "radii", "", "start", "top", TtmlNode.END, "bottom", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([FFFFF)V", "f", "Landroid/graphics/RectF;", "rect", "Landroid/graphics/Path;", "g", "([FLandroid/graphics/RectF;)Landroid/graphics/Path;", "c", "(FFFF)V", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "Landroid/util/DisplayMetrics;", "Lcom/yandex/div2/DivTextRangeBorder;", "Lcom/yandex/div2/DivTextRangeBackground;", "Landroid/graphics/Canvas;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "getBorerPaint", "()Landroid/graphics/Paint;", "borerPaint", "[F", "getRadii", "()[F", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
final class BackgroundDrawer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DisplayMetrics metrics;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivTextRangeBorder border;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivTextRangeBackground background;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Canvas canvas;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ExpressionResolver resolver;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Paint borerPaint;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final float[] radii;

    public BackgroundDrawer(DisplayMetrics metrics, DivTextRangeBorder divTextRangeBorder, DivTextRangeBackground divTextRangeBackground, Canvas canvas, ExpressionResolver resolver) {
        Expression expression;
        Intrinsics.m151744j(metrics, "metrics");
        Intrinsics.m151744j(canvas, "canvas");
        Intrinsics.m151744j(resolver, "resolver");
        this.metrics = metrics;
        this.border = divTextRangeBorder;
        this.background = divTextRangeBackground;
        this.canvas = canvas;
        this.resolver = resolver;
        Paint paint = new Paint();
        this.borerPaint = paint;
        if (divTextRangeBorder == null) {
            this.radii = null;
            return;
        }
        this.radii = DivTextRangesBackgroundRendererKt.m120907b(divTextRangeBorder, metrics, resolver);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(DivBorderDrawerKt.m122290a(divTextRangeBorder.stroke, resolver, metrics));
        DivStroke divStroke = divTextRangeBorder.stroke;
        if (divStroke == null || (expression = divStroke.color) == null) {
            return;
        }
        paint.setColor(((Number) expression.mo124184c(resolver)).intValue());
    }

    /* JADX INFO: renamed from: b */
    private final void m120881b(float[] radii, float start, float top, float end, float bottom) {
        RectF rectF = new RectF();
        rectF.set(start, top, end, bottom);
        DivTextRangeBackground divTextRangeBackground = this.background;
        Object objM129020b = divTextRangeBackground != null ? divTextRangeBackground.m129020b() : null;
        if (objM129020b instanceof DivSolidBackground) {
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(((Number) ((DivSolidBackground) objM129020b).color.mo124184c(this.resolver)).intValue());
            this.canvas.drawPath(m120883g(radii, rectF), paint);
        }
        m120882f(radii, start, top, end, bottom);
    }

    /* JADX INFO: renamed from: f */
    private final void m120882f(float[] radii, float start, float top, float end, float bottom) {
        DivTextRangeBorder divTextRangeBorder = this.border;
        if ((divTextRangeBorder != null ? divTextRangeBorder.stroke : null) == null) {
            return;
        }
        RectF rectF = new RectF();
        DivStroke divStroke = this.border.stroke;
        Intrinsics.m151741g(divStroke);
        float fM122290a = DivBorderDrawerKt.m122290a(divStroke, this.resolver, this.metrics) / 2.0f;
        rectF.set(Math.max(0.0f, start + fM122290a), Math.max(0.0f, top + fM122290a), Math.max(0.0f, end - fM122290a), Math.max(0.0f, bottom - fM122290a));
        float[] fArr = radii != null ? (float[]) radii.clone() : null;
        if (fArr != null) {
            int length = fArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                fArr[i3] = Math.max(0.0f, radii[i3] - fM122290a);
            }
        }
        this.canvas.drawPath(m120883g(fArr, rectF), this.borerPaint);
    }

    /* JADX INFO: renamed from: g */
    private final Path m120883g(float[] radii, RectF rect) {
        Path path = new Path();
        path.reset();
        if (radii == null) {
            path.addRect(rect, Path.Direction.CW);
        } else {
            path.addRoundRect(rect, radii, Path.Direction.CW);
        }
        path.close();
        return path;
    }

    /* JADX INFO: renamed from: a */
    public final void m120884a(float start, float top, float end, float bottom) {
        m120881b(this.radii, start, top, end, bottom);
    }

    /* JADX INFO: renamed from: c */
    public final void m120885c(float start, float top, float end, float bottom) {
        float[] fArr = new float[8];
        float[] fArr2 = this.radii;
        if (fArr2 != null) {
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = fArr2[2];
            fArr[3] = fArr2[3];
            fArr[4] = fArr2[4];
            fArr[5] = fArr2[5];
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
        }
        m120881b(fArr, start, top, end, bottom);
    }

    /* JADX INFO: renamed from: d */
    public final void m120886d(float start, float top, float end, float bottom) {
        m120881b(new float[8], start, top, end, bottom);
    }

    /* JADX INFO: renamed from: e */
    public final void m120887e(float start, float top, float end, float bottom) {
        float[] fArr = new float[8];
        float[] fArr2 = this.radii;
        if (fArr2 != null) {
            fArr[0] = fArr2[0];
            fArr[1] = fArr2[1];
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fArr2[6];
            fArr[7] = fArr2[7];
        }
        m120881b(fArr, start, top, end, bottom);
    }
}
