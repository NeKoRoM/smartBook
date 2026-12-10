package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.UnstableApi;
import java.util.UUID;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class LocalMediaDrmCallback implements MediaDrmCallback {

    /* JADX INFO: renamed from: a */
    private final byte[] f41635a;

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    /* JADX INFO: renamed from: a */
    public byte[] mo35027a(UUID uuid, ExoMediaDrm.KeyRequest keyRequest) {
        return this.f41635a;
    }

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    /* JADX INFO: renamed from: b */
    public byte[] mo35028b(UUID uuid, ExoMediaDrm.ProvisionRequest provisionRequest) {
        throw new UnsupportedOperationException();
    }
}
