package com.google.android.gms.games.internal;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.games.AnnotatedData;
import com.google.android.gms.games.GamesStatusUtils;
import com.google.android.gms.games.event.EventBuffer;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes8.dex */
final class zzal extends zza {
    private final TaskCompletionSource zza;

    zzal(TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.games.internal.zza, com.google.android.gms.games.internal.zzcb
    public final void zzf(DataHolder dataHolder) {
        int statusCode = dataHolder.getStatusCode();
        boolean z2 = statusCode == 3;
        if (statusCode == 0 || z2) {
            this.zza.setResult(new AnnotatedData(new EventBuffer(dataHolder), z2));
        } else {
            GamesStatusUtils.zza(this.zza, statusCode);
            dataHolder.close();
        }
    }
}
