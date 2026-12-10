package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class TypedBundle {

    /* JADX INFO: renamed from: a */
    int[] f32558a = new int[10];

    /* JADX INFO: renamed from: b */
    int[] f32559b = new int[10];

    /* JADX INFO: renamed from: c */
    int f32560c = 0;

    /* JADX INFO: renamed from: d */
    int[] f32561d = new int[10];

    /* JADX INFO: renamed from: e */
    float[] f32562e = new float[10];

    /* JADX INFO: renamed from: f */
    int f32563f = 0;

    /* JADX INFO: renamed from: g */
    int[] f32564g = new int[5];

    /* JADX INFO: renamed from: h */
    String[] f32565h = new String[5];

    /* JADX INFO: renamed from: i */
    int f32566i = 0;

    /* JADX INFO: renamed from: j */
    int[] f32567j = new int[4];

    /* JADX INFO: renamed from: k */
    boolean[] f32568k = new boolean[4];

    /* JADX INFO: renamed from: l */
    int f32569l = 0;

    /* JADX INFO: renamed from: a */
    public void m24728a(int i3, float f3) {
        int i4 = this.f32563f;
        int[] iArr = this.f32561d;
        if (i4 >= iArr.length) {
            this.f32561d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f32562e;
            this.f32562e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f32561d;
        int i5 = this.f32563f;
        iArr2[i5] = i3;
        float[] fArr2 = this.f32562e;
        this.f32563f = i5 + 1;
        fArr2[i5] = f3;
    }

    /* JADX INFO: renamed from: b */
    public void m24729b(int i3, int i4) {
        int i5 = this.f32560c;
        int[] iArr = this.f32558a;
        if (i5 >= iArr.length) {
            this.f32558a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f32559b;
            this.f32559b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f32558a;
        int i6 = this.f32560c;
        iArr3[i6] = i3;
        int[] iArr4 = this.f32559b;
        this.f32560c = i6 + 1;
        iArr4[i6] = i4;
    }

    /* JADX INFO: renamed from: c */
    public void m24730c(int i3, String str) {
        int i4 = this.f32566i;
        int[] iArr = this.f32564g;
        if (i4 >= iArr.length) {
            this.f32564g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f32565h;
            this.f32565h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f32564g;
        int i5 = this.f32566i;
        iArr2[i5] = i3;
        String[] strArr2 = this.f32565h;
        this.f32566i = i5 + 1;
        strArr2[i5] = str;
    }

    /* JADX INFO: renamed from: d */
    public void m24731d(int i3, boolean z2) {
        int i4 = this.f32569l;
        int[] iArr = this.f32567j;
        if (i4 >= iArr.length) {
            this.f32567j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f32568k;
            this.f32568k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f32567j;
        int i5 = this.f32569l;
        iArr2[i5] = i3;
        boolean[] zArr2 = this.f32568k;
        this.f32569l = i5 + 1;
        zArr2[i5] = z2;
    }

    /* JADX INFO: renamed from: e */
    public void m24732e(int i3, String str) {
        if (str != null) {
            m24730c(i3, str);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m24733f(TypedBundle typedBundle) {
        for (int i3 = 0; i3 < this.f32560c; i3++) {
            typedBundle.m24729b(this.f32558a[i3], this.f32559b[i3]);
        }
        for (int i4 = 0; i4 < this.f32563f; i4++) {
            typedBundle.m24728a(this.f32561d[i4], this.f32562e[i4]);
        }
        for (int i5 = 0; i5 < this.f32566i; i5++) {
            typedBundle.m24730c(this.f32564g[i5], this.f32565h[i5]);
        }
        for (int i6 = 0; i6 < this.f32569l; i6++) {
            typedBundle.m24731d(this.f32567j[i6], this.f32568k[i6]);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m24734g(TypedValues typedValues) {
        for (int i3 = 0; i3 < this.f32560c; i3++) {
            typedValues.mo24530a(this.f32558a[i3], this.f32559b[i3]);
        }
        for (int i4 = 0; i4 < this.f32563f; i4++) {
            typedValues.mo24531b(this.f32561d[i4], this.f32562e[i4]);
        }
        for (int i5 = 0; i5 < this.f32566i; i5++) {
            typedValues.mo24533d(this.f32564g[i5], this.f32565h[i5]);
        }
        for (int i6 = 0; i6 < this.f32569l; i6++) {
            typedValues.mo24532c(this.f32567j[i6], this.f32568k[i6]);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m24735h() {
        this.f32569l = 0;
        this.f32566i = 0;
        this.f32563f = 0;
        this.f32560c = 0;
    }

    public String toString() {
        return "TypedBundle{mCountInt=" + this.f32560c + ", mCountFloat=" + this.f32563f + ", mCountString=" + this.f32566i + ", mCountBoolean=" + this.f32569l + '}';
    }
}
