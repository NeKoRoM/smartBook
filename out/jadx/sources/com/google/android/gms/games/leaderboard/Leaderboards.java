package com.google.android.gms.games.leaderboard;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.internal.games.zzfp;

/* JADX INFO: loaded from: classes4.dex */
@zzfp
@Deprecated
public interface Leaderboards {

    /* JADX INFO: loaded from: classes9.dex */
    @zzfp
    @Deprecated
    public interface LeaderboardMetadataResult extends Result, Releasable {
        @NonNull
        @zzfp
        LeaderboardBuffer getLeaderboards();
    }

    /* JADX INFO: loaded from: classes6.dex */
    @zzfp
    @Deprecated
    public interface LoadPlayerScoreResult extends Result {
        @NonNull
        @zzfp
        LeaderboardScore getScore();
    }

    /* JADX INFO: loaded from: classes12.dex */
    @zzfp
    @Deprecated
    public interface LoadScoresResult extends Result, Releasable {
        @Nullable
        @zzfp
        Leaderboard getLeaderboard();

        @NonNull
        @zzfp
        LeaderboardScoreBuffer getScores();
    }

    /* JADX INFO: loaded from: classes10.dex */
    @zzfp
    @Deprecated
    public interface SubmitScoreResult extends Result, Releasable {
        @NonNull
        @zzfp
        ScoreSubmissionData getScoreData();
    }

    @NonNull
    @zzfp
    Intent getAllLeaderboardsIntent(@NonNull GoogleApiClient googleApiClient);

    @NonNull
    @zzfp
    Intent getLeaderboardIntent(@NonNull GoogleApiClient googleApiClient, @NonNull String str);

    @NonNull
    @zzfp
    Intent getLeaderboardIntent(@NonNull GoogleApiClient googleApiClient, @NonNull String str, int i3);

    @NonNull
    @zzfp
    Intent getLeaderboardIntent(@NonNull GoogleApiClient googleApiClient, @NonNull String str, int i3, int i4);

    @NonNull
    @zzfp
    PendingResult<LoadPlayerScoreResult> loadCurrentPlayerLeaderboardScore(@NonNull GoogleApiClient googleApiClient, @NonNull String str, int i3, int i4);

    @NonNull
    @zzfp
    PendingResult<LeaderboardMetadataResult> loadLeaderboardMetadata(@NonNull GoogleApiClient googleApiClient, @NonNull String str, boolean z2);

    @NonNull
    @zzfp
    PendingResult<LeaderboardMetadataResult> loadLeaderboardMetadata(@NonNull GoogleApiClient googleApiClient, boolean z2);

    @NonNull
    @zzfp
    PendingResult<LoadScoresResult> loadMoreScores(@NonNull GoogleApiClient googleApiClient, @NonNull LeaderboardScoreBuffer leaderboardScoreBuffer, int i3, int i4);

    @NonNull
    @zzfp
    PendingResult<LoadScoresResult> loadPlayerCenteredScores(@NonNull GoogleApiClient googleApiClient, @NonNull String str, int i3, int i4, int i5);

    @NonNull
    @zzfp
    PendingResult<LoadScoresResult> loadPlayerCenteredScores(@NonNull GoogleApiClient googleApiClient, @NonNull String str, int i3, int i4, int i5, boolean z2);

    @NonNull
    @zzfp
    PendingResult<LoadScoresResult> loadTopScores(@NonNull GoogleApiClient googleApiClient, @NonNull String str, int i3, int i4, int i5);

    @NonNull
    @zzfp
    PendingResult<LoadScoresResult> loadTopScores(@NonNull GoogleApiClient googleApiClient, @NonNull String str, int i3, int i4, int i5, boolean z2);

    @zzfp
    void submitScore(@NonNull GoogleApiClient googleApiClient, @NonNull String str, long j3);

    @zzfp
    void submitScore(@NonNull GoogleApiClient googleApiClient, @NonNull String str, long j3, @NonNull String str2);

    @NonNull
    @zzfp
    PendingResult<SubmitScoreResult> submitScoreImmediate(@NonNull GoogleApiClient googleApiClient, @NonNull String str, long j3);

    @NonNull
    @zzfp
    PendingResult<SubmitScoreResult> submitScoreImmediate(@NonNull GoogleApiClient googleApiClient, @NonNull String str, long j3, @NonNull String str2);
}
