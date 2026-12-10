package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class zzdxq {
    private final ScheduledExecutorService zza;
    private final zzges zzb;
    private final zzges zzc;
    private final zzdyj zzd;
    private final zzhfr zze;

    public zzdxq(ScheduledExecutorService scheduledExecutorService, zzges zzgesVar, zzges zzgesVar2, zzdyj zzdyjVar, zzhfr zzhfrVar) {
        this.zza = scheduledExecutorService;
        this.zzb = zzgesVar;
        this.zzc = zzgesVar2;
        this.zzd = zzdyjVar;
        this.zze = zzhfrVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ zzdyx zza(zzbvx zzbvxVar) throws Exception {
        return (zzdyx) this.zzd.zza(zzbvxVar).get(((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfx)).intValue(), TimeUnit.SECONDS);
    }

    final /* synthetic */ ListenableFuture zzb(final zzbvx zzbvxVar, int i3, Throwable th) throws Exception {
        Bundle bundle;
        if (zzbvxVar != null && (bundle = zzbvxVar.zzm) != null) {
            bundle.putBoolean("ls", true);
        }
        return zzgei.zzn(((zzebg) this.zze.zzb()).zzd(zzbvxVar, i3), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdxn
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return zzgei.zzh(new zzdyx((InputStream) obj, zzbvxVar));
            }
        }, this.zzb);
    }

    public final ListenableFuture zzc(final zzbvx zzbvxVar) {
        ListenableFuture listenableFutureZzb;
        String str = zzbvxVar.zzd;
        com.google.android.gms.ads.internal.zzv.zzq();
        if (com.google.android.gms.ads.internal.util.zzs.zzC(str)) {
            listenableFutureZzb = zzgei.zzg(new zzdyw(1));
        } else {
            listenableFutureZzb = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhi)).booleanValue() ? this.zzc.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdxo
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.zza(zzbvxVar);
                }
            }) : this.zzd.zza(zzbvxVar);
        }
        final int callingUid = Binder.getCallingUid();
        return (zzgdz) zzgei.zzf((zzgdz) zzgei.zzo(zzgdz.zzu(listenableFutureZzb), ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfx)).intValue(), TimeUnit.SECONDS, this.zza), Throwable.class, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdxp
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzb(zzbvxVar, callingUid, (Throwable) obj);
            }
        }, this.zzb);
    }
}
