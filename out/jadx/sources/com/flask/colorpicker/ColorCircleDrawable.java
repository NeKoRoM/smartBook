package com.flask.colorpicker;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import com.flask.colorpicker.builder.PaintBuilder;

/* JADX INFO: loaded from: classes11.dex */
public class ColorCircleDrawable extends ColorDrawable {

    /* JADX INFO: renamed from: a */
    private float f72458a;

    /* JADX INFO: renamed from: b */
    private Paint f72459b;

    /* JADX INFO: renamed from: c */
    private Paint f72460c;

    /* JADX INFO: renamed from: d */
    private Paint f72461d;

    public ColorCircleDrawable(int i3) {
        super(i3);
        this.f72459b = PaintBuilder.m66542c().m66547e(Paint.Style.STROKE).m66546d(this.f72458a).m66544b(-6381922).m66543a();
        this.f72460c = PaintBuilder.m66542c().m66547e(Paint.Style.FILL).m66544b(0).m66543a();
        this.f72461d = PaintBuilder.m66542c().m66545c(PaintBuilder.m66541b(26)).m66543a();
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawColor(0);
        float width = canvas.getWidth() / 2.0f;
        float f3 = width / 8.0f;
        this.f72458a = f3;
        this.f72459b.setStrokeWidth(f3);
        this.f72460c.setColor(getColor());
        canvas.drawCircle(width, width, width - this.f72458a, this.f72461d);
        canvas.drawCircle(width, width, width - this.f72458a, this.f72460c);
        canvas.drawCircle(width, width, width - this.f72458a, this.f72459b);
    }

    @Override // android.graphics.drawable.ColorDrawable
    public void setColor(int i3) {
        super.setColor(i3);
        invalidateSelf();
    }
}
