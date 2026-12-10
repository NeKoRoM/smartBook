package com.google.android.gms.internal.p503authapiphone;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes7.dex */
final class zzp extends zzd {
    final /* synthetic */ TaskCompletionSource zza;

    zzp(zzr zzrVar, TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.p503authapiphone.zze
    public final void zzb(Status status, int i3) {
        TaskUtil.setResultOrApiException(status, Integer.valueOf(i3), this.zza);
    }
}
