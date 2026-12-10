package com.google.android.material.internal;

import android.animation.TypeEvaluator;
import android.graphics.Rect;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public class RectEvaluator implements TypeEvaluator<Rect> {

    /* JADX INFO: renamed from: a */
    private final Rect f83725a;

    public RectEvaluator(Rect rect) {
        this.f83725a = rect;
    }

    @Override // android.animation.TypeEvaluator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Rect evaluate(float f3, Rect rect, Rect rect2) {
        int i3 = rect.left;
        int i4 = i3 + ((int) ((rect2.left - i3) * f3));
        int i5 = rect.top;
        int i6 = i5 + ((int) ((rect2.top - i5) * f3));
        int i7 = rect.right;
        int i8 = i7 + ((int) ((rect2.right - i7) * f3));
        int i9 = rect.bottom;
        this.f83725a.set(i4, i6, i8, i9 + ((int) ((rect2.bottom - i9) * f3)));
        return this.f83725a;
    }
}
