package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
final class zzbwc implements Callable {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzbwe zzb;

    zzbwc(zzbwe zzbweVar, Context context) {
        this.zza = context;
        this.zzb = zzbweVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x003a  */
    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzbwb zzbwbVarZza;
        zzbwd zzbwdVar = (zzbwd) this.zzb.zza.get(this.zza);
        if (zzbwdVar != null) {
            if (zzbwdVar.zza + ((Long) zzbec.zzd.zze()).longValue() < com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis()) {
                zzbwbVarZza = new zzbwa(this.zza).zza();
            } else {
                zzbwbVarZza = new zzbwa(this.zza, zzbwdVar.zzb).zza();
            }
        } else {
            zzbwbVarZza = new zzbwa(this.zza).zza();
        }
        zzbwe zzbweVar = this.zzb;
        zzbweVar.zza.put(this.zza, new zzbwd(zzbweVar, zzbwbVarZza));
        return zzbwbVarZza;
    }
}
