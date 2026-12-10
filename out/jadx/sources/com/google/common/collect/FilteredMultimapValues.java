package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class FilteredMultimapValues<K, V> extends AbstractCollection<V> {

    /* JADX INFO: renamed from: b */
    private final FilteredMultimap f86616b;

    FilteredMultimapValues(FilteredMultimap filteredMultimap) {
        this.f86616b = (FilteredMultimap) Preconditions.m79303q(filteredMultimap);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f86616b.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f86616b.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return Maps.m80684Z(this.f86616b.mo79632b().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        Predicate predicateMo80039j = this.f86616b.mo80039j();
        Iterator it = this.f86616b.mo80040k().mo79632b().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (predicateMo80039j.apply(entry) && Objects.m79272a(entry.getValue(), obj)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        return Iterables.m80398n(this.f86616b.mo80040k().mo79632b(), Predicates.m79315c(this.f86616b.mo80039j(), Maps.m80688b0(Predicates.m79319g(collection))));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        return Iterables.m80398n(this.f86616b.mo80040k().mo79632b(), Predicates.m79315c(this.f86616b.mo80039j(), Maps.m80688b0(Predicates.m79322j(Predicates.m79319g(collection)))));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f86616b.size();
    }
}
