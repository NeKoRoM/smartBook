package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class ObjectCountLinkedHashMap<K> extends ObjectCountHashMap<K> {

    /* JADX INFO: renamed from: i */
    transient long[] f87165i;

    /* JADX INFO: renamed from: j */
    private transient int f87166j;

    /* JADX INFO: renamed from: k */
    private transient int f87167k;

    ObjectCountLinkedHashMap(int i3) {
        this(i3, 1.0f);
    }

    ObjectCountLinkedHashMap(int i3, float f3) {
        super(i3, f3);
    }

    /* JADX INFO: renamed from: E */
    private int m80897E(int i3) {
        return (int) (this.f87165i[i3] >>> 32);
    }

    /* JADX INFO: renamed from: F */
    private int m80898F(int i3) {
        return (int) this.f87165i[i3];
    }

    /* JADX INFO: renamed from: G */
    private void m80899G(int i3, int i4) {
        long[] jArr = this.f87165i;
        jArr[i3] = (jArr[i3] & 4294967295L) | (((long) i4) << 32);
    }

    /* JADX INFO: renamed from: H */
    private void m80900H(int i3, int i4) {
        if (i3 == -2) {
            this.f87166j = i4;
        } else {
            m80901I(i3, i4);
        }
        if (i4 == -2) {
            this.f87167k = i3;
        } else {
            m80899G(i4, i3);
        }
    }

    /* JADX INFO: renamed from: I */
    private void m80901I(int i3, int i4) {
        long[] jArr = this.f87165i;
        jArr[i3] = (jArr[i3] & (-4294967296L)) | (((long) i4) & 4294967295L);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* JADX INFO: renamed from: a */
    public void mo80879a() {
        super.mo80879a();
        this.f87166j = -2;
        this.f87167k = -2;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* JADX INFO: renamed from: e */
    int mo80881e() {
        int i3 = this.f87166j;
        if (i3 == -2) {
            return -1;
        }
        return i3;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* JADX INFO: renamed from: n */
    void mo80887n(int i3, float f3) {
        super.mo80887n(i3, f3);
        this.f87166j = -2;
        this.f87167k = -2;
        long[] jArr = new long[i3];
        this.f87165i = jArr;
        Arrays.fill(jArr, -1L);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* JADX INFO: renamed from: o */
    void mo80888o(int i3, Object obj, int i4, int i5) {
        super.mo80888o(i3, obj, i4, i5);
        m80900H(this.f87167k, i3);
        m80900H(i3, -2);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* JADX INFO: renamed from: p */
    void mo80889p(int i3) {
        int iM80878C = m80878C() - 1;
        m80900H(m80897E(i3), m80898F(i3));
        if (i3 < iM80878C) {
            m80900H(m80897E(iM80878C), i3);
            m80900H(i3, m80898F(iM80878C));
        }
        super.mo80889p(i3);
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* JADX INFO: renamed from: s */
    int mo80890s(int i3) {
        int iM80898F = m80898F(i3);
        if (iM80898F == -2) {
            return -1;
        }
        return iM80898F;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* JADX INFO: renamed from: t */
    int mo80891t(int i3, int i4) {
        return i3 == m80878C() ? i4 : i3;
    }

    @Override // com.google.common.collect.ObjectCountHashMap
    /* JADX INFO: renamed from: y */
    void mo80895y(int i3) {
        super.mo80895y(i3);
        long[] jArr = this.f87165i;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i3);
        this.f87165i = jArrCopyOf;
        Arrays.fill(jArrCopyOf, length, i3, -1L);
    }
}
