package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.json.C14170v8;
import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public class ArrayMap<K, V> extends SimpleArrayMap<K, V> implements Map<K, V> {

    /* JADX INFO: renamed from: f */
    EntrySet f3886f;

    /* JADX INFO: renamed from: g */
    KeySet f3887g;

    /* JADX INFO: renamed from: h */
    ValueCollection f3888h;

    /* JADX INFO: loaded from: classes11.dex */
    final class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new MapIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ArrayMap.this.getSize();
        }
    }

    final class KeyIterator extends IndexBasedArrayIterator<K> {
        KeyIterator() {
            super(ArrayMap.this.getSize());
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        /* JADX INFO: renamed from: a */
        protected Object mo2183a(int i3) {
            return ArrayMap.this.m2629g(i3);
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        /* JADX INFO: renamed from: b */
        protected void mo2184b(int i3) {
            ArrayMap.this.m2631i(i3);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    final class KeySet implements Set<K> {
        KeySet() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            ArrayMap.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return ArrayMap.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection collection) {
            return ArrayMap.this.m2180l(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return ArrayMap.m2179m(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int size = ArrayMap.this.getSize() - 1; size >= 0; size--) {
                Object objM2629g = ArrayMap.this.m2629g(size);
                iHashCode += objM2629g == null ? 0 : objM2629g.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return ArrayMap.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new KeyIterator();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iM2628d = ArrayMap.this.m2628d(obj);
            if (iM2628d < 0) {
                return false;
            }
            ArrayMap.this.m2631i(iM2628d);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection collection) {
            return ArrayMap.this.m2181o(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection collection) {
            return ArrayMap.this.m2182p(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return ArrayMap.this.getSize();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            int size = ArrayMap.this.getSize();
            Object[] objArr = new Object[size];
            for (int i3 = 0; i3 < size; i3++) {
                objArr[i3] = ArrayMap.this.m2629g(i3);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i3 = 0; i3 < size; i3++) {
                objArr[i3] = ArrayMap.this.m2629g(i3);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    final class MapIterator implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: b */
        int f3892b;

        /* JADX INFO: renamed from: c */
        int f3893c = -1;

        /* JADX INFO: renamed from: d */
        boolean f3894d;

        MapIterator() {
            this.f3892b = ArrayMap.this.getSize() - 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f3893c++;
            this.f3894d = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f3894d) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return ContainerHelpersKt.m2661c(entry.getKey(), ArrayMap.this.m2629g(this.f3893c)) && ContainerHelpersKt.m2661c(entry.getValue(), ArrayMap.this.m2633k(this.f3893c));
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            if (this.f3894d) {
                return ArrayMap.this.m2629g(this.f3893c);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            if (this.f3894d) {
                return ArrayMap.this.m2633k(this.f3893c);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3893c < this.f3892b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f3894d) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            Object objM2629g = ArrayMap.this.m2629g(this.f3893c);
            Object objM2633k = ArrayMap.this.m2633k(this.f3893c);
            return (objM2629g == null ? 0 : objM2629g.hashCode()) ^ (objM2633k != null ? objM2633k.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f3894d) {
                throw new IllegalStateException();
            }
            ArrayMap.this.m2631i(this.f3893c);
            this.f3893c--;
            this.f3892b--;
            this.f3894d = false;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (this.f3894d) {
                return ArrayMap.this.m2632j(this.f3893c, obj);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + C14170v8.i.f104242b + getValue();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    final class ValueCollection implements Collection<V> {
        ValueCollection() {
        }

        @Override // java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            ArrayMap.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return ArrayMap.this.m2626a(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return ArrayMap.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new ValueIterator();
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int iM2626a = ArrayMap.this.m2626a(obj);
            if (iM2626a < 0) {
                return false;
            }
            ArrayMap.this.m2631i(iM2626a);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection collection) {
            int size = ArrayMap.this.getSize();
            int i3 = 0;
            boolean z2 = false;
            while (i3 < size) {
                if (collection.contains(ArrayMap.this.m2633k(i3))) {
                    ArrayMap.this.m2631i(i3);
                    i3--;
                    size--;
                    z2 = true;
                }
                i3++;
            }
            return z2;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection collection) {
            int size = ArrayMap.this.getSize();
            int i3 = 0;
            boolean z2 = false;
            while (i3 < size) {
                if (!collection.contains(ArrayMap.this.m2633k(i3))) {
                    ArrayMap.this.m2631i(i3);
                    i3--;
                    size--;
                    z2 = true;
                }
                i3++;
            }
            return z2;
        }

        @Override // java.util.Collection
        public int size() {
            return ArrayMap.this.getSize();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            int size = ArrayMap.this.getSize();
            Object[] objArr = new Object[size];
            for (int i3 = 0; i3 < size; i3++) {
                objArr[i3] = ArrayMap.this.m2633k(i3);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public Object[] toArray(Object[] objArr) {
            int size = size();
            if (objArr.length < size) {
                objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
            }
            for (int i3 = 0; i3 < size; i3++) {
                objArr[i3] = ArrayMap.this.m2633k(i3);
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return objArr;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    final class ValueIterator extends IndexBasedArrayIterator<V> {
        ValueIterator() {
            super(ArrayMap.this.getSize());
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        /* JADX INFO: renamed from: a */
        protected Object mo2183a(int i3) {
            return ArrayMap.this.m2633k(i3);
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        /* JADX INFO: renamed from: b */
        protected void mo2184b(int i3) {
            ArrayMap.this.m2631i(i3);
        }
    }

    public ArrayMap() {
    }

    public ArrayMap(int i3) {
        super(i3);
    }

    public ArrayMap(SimpleArrayMap simpleArrayMap) {
        super(simpleArrayMap);
    }

    /* JADX INFO: renamed from: m */
    static boolean m2179m(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    public Set entrySet() {
        EntrySet entrySet = this.f3886f;
        if (entrySet != null) {
            return entrySet;
        }
        EntrySet entrySet2 = new EntrySet();
        this.f3886f = entrySet2;
        return entrySet2;
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public Object get(Object obj) {
        return super.get(obj);
    }

    @Override // java.util.Map
    public Set keySet() {
        KeySet keySet = this.f3887g;
        if (keySet != null) {
            return keySet;
        }
        KeySet keySet2 = new KeySet();
        this.f3887g = keySet2;
        return keySet2;
    }

    /* JADX INFO: renamed from: l */
    public boolean m2180l(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public boolean m2181o(Collection collection) {
        int size = getSize();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return size != getSize();
    }

    /* JADX INFO: renamed from: p */
    public boolean m2182p(Collection collection) {
        int size = getSize();
        for (int size2 = getSize() - 1; size2 >= 0; size2--) {
            if (!collection.contains(m2629g(size2))) {
                m2631i(size2);
            }
        }
        return size != getSize();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        m2627b(getSize() + map.size());
        for (Map.Entry<K, V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public Object remove(Object obj) {
        return super.remove(obj);
    }

    @Override // java.util.Map
    public Collection values() {
        ValueCollection valueCollection = this.f3888h;
        if (valueCollection != null) {
            return valueCollection;
        }
        ValueCollection valueCollection2 = new ValueCollection();
        this.f3888h = valueCollection2;
        return valueCollection2;
    }
}
