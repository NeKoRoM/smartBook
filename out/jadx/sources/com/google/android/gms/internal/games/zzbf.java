package com.google.android.gms.internal.games;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes5.dex */
abstract class zzbf extends com.google.android.gms.games.zzj {
    /* synthetic */ zzbf(GoogleApiClient googleApiClient, zzbe zzbeVar) {
        super(googleApiClient);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ Result createFailedResult(Status status) {
        return new zzbd(this, status);
    }
}
