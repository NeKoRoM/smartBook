package com.google.android.gms.internal.ads;

import java.util.Random;

/* JADX INFO: loaded from: classes9.dex */
public final class zzflx {
    private final long zza;
    private final long zzb;
    private long zzd;
    private final Random zze = new Random();
    private long zzc = 0;

    public zzflx(long j3, double d3, long j4, double d4) {
        this.zza = j3;
        this.zzb = j4;
        zzc();
    }

    public final long zza() {
        double d3 = this.zzd;
        double d4 = 0.2d * d3;
        long j3 = (long) (d3 + d4);
        long j4 = (long) (d3 - d4);
        return j4 + ((long) (this.zze.nextDouble() * ((j3 - j4) + 1)));
    }

    public final void zzb() {
        double d3 = this.zzd;
        this.zzd = Math.min((long) (d3 + d3), this.zzb);
        this.zzc++;
    }

    public final void zzc() {
        this.zzd = this.zza;
        this.zzc = 0L;
    }

    public final boolean zzd() {
        return this.zzc > ((long) ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzw)).intValue()) && this.zzd >= this.zzb;
    }
}
