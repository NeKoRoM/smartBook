package com.google.android.gms.games.internal;

import com.google.android.gms.games.GamesStatusUtils;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes7.dex */
final class zzai extends zza {
    private final TaskCompletionSource zza;

    zzai(TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.games.internal.zza, com.google.android.gms.games.internal.zzcb
    public final void zzr(int i3, String str) {
        if (i3 == 0) {
            this.zza.setResult(str);
        } else {
            GamesStatusUtils.zza(this.zza, i3);
        }
    }
}
