package com.google.android.gms.internal.games;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes9.dex */
abstract class zzcj extends com.google.android.gms.games.zzj {
    /* synthetic */ zzcj(GoogleApiClient googleApiClient, zzci zzciVar) {
        super(googleApiClient);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ Result createFailedResult(Status status) {
        return new zzch(this, status);
    }
}
