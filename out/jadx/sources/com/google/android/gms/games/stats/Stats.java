package com.google.android.gms.games.stats;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.games.zzfp;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
@zzfp
@Deprecated
public interface Stats {

    /* JADX INFO: loaded from: classes12.dex */
    @zzfp
    @Deprecated
    public interface LoadPlayerStatsResult extends Result, Releasable {
        @NonNull
        @zzfp
        PlayerStats getPlayerStats();
    }

    @NonNull
    @zzfp
    PendingResult<LoadPlayerStatsResult> loadPlayerStats(@NonNull GoogleApiClient googleApiClient, boolean z2);
}
