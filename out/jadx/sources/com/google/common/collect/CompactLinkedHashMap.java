package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V> {

    /* JADX INFO: renamed from: m */
    transient long[] f86521m;

    /* JADX INFO: renamed from: n */
    private transient int f86522n;

    /* JADX INFO: renamed from: o */
    private transient int f86523o;

    /* JADX INFO: renamed from: p */
    private final boolean f86524p;

    CompactLinkedHashMap(int i3) {
        this(i3, false);
    }

    CompactLinkedHashMap(int i3, boolean z2) {
        super(i3);
        this.f86524p = z2;
    }

    /* JADX INFO: renamed from: f0 */
    public static CompactLinkedHashMap m79886f0(int i3) {
        return new CompactLinkedHashMap(i3);
    }

    /* JADX INFO: renamed from: g0 */
    private int m79887g0(int i3) {
        return ((int) (m79888i0(i3) >>> 32)) - 1;
    }

    /* JADX INFO: renamed from: i0 */
    private long m79888i0(int i3) {
        return m79889j0()[i3];
    }

    /* JADX INFO: renamed from: j0 */
    private long[] m79889j0() {
        long[] jArr = this.f86521m;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    /* JADX INFO: renamed from: k0 */
    private void m79890k0(int i3, long j3) {
        m79889j0()[i3] = j3;
    }

    /* JADX INFO: renamed from: l0 */
    private void m79891l0(int i3, int i4) {
        m79890k0(i3, (m79888i0(i3) & 4294967295L) | (((long) (i4 + 1)) << 32));
    }

    /* JADX INFO: renamed from: m0 */
    private void m79892m0(int i3, int i4) {
        if (i3 == -2) {
            this.f86522n = i4;
        } else {
            m79893n0(i3, i4);
        }
        if (i4 == -2) {
            this.f86523o = i3;
        } else {
            m79891l0(i4, i3);
        }
    }

    /* JADX INFO: renamed from: n0 */
    private void m79893n0(int i3, int i4) {
        m79890k0(i3, (m79888i0(i3) & (-4294967296L)) | (((long) (i4 + 1)) & 4294967295L));
    }

    @Override // com.google.common.collect.CompactHashMap
    /* JADX INFO: renamed from: G */
    int mo79825G() {
        return this.f86522n;
    }

    @Override // com.google.common.collect.CompactHashMap
    /* JADX INFO: renamed from: H */
    int mo79826H(int i3) {
        return ((int) m79888i0(i3)) - 1;
    }

    @Override // com.google.common.collect.CompactHashMap
    /* JADX INFO: renamed from: L */
    void mo79828L(int i3) {
        super.mo79828L(i3);
        this.f86522n = -2;
        this.f86523o = -2;
    }

    @Override // com.google.common.collect.CompactHashMap
    /* JADX INFO: renamed from: M */
    void mo79829M(int i3, Object obj, Object obj2, int i4, int i5) {
        super.mo79829M(i3, obj, obj2, i4, i5);
        m79892m0(this.f86523o, i3);
        m79892m0(i3, -2);
    }

    @Override // com.google.common.collect.CompactHashMap
    /* JADX INFO: renamed from: P */
    void mo79831P(int i3, int i4) {
        int size = size() - 1;
        super.mo79831P(i3, i4);
        m79892m0(m79887g0(i3), mo79826H(i3));
        if (i3 < size) {
            m79892m0(m79887g0(size), i3);
            m79892m0(i3, mo79826H(size));
        }
        m79890k0(size, 0L);
    }

    @Override // com.google.common.collect.CompactHashMap
    /* JADX INFO: renamed from: W */
    void mo79833W(int i3) {
        super.mo79833W(i3);
        this.f86521m = Arrays.copyOf(m79889j0(), i3);
    }

    @Override // com.google.common.collect.CompactHashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (m79832Q()) {
            return;
        }
        this.f86522n = -2;
        this.f86523o = -2;
        long[] jArr = this.f86521m;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashMap
    /* JADX INFO: renamed from: r */
    void mo79835r(int i3) {
        if (this.f86524p) {
            m79892m0(m79887g0(i3), mo79826H(i3));
            m79892m0(this.f86523o, i3);
            m79892m0(i3, -2);
            m79827J();
        }
    }

    @Override // com.google.common.collect.CompactHashMap
    /* JADX INFO: renamed from: t */
    int mo79836t(int i3, int i4) {
        return i3 >= size() ? i4 : i3;
    }

    @Override // com.google.common.collect.CompactHashMap
    /* JADX INFO: renamed from: u */
    int mo79837u() {
        int iMo79837u = super.mo79837u();
        this.f86521m = new long[iMo79837u];
        return iMo79837u;
    }

    @Override // com.google.common.collect.CompactHashMap
    /* JADX INFO: renamed from: w */
    Map mo79838w() {
        Map mapMo79838w = super.mo79838w();
        this.f86521m = null;
        return mapMo79838w;
    }

    @Override // com.google.common.collect.CompactHashMap
    /* JADX INFO: renamed from: z */
    Map mo79840z(int i3) {
        return new LinkedHashMap(i3, 1.0f, this.f86524p);
    }
}
