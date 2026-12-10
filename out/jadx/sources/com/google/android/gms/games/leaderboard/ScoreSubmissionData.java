package com.google.android.gms.games.leaderboard;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.games.zzfl;
import com.google.android.gms.internal.games.zzfp;

/* JADX INFO: loaded from: classes2.dex */
public final class ScoreSubmissionData {
    private static final String[] zza = {"leaderboardId", "playerId", "timeSpan", "hasResult", "rawScore", "formattedScore", "newBest", "scoreTag"};
    private String zzb;
    private String zzc;
    private int zzd;
    private SparseArray zze = new SparseArray();

    public static final class Result {

        @NonNull
        public final String formattedScore;
        public final boolean newBest;
        public final long rawScore;

        @NonNull
        public final String scoreTag;

        @zzfp
        public Result(long j3, @NonNull String str, @NonNull String str2, boolean z2) {
            this.rawScore = j3;
            this.formattedScore = str;
            this.scoreTag = str2;
            this.newBest = z2;
        }

        @NonNull
        public String toString() {
            return Objects.toStringHelper(this).add("RawScore", Long.valueOf(this.rawScore)).add("FormattedScore", this.formattedScore).add("ScoreTag", this.scoreTag).add("NewBest", Boolean.valueOf(this.newBest)).toString();
        }
    }

    public ScoreSubmissionData(@NonNull DataHolder dataHolder) {
        this.zzd = dataHolder.getStatusCode();
        int count = dataHolder.getCount();
        Preconditions.checkArgument(count == 3);
        int i3 = 0;
        while (i3 < count) {
            int windowIndex = dataHolder.getWindowIndex(i3);
            if (i3 == 0) {
                this.zzb = dataHolder.getString("leaderboardId", 0, windowIndex);
                this.zzc = dataHolder.getString("playerId", 0, windowIndex);
                i3 = 0;
            }
            if (dataHolder.getBoolean("hasResult", i3, windowIndex)) {
                this.zze.put(dataHolder.getInteger("timeSpan", i3, windowIndex), new Result(dataHolder.getLong("rawScore", i3, windowIndex), dataHolder.getString("formattedScore", i3, windowIndex), dataHolder.getString("scoreTag", i3, windowIndex), dataHolder.getBoolean("newBest", i3, windowIndex)));
            }
            i3++;
        }
    }

    @NonNull
    public String getLeaderboardId() {
        return this.zzb;
    }

    @NonNull
    public String getPlayerId() {
        return this.zzc;
    }

    @NonNull
    public Result getScoreResult(int i3) {
        return (Result) this.zze.get(i3);
    }

    @NonNull
    public String toString() {
        Objects.ToStringHelper toStringHelperAdd = Objects.toStringHelper(this).add("PlayerId", this.zzc).add("StatusCode", Integer.valueOf(this.zzd));
        for (int i3 = 0; i3 < 3; i3++) {
            Result result = (Result) this.zze.get(i3);
            toStringHelperAdd.add("TimesSpan", zzfl.zza(i3));
            toStringHelperAdd.add("Result", result == null ? "null" : result.toString());
        }
        return toStringHelperAdd.toString();
    }
}
