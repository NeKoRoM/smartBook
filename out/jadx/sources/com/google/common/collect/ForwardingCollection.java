package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingCollection<E> extends ForwardingObject implements Collection<E> {
    protected ForwardingCollection() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingObject
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public abstract Collection mo79608I();

    /* JADX INFO: renamed from: C */
    protected boolean m80070C(Collection collection) {
        return Iterators.m80423a(this, collection.iterator());
    }

    /* JADX INFO: renamed from: D */
    protected boolean m80071D(Collection collection) {
        return Collections2.m79773b(this, collection);
    }

    /* JADX INFO: renamed from: E */
    protected boolean m80072E(Collection collection) {
        return Iterators.m80417I(iterator(), collection);
    }

    /* JADX INFO: renamed from: F */
    protected Object[] m80073F() {
        return toArray(new Object[size()]);
    }

    /* JADX INFO: renamed from: G */
    protected Object[] m80074G(Object[] objArr) {
        return ObjectArrays.m80864i(this, objArr);
    }

    /* JADX INFO: renamed from: H */
    protected String m80075H() {
        return Collections2.m79780i(this);
    }

    public boolean add(Object obj) {
        return mo80088M().add(obj);
    }

    public boolean addAll(Collection collection) {
        return mo80088M().addAll(collection);
    }

    public void clear() {
        mo80088M().clear();
    }

    public boolean contains(Object obj) {
        return mo80088M().contains(obj);
    }

    public boolean containsAll(Collection collection) {
        return mo80088M().containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return mo80088M().isEmpty();
    }

    public Iterator iterator() {
        return mo80088M().iterator();
    }

    public boolean remove(Object obj) {
        return mo80088M().remove(obj);
    }

    public boolean removeAll(Collection collection) {
        return mo80088M().removeAll(collection);
    }

    public boolean retainAll(Collection collection) {
        return mo80088M().retainAll(collection);
    }

    @Override // java.util.Collection
    public int size() {
        return mo80088M().size();
    }

    public Object[] toArray() {
        return mo80088M().toArray();
    }

    public Object[] toArray(Object[] objArr) {
        return mo80088M().toArray(objArr);
    }
}
