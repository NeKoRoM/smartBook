package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jk */
/* JADX INFO: loaded from: classes10.dex */
@SuppressLint({"ViewConstructor"})
public final class C21873jk extends View {

    /* JADX INFO: renamed from: a */
    private final float f154224a;

    /* JADX INFO: renamed from: b */
    private final float f154225b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Paint f154226c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Paint f154227d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Paint f154228e;

    /* JADX INFO: renamed from: f */
    private float f154229f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21873jk(@NotNull Context context, @NotNull C22663vy dimensionConverter) {
        super(context);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(dimensionConverter, "dimensionConverter");
        dimensionConverter.getClass();
        this.f154224a = C22663vy.m142267a(context, 34.0f);
        float fM142267a = C22663vy.m142267a(context, 3.0f);
        this.f154225b = fM142267a;
        float fM142267a2 = C22663vy.m142267a(context, 20.0f);
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f154226c = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(fM142267a);
        paint2.setAntiAlias(true);
        this.f154227d = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(style);
        paint3.setTextSize(fM142267a2);
        paint3.setTextAlign(Paint.Align.CENTER);
        this.f154228e = paint3;
        this.f154229f = 40.0f;
        m137791a();
    }

    /* JADX INFO: renamed from: a */
    private final void m137791a() {
        this.f154227d.setColor(w92.m142362a(-65536, this.f154229f));
        this.f154226c.setColor(w92.m142362a(-1, this.f154229f));
        this.f154228e.setColor(w92.m142362a(-65536, this.f154229f));
    }

    @Override // android.view.View
    public final void onDraw(@NotNull Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        super.onDraw(canvas);
        float f3 = 2;
        float f4 = this.f154224a / f3;
        canvas.drawCircle(f4, f4, f4, this.f154226c);
        canvas.drawCircle(f4, f4, f4 - (this.f154225b / f3), this.f154227d);
        float f5 = this.f154224a / f3;
        canvas.drawText("!", f5, f5 - ((this.f154228e.ascent() + this.f154228e.descent()) / f3), this.f154228e);
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i4) {
        int i5 = (int) this.f154224a;
        setMeasuredDimension(i5, i5);
    }

    @Override // android.view.View
    public void setSelected(boolean z2) {
        super.setSelected(z2);
        this.f154229f = z2 ? 0.0f : 40.0f;
        m137791a();
        invalidate();
    }
}
