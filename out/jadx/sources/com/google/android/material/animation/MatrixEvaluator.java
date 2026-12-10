package com.google.android.material.animation;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes3.dex */
public class MatrixEvaluator implements TypeEvaluator<Matrix> {

    /* JADX INFO: renamed from: a */
    private final float[] f82181a = new float[9];

    /* JADX INFO: renamed from: b */
    private final float[] f82182b = new float[9];

    /* JADX INFO: renamed from: c */
    private final Matrix f82183c = new Matrix();

    @Override // android.animation.TypeEvaluator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Matrix evaluate(float f3, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f82181a);
        matrix2.getValues(this.f82182b);
        for (int i3 = 0; i3 < 9; i3++) {
            float[] fArr = this.f82182b;
            float f4 = fArr[i3];
            float f5 = this.f82181a[i3];
            fArr[i3] = f5 + ((f4 - f5) * f3);
        }
        this.f82183c.setValues(this.f82182b);
        return this.f82183c;
    }
}
