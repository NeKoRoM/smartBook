package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uj */
/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
public final class C22562uj extends FrameLayout {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22663vy f159238a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final bq0 f159239b;

    /* JADX INFO: renamed from: c */
    private final int f159240c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Paint f159241d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22562uj(@NotNull Context context, @NotNull C22663vy dimensionConverter, @NotNull bq0 emptySizeMeasureSpecProvider) {
        super(context);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(dimensionConverter, "dimensionConverter");
        Intrinsics.m151744j(emptySizeMeasureSpecProvider, "emptySizeMeasureSpecProvider");
        this.f159238a = dimensionConverter;
        this.f159239b = emptySizeMeasureSpecProvider;
        dimensionConverter.getClass();
        this.f159240c = C22663vy.m142267a(context, 0.5f);
        this.f159241d = new Paint();
        m141440a(context);
    }

    /* JADX INFO: renamed from: a */
    private final void m141440a(Context context) {
        this.f159238a.getClass();
        int iM142267a = C22663vy.m142267a(context, 1.0f);
        this.f159241d.setStyle(Paint.Style.STROKE);
        this.f159241d.setStrokeWidth(iM142267a);
        this.f159241d.setColor(-65536);
        setClickable(false);
        setFocusable(false);
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(@NotNull Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        super.onDraw(canvas);
        float f3 = this.f159240c;
        canvas.drawRect(f3, f3, getWidth() - this.f159240c, getHeight() - this.f159240c, this.f159241d);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        Object parent = getParent();
        if (!(parent instanceof View)) {
            super.onLayout(z2, i3, i4, i5, i6);
            return;
        }
        View view = (View) parent;
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        setLeft(0);
        setTop(0);
        setRight(measuredWidth);
        setBottom(measuredHeight);
        super.onLayout(z2, 0, 0, measuredWidth, measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected final void onMeasure(int i3, int i4) {
        bq0.C21359a c21359aMo134078a = this.f159239b.mo134078a(i3, i4);
        super.onMeasure(c21359aMo134078a.f150584a, c21359aMo134078a.f150585b);
    }

    public final void setColor(int i3) {
        if (this.f159241d.getColor() != i3) {
            this.f159241d.setColor(i3);
            requestLayout();
        }
    }
}
