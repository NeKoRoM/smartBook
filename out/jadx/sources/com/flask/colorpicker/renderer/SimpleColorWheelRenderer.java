package com.flask.colorpicker.renderer;

import android.graphics.Color;
import android.graphics.Paint;
import com.flask.colorpicker.ColorCircle;
import com.flask.colorpicker.builder.PaintBuilder;

/* JADX INFO: loaded from: classes8.dex */
public class SimpleColorWheelRenderer extends AbsColorWheelRenderer {

    /* JADX INFO: renamed from: c */
    private Paint f72601c = PaintBuilder.m66542c().m66543a();

    /* JADX INFO: renamed from: d */
    private float[] f72602d = new float[3];

    @Override // com.flask.colorpicker.renderer.ColorWheelRenderer
    /* JADX INFO: renamed from: d */
    public void mo66554d() {
        int size = this.f72590b.size();
        float width = this.f72589a.f72597g.getWidth() / 2.0f;
        ColorWheelRenderOption colorWheelRenderOption = this.f72589a;
        int i3 = colorWheelRenderOption.f72591a;
        float f3 = colorWheelRenderOption.f72592b;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            float f4 = (i5 / (i3 - 1)) * f3;
            float f5 = this.f72589a.f72593c;
            int iM66552e = m66552e(f4, f5);
            int i6 = 0;
            while (i6 < iM66552e) {
                double d3 = iM66552e;
                int i7 = i3;
                double d4 = ((((double) i6) * 6.283185307179586d) / d3) + ((3.141592653589793d / d3) * ((double) ((i5 + 1) % 2)));
                double d5 = f4;
                float fCos = ((float) (Math.cos(d4) * d5)) + width;
                float fSin = ((float) (d5 * Math.sin(d4))) + width;
                float[] fArr = this.f72602d;
                fArr[0] = (float) ((d4 * 180.0d) / 3.141592653589793d);
                fArr[1] = f4 / f3;
                fArr[2] = this.f72589a.f72596f;
                this.f72601c.setColor(Color.HSVToColor(fArr));
                this.f72601c.setAlpha(m66553f());
                ColorWheelRenderOption colorWheelRenderOption2 = this.f72589a;
                colorWheelRenderOption2.f72597g.drawCircle(fCos, fSin, f5 - colorWheelRenderOption2.f72594d, this.f72601c);
                if (i4 >= size) {
                    this.f72590b.add(new ColorCircle(fCos, fSin, this.f72602d));
                } else {
                    ((ColorCircle) this.f72590b.get(i4)).m66495f(fCos, fSin, this.f72602d);
                }
                i4++;
                i6++;
                i3 = i7;
            }
        }
    }
}
