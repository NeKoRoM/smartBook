package androidx.media3.exoplayer.drm;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.i */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class AbstractC2784i {
    /* JADX INFO: renamed from: a */
    public static void m35034a(DrmSession drmSession, DrmSession drmSession2) {
        if (drmSession == drmSession2) {
            return;
        }
        if (drmSession2 != null) {
            drmSession2.mo34906b(null);
        }
        if (drmSession != null) {
            drmSession.mo34905a(null);
        }
    }
}
