package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingList<E> extends ForwardingCollection<E> implements List<E> {
    protected ForwardingList() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingCollection
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract List mo80088M();

    public void add(int i3, Object obj) {
        mo79608I().add(i3, obj);
    }

    public boolean addAll(int i3, Collection collection) {
        return mo79608I().addAll(i3, collection);
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return obj == this || mo79608I().equals(obj);
    }

    @Override // java.util.List
    public Object get(int i3) {
        return mo79608I().get(i3);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return mo79608I().hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return mo79608I().indexOf(obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return mo79608I().lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return mo79608I().listIterator();
    }

    @Override // java.util.List
    public ListIterator listIterator(int i3) {
        return mo79608I().listIterator(i3);
    }

    @Override // java.util.List
    public Object remove(int i3) {
        return mo79608I().remove(i3);
    }

    @Override // java.util.List
    public Object set(int i3, Object obj) {
        return mo79608I().set(i3, obj);
    }

    @Override // java.util.List
    public List subList(int i3, int i4) {
        return mo79608I().subList(i3, i4);
    }
}
