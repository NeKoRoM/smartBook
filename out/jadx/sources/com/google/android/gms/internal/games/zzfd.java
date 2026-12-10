package com.google.android.gms.internal.games;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes9.dex */
abstract class zzfd extends com.google.android.gms.games.zzj {
    /* synthetic */ zzfd(GoogleApiClient googleApiClient, zzfc zzfcVar) {
        super(googleApiClient);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ Result createFailedResult(Status status) {
        return new zzfb(this, status);
    }
}
