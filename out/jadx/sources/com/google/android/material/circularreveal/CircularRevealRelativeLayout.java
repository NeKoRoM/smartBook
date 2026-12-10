package com.google.android.material.circularreveal;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public class CircularRevealRelativeLayout extends RelativeLayout implements CircularRevealWidget {

    /* JADX INFO: renamed from: b */
    private final CircularRevealHelper f82894b;

    @Override // com.google.android.material.circularreveal.CircularRevealWidget
    /* JADX INFO: renamed from: a */
    public void mo75812a() {
        this.f82894b.m75823b();
    }

    @Override // com.google.android.material.circularreveal.CircularRevealHelper.Delegate
    /* JADX INFO: renamed from: b */
    public void mo75813b(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // com.google.android.material.circularreveal.CircularRevealHelper.Delegate
    /* JADX INFO: renamed from: c */
    public boolean mo75814c() {
        return super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.CircularRevealWidget
    /* JADX INFO: renamed from: d */
    public void mo75815d() {
        this.f82894b.m75822a();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        CircularRevealHelper circularRevealHelper = this.f82894b;
        if (circularRevealHelper != null) {
            circularRevealHelper.m75824c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Nullable
    public Drawable getCircularRevealOverlayDrawable() {
        return this.f82894b.m75825e();
    }

    @Override // com.google.android.material.circularreveal.CircularRevealWidget
    public int getCircularRevealScrimColor() {
        return this.f82894b.m75826f();
    }

    @Override // com.google.android.material.circularreveal.CircularRevealWidget
    @Nullable
    public CircularRevealWidget.RevealInfo getRevealInfo() {
        return this.f82894b.m75827h();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        CircularRevealHelper circularRevealHelper = this.f82894b;
        return circularRevealHelper != null ? circularRevealHelper.m75828j() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.CircularRevealWidget
    public void setCircularRevealOverlayDrawable(@Nullable Drawable drawable) {
        this.f82894b.m75829k(drawable);
    }

    @Override // com.google.android.material.circularreveal.CircularRevealWidget
    public void setCircularRevealScrimColor(@ColorInt int i3) {
        this.f82894b.m75830l(i3);
    }

    @Override // com.google.android.material.circularreveal.CircularRevealWidget
    public void setRevealInfo(@Nullable CircularRevealWidget.RevealInfo revealInfo) {
        this.f82894b.m75831m(revealInfo);
    }
}
