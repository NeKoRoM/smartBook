package com.google.android.gms.internal.safetynet;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.safetynet.SafeBrowsingData;

/* JADX INFO: loaded from: classes8.dex */
final class zzy extends zzd {
    final /* synthetic */ zzz zza;

    zzy(zzz zzzVar) {
        this.zza = zzzVar;
    }

    @Override // com.google.android.gms.internal.safetynet.zzd, com.google.android.gms.internal.safetynet.zzg
    public final void zzj(Status status, SafeBrowsingData safeBrowsingData) {
        this.zza.setResult(new zzac(status, safeBrowsingData));
    }
}
