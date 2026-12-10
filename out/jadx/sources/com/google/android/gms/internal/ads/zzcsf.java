package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class zzcsf {
    private final Executor zza;
    private final ScheduledExecutorService zzb;
    private final ListenableFuture zzc;
    private volatile boolean zzd = true;

    public zzcsf(Executor executor, ScheduledExecutorService scheduledExecutorService, ListenableFuture listenableFuture) {
        this.zza = executor;
        this.zzb = scheduledExecutorService;
        this.zzc = listenableFuture;
    }

    static /* bridge */ /* synthetic */ void zzb(final zzcsf zzcsfVar, List list, final zzgee zzgeeVar) {
        if (list == null || list.isEmpty()) {
            zzcsfVar.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcsa
                @Override // java.lang.Runnable
                public final void run() {
                    zzgeeVar.zza(new zzdwn(3));
                }
            });
            return;
        }
        ListenableFuture listenableFutureZzh = zzgei.zzh(null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final ListenableFuture listenableFuture = (ListenableFuture) it.next();
            listenableFutureZzh = zzgei.zzn(zzgei.zzf(listenableFutureZzh, Throwable.class, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzcsb
                @Override // com.google.android.gms.internal.ads.zzgdp
                public final ListenableFuture zza(Object obj) {
                    zzgeeVar.zza((Throwable) obj);
                    return zzgei.zzh(null);
                }
            }, zzcsfVar.zza), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzcsc
                @Override // com.google.android.gms.internal.ads.zzgdp
                public final ListenableFuture zza(Object obj) {
                    return this.zza.zza(zzgeeVar, listenableFuture, (zzcrq) obj);
                }
            }, zzcsfVar.zza);
        }
        zzgei.zzr(listenableFutureZzh, new zzcse(zzcsfVar, zzgeeVar), zzcsfVar.zza);
    }

    final /* synthetic */ ListenableFuture zza(zzgee zzgeeVar, ListenableFuture listenableFuture, zzcrq zzcrqVar) throws Exception {
        if (zzcrqVar != null) {
            zzgeeVar.zzb(zzcrqVar);
        }
        return zzgei.zzo(listenableFuture, ((Long) zzbfa.zza.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzb);
    }

    final /* synthetic */ void zzd() {
        this.zzd = false;
    }

    public final void zze(zzgee zzgeeVar) {
        zzgei.zzr(this.zzc, new zzcsd(this, zzgeeVar), this.zza);
    }

    public final boolean zzf() {
        return this.zzd;
    }
}
