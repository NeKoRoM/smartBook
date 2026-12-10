package com.google.android.gms.games.internal;

import android.os.Bundle;
import com.google.android.gms.games.GamesStatusUtils;
import com.google.android.gms.games.video.CaptureState;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes4.dex */
final class zzbh extends zza {
    final TaskCompletionSource zza;

    zzbh(TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.games.internal.zza, com.google.android.gms.games.internal.zzcb
    public final void zze(int i3, Bundle bundle) {
        if (i3 == 0) {
            this.zza.setResult(CaptureState.zza(bundle));
        } else {
            GamesStatusUtils.zza(this.zza, i3);
        }
    }
}
