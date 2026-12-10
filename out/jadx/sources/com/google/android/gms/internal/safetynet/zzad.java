package com.google.android.gms.internal.safetynet;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.safetynet.SafetyNetApi;

/* JADX INFO: loaded from: classes6.dex */
public final class zzad implements SafetyNetApi.VerifyAppsUserResult {
    private Status zza;
    private boolean zzb;

    public zzad() {
    }

    public zzad(Status status, boolean z2) {
        this.zza = status;
        this.zzb = z2;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.zza;
    }

    @Override // com.google.android.gms.safetynet.SafetyNetApi.VerifyAppsUserResult
    public final boolean isVerifyAppsEnabled() {
        Status status = this.zza;
        if (status == null || !status.isSuccess()) {
            return false;
        }
        return this.zzb;
    }
}
