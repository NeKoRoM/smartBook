package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class FilteredKeyMultimap<K, V> extends AbstractMultimap<K, V> implements FilteredMultimap<K, V> {

    /* JADX INFO: renamed from: g */
    final Multimap f86611g;

    /* JADX INFO: renamed from: h */
    final Predicate f86612h;

    /* JADX INFO: loaded from: classes10.dex */
    static class AddRejectingList<K, V> extends ForwardingList<V> {

        /* JADX INFO: renamed from: b */
        final Object f86613b;

        AddRejectingList(Object obj) {
            this.f86613b = obj;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingList, com.google.common.collect.ForwardingCollection
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public List mo80088M() {
            return Collections.emptyList();
        }

        @Override // com.google.common.collect.ForwardingList, java.util.List
        public void add(int i3, Object obj) {
            Preconditions.m79306t(i3, 0);
            String strValueOf = String.valueOf(this.f86613b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 32);
            sb.append("Key does not satisfy predicate: ");
            sb.append(strValueOf);
            throw new IllegalArgumentException(sb.toString());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
        public boolean add(Object obj) {
            add(0, obj);
            return true;
        }

        @Override // com.google.common.collect.ForwardingList, java.util.List
        public boolean addAll(int i3, Collection collection) {
            Preconditions.m79303q(collection);
            Preconditions.m79306t(i3, 0);
            String strValueOf = String.valueOf(this.f86613b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 32);
            sb.append("Key does not satisfy predicate: ");
            sb.append(strValueOf);
            throw new IllegalArgumentException(sb.toString());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            addAll(0, collection);
            return true;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class AddRejectingSet<K, V> extends ForwardingSet<V> {

        /* JADX INFO: renamed from: b */
        final Object f86614b;

        AddRejectingSet(Object obj) {
            this.f86614b = obj;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection
        /* JADX INFO: renamed from: I */
        public Set mo80088M() {
            return Collections.emptySet();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
        public boolean add(Object obj) {
            String strValueOf = String.valueOf(this.f86614b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 32);
            sb.append("Key does not satisfy predicate: ");
            sb.append(strValueOf);
            throw new IllegalArgumentException(sb.toString());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            Preconditions.m79303q(collection);
            String strValueOf = String.valueOf(this.f86614b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 32);
            sb.append("Key does not satisfy predicate: ");
            sb.append(strValueOf);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    class Entries extends ForwardingCollection<Map.Entry<K, V>> {
        Entries() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* JADX INFO: renamed from: B */
        public Collection mo80088M() {
            return Collections2.m79775d(FilteredKeyMultimap.this.f86611g.mo79632b(), FilteredKeyMultimap.this.mo80039j());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (FilteredKeyMultimap.this.f86611g.containsKey(entry.getKey()) && FilteredKeyMultimap.this.f86612h.apply(entry.getKey())) {
                return FilteredKeyMultimap.this.f86611g.remove(entry.getKey(), entry.getValue());
            }
            return false;
        }
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: a */
    public Collection mo80228v(Object obj) {
        return containsKey(obj) ? this.f86611g.mo80228v(obj) : m80053n();
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: c */
    Map mo79633c() {
        return Maps.m80706t(this.f86611g.mo79621x(), this.f86612h);
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        keySet().clear();
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object obj) {
        if (this.f86611g.containsKey(obj)) {
            return this.f86612h.apply(obj);
        }
        return false;
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: d */
    Collection mo79634d() {
        return new Entries();
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: e */
    Set mo79635e() {
        return Sets.m80986d(this.f86611g.keySet(), this.f86612h);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: f */
    Collection mo79636f() {
        return new FilteredMultimapValues(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: g */
    Iterator mo79637g() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: get */
    public Collection mo80227s(Object obj) {
        if (this.f86612h.apply(obj)) {
            return this.f86611g.mo80227s(obj);
        }
        return this.f86611g instanceof SetMultimap ? new AddRejectingSet(obj) : new AddRejectingList(obj);
    }

    @Override // com.google.common.collect.FilteredMultimap
    /* JADX INFO: renamed from: j */
    public Predicate mo80039j() {
        return Maps.m80712z(this.f86612h);
    }

    /* JADX INFO: renamed from: k */
    public Multimap mo80040k() {
        return this.f86611g;
    }

    /* JADX INFO: renamed from: n */
    Collection m80053n() {
        return this.f86611g instanceof SetMultimap ? Collections.emptySet() : Collections.emptyList();
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        Iterator<V> it = mo79621x().values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((Collection) it.next()).size();
        }
        return size;
    }
}
