package com.google.android.gms.games.leaderboard;

import androidx.annotation.NonNull;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.data.EntityBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class LeaderboardBuffer extends EntityBuffer<Leaderboard> {
    public LeaderboardBuffer(@NonNull DataHolder dataHolder) {
        super(dataHolder);
    }

    @Override // com.google.android.gms.common.data.EntityBuffer
    @NonNull
    protected final /* bridge */ /* synthetic */ Leaderboard getEntry(int i3, int i4) {
        return new LeaderboardRef(this.mDataHolder, i3, i4);
    }

    @Override // com.google.android.gms.common.data.EntityBuffer
    @NonNull
    protected final String getPrimaryDataMarkerColumn() {
        return "external_leaderboard_id";
    }
}
