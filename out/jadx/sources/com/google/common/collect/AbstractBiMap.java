package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractBiMap<K, V> extends ForwardingMap<K, V> implements BiMap<K, V>, Serializable {

    /* JADX INFO: renamed from: b */
    private transient Map f86353b;

    /* JADX INFO: renamed from: c */
    transient AbstractBiMap f86354c;

    /* JADX INFO: renamed from: d */
    private transient Set f86355d;

    /* JADX INFO: renamed from: f */
    private transient Set f86356f;

    /* JADX INFO: renamed from: g */
    private transient Set f86357g;

    /* JADX INFO: loaded from: classes4.dex */
    class BiMapEntry extends ForwardingMapEntry<K, V> {

        /* JADX INFO: renamed from: b */
        private final Map.Entry f86361b;

        BiMapEntry(Map.Entry entry) {
            this.f86361b = entry;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingMapEntry, com.google.common.collect.ForwardingObject
        /* JADX INFO: renamed from: B */
        public Map.Entry mo80088M() {
            return this.f86361b;
        }

        @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
        public Object setValue(Object obj) {
            AbstractBiMap.this.mo79602N(obj);
            Preconditions.m79310x(AbstractBiMap.this.entrySet().contains(this), "entry no longer in map");
            if (Objects.m79272a(obj, getValue())) {
                return obj;
            }
            Preconditions.m79296j(!AbstractBiMap.this.containsValue(obj), "value already present: %s", obj);
            Object value = this.f86361b.setValue(obj);
            Preconditions.m79310x(Objects.m79272a(obj, AbstractBiMap.this.get(getKey())), "entry no longer in map");
            AbstractBiMap.this.m79600T(getKey(), true, value, obj);
            return value;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class EntrySet extends ForwardingSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b */
        final Set f86363b;

        private EntrySet() {
            this.f86363b = AbstractBiMap.this.f86353b.entrySet();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection
        /* JADX INFO: renamed from: I */
        public Set mo80088M() {
            return this.f86363b;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractBiMap.this.clear();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return Maps.m80700n(mo80088M(), obj);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return m80071D(collection);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return AbstractBiMap.this.m79603O();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!this.f86363b.contains(obj) || !(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            AbstractBiMap.this.f86354c.f86353b.remove(entry.getValue());
            this.f86363b.remove(entry);
            return true;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return m80093L(collection);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            return m80072E(collection);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return m80073F();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return m80074G(objArr);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static class Inverse<K, V> extends AbstractBiMap<K, V> {
        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        /* JADX INFO: renamed from: A */
        protected /* bridge */ /* synthetic */ Object mo80088M() {
            return super.mo80088M();
        }

        @Override // com.google.common.collect.AbstractBiMap
        /* JADX INFO: renamed from: M */
        Object mo79601M(Object obj) {
            return this.f86354c.mo79602N(obj);
        }

        @Override // com.google.common.collect.AbstractBiMap
        /* JADX INFO: renamed from: N */
        Object mo79602N(Object obj) {
            return this.f86354c.mo79601M(obj);
        }

        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private class KeySet extends ForwardingSet<K> {
        private KeySet() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection
        /* JADX INFO: renamed from: I */
        public Set mo80088M() {
            return AbstractBiMap.this.f86353b.keySet();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractBiMap.this.clear();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Maps.m80710x(AbstractBiMap.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!contains(obj)) {
                return false;
            }
            AbstractBiMap.this.m79598R(obj);
            return true;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return m80093L(collection);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            return m80072E(collection);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private class ValueSet extends ForwardingSet<V> {

        /* JADX INFO: renamed from: b */
        final Set f86366b;

        private ValueSet() {
            this.f86366b = AbstractBiMap.this.f86354c.keySet();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection
        /* JADX INFO: renamed from: I */
        public Set mo80088M() {
            return this.f86366b;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Maps.m80684Z(AbstractBiMap.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return m80073F();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return m80074G(objArr);
        }

        @Override // com.google.common.collect.ForwardingObject
        public String toString() {
            return m80075H();
        }
    }

    /* JADX INFO: renamed from: P */
    private Object m79597P(Object obj, Object obj2, boolean z2) {
        mo79601M(obj);
        mo79602N(obj2);
        boolean zContainsKey = containsKey(obj);
        if (zContainsKey && Objects.m79272a(obj2, get(obj))) {
            return obj2;
        }
        if (z2) {
            mo79604n().remove(obj2);
        } else {
            Preconditions.m79296j(!containsValue(obj2), "value already present: %s", obj2);
        }
        Object objPut = this.f86353b.put(obj, obj2);
        m79600T(obj, zContainsKey, objPut, obj2);
        return objPut;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public Object m79598R(Object obj) {
        Object objM80854a = NullnessCasts.m80854a(this.f86353b.remove(obj));
        m79599S(objM80854a);
        return objM80854a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public void m79599S(Object obj) {
        this.f86354c.f86353b.remove(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public void m79600T(Object obj, boolean z2, Object obj2, Object obj3) {
        if (z2) {
            m79599S(NullnessCasts.m80854a(obj2));
        }
        this.f86354c.f86353b.put(obj3, obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    /* JADX INFO: renamed from: B */
    public Map mo80088M() {
        return this.f86353b;
    }

    /* JADX INFO: renamed from: M */
    Object mo79601M(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: N */
    Object mo79602N(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: O */
    Iterator m79603O() {
        final Iterator<Map.Entry<K, V>> it = this.f86353b.entrySet().iterator();
        return new Iterator<Map.Entry<K, V>>() { // from class: com.google.common.collect.AbstractBiMap.1

            /* JADX INFO: renamed from: b */
            Map.Entry f86358b;

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                Map.Entry entry = (Map.Entry) it.next();
                this.f86358b = entry;
                return new BiMapEntry(entry);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                Map.Entry entry = this.f86358b;
                if (entry == null) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                Object value = entry.getValue();
                it.remove();
                AbstractBiMap.this.m79599S(value);
                this.f86358b = null;
            }
        };
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public void clear() {
        this.f86353b.clear();
        this.f86354c.f86353b.clear();
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public boolean containsValue(Object obj) {
        return this.f86354c.containsKey(obj);
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public Set entrySet() {
        Set set = this.f86357g;
        if (set != null) {
            return set;
        }
        EntrySet entrySet = new EntrySet();
        this.f86357g = entrySet;
        return entrySet;
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public Set keySet() {
        Set set = this.f86355d;
        if (set != null) {
            return set;
        }
        KeySet keySet = new KeySet();
        this.f86355d = keySet;
        return keySet;
    }

    @Override // com.google.common.collect.BiMap
    /* JADX INFO: renamed from: n */
    public BiMap mo79604n() {
        return this.f86354c;
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        return m79597P(obj, obj2, false);
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public void putAll(Map map) {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public Object remove(Object obj) {
        if (containsKey(obj)) {
            return m79598R(obj);
        }
        return null;
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public Set values() {
        Set set = this.f86356f;
        if (set != null) {
            return set;
        }
        ValueSet valueSet = new ValueSet();
        this.f86356f = valueSet;
        return valueSet;
    }
}
