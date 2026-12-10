package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes.dex */
abstract class zzafb {
    protected final zzadx zza;

    protected zzafb(zzadx zzadxVar) {
        this.zza = zzadxVar;
    }

    protected abstract boolean zza(zzed zzedVar) throws zzbh;

    protected abstract boolean zzb(zzed zzedVar, long j3) throws zzbh;

    public final boolean zzf(zzed zzedVar, long j3) throws zzbh {
        return zza(zzedVar) && zzb(zzedVar, j3);
    }
}
