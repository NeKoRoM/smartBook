package com.google.android.gms.games.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.games.video.Videos;

/* JADX INFO: loaded from: classes7.dex */
final class zzad implements Videos.CaptureAvailableResult {
    private final Status zza;
    private final boolean zzb;

    zzad(Status status, boolean z2) {
        this.zza = status;
        this.zzb = z2;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.zza;
    }

    @Override // com.google.android.gms.games.video.Videos.CaptureAvailableResult
    public final boolean isAvailable() {
        return this.zzb;
    }
}
