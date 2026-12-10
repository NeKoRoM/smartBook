package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes11.dex */
public final class zzly {
    private final zzz zza;
    private final SparseArray zzb;

    public zzly(zzz zzzVar, SparseArray sparseArray) {
        this.zza = zzzVar;
        SparseArray sparseArray2 = new SparseArray(zzzVar.zzb());
        for (int i3 = 0; i3 < zzzVar.zzb(); i3++) {
            int iZza = zzzVar.zza(i3);
            zzlx zzlxVar = (zzlx) sparseArray.get(iZza);
            zzlxVar.getClass();
            sparseArray2.append(iZza, zzlxVar);
        }
        this.zzb = sparseArray2;
    }

    public final int zza(int i3) {
        return this.zza.zza(i3);
    }

    public final int zzb() {
        return this.zza.zzb();
    }

    public final zzlx zzc(int i3) {
        zzlx zzlxVar = (zzlx) this.zzb.get(i3);
        zzlxVar.getClass();
        return zzlxVar;
    }

    public final boolean zzd(int i3) {
        return this.zza.zzc(i3);
    }
}
