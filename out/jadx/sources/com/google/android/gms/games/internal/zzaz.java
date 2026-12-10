package com.google.android.gms.games.internal;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.games.achievement.AchievementBuffer;
import com.google.android.gms.games.achievement.Achievements;

/* JADX INFO: loaded from: classes.dex */
final class zzaz extends zzao implements Achievements.LoadAchievementsResult {
    private final AchievementBuffer zza;

    zzaz(DataHolder dataHolder) {
        super(dataHolder);
        this.zza = new AchievementBuffer(dataHolder);
    }

    @Override // com.google.android.gms.games.achievement.Achievements.LoadAchievementsResult
    public final AchievementBuffer getAchievements() {
        return this.zza;
    }
}
