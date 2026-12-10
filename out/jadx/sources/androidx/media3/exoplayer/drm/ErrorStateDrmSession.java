package androidx.media3.exoplayer.drm;

import androidx.media3.common.C2433C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.CryptoConfig;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class ErrorStateDrmSession implements DrmSession {

    /* JADX INFO: renamed from: a */
    private final DrmSession.DrmSessionException f41616a;

    public ErrorStateDrmSession(DrmSession.DrmSessionException drmSessionException) {
        this.f41616a = (DrmSession.DrmSessionException) Assertions.m32644e(drmSessionException);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* JADX INFO: renamed from: a */
    public void mo34905a(DrmSessionEventListener.EventDispatcher eventDispatcher) {
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* JADX INFO: renamed from: b */
    public void mo34906b(DrmSessionEventListener.EventDispatcher eventDispatcher) {
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public CryptoConfig getCryptoConfig() {
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public DrmSession.DrmSessionException getError() {
        return this.f41616a;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final UUID getSchemeUuid() {
        return C2433C.f38837a;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public int getState() {
        return 1;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public boolean playClearSamplesWithoutKeys() {
        return false;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public Map queryKeyStatus() {
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public boolean requiresSecureDecoder(String str) {
        return false;
    }
}
