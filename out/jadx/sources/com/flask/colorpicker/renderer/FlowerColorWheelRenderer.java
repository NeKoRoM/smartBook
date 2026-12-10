package com.flask.colorpicker.renderer;

import android.graphics.Color;
import android.graphics.Paint;
import com.flask.colorpicker.ColorCircle;
import com.flask.colorpicker.builder.PaintBuilder;

/* JADX INFO: loaded from: classes8.dex */
public class FlowerColorWheelRenderer extends AbsColorWheelRenderer {

    /* JADX INFO: renamed from: c */
    private Paint f72598c = PaintBuilder.m66542c().m66543a();

    /* JADX INFO: renamed from: d */
    private float[] f72599d = new float[3];

    /* JADX INFO: renamed from: e */
    private float f72600e = 1.2f;

    @Override // com.flask.colorpicker.renderer.ColorWheelRenderer
    /* JADX INFO: renamed from: d */
    public void mo66554d() {
        int size = this.f72590b.size();
        float f3 = 2.0f;
        float width = this.f72589a.f72597g.getWidth() / 2.0f;
        ColorWheelRenderOption colorWheelRenderOption = this.f72589a;
        int i3 = colorWheelRenderOption.f72591a;
        float f4 = colorWheelRenderOption.f72594d;
        float f5 = colorWheelRenderOption.f72592b;
        float f6 = colorWheelRenderOption.f72593c;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i3) {
            float f7 = i4;
            float f8 = i3;
            float f9 = (f7 / (i3 - 1)) * f5;
            float fMax = Math.max(1.5f + f4, (i4 == 0 ? 0.0f : ((f7 - (f8 / f3)) / f8) * this.f72600e * f6) + f6);
            int iMin = Math.min(m66552e(f9, fMax), i3 * 2);
            int i6 = 0;
            while (i6 < iMin) {
                float f10 = f6;
                int i7 = i4;
                double d3 = iMin;
                int i8 = iMin;
                int i9 = i6;
                double d4 = ((((double) i6) * 6.283185307179586d) / d3) + ((3.141592653589793d / d3) * ((double) ((i7 + 1) % 2)));
                double d5 = f9;
                float fCos = ((float) (Math.cos(d4) * d5)) + width;
                float fSin = ((float) (d5 * Math.sin(d4))) + width;
                float[] fArr = this.f72599d;
                fArr[0] = (float) ((d4 * 180.0d) / 3.141592653589793d);
                fArr[1] = f9 / f5;
                fArr[2] = this.f72589a.f72596f;
                this.f72598c.setColor(Color.HSVToColor(fArr));
                this.f72598c.setAlpha(m66553f());
                this.f72589a.f72597g.drawCircle(fCos, fSin, fMax - f4, this.f72598c);
                if (i5 >= size) {
                    this.f72590b.add(new ColorCircle(fCos, fSin, this.f72599d));
                } else {
                    ((ColorCircle) this.f72590b.get(i5)).m66495f(fCos, fSin, this.f72599d);
                }
                i5++;
                i6 = i9 + 1;
                i4 = i7;
                f6 = f10;
                iMin = i8;
            }
            i4++;
            f6 = f6;
            f3 = 2.0f;
        }
    }
}
