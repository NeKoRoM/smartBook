package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class zzeto implements zzevz {
    private final zzges zza;
    private final zzdvk zzb;

    zzeto(zzges zzgesVar, zzdvk zzdvkVar) {
        this.zza = zzgesVar;
        this.zzb = zzdvkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final int zza() {
        return 23;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final ListenableFuture zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzetn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    final /* synthetic */ zzetp zzc() throws Exception {
        zzdvk zzdvkVar = this.zzb;
        String strZzc = zzdvkVar.zzc();
        boolean zZzr = zzdvkVar.zzr();
        boolean zZzl = com.google.android.gms.ads.internal.zzv.zzt().zzl();
        zzdvk zzdvkVar2 = this.zzb;
        return new zzetp(strZzc, zZzr, zZzl, zzdvkVar2.zzp(), zzdvkVar2.zzs());
    }
}
