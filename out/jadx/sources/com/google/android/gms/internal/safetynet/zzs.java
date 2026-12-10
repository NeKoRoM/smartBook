package com.google.android.gms.internal.safetynet;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes5.dex */
final class zzs extends zzd {
    final /* synthetic */ zzt zza;

    zzs(zzt zztVar) {
        this.zza = zztVar;
    }

    @Override // com.google.android.gms.internal.safetynet.zzd, com.google.android.gms.internal.safetynet.zzg
    public final void zzb(Status status, boolean z2) {
        this.zza.setResult(new zzad(status, z2));
    }
}
