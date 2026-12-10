package com.google.android.gms.internal.games;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes10.dex */
abstract class zzea extends com.google.android.gms.games.zzj {
    /* synthetic */ zzea(GoogleApiClient googleApiClient, zzdz zzdzVar) {
        super(googleApiClient);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ Result createFailedResult(Status status) {
        return new zzdy(this, status);
    }
}
