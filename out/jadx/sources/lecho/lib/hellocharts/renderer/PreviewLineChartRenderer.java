package lecho.lib.hellocharts.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import lecho.lib.hellocharts.model.Viewport;

/* JADX INFO: loaded from: classes12.dex */
public class PreviewLineChartRenderer extends LineChartRenderer {

    /* JADX INFO: renamed from: A */
    private Paint f183410A;

    /* JADX INFO: renamed from: D */
    public int m161139D() {
        return this.f183410A.getColor();
    }

    /* JADX INFO: renamed from: E */
    public void m161140E(int i3) {
        this.f183410A.setColor(i3);
    }

    @Override // lecho.lib.hellocharts.renderer.LineChartRenderer, lecho.lib.hellocharts.renderer.ChartRenderer
    /* JADX INFO: renamed from: i */
    public void mo161087i(Canvas canvas) {
        super.mo161087i(canvas);
        Viewport viewportM160812l = this.f183309c.m160812l();
        float fMo160804d = this.f183309c.mo160804d(viewportM160812l.f183303b);
        float fMo160805e = this.f183309c.mo160805e(viewportM160812l.f183304c);
        float fMo160804d2 = this.f183309c.mo160804d(viewportM160812l.f183305d);
        float fMo160805e2 = this.f183309c.mo160805e(viewportM160812l.f183306f);
        this.f183410A.setAlpha(64);
        this.f183410A.setStyle(Paint.Style.FILL);
        canvas.drawRect(fMo160804d, fMo160805e, fMo160804d2, fMo160805e2, this.f183410A);
        this.f183410A.setStyle(Paint.Style.STROKE);
        this.f183410A.setAlpha(255);
        canvas.drawRect(fMo160804d, fMo160805e, fMo160804d2, fMo160805e2, this.f183410A);
    }
}
