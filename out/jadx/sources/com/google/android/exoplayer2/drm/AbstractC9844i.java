package com.google.android.exoplayer2.drm;

/* JADX INFO: renamed from: com.google.android.exoplayer2.drm.i */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class AbstractC9844i {
    /* JADX INFO: renamed from: a */
    public static void m69254a(DrmSession drmSession, DrmSession drmSession2) {
        if (drmSession == drmSession2) {
            return;
        }
        if (drmSession2 != null) {
            drmSession2.mo69114b(null);
        }
        if (drmSession != null) {
            drmSession.mo69113a(null);
        }
    }
}
