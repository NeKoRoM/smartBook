package com.google.android.gms.internal.games;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.games.achievement.Achievements;

/* JADX INFO: loaded from: classes3.dex */
final class zzaa implements Achievements.UpdateAchievementResult {
    final /* synthetic */ Status zza;
    final /* synthetic */ zzab zzb;

    zzaa(zzab zzabVar, Status status) {
        this.zzb = zzabVar;
        this.zza = status;
    }

    @Override // com.google.android.gms.games.achievement.Achievements.UpdateAchievementResult
    public final String getAchievementId() {
        return this.zzb.zza;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.zza;
    }
}
