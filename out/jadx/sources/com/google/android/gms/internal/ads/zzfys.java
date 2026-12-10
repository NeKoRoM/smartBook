package com.google.android.gms.internal.ads;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
abstract class zzfys implements Iterator {
    int zzb;
    int zzc;
    int zzd = -1;
    final /* synthetic */ zzfyx zze;

    /* synthetic */ zzfys(zzfyx zzfyxVar, zzfyw zzfywVar) {
        this.zze = zzfyxVar;
        this.zzb = zzfyxVar.zzf;
        this.zzc = zzfyxVar.zze();
    }

    private final void zzb() {
        if (this.zze.zzf != this.zzb) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzc >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        zzb();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i3 = this.zzc;
        this.zzd = i3;
        Object objZza = zza(i3);
        this.zzc = this.zze.zzf(this.zzc);
        return objZza;
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzb();
        zzfwq.zzl(this.zzd >= 0, "no calls to next() since the last call to remove()");
        this.zzb += 32;
        int i3 = this.zzd;
        zzfyx zzfyxVar = this.zze;
        zzfyxVar.remove(zzfyx.zzg(zzfyxVar, i3));
        this.zzc--;
        this.zzd = -1;
    }

    abstract Object zza(int i3);
}
