package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class ObjectCountHashMap<K> {

    /* JADX INFO: renamed from: a */
    transient Object[] f87154a;

    /* JADX INFO: renamed from: b */
    transient int[] f87155b;

    /* JADX INFO: renamed from: c */
    transient int f87156c;

    /* JADX INFO: renamed from: d */
    transient int f87157d;

    /* JADX INFO: renamed from: e */
    private transient int[] f87158e;

    /* JADX INFO: renamed from: f */
    transient long[] f87159f;

    /* JADX INFO: renamed from: g */
    private transient float f87160g;

    /* JADX INFO: renamed from: h */
    private transient int f87161h;

    /* JADX INFO: loaded from: classes14.dex */
    class MapEntry extends Multisets.AbstractEntry<K> {

        /* JADX INFO: renamed from: b */
        final Object f87162b;

        /* JADX INFO: renamed from: c */
        int f87163c;

        MapEntry(int i3) {
            this.f87162b = ObjectCountHashMap.this.f87154a[i3];
            this.f87163c = i3;
        }

        @Override // com.google.common.collect.Multiset.Entry
        /* JADX INFO: renamed from: a */
        public Object mo80032a() {
            return this.f87162b;
        }

        /* JADX INFO: renamed from: b */
        void m80896b() {
            int i3 = this.f87163c;
            if (i3 == -1 || i3 >= ObjectCountHashMap.this.m80878C() || !Objects.m79272a(this.f87162b, ObjectCountHashMap.this.f87154a[this.f87163c])) {
                this.f87163c = ObjectCountHashMap.this.m80886m(this.f87162b);
            }
        }

        @Override // com.google.common.collect.Multiset.Entry
        public int getCount() {
            m80896b();
            int i3 = this.f87163c;
            if (i3 == -1) {
                return 0;
            }
            return ObjectCountHashMap.this.f87155b[i3];
        }
    }

    ObjectCountHashMap() {
        mo80887n(3, 1.0f);
    }

    ObjectCountHashMap(int i3) {
        this(i3, 1.0f);
    }

    ObjectCountHashMap(int i3, float f3) {
        mo80887n(i3, f3);
    }

    ObjectCountHashMap(ObjectCountHashMap objectCountHashMap) {
        mo80887n(objectCountHashMap.m80878C(), 1.0f);
        int iMo80881e = objectCountHashMap.mo80881e();
        while (iMo80881e != -1) {
            m80892u(objectCountHashMap.m80884i(iMo80881e), objectCountHashMap.m80885k(iMo80881e));
            iMo80881e = objectCountHashMap.mo80890s(iMo80881e);
        }
    }

    /* JADX INFO: renamed from: A */
    private void m80866A(int i3) {
        if (this.f87158e.length >= 1073741824) {
            this.f87161h = Integer.MAX_VALUE;
            return;
        }
        int i4 = ((int) (i3 * this.f87160g)) + 1;
        int[] iArrM80874r = m80874r(i3);
        long[] jArr = this.f87159f;
        int length = iArrM80874r.length - 1;
        for (int i5 = 0; i5 < this.f87156c; i5++) {
            int iM80870h = m80870h(jArr[i5]);
            int i6 = iM80870h & length;
            int i7 = iArrM80874r[i6];
            iArrM80874r[i6] = i5;
            jArr[i5] = (((long) iM80870h) << 32) | (((long) i7) & 4294967295L);
        }
        this.f87161h = i4;
        this.f87158e = iArrM80874r;
    }

    /* JADX INFO: renamed from: D */
    private static long m80867D(long j3, int i3) {
        return (j3 & (-4294967296L)) | (4294967295L & ((long) i3));
    }

    /* JADX INFO: renamed from: b */
    static ObjectCountHashMap m80868b() {
        return new ObjectCountHashMap();
    }

    /* JADX INFO: renamed from: c */
    static ObjectCountHashMap m80869c(int i3) {
        return new ObjectCountHashMap(i3);
    }

    /* JADX INFO: renamed from: h */
    private static int m80870h(long j3) {
        return (int) (j3 >>> 32);
    }

    /* JADX INFO: renamed from: j */
    private static int m80871j(long j3) {
        return (int) j3;
    }

    /* JADX INFO: renamed from: l */
    private int m80872l() {
        return this.f87158e.length - 1;
    }

    /* JADX INFO: renamed from: q */
    private static long[] m80873q(int i3) {
        long[] jArr = new long[i3];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    /* JADX INFO: renamed from: r */
    private static int[] m80874r(int i3) {
        int[] iArr = new int[i3];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    /* JADX INFO: renamed from: w */
    private int m80875w(Object obj, int i3) {
        int iM80872l = m80872l() & i3;
        int i4 = this.f87158e[iM80872l];
        if (i4 == -1) {
            return 0;
        }
        int i5 = -1;
        while (true) {
            if (m80870h(this.f87159f[i4]) == i3 && Objects.m79272a(obj, this.f87154a[i4])) {
                int i6 = this.f87155b[i4];
                if (i5 == -1) {
                    this.f87158e[iM80872l] = m80871j(this.f87159f[i4]);
                } else {
                    long[] jArr = this.f87159f;
                    jArr[i5] = m80867D(jArr[i5], m80871j(jArr[i4]));
                }
                mo80889p(i4);
                this.f87156c--;
                this.f87157d++;
                return i6;
            }
            int iM80871j = m80871j(this.f87159f[i4]);
            if (iM80871j == -1) {
                return 0;
            }
            i5 = i4;
            i4 = iM80871j;
        }
    }

    /* JADX INFO: renamed from: z */
    private void m80876z(int i3) {
        int length = this.f87159f.length;
        if (i3 > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length) {
                mo80895y(iMax);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    void m80877B(int i3, int i4) {
        Preconditions.m79301o(i3, this.f87156c);
        this.f87155b[i3] = i4;
    }

    /* JADX INFO: renamed from: C */
    int m80878C() {
        return this.f87156c;
    }

    /* JADX INFO: renamed from: a */
    public void mo80879a() {
        this.f87157d++;
        Arrays.fill(this.f87154a, 0, this.f87156c, (Object) null);
        Arrays.fill(this.f87155b, 0, this.f87156c, 0);
        Arrays.fill(this.f87158e, -1);
        Arrays.fill(this.f87159f, -1L);
        this.f87156c = 0;
    }

    /* JADX INFO: renamed from: d */
    void m80880d(int i3) {
        if (i3 > this.f87159f.length) {
            mo80895y(i3);
        }
        if (i3 >= this.f87161h) {
            m80866A(Math.max(2, Integer.highestOneBit(i3 - 1) << 1));
        }
    }

    /* JADX INFO: renamed from: e */
    int mo80881e() {
        return this.f87156c == 0 ? -1 : 0;
    }

    /* JADX INFO: renamed from: f */
    public int m80882f(Object obj) {
        int iM80886m = m80886m(obj);
        if (iM80886m == -1) {
            return 0;
        }
        return this.f87155b[iM80886m];
    }

    /* JADX INFO: renamed from: g */
    Multiset.Entry m80883g(int i3) {
        Preconditions.m79301o(i3, this.f87156c);
        return new MapEntry(i3);
    }

    /* JADX INFO: renamed from: i */
    Object m80884i(int i3) {
        Preconditions.m79301o(i3, this.f87156c);
        return this.f87154a[i3];
    }

    /* JADX INFO: renamed from: k */
    int m80885k(int i3) {
        Preconditions.m79301o(i3, this.f87156c);
        return this.f87155b[i3];
    }

    /* JADX INFO: renamed from: m */
    int m80886m(Object obj) {
        int iM80159d = Hashing.m80159d(obj);
        int iM80871j = this.f87158e[m80872l() & iM80159d];
        while (iM80871j != -1) {
            long j3 = this.f87159f[iM80871j];
            if (m80870h(j3) == iM80159d && Objects.m79272a(obj, this.f87154a[iM80871j])) {
                return iM80871j;
            }
            iM80871j = m80871j(j3);
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    void mo80887n(int i3, float f3) {
        Preconditions.m79291e(i3 >= 0, "Initial capacity must be non-negative");
        Preconditions.m79291e(f3 > 0.0f, "Illegal load factor");
        int iM80156a = Hashing.m80156a(i3, f3);
        this.f87158e = m80874r(iM80156a);
        this.f87160g = f3;
        this.f87154a = new Object[i3];
        this.f87155b = new int[i3];
        this.f87159f = m80873q(i3);
        this.f87161h = Math.max(1, (int) (iM80156a * f3));
    }

    /* JADX INFO: renamed from: o */
    void mo80888o(int i3, Object obj, int i4, int i5) {
        this.f87159f[i3] = (((long) i5) << 32) | 4294967295L;
        this.f87154a[i3] = obj;
        this.f87155b[i3] = i4;
    }

    /* JADX INFO: renamed from: p */
    void mo80889p(int i3) {
        int iM80878C = m80878C() - 1;
        if (i3 >= iM80878C) {
            this.f87154a[i3] = null;
            this.f87155b[i3] = 0;
            this.f87159f[i3] = -1;
            return;
        }
        Object[] objArr = this.f87154a;
        objArr[i3] = objArr[iM80878C];
        int[] iArr = this.f87155b;
        iArr[i3] = iArr[iM80878C];
        objArr[iM80878C] = null;
        iArr[iM80878C] = 0;
        long[] jArr = this.f87159f;
        long j3 = jArr[iM80878C];
        jArr[i3] = j3;
        jArr[iM80878C] = -1;
        int iM80870h = m80870h(j3) & m80872l();
        int[] iArr2 = this.f87158e;
        int i4 = iArr2[iM80870h];
        if (i4 == iM80878C) {
            iArr2[iM80870h] = i3;
            return;
        }
        while (true) {
            long j4 = this.f87159f[i4];
            int iM80871j = m80871j(j4);
            if (iM80871j == iM80878C) {
                this.f87159f[i4] = m80867D(j4, i3);
                return;
            }
            i4 = iM80871j;
        }
    }

    /* JADX INFO: renamed from: s */
    int mo80890s(int i3) {
        int i4 = i3 + 1;
        if (i4 < this.f87156c) {
            return i4;
        }
        return -1;
    }

    /* JADX INFO: renamed from: t */
    int mo80891t(int i3, int i4) {
        return i3 - 1;
    }

    /* JADX INFO: renamed from: u */
    public int m80892u(Object obj, int i3) {
        CollectPreconditions.m79770d(i3, "count");
        long[] jArr = this.f87159f;
        Object[] objArr = this.f87154a;
        int[] iArr = this.f87155b;
        int iM80159d = Hashing.m80159d(obj);
        int iM80872l = m80872l() & iM80159d;
        int i4 = this.f87156c;
        int[] iArr2 = this.f87158e;
        int i5 = iArr2[iM80872l];
        if (i5 == -1) {
            iArr2[iM80872l] = i4;
        } else {
            while (true) {
                long j3 = jArr[i5];
                if (m80870h(j3) == iM80159d && Objects.m79272a(obj, objArr[i5])) {
                    int i6 = iArr[i5];
                    iArr[i5] = i3;
                    return i6;
                }
                int iM80871j = m80871j(j3);
                if (iM80871j == -1) {
                    jArr[i5] = m80867D(j3, i4);
                    break;
                }
                i5 = iM80871j;
            }
        }
        if (i4 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i7 = i4 + 1;
        m80876z(i7);
        mo80888o(i4, obj, i3, iM80159d);
        this.f87156c = i7;
        if (i4 >= this.f87161h) {
            m80866A(this.f87158e.length * 2);
        }
        this.f87157d++;
        return 0;
    }

    /* JADX INFO: renamed from: v */
    public int m80893v(Object obj) {
        return m80875w(obj, Hashing.m80159d(obj));
    }

    /* JADX INFO: renamed from: x */
    int m80894x(int i3) {
        return m80875w(this.f87154a[i3], m80870h(this.f87159f[i3]));
    }

    /* JADX INFO: renamed from: y */
    void mo80895y(int i3) {
        this.f87154a = Arrays.copyOf(this.f87154a, i3);
        this.f87155b = Arrays.copyOf(this.f87155b, i3);
        long[] jArr = this.f87159f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i3);
        if (i3 > length) {
            Arrays.fill(jArrCopyOf, length, i3, -1L);
        }
        this.f87159f = jArrCopyOf;
    }
}
