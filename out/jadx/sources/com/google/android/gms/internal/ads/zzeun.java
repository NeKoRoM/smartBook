package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class zzeun implements zzevz {
    private final zzevz zza;
    private final long zzb;
    private final ScheduledExecutorService zzc;

    public zzeun(zzevz zzevzVar, long j3, ScheduledExecutorService scheduledExecutorService) {
        this.zza = zzevzVar;
        this.zzb = j3;
        this.zzc = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final int zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final ListenableFuture zzb() {
        ListenableFuture listenableFutureZzb = this.zza.zzb();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcq)).booleanValue()) {
            timeUnit = TimeUnit.MICROSECONDS;
        }
        long j3 = this.zzb;
        if (j3 > 0) {
            listenableFutureZzb = zzgei.zzo(listenableFutureZzb, j3, timeUnit, this.zzc);
        }
        return zzgei.zzf(listenableFutureZzb, Throwable.class, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzeum
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzc((Throwable) obj);
            }
        }, zzcaj.zzf);
    }

    final /* synthetic */ ListenableFuture zzc(Throwable th) throws Exception {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcp)).booleanValue()) {
            zzevz zzevzVar = this.zza;
            com.google.android.gms.ads.internal.zzv.zzp().zzw(th, "OptionalSignalTimeout:" + zzevzVar.zza());
        }
        return zzgei.zzh(null);
    }
}
