package com.google.android.gms.games;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.internal.games.zzfp;

/* JADX INFO: loaded from: classes10.dex */
@zzfp
@Deprecated
public interface GamesMetadata {

    /* JADX INFO: loaded from: classes4.dex */
    @zzfp
    @Deprecated
    public interface LoadGamesResult extends Result, Releasable {
        @NonNull
        @zzfp
        GameBuffer getGames();
    }

    @NonNull
    @zzfp
    Game getCurrentGame(@NonNull GoogleApiClient googleApiClient);

    @NonNull
    @zzfp
    PendingResult<LoadGamesResult> loadGame(@NonNull GoogleApiClient googleApiClient);
}
