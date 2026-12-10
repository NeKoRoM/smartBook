package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: l */
    private static final Object f86489l = new Object();

    /* JADX INFO: renamed from: b */
    private transient Object f86490b;

    /* JADX INFO: renamed from: c */
    transient int[] f86491c;

    /* JADX INFO: renamed from: d */
    transient Object[] f86492d;

    /* JADX INFO: renamed from: f */
    transient Object[] f86493f;

    /* JADX INFO: renamed from: g */
    private transient int f86494g;

    /* JADX INFO: renamed from: h */
    private transient int f86495h;

    /* JADX INFO: renamed from: i */
    private transient Set f86496i;

    /* JADX INFO: renamed from: j */
    private transient Set f86497j;

    /* JADX INFO: renamed from: k */
    private transient Collection f86498k;

    /* JADX INFO: loaded from: classes6.dex */
    class EntrySetView extends AbstractSet<Map.Entry<K, V>> {
        EntrySetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map mapM79823D = CompactHashMap.this.m79823D();
            if (mapM79823D != null) {
                return mapM79823D.entrySet().contains(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iM79793K = CompactHashMap.this.m79793K(entry.getKey());
            return iM79793K != -1 && Objects.m79272a(CompactHashMap.this.m79810d0(iM79793K), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return CompactHashMap.this.m79824F();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map mapM79823D = CompactHashMap.this.m79823D();
            if (mapM79823D != null) {
                return mapM79823D.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (CompactHashMap.this.m79832Q()) {
                return false;
            }
            int iM79792I = CompactHashMap.this.m79792I();
            int iM79881f = CompactHashing.m79881f(entry.getKey(), entry.getValue(), iM79792I, CompactHashMap.this.m79798U(), CompactHashMap.this.m79796S(), CompactHashMap.this.m79797T(), CompactHashMap.this.m79799V());
            if (iM79881f == -1) {
                return false;
            }
            CompactHashMap.this.mo79831P(iM79881f, iM79792I);
            CompactHashMap.m79811f(CompactHashMap.this);
            CompactHashMap.this.m79827J();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private abstract class Itr<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        int f86503b;

        /* JADX INFO: renamed from: c */
        int f86504c;

        /* JADX INFO: renamed from: d */
        int f86505d;

        private Itr() {
            this.f86503b = CompactHashMap.this.f86494g;
            this.f86504c = CompactHashMap.this.mo79825G();
            this.f86505d = -1;
        }

        /* JADX INFO: renamed from: a */
        private void m79843a() {
            if (CompactHashMap.this.f86494g != this.f86503b) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX INFO: renamed from: b */
        abstract Object mo79841b(int i3);

        /* JADX INFO: renamed from: c */
        void m79844c() {
            this.f86503b += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f86504c >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            m79843a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i3 = this.f86504c;
            this.f86505d = i3;
            Object objMo79841b = mo79841b(i3);
            this.f86504c = CompactHashMap.this.mo79826H(this.f86504c);
            return objMo79841b;
        }

        @Override // java.util.Iterator
        public void remove() {
            m79843a();
            CollectPreconditions.m79771e(this.f86505d >= 0);
            m79844c();
            CompactHashMap compactHashMap = CompactHashMap.this;
            compactHashMap.remove(compactHashMap.m79794N(this.f86505d));
            this.f86504c = CompactHashMap.this.mo79836t(this.f86504c, this.f86505d);
            this.f86505d = -1;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    class KeySetView extends AbstractSet<K> {
        KeySetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return CompactHashMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return CompactHashMap.this.m79830O();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map mapM79823D = CompactHashMap.this.m79823D();
            if (mapM79823D != null) {
                return mapM79823D.keySet().remove(obj);
            }
            return CompactHashMap.this.m79795R(obj) != CompactHashMap.f86489l;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    final class MapEntry extends AbstractMapEntry<K, V> {

        /* JADX INFO: renamed from: b */
        private final Object f86508b;

        /* JADX INFO: renamed from: c */
        private int f86509c;

        MapEntry(int i3) {
            this.f86508b = CompactHashMap.this.m79794N(i3);
            this.f86509c = i3;
        }

        /* JADX INFO: renamed from: a */
        private void m79845a() {
            int i3 = this.f86509c;
            if (i3 == -1 || i3 >= CompactHashMap.this.size() || !Objects.m79272a(this.f86508b, CompactHashMap.this.m79794N(this.f86509c))) {
                this.f86509c = CompactHashMap.this.m79793K(this.f86508b);
            }
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getKey() {
            return this.f86508b;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getValue() {
            Map mapM79823D = CompactHashMap.this.m79823D();
            if (mapM79823D != null) {
                return NullnessCasts.m80854a(mapM79823D.get(this.f86508b));
            }
            m79845a();
            int i3 = this.f86509c;
            return i3 == -1 ? NullnessCasts.m80855b() : CompactHashMap.this.m79810d0(i3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object setValue(Object obj) {
            Map mapM79823D = CompactHashMap.this.m79823D();
            if (mapM79823D != 0) {
                return NullnessCasts.m80854a(mapM79823D.put(this.f86508b, obj));
            }
            m79845a();
            int i3 = this.f86509c;
            if (i3 == -1) {
                CompactHashMap.this.put(this.f86508b, obj);
                return NullnessCasts.m80855b();
            }
            Object objM79810d0 = CompactHashMap.this.m79810d0(i3);
            CompactHashMap.this.m79808c0(this.f86509c, obj);
            return objM79810d0;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    class ValuesView extends AbstractCollection<V> {
        ValuesView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return CompactHashMap.this.m79834e0();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    CompactHashMap() {
        mo79828L(3);
    }

    CompactHashMap(int i3) {
        mo79828L(i3);
    }

    /* JADX INFO: renamed from: C */
    public static CompactHashMap m79790C(int i3) {
        return new CompactHashMap(i3);
    }

    /* JADX INFO: renamed from: E */
    private int m79791E(int i3) {
        return m79796S()[i3];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public int m79792I() {
        return (1 << (this.f86494g & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public int m79793K(Object obj) {
        if (m79832Q()) {
            return -1;
        }
        int iM80159d = Hashing.m80159d(obj);
        int iM79792I = m79792I();
        int iM79883h = CompactHashing.m79883h(m79798U(), iM80159d & iM79792I);
        if (iM79883h == 0) {
            return -1;
        }
        int iM79877b = CompactHashing.m79877b(iM80159d, iM79792I);
        do {
            int i3 = iM79883h - 1;
            int iM79791E = m79791E(i3);
            if (CompactHashing.m79877b(iM79791E, iM79792I) == iM79877b && Objects.m79272a(obj, m79794N(i3))) {
                return i3;
            }
            iM79883h = CompactHashing.m79878c(iM79791E, iM79792I);
        } while (iM79883h != 0);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public Object m79794N(int i3) {
        return m79797T()[i3];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public Object m79795R(Object obj) {
        if (m79832Q()) {
            return f86489l;
        }
        int iM79792I = m79792I();
        int iM79881f = CompactHashing.m79881f(obj, null, iM79792I, m79798U(), m79796S(), m79797T(), null);
        if (iM79881f == -1) {
            return f86489l;
        }
        Object objM79810d0 = m79810d0(iM79881f);
        mo79831P(iM79881f, iM79792I);
        this.f86495h--;
        m79827J();
        return objM79810d0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public int[] m79796S() {
        int[] iArr = this.f86491c;
        java.util.Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public Object[] m79797T() {
        Object[] objArr = this.f86492d;
        java.util.Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public Object m79798U() {
        Object obj = this.f86490b;
        java.util.Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public Object[] m79799V() {
        Object[] objArr = this.f86493f;
        java.util.Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: renamed from: X */
    private void m79800X(int i3) {
        int iMin;
        int length = m79796S().length;
        if (i3 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        mo79833W(iMin);
    }

    /* JADX INFO: renamed from: Y */
    private int m79801Y(int i3, int i4, int i5, int i6) {
        Object objM79876a = CompactHashing.m79876a(i4);
        int i7 = i4 - 1;
        if (i6 != 0) {
            CompactHashing.m79884i(objM79876a, i5 & i7, i6 + 1);
        }
        Object objM79798U = m79798U();
        int[] iArrM79796S = m79796S();
        for (int i8 = 0; i8 <= i3; i8++) {
            int iM79883h = CompactHashing.m79883h(objM79798U, i8);
            while (iM79883h != 0) {
                int i9 = iM79883h - 1;
                int i10 = iArrM79796S[i9];
                int iM79877b = CompactHashing.m79877b(i10, i3) | i8;
                int i11 = iM79877b & i7;
                int iM79883h2 = CompactHashing.m79883h(objM79876a, i11);
                CompactHashing.m79884i(objM79876a, i11, iM79883h);
                iArrM79796S[i9] = CompactHashing.m79879d(iM79877b, iM79883h2, i7);
                iM79883h = CompactHashing.m79878c(i10, i3);
            }
        }
        this.f86490b = objM79876a;
        m79804a0(i7);
        return i7;
    }

    /* JADX INFO: renamed from: Z */
    private void m79802Z(int i3, int i4) {
        m79796S()[i3] = i4;
    }

    /* JADX INFO: renamed from: a0 */
    private void m79804a0(int i3) {
        this.f86494g = CompactHashing.m79879d(this.f86494g, 32 - Integer.numberOfLeadingZeros(i3), 31);
    }

    /* JADX INFO: renamed from: b0 */
    private void m79806b0(int i3, Object obj) {
        m79797T()[i3] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public void m79808c0(int i3, Object obj) {
        m79799V()[i3] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public Object m79810d0(int i3) {
        return m79799V()[i3];
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ int m79811f(CompactHashMap compactHashMap) {
        int i3 = compactHashMap.f86495h;
        compactHashMap.f86495h = i3 - 1;
        return i3;
    }

    /* JADX INFO: renamed from: x */
    public static CompactHashMap m79820x() {
        return new CompactHashMap();
    }

    /* JADX INFO: renamed from: A */
    Set m79821A() {
        return new KeySetView();
    }

    /* JADX INFO: renamed from: B */
    Collection m79822B() {
        return new ValuesView();
    }

    /* JADX INFO: renamed from: D */
    Map m79823D() {
        Object obj = this.f86490b;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    Iterator m79824F() {
        Map mapM79823D = m79823D();
        return mapM79823D != null ? mapM79823D.entrySet().iterator() : new CompactHashMap<K, V>.Itr<Map.Entry<K, V>>() { // from class: com.google.common.collect.CompactHashMap.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.CompactHashMap.Itr
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry mo79841b(int i3) {
                return new MapEntry(i3);
            }
        };
    }

    /* JADX INFO: renamed from: G */
    int mo79825G() {
        return isEmpty() ? -1 : 0;
    }

    /* JADX INFO: renamed from: H */
    int mo79826H(int i3) {
        int i4 = i3 + 1;
        if (i4 < this.f86495h) {
            return i4;
        }
        return -1;
    }

    /* JADX INFO: renamed from: J */
    void m79827J() {
        this.f86494g += 32;
    }

    /* JADX INFO: renamed from: L */
    void mo79828L(int i3) {
        Preconditions.m79291e(i3 >= 0, "Expected size must be >= 0");
        this.f86494g = Ints.m81712f(i3, 1, 1073741823);
    }

    /* JADX INFO: renamed from: M */
    void mo79829M(int i3, Object obj, Object obj2, int i4, int i5) {
        m79802Z(i3, CompactHashing.m79879d(i4, 0, i5));
        m79806b0(i3, obj);
        m79808c0(i3, obj2);
    }

    /* JADX INFO: renamed from: O */
    Iterator m79830O() {
        Map mapM79823D = m79823D();
        return mapM79823D != null ? mapM79823D.keySet().iterator() : new CompactHashMap<K, V>.Itr<K>() { // from class: com.google.common.collect.CompactHashMap.1
            @Override // com.google.common.collect.CompactHashMap.Itr
            /* JADX INFO: renamed from: b */
            Object mo79841b(int i3) {
                return CompactHashMap.this.m79794N(i3);
            }
        };
    }

    /* JADX INFO: renamed from: P */
    void mo79831P(int i3, int i4) {
        Object objM79798U = m79798U();
        int[] iArrM79796S = m79796S();
        Object[] objArrM79797T = m79797T();
        Object[] objArrM79799V = m79799V();
        int size = size();
        int i5 = size - 1;
        if (i3 >= i5) {
            objArrM79797T[i3] = null;
            objArrM79799V[i3] = null;
            iArrM79796S[i3] = 0;
            return;
        }
        Object obj = objArrM79797T[i5];
        objArrM79797T[i3] = obj;
        objArrM79799V[i3] = objArrM79799V[i5];
        objArrM79797T[i5] = null;
        objArrM79799V[i5] = null;
        iArrM79796S[i3] = iArrM79796S[i5];
        iArrM79796S[i5] = 0;
        int iM80159d = Hashing.m80159d(obj) & i4;
        int iM79883h = CompactHashing.m79883h(objM79798U, iM80159d);
        if (iM79883h == size) {
            CompactHashing.m79884i(objM79798U, iM80159d, i3 + 1);
            return;
        }
        while (true) {
            int i6 = iM79883h - 1;
            int i7 = iArrM79796S[i6];
            int iM79878c = CompactHashing.m79878c(i7, i4);
            if (iM79878c == size) {
                iArrM79796S[i6] = CompactHashing.m79879d(i7, i3 + 1, i4);
                return;
            }
            iM79883h = iM79878c;
        }
    }

    /* JADX INFO: renamed from: Q */
    boolean m79832Q() {
        return this.f86490b == null;
    }

    /* JADX INFO: renamed from: W */
    void mo79833W(int i3) {
        this.f86491c = Arrays.copyOf(m79796S(), i3);
        this.f86492d = Arrays.copyOf(m79797T(), i3);
        this.f86493f = Arrays.copyOf(m79799V(), i3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (m79832Q()) {
            return;
        }
        m79827J();
        Map mapM79823D = m79823D();
        if (mapM79823D != null) {
            this.f86494g = Ints.m81712f(size(), 3, 1073741823);
            mapM79823D.clear();
            this.f86490b = null;
            this.f86495h = 0;
            return;
        }
        Arrays.fill(m79797T(), 0, this.f86495h, (Object) null);
        Arrays.fill(m79799V(), 0, this.f86495h, (Object) null);
        CompactHashing.m79882g(m79798U());
        Arrays.fill(m79796S(), 0, this.f86495h, 0);
        this.f86495h = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map mapM79823D = m79823D();
        if (mapM79823D != null) {
            return mapM79823D.containsKey(obj);
        }
        return m79793K(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map mapM79823D = m79823D();
        if (mapM79823D != null) {
            return mapM79823D.containsValue(obj);
        }
        for (int i3 = 0; i3 < this.f86495h; i3++) {
            if (Objects.m79272a(obj, m79810d0(i3))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e0 */
    Iterator m79834e0() {
        Map mapM79823D = m79823D();
        return mapM79823D != null ? mapM79823D.values().iterator() : new CompactHashMap<K, V>.Itr<V>() { // from class: com.google.common.collect.CompactHashMap.3
            @Override // com.google.common.collect.CompactHashMap.Itr
            /* JADX INFO: renamed from: b */
            Object mo79841b(int i3) {
                return CompactHashMap.this.m79810d0(i3);
            }
        };
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f86497j;
        if (set != null) {
            return set;
        }
        Set setM79839y = m79839y();
        this.f86497j = setM79839y;
        return setM79839y;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Map mapM79823D = m79823D();
        if (mapM79823D != null) {
            return mapM79823D.get(obj);
        }
        int iM79793K = m79793K(obj);
        if (iM79793K == -1) {
            return null;
        }
        mo79835r(iM79793K);
        return m79810d0(iM79793K);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f86496i;
        if (set != null) {
            return set;
        }
        Set setM79821A = m79821A();
        this.f86496i = setM79821A;
        return setM79821A;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        int iM79801Y;
        int i3;
        if (m79832Q()) {
            mo79837u();
        }
        Map mapM79823D = m79823D();
        if (mapM79823D != null) {
            return mapM79823D.put(obj, obj2);
        }
        int[] iArrM79796S = m79796S();
        Object[] objArrM79797T = m79797T();
        Object[] objArrM79799V = m79799V();
        int i4 = this.f86495h;
        int i5 = i4 + 1;
        int iM80159d = Hashing.m80159d(obj);
        int iM79792I = m79792I();
        int i6 = iM80159d & iM79792I;
        int iM79883h = CompactHashing.m79883h(m79798U(), i6);
        if (iM79883h != 0) {
            int iM79877b = CompactHashing.m79877b(iM80159d, iM79792I);
            int i7 = 0;
            while (true) {
                int i8 = iM79883h - 1;
                int i9 = iArrM79796S[i8];
                if (CompactHashing.m79877b(i9, iM79792I) == iM79877b && Objects.m79272a(obj, objArrM79797T[i8])) {
                    Object obj3 = objArrM79799V[i8];
                    objArrM79799V[i8] = obj2;
                    mo79835r(i8);
                    return obj3;
                }
                int iM79878c = CompactHashing.m79878c(i9, iM79792I);
                i7++;
                if (iM79878c != 0) {
                    iM79883h = iM79878c;
                } else {
                    if (i7 >= 9) {
                        return mo79838w().put(obj, obj2);
                    }
                    if (i5 > iM79792I) {
                        iM79801Y = m79801Y(iM79792I, CompactHashing.m79880e(iM79792I), iM80159d, i4);
                        i3 = iM79801Y;
                    } else {
                        iArrM79796S[i8] = CompactHashing.m79879d(i9, i5, iM79792I);
                        i3 = iM79792I;
                    }
                }
            }
        } else if (i5 > iM79792I) {
            iM79801Y = m79801Y(iM79792I, CompactHashing.m79880e(iM79792I), iM80159d, i4);
            i3 = iM79801Y;
        } else {
            CompactHashing.m79884i(m79798U(), i6, i5);
            i3 = iM79792I;
        }
        m79800X(i5);
        mo79829M(i4, obj, obj2, iM80159d, i3);
        this.f86495h = i5;
        m79827J();
        return null;
    }

    /* JADX INFO: renamed from: r */
    void mo79835r(int i3) {
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        Map mapM79823D = m79823D();
        if (mapM79823D != null) {
            return mapM79823D.remove(obj);
        }
        Object objM79795R = m79795R(obj);
        if (objM79795R == f86489l) {
            return null;
        }
        return objM79795R;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map mapM79823D = m79823D();
        return mapM79823D != null ? mapM79823D.size() : this.f86495h;
    }

    /* JADX INFO: renamed from: t */
    int mo79836t(int i3, int i4) {
        return i3 - 1;
    }

    /* JADX INFO: renamed from: u */
    int mo79837u() {
        Preconditions.m79310x(m79832Q(), "Arrays already allocated");
        int i3 = this.f86494g;
        int iM79885j = CompactHashing.m79885j(i3);
        this.f86490b = CompactHashing.m79876a(iM79885j);
        m79804a0(iM79885j - 1);
        this.f86491c = new int[i3];
        this.f86492d = new Object[i3];
        this.f86493f = new Object[i3];
        return i3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.f86498k;
        if (collection != null) {
            return collection;
        }
        Collection collectionM79822B = m79822B();
        this.f86498k = collectionM79822B;
        return collectionM79822B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    Map mo79838w() {
        Map mapMo79840z = mo79840z(m79792I() + 1);
        int iMo79825G = mo79825G();
        while (iMo79825G >= 0) {
            mapMo79840z.put(m79794N(iMo79825G), m79810d0(iMo79825G));
            iMo79825G = mo79826H(iMo79825G);
        }
        this.f86490b = mapMo79840z;
        this.f86491c = null;
        this.f86492d = null;
        this.f86493f = null;
        m79827J();
        return mapMo79840z;
    }

    /* JADX INFO: renamed from: y */
    Set m79839y() {
        return new EntrySetView();
    }

    /* JADX INFO: renamed from: z */
    Map mo79840z(int i3) {
        return new LinkedHashMap(i3, 1.0f);
    }
}
