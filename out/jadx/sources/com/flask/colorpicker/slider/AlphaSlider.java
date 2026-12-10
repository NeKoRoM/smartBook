package com.flask.colorpicker.slider;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import com.flask.colorpicker.ColorPickerView;
import com.flask.colorpicker.Utils;
import com.flask.colorpicker.builder.PaintBuilder;

/* JADX INFO: loaded from: classes11.dex */
public class AlphaSlider extends AbsCustomSlider {

    /* JADX INFO: renamed from: n */
    public int f72614n;

    /* JADX INFO: renamed from: o */
    private Paint f72615o;

    /* JADX INFO: renamed from: p */
    private Paint f72616p;

    /* JADX INFO: renamed from: q */
    private Paint f72617q;

    /* JADX INFO: renamed from: r */
    private Paint f72618r;

    /* JADX INFO: renamed from: s */
    private Paint f72619s;

    /* JADX INFO: renamed from: t */
    private Bitmap f72620t;

    /* JADX INFO: renamed from: u */
    private Canvas f72621u;

    /* JADX INFO: renamed from: v */
    private ColorPickerView f72622v;

    public AlphaSlider(Context context) {
        super(context);
        this.f72615o = PaintBuilder.m66542c().m66543a();
        this.f72616p = PaintBuilder.m66542c().m66543a();
        this.f72617q = PaintBuilder.m66542c().m66543a();
        this.f72618r = PaintBuilder.m66542c().m66544b(-1).m66548f(PorterDuff.Mode.CLEAR).m66543a();
        this.f72619s = PaintBuilder.m66542c().m66543a();
    }

    @Override // com.flask.colorpicker.slider.AbsCustomSlider
    /* JADX INFO: renamed from: a */
    protected void mo66556a() {
        super.mo66556a();
        this.f72615o.setShader(PaintBuilder.m66541b(this.f72610j * 2));
        this.f72620t = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        this.f72621u = new Canvas(this.f72620t);
    }

    @Override // com.flask.colorpicker.slider.AbsCustomSlider
    /* JADX INFO: renamed from: b */
    protected void mo66557b(Canvas canvas) {
        int width = canvas.getWidth();
        float height = canvas.getHeight();
        canvas.drawRect(0.0f, 0.0f, width, height, this.f72615o);
        int iMax = Math.max(2, width / 256);
        int i3 = 0;
        while (i3 <= width) {
            float f3 = i3;
            this.f72616p.setColor(this.f72614n);
            this.f72616p.setAlpha(Math.round((f3 / (width - 1)) * 255.0f));
            i3 += iMax;
            canvas.drawRect(f3, 0.0f, i3, height, this.f72616p);
        }
    }

    @Override // com.flask.colorpicker.slider.AbsCustomSlider
    /* JADX INFO: renamed from: c */
    protected void mo66558c(Canvas canvas, float f3, float f4) {
        this.f72617q.setColor(this.f72614n);
        this.f72617q.setAlpha(Math.round(this.f72611k * 255.0f));
        if (this.f72612l) {
            canvas.drawCircle(f3, f4, this.f72609i, this.f72618r);
        }
        if (this.f72611k >= 1.0f) {
            canvas.drawCircle(f3, f4, this.f72609i * 0.75f, this.f72617q);
            return;
        }
        Canvas canvas2 = this.f72621u;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas2.drawColor(0, mode);
        this.f72621u.drawCircle(f3, f4, (this.f72609i * 0.75f) + 4.0f, this.f72615o);
        this.f72621u.drawCircle(f3, f4, (this.f72609i * 0.75f) + 4.0f, this.f72617q);
        Paint paintM66543a = PaintBuilder.m66542c().m66544b(-1).m66547e(Paint.Style.STROKE).m66546d(6.0f).m66548f(mode).m66543a();
        this.f72619s = paintM66543a;
        this.f72621u.drawCircle(f3, f4, (this.f72609i * 0.75f) + (paintM66543a.getStrokeWidth() / 2.0f), this.f72619s);
        canvas.drawBitmap(this.f72620t, 0.0f, 0.0f, (Paint) null);
    }

    @Override // com.flask.colorpicker.slider.AbsCustomSlider
    /* JADX INFO: renamed from: f */
    protected void mo66560f(float f3) {
        ColorPickerView colorPickerView = this.f72622v;
        if (colorPickerView != null) {
            colorPickerView.setAlphaValue(f3);
        }
    }

    public void setColor(int i3) {
        this.f72614n = i3;
        this.f72611k = Utils.m66518d(i3);
        if (this.f72605d != null) {
            m66561g();
            invalidate();
        }
    }

    public void setColorPicker(ColorPickerView colorPickerView) {
        this.f72622v = colorPickerView;
    }
}
