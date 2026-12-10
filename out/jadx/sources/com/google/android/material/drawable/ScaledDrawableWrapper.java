package com.google.android.material.drawable;

import android.graphics.drawable.Drawable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.graphics.drawable.DrawableWrapperCompat;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public class ScaledDrawableWrapper extends DrawableWrapperCompat {

    /* JADX INFO: renamed from: c */
    private final int f83351c;

    /* JADX INFO: renamed from: d */
    private final int f83352d;

    public ScaledDrawableWrapper(Drawable drawable, int i3, int i4) {
        super(drawable);
        this.f83351c = i3;
        this.f83352d = i4;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f83352d;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f83351c;
    }
}
