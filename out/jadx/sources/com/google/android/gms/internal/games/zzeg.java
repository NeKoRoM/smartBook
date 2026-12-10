package com.google.android.gms.internal.games;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes5.dex */
abstract class zzeg extends com.google.android.gms.games.zzj {
    /* synthetic */ zzeg(GoogleApiClient googleApiClient, zzef zzefVar) {
        super(googleApiClient);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ Result createFailedResult(Status status) {
        return new zzee(this, status);
    }
}
