package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes9.dex */
@VisibleForTesting
public final class zzul extends zzbv {
    private final zzaw zzb;

    public zzul(zzaw zzawVar) {
        this.zzb = zzawVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final int zza(Object obj) {
        return obj == zzuk.zzc ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final int zzb() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final int zzc() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final zzbt zzd(int i3, zzbt zzbtVar, boolean z2) {
        zzbtVar.zzi(z2 ? 0 : null, z2 ? zzuk.zzc : null, 0, C16907C.TIME_UNSET, 0L, zzb.zza, true);
        return zzbtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final zzbu zze(int i3, zzbu zzbuVar, long j3) {
        zzbuVar.zza(zzbu.zza, this.zzb, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET, false, true, null, 0L, C16907C.TIME_UNSET, 0, 0, 0L);
        zzbuVar.zzk = true;
        return zzbuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final Object zzf(int i3) {
        return zzuk.zzc;
    }
}
