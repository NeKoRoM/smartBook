package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes13.dex */
public final class zzfca implements zzfck {
    private final zzfck zza;

    @Nullable
    private zzcvt zzb;

    public zzfca(zzfck zzfckVar) {
        this.zza = zzfckVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized zzcvt zzd() {
        return this.zzb;
    }

    public final synchronized ListenableFuture zzb(zzfcl zzfclVar, zzfcj zzfcjVar, @Nullable zzcvt zzcvtVar) {
        this.zzb = zzcvtVar;
        if (zzfclVar.zza == null) {
            return ((zzfbz) this.zza).zzb(zzfclVar, zzfcjVar, zzcvtVar);
        }
        zzcsy zzcsyVarZzb = zzcvtVar.zzb();
        return zzcsyVarZzb.zzi(zzcsyVarZzb.zzk(zzgei.zzh(zzfclVar.zza)));
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    public final /* bridge */ /* synthetic */ ListenableFuture zzc(zzfcl zzfclVar, zzfcj zzfcjVar, @Nullable Object obj) {
        return zzb(zzfclVar, zzfcjVar, null);
    }
}
