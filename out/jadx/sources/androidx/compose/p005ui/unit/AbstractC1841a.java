package androidx.compose.p005ui.unit;

import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;

/* JADX INFO: renamed from: androidx.compose.ui.unit.a */
/* JADX INFO: loaded from: classes14.dex */
public abstract /* synthetic */ class AbstractC1841a {
    /* JADX INFO: renamed from: a */
    public static int m23701a(Density density, long j3) {
        return Math.round(density.mo4392f1(j3));
    }

    /* JADX INFO: renamed from: b */
    public static int m23702b(Density density, float f3) {
        float fMo4383D1 = density.mo4383D1(f3);
        if (Float.isInfinite(fMo4383D1)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fMo4383D1);
    }

    /* JADX INFO: renamed from: c */
    public static float m23703c(Density density, float f3) {
        return C1840Dp.m23553h(f3 / density.getDensity());
    }

    /* JADX INFO: renamed from: d */
    public static float m23704d(Density density, int i3) {
        return C1840Dp.m23553h(i3 / density.getDensity());
    }

    /* JADX INFO: renamed from: e */
    public static long m23705e(Density density, long j3) {
        return j3 != 9205357640488583168L ? DpKt.m23564b(density.mo4395z0(Size.m17537i(j3)), density.mo4395z0(Size.m17535g(j3))) : DpSize.INSTANCE.m23590a();
    }

    /* JADX INFO: renamed from: f */
    public static float m23706f(Density density, long j3) {
        if (TextUnitType.m23677g(TextUnit.m23656g(j3), TextUnitType.INSTANCE.m23682b())) {
            return density.mo4383D1(density.mo4389S(j3));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    /* JADX INFO: renamed from: g */
    public static float m23707g(Density density, float f3) {
        return f3 * density.getDensity();
    }

    /* JADX INFO: renamed from: h */
    public static long m23708h(Density density, long j3) {
        return j3 != 9205357640488583168L ? SizeKt.m17544a(density.mo4383D1(DpSize.m23586j(j3)), density.mo4383D1(DpSize.m23585i(j3))) : Size.INSTANCE.m17542a();
    }

    /* JADX INFO: renamed from: i */
    public static long m23709i(Density density, float f3) {
        return density.mo4386O0(density.mo4395z0(f3));
    }
}
