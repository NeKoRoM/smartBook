package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public final class zzdwv {
    private final zzges zza;
    private final zzges zzb;
    private final zzdyd zzc;
    private final zzhfr zzd;

    public zzdwv(zzges zzgesVar, zzges zzgesVar2, zzdyd zzdydVar, zzhfr zzhfrVar) {
        this.zza = zzgesVar;
        this.zzb = zzgesVar2;
        this.zzc = zzdydVar;
        this.zzd = zzhfrVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ zzdyx zza(zzbvx zzbvxVar) throws Exception {
        return (zzdyx) this.zzc.zza(zzbvxVar).get(((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfx)).intValue(), TimeUnit.SECONDS);
    }

    final /* synthetic */ ListenableFuture zzb(final zzbvx zzbvxVar, int i3, zzdyw zzdywVar) throws Exception {
        Bundle bundle;
        if (zzbvxVar != null && (bundle = zzbvxVar.zzm) != null) {
            bundle.putBoolean("ls", true);
        }
        return zzgei.zzn(((zzebg) this.zzd.zzb()).zzc(zzbvxVar, i3), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdwr
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return zzgei.zzh(new zzdyx((InputStream) obj, zzbvxVar));
            }
        }, this.zzb);
    }

    public final ListenableFuture zzc(final zzbvx zzbvxVar) {
        String str = zzbvxVar.zzd;
        com.google.android.gms.ads.internal.zzv.zzq();
        ListenableFuture listenableFutureZzg = com.google.android.gms.ads.internal.util.zzs.zzC(str) ? zzgei.zzg(new zzdyw(1)) : zzgei.zzf(this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdws
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zza(zzbvxVar);
            }
        }), ExecutionException.class, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdwt
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return zzgei.zzg(((ExecutionException) obj).getCause());
            }
        }, this.zzb);
        final int callingUid = Binder.getCallingUid();
        return zzgei.zzf(listenableFutureZzg, zzdyw.class, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdwu
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzb(zzbvxVar, callingUid, (zzdyw) obj);
            }
        }, this.zzb);
    }
}
