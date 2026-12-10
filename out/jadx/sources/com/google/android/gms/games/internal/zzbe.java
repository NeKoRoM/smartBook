package com.google.android.gms.games.internal;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.games.PlayerBuffer;
import com.google.android.gms.games.Players;

/* JADX INFO: loaded from: classes13.dex */
final class zzbe extends zzao implements Players.LoadPlayersResult {
    private final PlayerBuffer zza;

    zzbe(DataHolder dataHolder) {
        super(dataHolder);
        this.zza = new PlayerBuffer(dataHolder);
    }

    @Override // com.google.android.gms.games.Players.LoadPlayersResult
    public final PlayerBuffer getPlayers() {
        return this.zza;
    }
}
