package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface Multiset<E> extends Collection<E> {

    /* JADX INFO: loaded from: classes10.dex */
    public interface Entry<E> {
        /* JADX INFO: renamed from: a */
        Object mo80032a();

        int getCount();

        String toString();
    }

    /* JADX INFO: renamed from: R1 */
    int mo79679R1(Object obj);

    /* JADX INFO: renamed from: X0 */
    int mo79680X0(Object obj, int i3);

    boolean contains(Object obj);

    @Override // java.util.Collection
    boolean containsAll(Collection collection);

    Set entrySet();

    boolean equals(Object obj);

    int hashCode();

    /* JADX INFO: renamed from: i */
    Set mo79697i();

    Iterator iterator();

    /* JADX INFO: renamed from: q */
    int mo79686q(Object obj, int i3);

    /* JADX INFO: renamed from: r0 */
    boolean mo79687r0(Object obj, int i3, int i4);

    boolean remove(Object obj);

    int size();

    /* JADX INFO: renamed from: w1 */
    int mo79688w1(Object obj, int i3);
}
