package com.google.android.exoplayer2.video.spherical;

import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
final class Projection {

    /* JADX INFO: renamed from: a */
    public final Mesh f80909a;

    /* JADX INFO: renamed from: b */
    public final Mesh f80910b;

    /* JADX INFO: renamed from: c */
    public final int f80911c;

    /* JADX INFO: renamed from: d */
    public final boolean f80912d;

    /* JADX INFO: loaded from: classes8.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DrawMode {
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Mesh {

        /* JADX INFO: renamed from: a */
        private final SubMesh[] f80913a;

        public Mesh(SubMesh... subMeshArr) {
            this.f80913a = subMeshArr;
        }

        /* JADX INFO: renamed from: a */
        public SubMesh m74333a(int i3) {
            return this.f80913a[i3];
        }

        /* JADX INFO: renamed from: b */
        public int m74334b() {
            return this.f80913a.length;
        }
    }

    public static final class SubMesh {

        /* JADX INFO: renamed from: a */
        public final int f80914a;

        /* JADX INFO: renamed from: b */
        public final int f80915b;

        /* JADX INFO: renamed from: c */
        public final float[] f80916c;

        /* JADX INFO: renamed from: d */
        public final float[] f80917d;

        public SubMesh(int i3, float[] fArr, float[] fArr2, int i4) {
            this.f80914a = i3;
            Assertions.m73582a(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f80916c = fArr;
            this.f80917d = fArr2;
            this.f80915b = i4;
        }

        /* JADX INFO: renamed from: a */
        public int m74335a() {
            return this.f80916c.length / 3;
        }
    }

    public Projection(Mesh mesh, int i3) {
        this(mesh, mesh, i3);
    }

    public Projection(Mesh mesh, Mesh mesh2, int i3) {
        this.f80909a = mesh;
        this.f80910b = mesh2;
        this.f80911c = i3;
        this.f80912d = mesh == mesh2;
    }

    /* JADX INFO: renamed from: a */
    public static Projection m74331a(float f3, int i3, int i4, float f4, float f5, int i5) {
        float f6;
        float f7;
        int i6;
        int i7;
        int i8 = i3;
        Assertions.m73582a(f3 > 0.0f);
        Assertions.m73582a(i8 >= 1);
        Assertions.m73582a(i4 >= 1);
        Assertions.m73582a(f4 > 0.0f && f4 <= 180.0f);
        Assertions.m73582a(f5 > 0.0f && f5 <= 360.0f);
        float radians = (float) Math.toRadians(f4);
        float radians2 = (float) Math.toRadians(f5);
        float f8 = radians / i8;
        float f9 = radians2 / i4;
        int i9 = i4 + 1;
        int i10 = ((i9 * 2) + 2) * i8;
        float[] fArr = new float[i10 * 3];
        float[] fArr2 = new float[i10 * 2];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < i8) {
            float f10 = radians / 2.0f;
            float f11 = (i11 * f8) - f10;
            int i14 = i11 + 1;
            float f12 = (i14 * f8) - f10;
            int i15 = 0;
            while (i15 < i9) {
                int i16 = i14;
                float f13 = f11;
                int i17 = i13;
                int i18 = 0;
                while (i18 < 2) {
                    if (i18 == 0) {
                        f6 = f13;
                        f7 = f12;
                    } else {
                        f6 = f12;
                        f7 = f6;
                    }
                    float f14 = i15 * f9;
                    float f15 = f9;
                    float f16 = radians;
                    double d3 = f3;
                    int i19 = i9;
                    double d4 = (f14 + 3.1415927f) - (radians2 / 2.0f);
                    int i20 = i15;
                    double d5 = f6;
                    float f17 = radians2;
                    int i21 = i18;
                    fArr[i12] = -((float) (Math.sin(d4) * d3 * Math.cos(d5)));
                    float f18 = f8;
                    fArr[i12 + 1] = (float) (d3 * Math.sin(d5));
                    int i22 = i12 + 3;
                    fArr[i12 + 2] = (float) (d3 * Math.cos(d4) * Math.cos(d5));
                    fArr2[i17] = f14 / f17;
                    int i23 = i17 + 2;
                    fArr2[i17 + 1] = ((i11 + i21) * f18) / f16;
                    if (i20 == 0 && i21 == 0) {
                        i7 = i21;
                        i6 = i20;
                    } else {
                        i6 = i20;
                        i7 = i21;
                        if (i6 != i4 || i7 != 1) {
                            i17 = i23;
                            i12 = i22;
                        }
                        i15 = i6;
                        f8 = f18;
                        i18 = i7 + 1;
                        f12 = f7;
                        f9 = f15;
                        radians = f16;
                        i9 = i19;
                        radians2 = f17;
                    }
                    System.arraycopy(fArr, i12, fArr, i22, 3);
                    i12 += 6;
                    System.arraycopy(fArr2, i17, fArr2, i23, 2);
                    i17 += 4;
                    i15 = i6;
                    f8 = f18;
                    i18 = i7 + 1;
                    f12 = f7;
                    f9 = f15;
                    radians = f16;
                    i9 = i19;
                    radians2 = f17;
                }
                i14 = i16;
                f11 = f13;
                i13 = i17;
                i15++;
                f12 = f12;
                radians = radians;
                radians2 = radians2;
            }
            i8 = i3;
            i11 = i14;
        }
        return new Projection(new Mesh(new SubMesh(0, fArr, fArr2, 1)), i5);
    }

    /* JADX INFO: renamed from: b */
    public static Projection m74332b(int i3) {
        return m74331a(50.0f, 36, 72, 180.0f, 360.0f, i3);
    }
}
