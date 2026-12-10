package org.apache.commons.lang3.builder;

import java.util.Comparator;

/* JADX INFO: loaded from: classes9.dex */
public class CompareToBuilder implements Builder<Integer> {

    /* JADX INFO: renamed from: b */
    private int f185525b = 0;

    /* JADX INFO: renamed from: t */
    private void m163129t(Object obj, Object obj2, Comparator comparator) {
        if (obj instanceof long[]) {
            m163145p((long[]) obj, (long[]) obj2);
            return;
        }
        if (obj instanceof int[]) {
            m163144o((int[]) obj, (int[]) obj2);
            return;
        }
        if (obj instanceof short[]) {
            m163147r((short[]) obj, (short[]) obj2);
            return;
        }
        if (obj instanceof char[]) {
            m163141l((char[]) obj, (char[]) obj2);
            return;
        }
        if (obj instanceof byte[]) {
            m163140k((byte[]) obj, (byte[]) obj2);
            return;
        }
        if (obj instanceof double[]) {
            m163142m((double[]) obj, (double[]) obj2);
            return;
        }
        if (obj instanceof float[]) {
            m163143n((float[]) obj, (float[]) obj2);
        } else if (obj instanceof boolean[]) {
            m163148s((boolean[]) obj, (boolean[]) obj2);
        } else {
            m163146q((Object[]) obj, (Object[]) obj2, comparator);
        }
    }

    /* JADX INFO: renamed from: a */
    public CompareToBuilder m163130a(byte b3, byte b4) {
        if (this.f185525b != 0) {
            return this;
        }
        this.f185525b = Byte.compare(b3, b4);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public CompareToBuilder m163131b(char c3, char c4) {
        if (this.f185525b != 0) {
            return this;
        }
        this.f185525b = Character.compare(c3, c4);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public CompareToBuilder m163132c(double d3, double d4) {
        if (this.f185525b != 0) {
            return this;
        }
        this.f185525b = Double.compare(d3, d4);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public CompareToBuilder m163133d(float f3, float f4) {
        if (this.f185525b != 0) {
            return this;
        }
        this.f185525b = Float.compare(f3, f4);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public CompareToBuilder m163134e(int i3, int i4) {
        if (this.f185525b != 0) {
            return this;
        }
        this.f185525b = Integer.compare(i3, i4);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public CompareToBuilder m163135f(long j3, long j4) {
        if (this.f185525b != 0) {
            return this;
        }
        this.f185525b = Long.compare(j3, j4);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public CompareToBuilder m163136g(Object obj, Object obj2) {
        return m163137h(obj, obj2, null);
    }

    /* JADX INFO: renamed from: h */
    public CompareToBuilder m163137h(Object obj, Object obj2, Comparator comparator) {
        if (this.f185525b != 0 || obj == obj2) {
            return this;
        }
        if (obj == null) {
            this.f185525b = -1;
            return this;
        }
        if (obj2 == null) {
            this.f185525b = 1;
            return this;
        }
        if (obj.getClass().isArray()) {
            m163129t(obj, obj2, comparator);
        } else if (comparator == null) {
            this.f185525b = ((Comparable) obj).compareTo(obj2);
        } else {
            this.f185525b = comparator.compare(obj, obj2);
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public CompareToBuilder m163138i(short s2, short s3) {
        if (this.f185525b != 0) {
            return this;
        }
        this.f185525b = Short.compare(s2, s3);
        return this;
    }

    /* JADX INFO: renamed from: j */
    public CompareToBuilder m163139j(boolean z2, boolean z3) {
        if (this.f185525b != 0 || z2 == z3) {
            return this;
        }
        if (z2) {
            this.f185525b = 1;
        } else {
            this.f185525b = -1;
        }
        return this;
    }

    /* JADX INFO: renamed from: k */
    public CompareToBuilder m163140k(byte[] bArr, byte[] bArr2) {
        if (this.f185525b != 0 || bArr == bArr2) {
            return this;
        }
        if (bArr == null) {
            this.f185525b = -1;
            return this;
        }
        if (bArr2 == null) {
            this.f185525b = 1;
            return this;
        }
        if (bArr.length != bArr2.length) {
            this.f185525b = bArr.length >= bArr2.length ? 1 : -1;
            return this;
        }
        for (int i3 = 0; i3 < bArr.length && this.f185525b == 0; i3++) {
            m163130a(bArr[i3], bArr2[i3]);
        }
        return this;
    }

    /* JADX INFO: renamed from: l */
    public CompareToBuilder m163141l(char[] cArr, char[] cArr2) {
        if (this.f185525b != 0 || cArr == cArr2) {
            return this;
        }
        if (cArr == null) {
            this.f185525b = -1;
            return this;
        }
        if (cArr2 == null) {
            this.f185525b = 1;
            return this;
        }
        if (cArr.length != cArr2.length) {
            this.f185525b = cArr.length >= cArr2.length ? 1 : -1;
            return this;
        }
        for (int i3 = 0; i3 < cArr.length && this.f185525b == 0; i3++) {
            m163131b(cArr[i3], cArr2[i3]);
        }
        return this;
    }

    /* JADX INFO: renamed from: m */
    public CompareToBuilder m163142m(double[] dArr, double[] dArr2) {
        if (this.f185525b != 0 || dArr == dArr2) {
            return this;
        }
        if (dArr == null) {
            this.f185525b = -1;
            return this;
        }
        if (dArr2 == null) {
            this.f185525b = 1;
            return this;
        }
        if (dArr.length != dArr2.length) {
            this.f185525b = dArr.length >= dArr2.length ? 1 : -1;
            return this;
        }
        for (int i3 = 0; i3 < dArr.length && this.f185525b == 0; i3++) {
            m163132c(dArr[i3], dArr2[i3]);
        }
        return this;
    }

    /* JADX INFO: renamed from: n */
    public CompareToBuilder m163143n(float[] fArr, float[] fArr2) {
        if (this.f185525b != 0 || fArr == fArr2) {
            return this;
        }
        if (fArr == null) {
            this.f185525b = -1;
            return this;
        }
        if (fArr2 == null) {
            this.f185525b = 1;
            return this;
        }
        if (fArr.length != fArr2.length) {
            this.f185525b = fArr.length >= fArr2.length ? 1 : -1;
            return this;
        }
        for (int i3 = 0; i3 < fArr.length && this.f185525b == 0; i3++) {
            m163133d(fArr[i3], fArr2[i3]);
        }
        return this;
    }

    /* JADX INFO: renamed from: o */
    public CompareToBuilder m163144o(int[] iArr, int[] iArr2) {
        if (this.f185525b != 0 || iArr == iArr2) {
            return this;
        }
        if (iArr == null) {
            this.f185525b = -1;
            return this;
        }
        if (iArr2 == null) {
            this.f185525b = 1;
            return this;
        }
        if (iArr.length != iArr2.length) {
            this.f185525b = iArr.length >= iArr2.length ? 1 : -1;
            return this;
        }
        for (int i3 = 0; i3 < iArr.length && this.f185525b == 0; i3++) {
            m163134e(iArr[i3], iArr2[i3]);
        }
        return this;
    }

    /* JADX INFO: renamed from: p */
    public CompareToBuilder m163145p(long[] jArr, long[] jArr2) {
        if (this.f185525b != 0 || jArr == jArr2) {
            return this;
        }
        if (jArr == null) {
            this.f185525b = -1;
            return this;
        }
        if (jArr2 == null) {
            this.f185525b = 1;
            return this;
        }
        if (jArr.length != jArr2.length) {
            this.f185525b = jArr.length >= jArr2.length ? 1 : -1;
            return this;
        }
        for (int i3 = 0; i3 < jArr.length && this.f185525b == 0; i3++) {
            m163135f(jArr[i3], jArr2[i3]);
        }
        return this;
    }

    /* JADX INFO: renamed from: q */
    public CompareToBuilder m163146q(Object[] objArr, Object[] objArr2, Comparator comparator) {
        if (this.f185525b != 0 || objArr == objArr2) {
            return this;
        }
        if (objArr == null) {
            this.f185525b = -1;
            return this;
        }
        if (objArr2 == null) {
            this.f185525b = 1;
            return this;
        }
        if (objArr.length != objArr2.length) {
            this.f185525b = objArr.length >= objArr2.length ? 1 : -1;
            return this;
        }
        for (int i3 = 0; i3 < objArr.length && this.f185525b == 0; i3++) {
            m163137h(objArr[i3], objArr2[i3], comparator);
        }
        return this;
    }

    /* JADX INFO: renamed from: r */
    public CompareToBuilder m163147r(short[] sArr, short[] sArr2) {
        if (this.f185525b != 0 || sArr == sArr2) {
            return this;
        }
        if (sArr == null) {
            this.f185525b = -1;
            return this;
        }
        if (sArr2 == null) {
            this.f185525b = 1;
            return this;
        }
        if (sArr.length != sArr2.length) {
            this.f185525b = sArr.length >= sArr2.length ? 1 : -1;
            return this;
        }
        for (int i3 = 0; i3 < sArr.length && this.f185525b == 0; i3++) {
            m163138i(sArr[i3], sArr2[i3]);
        }
        return this;
    }

    /* JADX INFO: renamed from: s */
    public CompareToBuilder m163148s(boolean[] zArr, boolean[] zArr2) {
        if (this.f185525b != 0 || zArr == zArr2) {
            return this;
        }
        if (zArr == null) {
            this.f185525b = -1;
            return this;
        }
        if (zArr2 == null) {
            this.f185525b = 1;
            return this;
        }
        if (zArr.length != zArr2.length) {
            this.f185525b = zArr.length >= zArr2.length ? 1 : -1;
            return this;
        }
        for (int i3 = 0; i3 < zArr.length && this.f185525b == 0; i3++) {
            m163139j(zArr[i3], zArr2[i3]);
        }
        return this;
    }

    /* JADX INFO: renamed from: u */
    public int m163149u() {
        return this.f185525b;
    }
}
