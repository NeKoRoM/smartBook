package com.google.android.gms.games.internal;

import com.google.android.gms.games.GamesStatusUtils;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes7.dex */
final class zzbj extends zza {
    final TaskCompletionSource zza;

    zzbj(TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.games.internal.zza, com.google.android.gms.games.internal.zzcb
    public final void zzu(int i3, boolean z2) {
        if (i3 == 0) {
            this.zza.setResult(Boolean.valueOf(z2));
        } else {
            GamesStatusUtils.zza(this.zza, i3);
        }
    }
}
