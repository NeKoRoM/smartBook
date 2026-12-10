package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfes {
    private final Clock zza;
    private final Object zzb = new Object();
    private volatile int zzd = 1;
    private volatile long zzc = 0;

    public zzfes(Clock clock) {
        this.zza = clock;
    }

    private final void zze() {
        long jCurrentTimeMillis = this.zza.currentTimeMillis();
        synchronized (this.zzb) {
            try {
                if (this.zzd == 3) {
                    if (this.zzc + ((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfQ)).longValue() <= jCurrentTimeMillis) {
                        this.zzd = 1;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzf(int i3, int i4) {
        zze();
        Object obj = this.zzb;
        long jCurrentTimeMillis = this.zza.currentTimeMillis();
        synchronized (obj) {
            try {
                if (this.zzd != i3) {
                    return;
                }
                this.zzd = i4;
                if (this.zzd == 3) {
                    this.zzc = jCurrentTimeMillis;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zza() {
        zzf(2, 3);
    }

    public final void zzb(boolean z2) {
        if (z2) {
            zzf(1, 2);
        } else {
            zzf(2, 1);
        }
    }

    public final boolean zzc() {
        boolean z2;
        synchronized (this.zzb) {
            zze();
            z2 = this.zzd == 3;
        }
        return z2;
    }

    public final boolean zzd() {
        boolean z2;
        synchronized (this.zzb) {
            zze();
            z2 = this.zzd == 2;
        }
        return z2;
    }
}
