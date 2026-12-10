package com.google.android.gms.games.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.games.video.VideoCapabilities;
import com.google.android.gms.games.video.Videos;

/* JADX INFO: loaded from: classes13.dex */
final class zzae implements Videos.CaptureCapabilitiesResult {
    private final Status zza;
    private final VideoCapabilities zzb;

    zzae(Status status, VideoCapabilities videoCapabilities) {
        this.zza = status;
        this.zzb = videoCapabilities;
    }

    @Override // com.google.android.gms.games.video.Videos.CaptureCapabilitiesResult
    public final VideoCapabilities getCapabilities() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.zza;
    }
}
