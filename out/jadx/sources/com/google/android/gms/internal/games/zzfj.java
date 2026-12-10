package com.google.android.gms.internal.games;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes12.dex */
abstract class zzfj extends com.google.android.gms.games.zzj {
    /* synthetic */ zzfj(GoogleApiClient googleApiClient, zzfi zzfiVar) {
        super(googleApiClient);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ Result createFailedResult(Status status) {
        return new zzfh(this, status);
    }
}
