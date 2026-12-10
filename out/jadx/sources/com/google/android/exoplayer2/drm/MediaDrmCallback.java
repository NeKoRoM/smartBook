package com.google.android.exoplayer2.drm;

import java.util.UUID;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public interface MediaDrmCallback {
    /* JADX INFO: renamed from: a */
    byte[] mo69248a(UUID uuid, ExoMediaDrm.KeyRequest keyRequest);

    /* JADX INFO: renamed from: b */
    byte[] mo69249b(UUID uuid, ExoMediaDrm.ProvisionRequest provisionRequest);
}
