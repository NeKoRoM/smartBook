package com.flask.colorpicker;

import android.graphics.Color;

/* JADX INFO: loaded from: classes8.dex */
public class ColorCircle {

    /* JADX INFO: renamed from: a */
    private float f72453a;

    /* JADX INFO: renamed from: b */
    private float f72454b;

    /* JADX INFO: renamed from: c */
    private float[] f72455c = new float[3];

    /* JADX INFO: renamed from: d */
    private float[] f72456d;

    /* JADX INFO: renamed from: e */
    private int f72457e;

    public ColorCircle(float f3, float f4, float[] fArr) {
        m66495f(f3, f4, fArr);
    }

    /* JADX INFO: renamed from: a */
    public int m66490a() {
        return this.f72457e;
    }

    /* JADX INFO: renamed from: b */
    public float[] m66491b() {
        return this.f72455c;
    }

    /* JADX INFO: renamed from: c */
    public float[] m66492c(float f3) {
        if (this.f72456d == null) {
            this.f72456d = (float[]) this.f72455c.clone();
        }
        float[] fArr = this.f72456d;
        float[] fArr2 = this.f72455c;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = f3;
        return fArr;
    }

    /* JADX INFO: renamed from: d */
    public float m66493d() {
        return this.f72453a;
    }

    /* JADX INFO: renamed from: e */
    public float m66494e() {
        return this.f72454b;
    }

    /* JADX INFO: renamed from: f */
    public void m66495f(float f3, float f4, float[] fArr) {
        this.f72453a = f3;
        this.f72454b = f4;
        float[] fArr2 = this.f72455c;
        fArr2[0] = fArr[0];
        fArr2[1] = fArr[1];
        fArr2[2] = fArr[2];
        this.f72457e = Color.HSVToColor(fArr2);
    }

    /* JADX INFO: renamed from: g */
    public double m66496g(float f3, float f4) {
        double d3 = this.f72453a - f3;
        double d4 = this.f72454b - f4;
        return (d3 * d3) + (d4 * d4);
    }
}
