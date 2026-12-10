package com.google.android.exoplayer2.drm;

import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class LocalMediaDrmCallback implements MediaDrmCallback {

    /* JADX INFO: renamed from: a */
    private final byte[] f75187a;

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* JADX INFO: renamed from: a */
    public byte[] mo69248a(UUID uuid, ExoMediaDrm.KeyRequest keyRequest) {
        return this.f75187a;
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* JADX INFO: renamed from: b */
    public byte[] mo69249b(UUID uuid, ExoMediaDrm.ProvisionRequest provisionRequest) {
        throw new UnsupportedOperationException();
    }
}
