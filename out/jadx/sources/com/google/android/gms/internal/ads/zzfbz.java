package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfbz implements zzfck {

    @Nullable
    private zzcvt zza;

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized zzcvt zzd() {
        return this.zza;
    }

    public final synchronized ListenableFuture zzb(zzfcl zzfclVar, zzfcj zzfcjVar, @Nullable zzcvt zzcvtVar) {
        zzcsy zzcsyVarZzb;
        try {
            if (zzcvtVar != null) {
                this.zza = zzcvtVar;
            } else {
                this.zza = (zzcvt) zzfcjVar.zza(zzfclVar.zzb).zzh();
            }
            zzcsyVarZzb = this.zza.zzb();
        } catch (Throwable th) {
            throw th;
        }
        return zzcsyVarZzb.zzi(zzcsyVarZzb.zzj());
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    public final /* bridge */ /* synthetic */ ListenableFuture zzc(zzfcl zzfclVar, zzfcj zzfcjVar, @Nullable Object obj) {
        return zzb(zzfclVar, zzfcjVar, null);
    }
}
