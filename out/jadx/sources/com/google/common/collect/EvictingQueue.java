package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Collection;
import java.util.Queue;

/* JADX INFO: loaded from: classes12.dex */
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class EvictingQueue<E> extends ForwardingQueue<E> implements Serializable {

    /* JADX INFO: renamed from: b */
    private final Queue f86596b;

    /* JADX INFO: renamed from: c */
    final int f86597c;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingQueue, com.google.common.collect.ForwardingCollection
    /* JADX INFO: renamed from: I */
    public Queue mo80088M() {
        return this.f86596b;
    }

    @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
    public boolean add(Object obj) {
        Preconditions.m79303q(obj);
        if (this.f86597c == 0) {
            return true;
        }
        if (size() == this.f86597c) {
            this.f86596b.remove();
        }
        this.f86596b.add(obj);
        return true;
    }

    @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        int size = collection.size();
        if (size < this.f86597c) {
            return m80070C(collection);
        }
        clear();
        return Iterables.m80385a(this, Iterables.m80400p(collection, size - this.f86597c));
    }

    @Override // com.google.common.collect.ForwardingQueue, java.util.Queue
    public boolean offer(Object obj) {
        return add(obj);
    }

    @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return super.toArray();
    }
}
