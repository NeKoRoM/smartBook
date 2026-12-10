package com.google.android.gms.games.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.android.gms.games.achievement.Achievements;

/* JADX INFO: loaded from: classes12.dex */
final class zzby implements Achievements.UpdateAchievementResult {
    private final Status zza;
    private final String zzb;

    zzby(int i3, String str) {
        this.zza = GamesStatusCodes.zza(i3);
        this.zzb = str;
    }

    @Override // com.google.android.gms.games.achievement.Achievements.UpdateAchievementResult
    public final String getAchievementId() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.zza;
    }
}
