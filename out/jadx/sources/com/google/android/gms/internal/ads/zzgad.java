package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes11.dex */
final class zzgad extends AbstractSequentialList implements Serializable {
    final List zza;
    final zzfwh zzb;

    zzgad(List list, zzfwh zzfwhVar) {
        list.getClass();
        this.zza = list;
        this.zzb = zzfwhVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.zza.isEmpty();
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i3) {
        return new zzgac(this, this.zza.listIterator(i3));
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i3, int i4) {
        this.zza.subList(i3, i4).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }
}
