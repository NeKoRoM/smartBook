package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes13.dex */
public final class zzdxd implements zzhfx {
    private final zzhgp zza;
    private final zzhgp zzb;
    private final zzhgp zzc;
    private final zzhgp zzd;

    public zzdxd(zzhgp zzhgpVar, zzhgp zzhgpVar2, zzhgp zzhgpVar3, zzhgp zzhgpVar4, zzhgp zzhgpVar5) {
        this.zza = zzhgpVar;
        this.zzb = zzhgpVar2;
        this.zzc = zzhgpVar3;
        this.zzd = zzhgpVar4;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x004f  */
    /* JADX WARN: Code duplicated, block: B:8:0x006d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0077  */
    @Override // com.google.android.gms.internal.ads.zzhgp, com.google.android.gms.internal.ads.zzhgo
    public final /* synthetic */ Object zzb() {
        ListenableFuture listenableFutureZzb;
        final zzavc zzavcVar = (zzavc) this.zza.zzb();
        final Context contextZza = ((zzchq) this.zzb).zza();
        zzffo zzffoVarZza = ((zzcwd) this.zzc).zza();
        long jLongValue = ((Long) this.zzd.zzb()).longValue();
        zzges zzgesVarZzc = zzfin.zzc();
        int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcN)).intValue();
        if (iIntValue != -1) {
            if (Integer.toString(iIntValue).equals(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzc(zzffoVarZza.zzd)))) {
                if (com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis() - jLongValue < ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcP)).intValue()) {
                    listenableFutureZzb = zzgesVarZzc.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdwx
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return zzavcVar.zzc().zzg(contextZza);
                        }
                    });
                } else {
                    listenableFutureZzb = zzgesVarZzc.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdwy
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return zzavcVar.zzc().zzf(contextZza);
                        }
                    });
                }
            } else {
                listenableFutureZzb = zzgesVarZzc.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdwy
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return zzavcVar.zzc().zzf(contextZza);
                    }
                });
            }
        } else {
            if (com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis() - jLongValue < ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcP)).intValue()) {
                listenableFutureZzb = zzgesVarZzc.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdwx
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return zzavcVar.zzc().zzg(contextZza);
                    }
                });
            } else {
                listenableFutureZzb = zzgesVarZzc.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdwy
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return zzavcVar.zzc().zzf(contextZza);
                    }
                });
            }
        }
        zzhgf.zzb(listenableFutureZzb);
        return listenableFutureZzb;
    }
}
