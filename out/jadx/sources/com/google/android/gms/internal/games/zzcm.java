package com.google.android.gms.internal.games;

import android.content.Intent;
import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.games.Games;
import com.google.android.gms.games.leaderboard.LeaderboardScoreBuffer;
import com.google.android.gms.games.leaderboard.Leaderboards;

/* JADX INFO: loaded from: classes13.dex */
public final class zzcm implements Leaderboards {
    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final Intent getAllLeaderboardsIntent(GoogleApiClient googleApiClient) {
        return Games.zzd(googleApiClient, true).zzu();
    }

    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final Intent getLeaderboardIntent(GoogleApiClient googleApiClient, String str) {
        return Games.zzd(googleApiClient, true).zzy(str, -1, -1);
    }

    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final Intent getLeaderboardIntent(GoogleApiClient googleApiClient, String str, int i3) {
        return Games.zzd(googleApiClient, true).zzy(str, i3, -1);
    }

    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final Intent getLeaderboardIntent(GoogleApiClient googleApiClient, String str, int i3, int i4) {
        return Games.zzd(googleApiClient, true).zzy(str, i3, i4);
    }

    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final PendingResult<Leaderboards.LoadPlayerScoreResult> loadCurrentPlayerLeaderboardScore(GoogleApiClient googleApiClient, String str, int i3, int i4) {
        return googleApiClient.enqueue(new zzbw(this, googleApiClient, str, i3, i4));
    }

    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final PendingResult<Leaderboards.LeaderboardMetadataResult> loadLeaderboardMetadata(GoogleApiClient googleApiClient, String str, boolean z2) {
        return googleApiClient.enqueue(new zzbv(this, googleApiClient, str, z2));
    }

    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final PendingResult<Leaderboards.LeaderboardMetadataResult> loadLeaderboardMetadata(GoogleApiClient googleApiClient, boolean z2) {
        return googleApiClient.enqueue(new zzbu(this, googleApiClient, z2));
    }

    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final PendingResult<Leaderboards.LoadScoresResult> loadMoreScores(GoogleApiClient googleApiClient, LeaderboardScoreBuffer leaderboardScoreBuffer, int i3, int i4) {
        return googleApiClient.enqueue(new zzbz(this, googleApiClient, leaderboardScoreBuffer, i3, i4));
    }

    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final PendingResult<Leaderboards.LoadScoresResult> loadPlayerCenteredScores(GoogleApiClient googleApiClient, String str, int i3, int i4, int i5) {
        return googleApiClient.enqueue(new zzby(this, googleApiClient, str, i3, i4, i5, false));
    }

    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final PendingResult<Leaderboards.LoadScoresResult> loadPlayerCenteredScores(GoogleApiClient googleApiClient, String str, int i3, int i4, int i5, boolean z2) {
        return googleApiClient.enqueue(new zzby(this, googleApiClient, str, i3, i4, i5, z2));
    }

    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final PendingResult<Leaderboards.LoadScoresResult> loadTopScores(GoogleApiClient googleApiClient, String str, int i3, int i4, int i5) {
        return googleApiClient.enqueue(new zzbx(this, googleApiClient, str, i3, i4, i5, false));
    }

    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final PendingResult<Leaderboards.LoadScoresResult> loadTopScores(GoogleApiClient googleApiClient, String str, int i3, int i4, int i5, boolean z2) {
        return googleApiClient.enqueue(new zzbx(this, googleApiClient, str, i3, i4, i5, z2));
    }

    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final void submitScore(GoogleApiClient googleApiClient, String str, long j3) {
        com.google.android.gms.games.internal.zzbz zzbzVarZzd = Games.zzd(googleApiClient, false);
        if (zzbzVarZzd != null) {
            try {
                zzbzVarZzd.zzaX(null, str, j3, null);
            } catch (RemoteException unused) {
                zzft.zzd("LeaderboardsImpl", "service died");
            }
        }
    }

    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final void submitScore(GoogleApiClient googleApiClient, String str, long j3, String str2) {
        com.google.android.gms.games.internal.zzbz zzbzVarZzd = Games.zzd(googleApiClient, false);
        if (zzbzVarZzd != null) {
            try {
                zzbzVarZzd.zzaX(null, str, j3, str2);
            } catch (RemoteException unused) {
                zzft.zzd("LeaderboardsImpl", "service died");
            }
        }
    }

    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final PendingResult<Leaderboards.SubmitScoreResult> submitScoreImmediate(GoogleApiClient googleApiClient, String str, long j3) {
        return googleApiClient.execute(new zzca(this, googleApiClient, str, j3, null));
    }

    @Override // com.google.android.gms.games.leaderboard.Leaderboards
    public final PendingResult<Leaderboards.SubmitScoreResult> submitScoreImmediate(GoogleApiClient googleApiClient, String str, long j3, String str2) {
        return googleApiClient.execute(new zzca(this, googleApiClient, str, j3, str2));
    }
}
