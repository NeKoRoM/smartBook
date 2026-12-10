package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingMultiset<E> extends ForwardingCollection<E> implements Multiset<E> {

    /* JADX INFO: loaded from: classes9.dex */
    @Beta
    protected class StandardElementSet extends Multisets.ElementSet<E> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ForwardingMultiset f86623b;

        @Override // com.google.common.collect.Multisets.ElementSet
        /* JADX INFO: renamed from: g */
        Multiset mo79698g() {
            return this.f86623b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Multisets.m80826e(mo79698g().entrySet().iterator());
        }
    }

    protected ForwardingMultiset() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingCollection
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public abstract Multiset mo80088M();

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: R1 */
    public int mo79679R1(Object obj) {
        return mo80088M().mo79679R1(obj);
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: X0 */
    public int mo79680X0(Object obj, int i3) {
        return mo80088M().mo79680X0(obj, i3);
    }

    public Set entrySet() {
        return mo80088M().entrySet();
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public boolean equals(Object obj) {
        return obj == this || mo80088M().equals(obj);
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public int hashCode() {
        return mo80088M().hashCode();
    }

    /* JADX INFO: renamed from: i */
    public Set mo79697i() {
        return mo80088M().mo79697i();
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: q */
    public int mo79686q(Object obj, int i3) {
        return mo80088M().mo79686q(obj, i3);
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: r0 */
    public boolean mo79687r0(Object obj, int i3, int i4) {
        return mo80088M().mo79687r0(obj, i3, i4);
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: w1 */
    public int mo79688w1(Object obj, int i3) {
        return mo80088M().mo79688w1(obj, i3);
    }
}
