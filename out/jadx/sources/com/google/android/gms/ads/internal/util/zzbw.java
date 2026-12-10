package com.google.android.gms.ads.internal.util;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbw {
    private long zza;
    private long zzb = Long.MIN_VALUE;
    private final Object zzc = new Object();

    public zzbw(long j3) {
        this.zza = j3;
    }

    public final void zza(long j3) {
        synchronized (this.zzc) {
            this.zza = j3;
        }
    }

    public final boolean zzb() {
        synchronized (this.zzc) {
            try {
                long jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime();
                if (this.zzb + this.zza > jElapsedRealtime) {
                    return false;
                }
                this.zzb = jElapsedRealtime;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
