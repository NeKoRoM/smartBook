package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements BiMap<K, V>, Serializable {

    /* JADX INFO: renamed from: b */
    transient Object[] f86637b;

    /* JADX INFO: renamed from: c */
    transient Object[] f86638c;

    /* JADX INFO: renamed from: d */
    transient int f86639d;

    /* JADX INFO: renamed from: f */
    transient int f86640f;

    /* JADX INFO: renamed from: g */
    private transient int[] f86641g;

    /* JADX INFO: renamed from: h */
    private transient int[] f86642h;

    /* JADX INFO: renamed from: i */
    private transient int[] f86643i;

    /* JADX INFO: renamed from: j */
    private transient int[] f86644j;

    /* JADX INFO: renamed from: k */
    private transient int f86645k;

    /* JADX INFO: renamed from: l */
    private transient int f86646l;

    /* JADX INFO: renamed from: m */
    private transient int[] f86647m;

    /* JADX INFO: renamed from: n */
    private transient int[] f86648n;

    /* JADX INFO: renamed from: o */
    private transient Set f86649o;

    /* JADX INFO: renamed from: p */
    private transient Set f86650p;

    /* JADX INFO: renamed from: q */
    private transient Set f86651q;

    /* JADX INFO: renamed from: r */
    private transient BiMap f86652r;

    final class EntryForKey extends AbstractMapEntry<K, V> {

        /* JADX INFO: renamed from: b */
        final Object f86653b;

        /* JADX INFO: renamed from: c */
        int f86654c;

        EntryForKey(int i3) {
            this.f86653b = NullnessCasts.m80854a(HashBiMap.this.f86637b[i3]);
            this.f86654c = i3;
        }

        /* JADX INFO: renamed from: a */
        void m80148a() {
            int i3 = this.f86654c;
            if (i3 != -1) {
                HashBiMap hashBiMap = HashBiMap.this;
                if (i3 <= hashBiMap.f86639d && Objects.m79272a(hashBiMap.f86637b[i3], this.f86653b)) {
                    return;
                }
            }
            this.f86654c = HashBiMap.this.m80142p(this.f86653b);
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getKey() {
            return this.f86653b;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getValue() {
            m80148a();
            int i3 = this.f86654c;
            return i3 == -1 ? NullnessCasts.m80855b() : NullnessCasts.m80854a(HashBiMap.this.f86638c[i3]);
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object setValue(Object obj) {
            m80148a();
            int i3 = this.f86654c;
            if (i3 == -1) {
                HashBiMap.this.put(this.f86653b, obj);
                return NullnessCasts.m80855b();
            }
            Object objM80854a = NullnessCasts.m80854a(HashBiMap.this.f86638c[i3]);
            if (Objects.m79272a(objM80854a, obj)) {
                return obj;
            }
            HashBiMap.this.m80121H(this.f86654c, obj, false);
            return objM80854a;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class EntryForValue<K, V> extends AbstractMapEntry<V, K> {

        /* JADX INFO: renamed from: b */
        final HashBiMap f86656b;

        /* JADX INFO: renamed from: c */
        final Object f86657c;

        /* JADX INFO: renamed from: d */
        int f86658d;

        EntryForValue(HashBiMap hashBiMap, int i3) {
            this.f86656b = hashBiMap;
            this.f86657c = NullnessCasts.m80854a(hashBiMap.f86638c[i3]);
            this.f86658d = i3;
        }

        /* JADX INFO: renamed from: a */
        private void m80149a() {
            int i3 = this.f86658d;
            if (i3 != -1) {
                HashBiMap hashBiMap = this.f86656b;
                if (i3 <= hashBiMap.f86639d && Objects.m79272a(this.f86657c, hashBiMap.f86638c[i3])) {
                    return;
                }
            }
            this.f86658d = this.f86656b.m80144r(this.f86657c);
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getKey() {
            return this.f86657c;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getValue() {
            m80149a();
            int i3 = this.f86658d;
            return i3 == -1 ? NullnessCasts.m80855b() : NullnessCasts.m80854a(this.f86656b.f86637b[i3]);
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object setValue(Object obj) {
            m80149a();
            int i3 = this.f86658d;
            if (i3 == -1) {
                this.f86656b.m80136A(this.f86657c, obj, false);
                return NullnessCasts.m80855b();
            }
            Object objM80854a = NullnessCasts.m80854a(this.f86656b.f86637b[i3]);
            if (Objects.m79272a(objM80854a, obj)) {
                return obj;
            }
            this.f86656b.m80120G(this.f86658d, obj, false);
            return objM80854a;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    final class EntrySet extends View<K, V, Map.Entry<K, V>> {
        EntrySet() {
            super(HashBiMap.this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.HashBiMap.View
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry mo80150a(int i3) {
            return new EntryForKey(i3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iM80142p = HashBiMap.this.m80142p(key);
            return iM80142p != -1 && Objects.m79272a(value, HashBiMap.this.f86638c[iM80142p]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iM80159d = Hashing.m80159d(key);
            int iM80143q = HashBiMap.this.m80143q(key, iM80159d);
            if (iM80143q == -1 || !Objects.m79272a(value, HashBiMap.this.f86638c[iM80143q])) {
                return false;
            }
            HashBiMap.this.m80138D(iM80143q, iM80159d);
            return true;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class Inverse<K, V> extends AbstractMap<V, K> implements BiMap<V, K>, Serializable {

        /* JADX INFO: renamed from: b */
        private final HashBiMap f86660b;

        /* JADX INFO: renamed from: c */
        private transient Set f86661c;

        Inverse(HashBiMap hashBiMap) {
            this.f86660b = hashBiMap;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f86660b.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f86660b.containsValue(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object obj) {
            return this.f86660b.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            Set set = this.f86661c;
            if (set != null) {
                return set;
            }
            InverseEntrySet inverseEntrySet = new InverseEntrySet(this.f86660b);
            this.f86661c = inverseEntrySet;
            return inverseEntrySet;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            return this.f86660b.m80146u(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return this.f86660b.values();
        }

        @Override // com.google.common.collect.BiMap
        /* JADX INFO: renamed from: n */
        public BiMap mo79604n() {
            return this.f86660b;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            return this.f86660b.m80136A(obj, obj2, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            return this.f86660b.m80140F(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f86660b.f86639d;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set values() {
            return this.f86660b.keySet();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class InverseEntrySet<K, V> extends View<K, V, Map.Entry<V, K>> {
        InverseEntrySet(HashBiMap hashBiMap) {
            super(hashBiMap);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.HashBiMap.View
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry mo80150a(int i3) {
            return new EntryForValue(this.f86664b, i3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iM80144r = this.f86664b.m80144r(key);
            return iM80144r != -1 && Objects.m79272a(this.f86664b.f86637b[iM80144r], value);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iM80159d = Hashing.m80159d(key);
            int iM80145t = this.f86664b.m80145t(key, iM80159d);
            if (iM80145t == -1 || !Objects.m79272a(this.f86664b.f86637b[iM80145t], value)) {
                return false;
            }
            this.f86664b.m80139E(iM80145t, iM80159d);
            return true;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    final class KeySet extends View<K, V, K> {
        KeySet() {
            super(HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.View
        /* JADX INFO: renamed from: a */
        Object mo80150a(int i3) {
            return NullnessCasts.m80854a(HashBiMap.this.f86637b[i3]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return HashBiMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iM80159d = Hashing.m80159d(obj);
            int iM80143q = HashBiMap.this.m80143q(obj, iM80159d);
            if (iM80143q == -1) {
                return false;
            }
            HashBiMap.this.m80138D(iM80143q, iM80159d);
            return true;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    final class ValueSet extends View<K, V, V> {
        ValueSet() {
            super(HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.View
        /* JADX INFO: renamed from: a */
        Object mo80150a(int i3) {
            return NullnessCasts.m80854a(HashBiMap.this.f86638c[i3]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return HashBiMap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iM80159d = Hashing.m80159d(obj);
            int iM80145t = HashBiMap.this.m80145t(obj, iM80159d);
            if (iM80145t == -1) {
                return false;
            }
            HashBiMap.this.m80139E(iM80145t, iM80159d);
            return true;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static abstract class View<K, V, T> extends AbstractSet<T> {

        /* JADX INFO: renamed from: b */
        final HashBiMap f86664b;

        View(HashBiMap hashBiMap) {
            this.f86664b = hashBiMap;
        }

        /* JADX INFO: renamed from: a */
        abstract Object mo80150a(int i3);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f86664b.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new Iterator<T>() { // from class: com.google.common.collect.HashBiMap.View.1

                /* JADX INFO: renamed from: b */
                private int f86665b;

                /* JADX INFO: renamed from: c */
                private int f86666c = -1;

                /* JADX INFO: renamed from: d */
                private int f86667d;

                /* JADX INFO: renamed from: f */
                private int f86668f;

                {
                    this.f86665b = View.this.f86664b.f86645k;
                    HashBiMap hashBiMap = View.this.f86664b;
                    this.f86667d = hashBiMap.f86640f;
                    this.f86668f = hashBiMap.f86639d;
                }

                /* JADX INFO: renamed from: a */
                private void m80153a() {
                    if (View.this.f86664b.f86640f != this.f86667d) {
                        throw new ConcurrentModificationException();
                    }
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    m80153a();
                    return this.f86665b != -2 && this.f86668f > 0;
                }

                @Override // java.util.Iterator
                public Object next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    Object objMo80150a = View.this.mo80150a(this.f86665b);
                    this.f86666c = this.f86665b;
                    this.f86665b = View.this.f86664b.f86648n[this.f86665b];
                    this.f86668f--;
                    return objMo80150a;
                }

                @Override // java.util.Iterator
                public void remove() {
                    m80153a();
                    CollectPreconditions.m79771e(this.f86666c != -1);
                    View.this.f86664b.m80137B(this.f86666c);
                    int i3 = this.f86665b;
                    HashBiMap hashBiMap = View.this.f86664b;
                    if (i3 == hashBiMap.f86639d) {
                        this.f86665b = this.f86666c;
                    }
                    this.f86666c = -1;
                    this.f86667d = hashBiMap.f86640f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f86664b.f86639d;
        }
    }

    /* JADX INFO: renamed from: C */
    private void m80119C(int i3, int i4, int i5) {
        Preconditions.m79290d(i3 != -1);
        m80129i(i3, i4);
        m80130j(i3, i5);
        m80122I(this.f86647m[i3], this.f86648n[i3]);
        m80135y(this.f86639d - 1, i3);
        Object[] objArr = this.f86637b;
        int i6 = this.f86639d;
        objArr[i6 - 1] = null;
        this.f86638c[i6 - 1] = null;
        this.f86639d = i6 - 1;
        this.f86640f++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public void m80120G(int i3, Object obj, boolean z2) {
        int i4;
        Preconditions.m79290d(i3 != -1);
        int iM80159d = Hashing.m80159d(obj);
        int iM80143q = m80143q(obj, iM80159d);
        int i5 = this.f86646l;
        if (iM80143q == -1) {
            i4 = -2;
        } else {
            if (!z2) {
                String strValueOf = String.valueOf(obj);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 28);
                sb.append("Key already present in map: ");
                sb.append(strValueOf);
                throw new IllegalArgumentException(sb.toString());
            }
            i5 = this.f86647m[iM80143q];
            i4 = this.f86648n[iM80143q];
            m80138D(iM80143q, iM80159d);
            if (i3 == this.f86639d) {
                i3 = iM80143q;
            }
        }
        if (i5 == i3) {
            i5 = this.f86647m[i3];
        } else if (i5 == this.f86639d) {
            i5 = iM80143q;
        }
        if (i4 == i3) {
            iM80143q = this.f86648n[i3];
        } else if (i4 != this.f86639d) {
            iM80143q = i4;
        }
        m80122I(this.f86647m[i3], this.f86648n[i3]);
        m80129i(i3, Hashing.m80159d(this.f86637b[i3]));
        this.f86637b[i3] = obj;
        m80133w(i3, Hashing.m80159d(obj));
        m80122I(i5, i3);
        m80122I(i3, iM80143q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public void m80121H(int i3, Object obj, boolean z2) {
        Preconditions.m79290d(i3 != -1);
        int iM80159d = Hashing.m80159d(obj);
        int iM80145t = m80145t(obj, iM80159d);
        if (iM80145t != -1) {
            if (!z2) {
                String strValueOf = String.valueOf(obj);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 30);
                sb.append("Value already present in map: ");
                sb.append(strValueOf);
                throw new IllegalArgumentException(sb.toString());
            }
            m80139E(iM80145t, iM80159d);
            if (i3 == this.f86639d) {
                i3 = iM80145t;
            }
        }
        m80130j(i3, Hashing.m80159d(this.f86638c[i3]));
        this.f86638c[i3] = obj;
        m80134x(i3, iM80159d);
    }

    /* JADX INFO: renamed from: I */
    private void m80122I(int i3, int i4) {
        if (i3 == -2) {
            this.f86645k = i4;
        } else {
            this.f86648n[i3] = i4;
        }
        if (i4 == -2) {
            this.f86646l = i3;
        } else {
            this.f86647m[i4] = i3;
        }
    }

    /* JADX INFO: renamed from: f */
    private int m80127f(int i3) {
        return i3 & (this.f86641g.length - 1);
    }

    /* JADX INFO: renamed from: g */
    private static int[] m80128g(int i3) {
        int[] iArr = new int[i3];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    /* JADX INFO: renamed from: i */
    private void m80129i(int i3, int i4) {
        Preconditions.m79290d(i3 != -1);
        int iM80127f = m80127f(i4);
        int[] iArr = this.f86641g;
        int i5 = iArr[iM80127f];
        if (i5 == i3) {
            int[] iArr2 = this.f86643i;
            iArr[iM80127f] = iArr2[i3];
            iArr2[i3] = -1;
            return;
        }
        int i6 = this.f86643i[i5];
        while (true) {
            int i7 = i5;
            i5 = i6;
            if (i5 == -1) {
                String strValueOf = String.valueOf(this.f86637b[i3]);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 32);
                sb.append("Expected to find entry with key ");
                sb.append(strValueOf);
                throw new AssertionError(sb.toString());
            }
            if (i5 == i3) {
                int[] iArr3 = this.f86643i;
                iArr3[i7] = iArr3[i3];
                iArr3[i3] = -1;
                return;
            }
            i6 = this.f86643i[i5];
        }
    }

    /* JADX INFO: renamed from: j */
    private void m80130j(int i3, int i4) {
        Preconditions.m79290d(i3 != -1);
        int iM80127f = m80127f(i4);
        int[] iArr = this.f86642h;
        int i5 = iArr[iM80127f];
        if (i5 == i3) {
            int[] iArr2 = this.f86644j;
            iArr[iM80127f] = iArr2[i3];
            iArr2[i3] = -1;
            return;
        }
        int i6 = this.f86644j[i5];
        while (true) {
            int i7 = i5;
            i5 = i6;
            if (i5 == -1) {
                String strValueOf = String.valueOf(this.f86638c[i3]);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 34);
                sb.append("Expected to find entry with value ");
                sb.append(strValueOf);
                throw new AssertionError(sb.toString());
            }
            if (i5 == i3) {
                int[] iArr3 = this.f86644j;
                iArr3[i7] = iArr3[i3];
                iArr3[i3] = -1;
                return;
            }
            i6 = this.f86644j[i5];
        }
    }

    /* JADX INFO: renamed from: k */
    private void m80131k(int i3) {
        int[] iArr = this.f86643i;
        if (iArr.length < i3) {
            int iM80191d = ImmutableCollection.Builder.m80191d(iArr.length, i3);
            this.f86637b = Arrays.copyOf(this.f86637b, iM80191d);
            this.f86638c = Arrays.copyOf(this.f86638c, iM80191d);
            this.f86643i = m80132m(this.f86643i, iM80191d);
            this.f86644j = m80132m(this.f86644j, iM80191d);
            this.f86647m = m80132m(this.f86647m, iM80191d);
            this.f86648n = m80132m(this.f86648n, iM80191d);
        }
        if (this.f86641g.length < i3) {
            int iM80156a = Hashing.m80156a(i3, 1.0d);
            this.f86641g = m80128g(iM80156a);
            this.f86642h = m80128g(iM80156a);
            for (int i4 = 0; i4 < this.f86639d; i4++) {
                int iM80127f = m80127f(Hashing.m80159d(this.f86637b[i4]));
                int[] iArr2 = this.f86643i;
                int[] iArr3 = this.f86641g;
                iArr2[i4] = iArr3[iM80127f];
                iArr3[iM80127f] = i4;
                int iM80127f2 = m80127f(Hashing.m80159d(this.f86638c[i4]));
                int[] iArr4 = this.f86644j;
                int[] iArr5 = this.f86642h;
                iArr4[i4] = iArr5[iM80127f2];
                iArr5[iM80127f2] = i4;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private static int[] m80132m(int[] iArr, int i3) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, i3);
        Arrays.fill(iArrCopyOf, length, i3, -1);
        return iArrCopyOf;
    }

    /* JADX INFO: renamed from: w */
    private void m80133w(int i3, int i4) {
        Preconditions.m79290d(i3 != -1);
        int iM80127f = m80127f(i4);
        int[] iArr = this.f86643i;
        int[] iArr2 = this.f86641g;
        iArr[i3] = iArr2[iM80127f];
        iArr2[iM80127f] = i3;
    }

    /* JADX INFO: renamed from: x */
    private void m80134x(int i3, int i4) {
        Preconditions.m79290d(i3 != -1);
        int iM80127f = m80127f(i4);
        int[] iArr = this.f86644j;
        int[] iArr2 = this.f86642h;
        iArr[i3] = iArr2[iM80127f];
        iArr2[iM80127f] = i3;
    }

    /* JADX INFO: renamed from: y */
    private void m80135y(int i3, int i4) {
        int i5;
        int i6;
        if (i3 == i4) {
            return;
        }
        int i7 = this.f86647m[i3];
        int i8 = this.f86648n[i3];
        m80122I(i7, i4);
        m80122I(i4, i8);
        Object[] objArr = this.f86637b;
        Object obj = objArr[i3];
        Object[] objArr2 = this.f86638c;
        Object obj2 = objArr2[i3];
        objArr[i4] = obj;
        objArr2[i4] = obj2;
        int iM80127f = m80127f(Hashing.m80159d(obj));
        int[] iArr = this.f86641g;
        int i9 = iArr[iM80127f];
        if (i9 == i3) {
            iArr[iM80127f] = i4;
        } else {
            int i10 = this.f86643i[i9];
            while (true) {
                i5 = i9;
                i9 = i10;
                if (i9 == i3) {
                    break;
                } else {
                    i10 = this.f86643i[i9];
                }
            }
            this.f86643i[i5] = i4;
        }
        int[] iArr2 = this.f86643i;
        iArr2[i4] = iArr2[i3];
        iArr2[i3] = -1;
        int iM80127f2 = m80127f(Hashing.m80159d(obj2));
        int[] iArr3 = this.f86642h;
        int i11 = iArr3[iM80127f2];
        if (i11 == i3) {
            iArr3[iM80127f2] = i4;
        } else {
            int i12 = this.f86644j[i11];
            while (true) {
                i6 = i11;
                i11 = i12;
                if (i11 == i3) {
                    break;
                } else {
                    i12 = this.f86644j[i11];
                }
            }
            this.f86644j[i6] = i4;
        }
        int[] iArr4 = this.f86644j;
        iArr4[i4] = iArr4[i3];
        iArr4[i3] = -1;
    }

    /* JADX INFO: renamed from: A */
    Object m80136A(Object obj, Object obj2, boolean z2) {
        int iM80159d = Hashing.m80159d(obj);
        int iM80145t = m80145t(obj, iM80159d);
        if (iM80145t != -1) {
            Object obj3 = this.f86637b[iM80145t];
            if (Objects.m79272a(obj3, obj2)) {
                return obj2;
            }
            m80120G(iM80145t, obj2, z2);
            return obj3;
        }
        int i3 = this.f86646l;
        int iM80159d2 = Hashing.m80159d(obj2);
        int iM80143q = m80143q(obj2, iM80159d2);
        if (!z2) {
            Preconditions.m79296j(iM80143q == -1, "Key already present: %s", obj2);
        } else if (iM80143q != -1) {
            i3 = this.f86647m[iM80143q];
            m80138D(iM80143q, iM80159d2);
        }
        m80131k(this.f86639d + 1);
        Object[] objArr = this.f86637b;
        int i4 = this.f86639d;
        objArr[i4] = obj2;
        this.f86638c[i4] = obj;
        m80133w(i4, iM80159d2);
        m80134x(this.f86639d, iM80159d);
        int i5 = i3 == -2 ? this.f86645k : this.f86648n[i3];
        m80122I(i3, this.f86639d);
        m80122I(this.f86639d, i5);
        this.f86639d++;
        this.f86640f++;
        return null;
    }

    /* JADX INFO: renamed from: B */
    void m80137B(int i3) {
        m80138D(i3, Hashing.m80159d(this.f86637b[i3]));
    }

    /* JADX INFO: renamed from: D */
    void m80138D(int i3, int i4) {
        m80119C(i3, i4, Hashing.m80159d(this.f86638c[i3]));
    }

    /* JADX INFO: renamed from: E */
    void m80139E(int i3, int i4) {
        m80119C(i3, Hashing.m80159d(this.f86637b[i3]), i4);
    }

    /* JADX INFO: renamed from: F */
    Object m80140F(Object obj) {
        int iM80159d = Hashing.m80159d(obj);
        int iM80145t = m80145t(obj, iM80159d);
        if (iM80145t == -1) {
            return null;
        }
        Object obj2 = this.f86637b[iM80145t];
        m80139E(iM80145t, iM80159d);
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.f86637b, 0, this.f86639d, (Object) null);
        Arrays.fill(this.f86638c, 0, this.f86639d, (Object) null);
        Arrays.fill(this.f86641g, -1);
        Arrays.fill(this.f86642h, -1);
        Arrays.fill(this.f86643i, 0, this.f86639d, -1);
        Arrays.fill(this.f86644j, 0, this.f86639d, -1);
        Arrays.fill(this.f86647m, 0, this.f86639d, -1);
        Arrays.fill(this.f86648n, 0, this.f86639d, -1);
        this.f86639d = 0;
        this.f86645k = -2;
        this.f86646l = -2;
        this.f86640f++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m80142p(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        return m80144r(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f86651q;
        if (set != null) {
            return set;
        }
        EntrySet entrySet = new EntrySet();
        this.f86651q = entrySet;
        return entrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        int iM80142p = m80142p(obj);
        if (iM80142p == -1) {
            return null;
        }
        return this.f86638c[iM80142p];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f86649o;
        if (set != null) {
            return set;
        }
        KeySet keySet = new KeySet();
        this.f86649o = keySet;
        return keySet;
    }

    @Override // com.google.common.collect.BiMap
    /* JADX INFO: renamed from: n */
    public BiMap mo79604n() {
        BiMap biMap = this.f86652r;
        if (biMap != null) {
            return biMap;
        }
        Inverse inverse = new Inverse(this);
        this.f86652r = inverse;
        return inverse;
    }

    /* JADX INFO: renamed from: o */
    int m80141o(Object obj, int i3, int[] iArr, int[] iArr2, Object[] objArr) {
        int i4 = iArr[m80127f(i3)];
        while (i4 != -1) {
            if (Objects.m79272a(objArr[i4], obj)) {
                return i4;
            }
            i4 = iArr2[i4];
        }
        return -1;
    }

    /* JADX INFO: renamed from: p */
    int m80142p(Object obj) {
        return m80143q(obj, Hashing.m80159d(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        return m80147z(obj, obj2, false);
    }

    /* JADX INFO: renamed from: q */
    int m80143q(Object obj, int i3) {
        return m80141o(obj, i3, this.f86641g, this.f86643i, this.f86637b);
    }

    /* JADX INFO: renamed from: r */
    int m80144r(Object obj) {
        return m80145t(obj, Hashing.m80159d(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        int iM80159d = Hashing.m80159d(obj);
        int iM80143q = m80143q(obj, iM80159d);
        if (iM80143q == -1) {
            return null;
        }
        Object obj2 = this.f86638c[iM80143q];
        m80138D(iM80143q, iM80159d);
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f86639d;
    }

    /* JADX INFO: renamed from: t */
    int m80145t(Object obj, int i3) {
        return m80141o(obj, i3, this.f86642h, this.f86644j, this.f86638c);
    }

    /* JADX INFO: renamed from: u */
    Object m80146u(Object obj) {
        int iM80144r = m80144r(obj);
        if (iM80144r == -1) {
            return null;
        }
        return this.f86637b[iM80144r];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set values() {
        Set set = this.f86650p;
        if (set != null) {
            return set;
        }
        ValueSet valueSet = new ValueSet();
        this.f86650p = valueSet;
        return valueSet;
    }

    /* JADX INFO: renamed from: z */
    Object m80147z(Object obj, Object obj2, boolean z2) {
        int iM80159d = Hashing.m80159d(obj);
        int iM80143q = m80143q(obj, iM80159d);
        if (iM80143q != -1) {
            Object obj3 = this.f86638c[iM80143q];
            if (Objects.m79272a(obj3, obj2)) {
                return obj2;
            }
            m80121H(iM80143q, obj2, z2);
            return obj3;
        }
        int iM80159d2 = Hashing.m80159d(obj2);
        int iM80145t = m80145t(obj2, iM80159d2);
        if (!z2) {
            Preconditions.m79296j(iM80145t == -1, "Value already present: %s", obj2);
        } else if (iM80145t != -1) {
            m80139E(iM80145t, iM80159d2);
        }
        m80131k(this.f86639d + 1);
        Object[] objArr = this.f86637b;
        int i3 = this.f86639d;
        objArr[i3] = obj;
        this.f86638c[i3] = obj2;
        m80133w(i3, iM80159d);
        m80134x(this.f86639d, iM80159d2);
        m80122I(this.f86646l, this.f86639d);
        m80122I(this.f86639d, -2);
        this.f86639d++;
        this.f86640f++;
        return null;
    }
}
