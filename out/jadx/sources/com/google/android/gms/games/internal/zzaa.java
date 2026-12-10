package com.google.android.gms.games.internal;

import com.google.android.gms.games.GamesStatusUtils;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes8.dex */
final class zzaa extends zza {
    private final TaskCompletionSource zza;

    zzaa(TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.games.internal.zza, com.google.android.gms.games.internal.zzcb
    public final void zzb(int i3, String str) {
        if (i3 == 0 || i3 == 3003) {
            this.zza.setResult(Boolean.valueOf(i3 == 3003));
        } else {
            GamesStatusUtils.zza(this.zza, i3);
        }
    }
}
