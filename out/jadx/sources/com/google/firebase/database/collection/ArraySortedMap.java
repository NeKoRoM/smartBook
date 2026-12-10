package com.google.firebase.database.collection;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class ArraySortedMap<K, V> extends ImmutableSortedMap<K, V> {

    /* JADX INFO: renamed from: b */
    private final Object[] f90079b;

    /* JADX INFO: renamed from: c */
    private final Object[] f90080c;

    /* JADX INFO: renamed from: d */
    private final Comparator f90081d;

    public ArraySortedMap(Comparator comparator) {
        this.f90079b = new Object[0];
        this.f90080c = new Object[0];
        this.f90081d = comparator;
    }

    private ArraySortedMap(Comparator comparator, Object[] objArr, Object[] objArr2) {
        this.f90079b = objArr;
        this.f90080c = objArr2;
        this.f90081d = comparator;
    }

    /* JADX INFO: renamed from: n */
    private static Object[] m83829n(Object[] objArr, int i3, Object obj) {
        int length = objArr.length + 1;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, i3);
        objArr2[i3] = obj;
        System.arraycopy(objArr, i3, objArr2, i3 + 1, (length - i3) - 1);
        return objArr2;
    }

    /* JADX INFO: renamed from: o */
    public static ArraySortedMap m83830o(List list, Map map, ImmutableSortedMap.Builder.KeyTranslator keyTranslator, Comparator comparator) {
        Collections.sort(list, comparator);
        int size = list.size();
        Object[] objArr = new Object[size];
        Object[] objArr2 = new Object[size];
        int i3 = 0;
        for (Object obj : list) {
            objArr[i3] = obj;
            objArr2[i3] = map.get(keyTranslator.mo83854a(obj));
            i3++;
        }
        return new ArraySortedMap(comparator, objArr, objArr2);
    }

    /* JADX INFO: renamed from: p */
    private int m83831p(Object obj) {
        int i3 = 0;
        for (Object obj2 : this.f90079b) {
            if (this.f90081d.compare(obj, obj2) == 0) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: s */
    private int m83832s(Object obj) {
        int i3 = 0;
        while (true) {
            Object[] objArr = this.f90079b;
            if (i3 >= objArr.length || this.f90081d.compare(objArr[i3], obj) >= 0) {
                break;
            }
            i3++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: u */
    public static ArraySortedMap m83833u(Map map, Comparator comparator) {
        return m83830o(new ArrayList(map.keySet()), map, ImmutableSortedMap.Builder.m83852e(), comparator);
    }

    /* JADX INFO: renamed from: v */
    private Iterator m83834v(int i3, boolean z2) {
        return new Iterator<Map.Entry<K, V>>(i3, z2) { // from class: com.google.firebase.database.collection.ArraySortedMap.1

            /* JADX INFO: renamed from: b */
            int f90082b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ int f90083c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ boolean f90084d;

            {
                this.f90083c = i3;
                this.f90084d = z2;
                this.f90082b = i3;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                Object obj = ArraySortedMap.this.f90079b[this.f90082b];
                Object[] objArr = ArraySortedMap.this.f90080c;
                int i4 = this.f90082b;
                Object obj2 = objArr[i4];
                this.f90082b = this.f90084d ? i4 - 1 : i4 + 1;
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.f90084d) {
                    if (this.f90082b < 0) {
                        return false;
                    }
                } else if (this.f90082b >= ArraySortedMap.this.f90079b.length) {
                    return false;
                }
                return true;
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Can't remove elements from ImmutableSortedMap");
            }
        };
    }

    /* JADX INFO: renamed from: w */
    private static Object[] m83835w(Object[] objArr, int i3) {
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, i3);
        System.arraycopy(objArr, i3 + 1, objArr2, i3, length - i3);
        return objArr2;
    }

    /* JADX INFO: renamed from: x */
    private static Object[] m83836x(Object[] objArr, int i3, Object obj) {
        int length = objArr.length;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        objArr2[i3] = obj;
        return objArr2;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: M0 */
    public Iterator mo83837M0() {
        return m83834v(this.f90079b.length - 1, true);
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: a */
    public boolean mo83838a(Object obj) {
        return m83831p(obj) != -1;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: b */
    public Object mo83839b(Object obj) {
        int iM83831p = m83831p(obj);
        if (iM83831p != -1) {
            return this.f90080c[iM83831p];
        }
        return null;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: d */
    public Comparator mo83840d() {
        return this.f90081d;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: e */
    public Object mo83841e() {
        Object[] objArr = this.f90079b;
        if (objArr.length > 0) {
            return objArr[objArr.length - 1];
        }
        return null;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: f */
    public Object mo83842f() {
        Object[] objArr = this.f90079b;
        if (objArr.length > 0) {
            return objArr[0];
        }
        return null;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: g */
    public Object mo83843g(Object obj) {
        int iM83831p = m83831p(obj);
        if (iM83831p == -1) {
            throw new IllegalArgumentException("Can't find predecessor of nonexistent key");
        }
        if (iM83831p > 0) {
            return this.f90079b[iM83831p - 1];
        }
        return null;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: h */
    public void mo83844h(LLRBNode.NodeVisitor nodeVisitor) {
        int i3 = 0;
        while (true) {
            Object[] objArr = this.f90079b;
            if (i3 >= objArr.length) {
                return;
            }
            nodeVisitor.mo83873a(objArr[i3], this.f90080c[i3]);
            i3++;
        }
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public boolean isEmpty() {
        return this.f90079b.length == 0;
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap, java.lang.Iterable
    public Iterator iterator() {
        return m83834v(0, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: j */
    public ImmutableSortedMap mo83845j(Object obj, Object obj2) {
        int iM83831p = m83831p(obj);
        if (iM83831p != -1) {
            Object[] objArr = this.f90079b;
            if (objArr[iM83831p] == obj && this.f90080c[iM83831p] == obj2) {
                return this;
            }
            return new ArraySortedMap(this.f90081d, m83836x(objArr, iM83831p, obj), m83836x(this.f90080c, iM83831p, obj2));
        }
        if (this.f90079b.length <= 25) {
            int iM83832s = m83832s(obj);
            return new ArraySortedMap(this.f90081d, m83829n(this.f90079b, iM83832s, obj), m83829n(this.f90080c, iM83832s, obj2));
        }
        HashMap map = new HashMap(this.f90079b.length + 1);
        int i3 = 0;
        while (true) {
            Object[] objArr2 = this.f90079b;
            if (i3 >= objArr2.length) {
                map.put(obj, obj2);
                return RBTreeSortedMap.m83884m(map, this.f90081d);
            }
            map.put(objArr2[i3], this.f90080c[i3]);
            i3++;
        }
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    /* JADX INFO: renamed from: k */
    public ImmutableSortedMap mo83846k(Object obj) {
        int iM83831p = m83831p(obj);
        if (iM83831p == -1) {
            return this;
        }
        return new ArraySortedMap(this.f90081d, m83835w(this.f90079b, iM83831p), m83835w(this.f90080c, iM83831p));
    }

    @Override // com.google.firebase.database.collection.ImmutableSortedMap
    public int size() {
        return this.f90079b.length;
    }
}
