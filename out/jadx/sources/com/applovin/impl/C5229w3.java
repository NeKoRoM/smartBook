package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.w3 */
/* JADX INFO: loaded from: classes7.dex */
class C5229w3 extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: a */
    private transient int[] f59948a;

    /* JADX INFO: renamed from: b */
    transient long[] f59949b;

    /* JADX INFO: renamed from: c */
    transient Object[] f59950c;

    /* JADX INFO: renamed from: d */
    transient Object[] f59951d;

    /* JADX INFO: renamed from: f */
    transient float f59952f;

    /* JADX INFO: renamed from: g */
    transient int f59953g;

    /* JADX INFO: renamed from: h */
    private transient int f59954h;

    /* JADX INFO: renamed from: i */
    private transient int f59955i;

    /* JADX INFO: renamed from: j */
    private transient Set f59956j;

    /* JADX INFO: renamed from: k */
    private transient Set f59957k;

    /* JADX INFO: renamed from: l */
    private transient Collection f59958l;

    /* JADX INFO: renamed from: com.applovin.impl.w3$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a extends e {
        a() {
            super(C5229w3.this, null);
        }

        @Override // com.applovin.impl.C5229w3.e
        /* JADX INFO: renamed from: a */
        Object mo53329a(int i3) {
            return C5229w3.this.f59950c[i3];
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.w3$b */
    /* JADX INFO: loaded from: classes5.dex */
    class b extends e {
        b() {
            super(C5229w3.this, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.applovin.impl.C5229w3.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry mo53329a(int i3) {
            return C5229w3.this.new g(i3);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.w3$c */
    class c extends e {
        c() {
            super(C5229w3.this, null);
        }

        @Override // com.applovin.impl.C5229w3.e
        /* JADX INFO: renamed from: a */
        Object mo53329a(int i3) {
            return C5229w3.this.f59951d[i3];
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.w3$d */
    /* JADX INFO: loaded from: classes9.dex */
    class d extends AbstractSet {
        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C5229w3.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iM53303a = C5229w3.this.m53303a(entry.getKey());
            return iM53303a != -1 && Objects.equal(C5229w3.this.f59951d[iM53303a], entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C5229w3.this.m53324e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iM53303a = C5229w3.this.m53303a(entry.getKey());
            if (iM53303a == -1 || !Objects.equal(C5229w3.this.f59951d[iM53303a], entry.getValue())) {
                return false;
            }
            C5229w3.this.m53311f(iM53303a);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C5229w3.this.f59955i;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.w3$e */
    /* JADX INFO: loaded from: classes8.dex */
    private abstract class e implements Iterator {

        /* JADX INFO: renamed from: a */
        int f59963a;

        /* JADX INFO: renamed from: b */
        int f59964b;

        /* JADX INFO: renamed from: c */
        int f59965c;

        private e() {
            this.f59963a = C5229w3.this.f59953g;
            this.f59964b = C5229w3.this.m53325f();
            this.f59965c = -1;
        }

        /* synthetic */ e(C5229w3 c5229w3, a aVar) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private void m53331a() {
            if (C5229w3.this.f59953g != this.f59963a) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX INFO: renamed from: a */
        abstract Object mo53329a(int i3);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f59964b >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            m53331a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i3 = this.f59964b;
            this.f59965c = i3;
            Object objMo53329a = mo53329a(i3);
            this.f59964b = C5229w3.this.m53319b(this.f59964b);
            return objMo53329a;
        }

        @Override // java.util.Iterator
        public void remove() {
            m53331a();
            AbstractC4819p3.m50634a(this.f59965c >= 0);
            this.f59963a++;
            C5229w3.this.m53311f(this.f59965c);
            this.f59964b = C5229w3.this.m53315a(this.f59964b, this.f59965c);
            this.f59965c = -1;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.w3$f */
    /* JADX INFO: loaded from: classes2.dex */
    class f extends AbstractSet {
        f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C5229w3.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C5229w3.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C5229w3.this.m53327h();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iM53303a = C5229w3.this.m53303a(obj);
            if (iM53303a == -1) {
                return false;
            }
            C5229w3.this.m53311f(iM53303a);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C5229w3.this.f59955i;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.w3$g */
    /* JADX INFO: loaded from: classes3.dex */
    final class g extends AbstractC4382g {

        /* JADX INFO: renamed from: a */
        private final Object f59968a;

        /* JADX INFO: renamed from: b */
        private int f59969b;

        g(int i3) {
            this.f59968a = C5229w3.this.f59950c[i3];
            this.f59969b = i3;
        }

        /* JADX INFO: renamed from: a */
        private void m53332a() {
            int i3 = this.f59969b;
            if (i3 == -1 || i3 >= C5229w3.this.size() || !Objects.equal(this.f59968a, C5229w3.this.f59950c[this.f59969b])) {
                this.f59969b = C5229w3.this.m53303a(this.f59968a);
            }
        }

        @Override // com.applovin.impl.AbstractC4382g, java.util.Map.Entry
        public Object getKey() {
            return this.f59968a;
        }

        @Override // com.applovin.impl.AbstractC4382g, java.util.Map.Entry
        public Object getValue() {
            m53332a();
            int i3 = this.f59969b;
            if (i3 == -1) {
                return null;
            }
            return C5229w3.this.f59951d[i3];
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            m53332a();
            int i3 = this.f59969b;
            if (i3 == -1) {
                C5229w3.this.put(this.f59968a, obj);
                return null;
            }
            Object[] objArr = C5229w3.this.f59951d;
            Object obj2 = objArr[i3];
            objArr[i3] = obj;
            return obj2;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.w3$h */
    /* JADX INFO: loaded from: classes4.dex */
    class h extends AbstractCollection {
        h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C5229w3.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C5229w3.this.m53328i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C5229w3.this.f59955i;
        }
    }

    C5229w3() {
        m53317a(3, 1.0f);
    }

    /* JADX INFO: renamed from: a */
    private static int m53300a(long j3) {
        return (int) (j3 >>> 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m53303a(Object obj) {
        int iM48964a = AbstractC4503ja.m48964a(obj);
        int iM53308b = this.f59948a[m53312g() & iM48964a];
        while (iM53308b != -1) {
            long j3 = this.f59949b[iM53308b];
            if (m53300a(j3) == iM48964a && Objects.equal(obj, this.f59950c[iM53308b])) {
                return iM53308b;
            }
            iM53308b = m53308b(j3);
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    private static long m53304a(long j3, int i3) {
        return (j3 & (-4294967296L)) | (((long) i3) & 4294967295L);
    }

    /* JADX INFO: renamed from: a */
    public static C5229w3 m53305a() {
        return new C5229w3();
    }

    /* JADX INFO: renamed from: a */
    private Object m53307a(Object obj, int i3) {
        int iM53312g = m53312g() & i3;
        int i4 = this.f59948a[iM53312g];
        if (i4 == -1) {
            return null;
        }
        int i5 = -1;
        while (true) {
            if (m53300a(this.f59949b[i4]) == i3 && Objects.equal(obj, this.f59950c[i4])) {
                Object obj2 = this.f59951d[i4];
                if (i5 == -1) {
                    this.f59948a[iM53312g] = m53308b(this.f59949b[i4]);
                } else {
                    long[] jArr = this.f59949b;
                    jArr[i5] = m53304a(jArr[i5], m53308b(jArr[i4]));
                }
                m53322c(i4);
                this.f59955i--;
                this.f59953g++;
                return obj2;
            }
            int iM53308b = m53308b(this.f59949b[i4]);
            if (iM53308b == -1) {
                return null;
            }
            i5 = i4;
            i4 = iM53308b;
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m53308b(long j3) {
        return (int) j3;
    }

    /* JADX INFO: renamed from: d */
    private static long[] m53309d(int i3) {
        long[] jArr = new long[i3];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    /* JADX INFO: renamed from: e */
    private static int[] m53310e(int i3) {
        int[] iArr = new int[i3];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public Object m53311f(int i3) {
        return m53307a(this.f59950c[i3], m53300a(this.f59949b[i3]));
    }

    /* JADX INFO: renamed from: g */
    private int m53312g() {
        return this.f59948a.length - 1;
    }

    /* JADX INFO: renamed from: h */
    private void m53313h(int i3) {
        int length = this.f59949b.length;
        if (i3 > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length) {
                m53326g(iMax);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m53314i(int i3) {
        if (this.f59948a.length >= 1073741824) {
            this.f59954h = Integer.MAX_VALUE;
            return;
        }
        int i4 = ((int) (i3 * this.f59952f)) + 1;
        int[] iArrM53310e = m53310e(i3);
        long[] jArr = this.f59949b;
        int length = iArrM53310e.length - 1;
        for (int i5 = 0; i5 < this.f59955i; i5++) {
            int iM53300a = m53300a(jArr[i5]);
            int i6 = iM53300a & length;
            int i7 = iArrM53310e[i6];
            iArrM53310e[i6] = i5;
            jArr[i5] = (((long) iM53300a) << 32) | (((long) i7) & 4294967295L);
        }
        this.f59954h = i4;
        this.f59948a = iArrM53310e;
    }

    /* JADX INFO: renamed from: a */
    int m53315a(int i3, int i4) {
        return i3 - 1;
    }

    /* JADX INFO: renamed from: a */
    void m53316a(int i3) {
    }

    /* JADX INFO: renamed from: a */
    void m53317a(int i3, float f3) {
        Preconditions.checkArgument(i3 >= 0, "Initial capacity must be non-negative");
        Preconditions.checkArgument(f3 > 0.0f, "Illegal load factor");
        int iM48963a = AbstractC4503ja.m48963a(i3, f3);
        this.f59948a = m53310e(iM48963a);
        this.f59952f = f3;
        this.f59950c = new Object[i3];
        this.f59951d = new Object[i3];
        this.f59949b = m53309d(i3);
        this.f59954h = Math.max(1, (int) (iM48963a * f3));
    }

    /* JADX INFO: renamed from: a */
    void m53318a(int i3, Object obj, Object obj2, int i4) {
        this.f59949b[i3] = (((long) i4) << 32) | 4294967295L;
        this.f59950c[i3] = obj;
        this.f59951d[i3] = obj2;
    }

    /* JADX INFO: renamed from: b */
    int m53319b(int i3) {
        int i4 = i3 + 1;
        if (i4 < this.f59955i) {
            return i4;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    Set m53320b() {
        return new d();
    }

    /* JADX INFO: renamed from: c */
    Set m53321c() {
        return new f();
    }

    /* JADX INFO: renamed from: c */
    void m53322c(int i3) {
        int size = size() - 1;
        if (i3 >= size) {
            this.f59950c[i3] = null;
            this.f59951d[i3] = null;
            this.f59949b[i3] = -1;
            return;
        }
        Object[] objArr = this.f59950c;
        objArr[i3] = objArr[size];
        Object[] objArr2 = this.f59951d;
        objArr2[i3] = objArr2[size];
        objArr[size] = null;
        objArr2[size] = null;
        long[] jArr = this.f59949b;
        long j3 = jArr[size];
        jArr[i3] = j3;
        jArr[size] = -1;
        int iM53300a = m53300a(j3) & m53312g();
        int[] iArr = this.f59948a;
        int i4 = iArr[iM53300a];
        if (i4 == size) {
            iArr[iM53300a] = i3;
            return;
        }
        while (true) {
            long j4 = this.f59949b[i4];
            int iM53308b = m53308b(j4);
            if (iM53308b == size) {
                this.f59949b[i4] = m53304a(j4, i3);
                return;
            }
            i4 = iM53308b;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f59953g++;
        Arrays.fill(this.f59950c, 0, this.f59955i, (Object) null);
        Arrays.fill(this.f59951d, 0, this.f59955i, (Object) null);
        Arrays.fill(this.f59948a, -1);
        Arrays.fill(this.f59949b, -1L);
        this.f59955i = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m53303a(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        for (int i3 = 0; i3 < this.f59955i; i3++) {
            if (Objects.equal(obj, this.f59951d[i3])) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    Collection m53323d() {
        return new h();
    }

    /* JADX INFO: renamed from: e */
    Iterator m53324e() {
        return new b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f59957k;
        if (set != null) {
            return set;
        }
        Set setM53320b = m53320b();
        this.f59957k = setM53320b;
        return setM53320b;
    }

    /* JADX INFO: renamed from: f */
    int m53325f() {
        return isEmpty() ? -1 : 0;
    }

    /* JADX INFO: renamed from: g */
    void m53326g(int i3) {
        this.f59950c = Arrays.copyOf(this.f59950c, i3);
        this.f59951d = Arrays.copyOf(this.f59951d, i3);
        long[] jArr = this.f59949b;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i3);
        if (i3 > length) {
            Arrays.fill(jArrCopyOf, length, i3, -1L);
        }
        this.f59949b = jArrCopyOf;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        int iM53303a = m53303a(obj);
        m53316a(iM53303a);
        if (iM53303a == -1) {
            return null;
        }
        return this.f59951d[iM53303a];
    }

    /* JADX INFO: renamed from: h */
    Iterator m53327h() {
        return new a();
    }

    /* JADX INFO: renamed from: i */
    Iterator m53328i() {
        return new c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.f59955i == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f59956j;
        if (set != null) {
            return set;
        }
        Set setM53321c = m53321c();
        this.f59956j = setM53321c;
        return setM53321c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        long[] jArr = this.f59949b;
        Object[] objArr = this.f59950c;
        Object[] objArr2 = this.f59951d;
        int iM48964a = AbstractC4503ja.m48964a(obj);
        int iM53312g = m53312g() & iM48964a;
        int i3 = this.f59955i;
        int[] iArr = this.f59948a;
        int i4 = iArr[iM53312g];
        if (i4 == -1) {
            iArr[iM53312g] = i3;
        } else {
            while (true) {
                long j3 = jArr[i4];
                if (m53300a(j3) == iM48964a && Objects.equal(obj, objArr[i4])) {
                    Object obj3 = objArr2[i4];
                    objArr2[i4] = obj2;
                    m53316a(i4);
                    return obj3;
                }
                int iM53308b = m53308b(j3);
                if (iM53308b == -1) {
                    jArr[i4] = m53304a(j3, i3);
                    break;
                }
                i4 = iM53308b;
            }
        }
        if (i3 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i5 = i3 + 1;
        m53313h(i5);
        m53318a(i3, obj, obj2, iM48964a);
        this.f59955i = i5;
        if (i3 >= this.f59954h) {
            m53314i(this.f59948a.length * 2);
        }
        this.f59953g++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        return m53307a(obj, AbstractC4503ja.m48964a(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f59955i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.f59958l;
        if (collection != null) {
            return collection;
        }
        Collection collectionM53323d = m53323d();
        this.f59958l = collectionM53323d;
        return collectionM53323d;
    }
}
