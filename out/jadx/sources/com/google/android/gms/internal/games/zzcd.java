package com.google.android.gms.internal.games;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes10.dex */
abstract class zzcd extends com.google.android.gms.games.zzj {
    /* synthetic */ zzcd(GoogleApiClient googleApiClient, zzcc zzccVar) {
        super(googleApiClient);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ Result createFailedResult(Status status) {
        return new zzcb(this, status);
    }
}
