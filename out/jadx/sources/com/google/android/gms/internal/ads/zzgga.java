package com.google.android.gms.internal.ads;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class zzgga {
    private boolean zza;

    @Nullable
    private final zzggj zzd;
    private final zzgfy zzb = zzgfy.zza;
    private zzggb zze = null;

    @Nullable
    private zzggc zzf = null;

    @Nullable
    private final zzgfw zzc = null;

    /* synthetic */ zzgga(zzggj zzggjVar, zzgge zzggeVar) {
        this.zzd = zzggjVar;
    }

    static /* bridge */ /* synthetic */ zzgfw zza(zzgga zzggaVar) {
        zzgfw zzgfwVar = zzggaVar.zzc;
        return null;
    }

    public final zzgga zzc() {
        zzggc zzggcVar = this.zzf;
        if (zzggcVar != null) {
            zzggcVar.zzd();
        }
        this.zza = true;
        return this;
    }

    public final zzgga zzd() {
        this.zze = zzggb.zza;
        return this;
    }
}
