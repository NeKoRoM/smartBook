package com.flask.colorpicker.slider;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import com.flask.colorpicker.ColorPickerView;
import com.flask.colorpicker.Utils;
import com.flask.colorpicker.builder.PaintBuilder;

/* JADX INFO: loaded from: classes13.dex */
public class LightnessSlider extends AbsCustomSlider {

    /* JADX INFO: renamed from: n */
    private int f72623n;

    /* JADX INFO: renamed from: o */
    private Paint f72624o;

    /* JADX INFO: renamed from: p */
    private Paint f72625p;

    /* JADX INFO: renamed from: q */
    private Paint f72626q;

    /* JADX INFO: renamed from: r */
    private ColorPickerView f72627r;

    public LightnessSlider(Context context) {
        super(context);
        this.f72624o = PaintBuilder.m66542c().m66543a();
        this.f72625p = PaintBuilder.m66542c().m66543a();
        this.f72626q = PaintBuilder.m66542c().m66544b(-1).m66548f(PorterDuff.Mode.CLEAR).m66543a();
    }

    public LightnessSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f72624o = PaintBuilder.m66542c().m66543a();
        this.f72625p = PaintBuilder.m66542c().m66543a();
        this.f72626q = PaintBuilder.m66542c().m66544b(-1).m66548f(PorterDuff.Mode.CLEAR).m66543a();
    }

    @Override // com.flask.colorpicker.slider.AbsCustomSlider
    /* JADX INFO: renamed from: b */
    protected void mo66557b(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        float[] fArr = new float[3];
        Color.colorToHSV(this.f72623n, fArr);
        int iMax = Math.max(2, width / 256);
        int i3 = 0;
        while (i3 <= width) {
            float f3 = i3;
            fArr[2] = f3 / (width - 1);
            this.f72624o.setColor(Color.HSVToColor(fArr));
            i3 += iMax;
            canvas.drawRect(f3, 0.0f, i3, height, this.f72624o);
        }
    }

    @Override // com.flask.colorpicker.slider.AbsCustomSlider
    /* JADX INFO: renamed from: c */
    protected void mo66558c(Canvas canvas, float f3, float f4) {
        this.f72625p.setColor(Utils.m66517c(this.f72623n, this.f72611k));
        if (this.f72612l) {
            canvas.drawCircle(f3, f4, this.f72609i, this.f72626q);
        }
        canvas.drawCircle(f3, f4, this.f72609i * 0.75f, this.f72625p);
    }

    @Override // com.flask.colorpicker.slider.AbsCustomSlider
    /* JADX INFO: renamed from: f */
    protected void mo66560f(float f3) {
        ColorPickerView colorPickerView = this.f72627r;
        if (colorPickerView != null) {
            colorPickerView.setLightness(f3);
        }
    }

    public void setColor(int i3) {
        this.f72623n = i3;
        this.f72611k = Utils.m66520f(i3);
        if (this.f72605d != null) {
            m66561g();
            invalidate();
        }
    }

    public void setColorPicker(ColorPickerView colorPickerView) {
        this.f72627r = colorPickerView;
    }
}
