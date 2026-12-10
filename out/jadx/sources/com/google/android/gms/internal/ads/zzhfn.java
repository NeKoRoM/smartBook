package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
final class zzhfn implements Iterator {
    int zza = 0;
    final /* synthetic */ zzhfo zzb;

    zzhfn(zzhfo zzhfoVar) {
        this.zzb = zzhfoVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza < this.zzb.zza.size() || this.zzb.zzb.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.zza >= this.zzb.zza.size()) {
            zzhfo zzhfoVar = this.zzb;
            zzhfoVar.zza.add(zzhfoVar.zzb.next());
            return next();
        }
        zzhfo zzhfoVar2 = this.zzb;
        int i3 = this.zza;
        this.zza = i3 + 1;
        return zzhfoVar2.zza.get(i3);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
