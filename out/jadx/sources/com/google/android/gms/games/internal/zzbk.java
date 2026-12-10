package com.google.android.gms.games.internal;

import com.google.android.gms.games.GamesStatusUtils;
import com.google.android.gms.games.video.VideoCapabilities;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes7.dex */
final class zzbk extends zza {
    final TaskCompletionSource zza;

    zzbk(TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.games.internal.zza, com.google.android.gms.games.internal.zzcb
    public final void zzv(int i3, VideoCapabilities videoCapabilities) {
        if (i3 == 0) {
            this.zza.setResult(videoCapabilities);
        } else {
            GamesStatusUtils.zza(this.zza, i3);
        }
    }
}
