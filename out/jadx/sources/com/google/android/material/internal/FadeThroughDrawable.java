package com.google.android.material.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo
public class FadeThroughDrawable extends Drawable {

    /* JADX INFO: renamed from: a */
    private final Drawable f83650a;

    /* JADX INFO: renamed from: b */
    private final Drawable f83651b;

    /* JADX INFO: renamed from: c */
    private final float[] f83652c;

    /* JADX INFO: renamed from: d */
    private float f83653d;

    public FadeThroughDrawable(Drawable drawable, Drawable drawable2) {
        this.f83650a = drawable.getConstantState().newDrawable().mutate();
        Drawable drawableMutate = drawable2.getConstantState().newDrawable().mutate();
        this.f83651b = drawableMutate;
        drawableMutate.setAlpha(0);
        this.f83652c = new float[2];
    }

    /* JADX INFO: renamed from: a */
    public void m76888a(float f3) {
        if (this.f83653d != f3) {
            this.f83653d = f3;
            FadeThroughUtils.m76889a(f3, this.f83652c);
            this.f83650a.setAlpha((int) (this.f83652c[0] * 255.0f));
            this.f83651b.setAlpha((int) (this.f83652c[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f83650a.draw(canvas);
        this.f83651b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.f83650a.getIntrinsicHeight(), this.f83651b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.f83650a.getIntrinsicWidth(), this.f83651b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return Math.max(this.f83650a.getMinimumHeight(), this.f83651b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return Math.max(this.f83650a.getMinimumWidth(), this.f83651b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f83650a.isStateful() || this.f83651b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        if (this.f83653d <= 0.5f) {
            this.f83650a.setAlpha(i3);
            this.f83651b.setAlpha(0);
        } else {
            this.f83650a.setAlpha(0);
            this.f83651b.setAlpha(i3);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i3, int i4, int i5, int i6) {
        super.setBounds(i3, i4, i5, i6);
        this.f83650a.setBounds(i3, i4, i5, i6);
        this.f83651b.setBounds(i3, i4, i5, i6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f83650a.setColorFilter(colorFilter);
        this.f83651b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return this.f83650a.setState(iArr) || this.f83651b.setState(iArr);
    }
}
