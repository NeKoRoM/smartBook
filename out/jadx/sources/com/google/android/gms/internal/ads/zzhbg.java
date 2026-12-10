package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
final class zzhbg implements Iterator {
    final /* synthetic */ zzhbj zza;
    private int zzb = -1;
    private boolean zzc;
    private Iterator zzd;

    /* synthetic */ zzhbg(zzhbj zzhbjVar, zzhbi zzhbiVar) {
        this.zza = zzhbjVar;
    }

    private final Iterator zza() {
        if (this.zzd == null) {
            this.zzd = this.zza.zzc.entrySet().iterator();
        }
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i3 = this.zzb + 1;
        zzhbj zzhbjVar = this.zza;
        if (i3 >= zzhbjVar.zzb) {
            return !zzhbjVar.zzc.isEmpty() && zza().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int i3 = this.zzb + 1;
        this.zzb = i3;
        zzhbj zzhbjVar = this.zza;
        return i3 < zzhbjVar.zzb ? (zzhbf) zzhbjVar.zza[i3] : (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzc) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzc = false;
        this.zza.zzo();
        int i3 = this.zzb;
        zzhbj zzhbjVar = this.zza;
        if (i3 >= zzhbjVar.zzb) {
            zza().remove();
        } else {
            this.zzb = i3 - 1;
            zzhbjVar.zzm(i3);
        }
    }
}
