package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k7 */
/* JADX INFO: loaded from: classes10.dex */
public final class C21907k7 extends View {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21294at f154418a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Paint f154419b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Paint f154420c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Paint f154421d;

    /* JADX INFO: renamed from: e */
    private int f154422e;

    /* JADX INFO: renamed from: f */
    private int f154423f;

    /* JADX INFO: renamed from: g */
    private int f154424g;

    /* JADX INFO: renamed from: h */
    private float f154425h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public C21907k7(@NotNull Context context) {
        this(context, null, 6, 0);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public C21907k7(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public C21907k7(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.f154418a = new C21294at(context);
        this.f154422e = C21718h7.m136908a();
        this.f154423f = C21718h7.m136908a();
        this.f154424g = -1;
        this.f154425h = -1.0f;
        if (attributeSet == null || i3 == 0) {
            int iM136908a = C21718h7.m136908a();
            this.f154423f = iM136908a;
            m137939a(iM136908a);
        }
        Paint paint = new Paint(0);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.f154419b = paint;
        Paint paint2 = new Paint(0);
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(2.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.f154420c = paint2;
        Paint paint3 = new Paint(0);
        paint3.setAntiAlias(true);
        paint3.setStyle(style);
        this.f154421d = paint3;
        m137938a();
    }

    public /* synthetic */ C21907k7(Context context, AttributeSet attributeSet, int i3, int i4) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: renamed from: a */
    private final void m137938a() {
        this.f154419b.setColor(this.f154422e);
        this.f154420c.setColor(this.f154424g);
        this.f154421d.setColor(this.f154424g);
    }

    /* JADX INFO: renamed from: a */
    private final void m137939a(int i3) {
        int iM142362a = w92.m142362a(i3, 20.0f);
        this.f154422e = iM142362a;
        float[] fArr = new float[3];
        Color.colorToHSV(iM142362a, fArr);
        if (fArr[2] < 0.5f) {
            this.f154424g = this.f154418a.m134088a() ? -7829368 : -1;
        } else {
            this.f154424g = -16777216;
        }
    }

    @Override // android.view.View
    protected final void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.m151744j(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        this.f154424g = this.f154418a.m134088a() ? -7829368 : -1;
        m137938a();
        invalidate();
    }

    @Override // android.view.View
    protected final void onDraw(@NotNull Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawColor(0);
        float fMin = Math.min(getWidth(), getHeight());
        float f3 = fMin / 2.0f;
        canvas.drawCircle(f3, f3, f3, this.f154419b);
        float f4 = fMin / 5.0f;
        float f5 = f3 - f4;
        float f6 = f4 + f3;
        canvas.drawLine(f5, f5, f6, f6, this.f154420c);
        canvas.drawLine(f5, f6, f6, f5, this.f154420c);
        float f7 = this.f154425h;
        if (f7 > 0.0f) {
            this.f154421d.setStrokeWidth(f7);
            canvas.drawCircle(f3, f3, f3 - this.f154425h, this.f154421d);
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.m151744j(event, "event");
        if (event.getAction() == 0) {
            m137939a(C21655g7.m136615a());
            m137938a();
            invalidate();
        } else if (1 == event.getAction()) {
            m137939a(this.f154423f);
            m137938a();
            invalidate();
        }
        return super.onTouchEvent(event);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        this.f154423f = i3;
        m137939a(i3);
        m137938a();
        invalidate();
    }

    public final void setBorderWidth(float f3) {
        this.f154425h = f3;
        invalidate();
    }
}
