package com.google.android.gms.internal.games;

import android.annotation.SuppressLint;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.games.Games;
import com.google.android.gms.games.event.Events;

/* JADX INFO: loaded from: classes6.dex */
public final class zzar implements Events {
    @Override // com.google.android.gms.games.event.Events
    @SuppressLint({"MissingRemoteException"})
    public final void increment(GoogleApiClient googleApiClient, String str, int i3) {
        com.google.android.gms.games.internal.zzbz zzbzVarZzc = Games.zzc(googleApiClient, false);
        if (zzbzVarZzc == null) {
            return;
        }
        if (zzbzVarZzc.isConnected()) {
            zzbzVarZzc.zzab(str, i3);
        } else {
            googleApiClient.execute(new zzak(this, googleApiClient, str, i3));
        }
    }

    @Override // com.google.android.gms.games.event.Events
    public final PendingResult<Events.LoadEventsResult> load(GoogleApiClient googleApiClient, boolean z2) {
        return googleApiClient.enqueue(new zzaj(this, googleApiClient, z2));
    }

    @Override // com.google.android.gms.games.event.Events
    public final PendingResult<Events.LoadEventsResult> loadByIds(GoogleApiClient googleApiClient, boolean z2, String... strArr) {
        return googleApiClient.enqueue(new zzai(this, googleApiClient, z2, strArr));
    }
}
