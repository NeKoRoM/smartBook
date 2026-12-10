package com.google.android.gms.internal.safetynet;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes9.dex */
final class zzw extends zzd {
    final /* synthetic */ zzx zza;

    zzw(zzx zzxVar) {
        this.zza = zzxVar;
    }

    @Override // com.google.android.gms.internal.safetynet.zzd, com.google.android.gms.internal.safetynet.zzg
    public final void zzh(Status status, com.google.android.gms.safetynet.zzf zzfVar) {
        this.zza.setResult(new zzab(status, zzfVar));
    }
}
