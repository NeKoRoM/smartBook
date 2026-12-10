package com.google.android.exoplayer2.drm;

import android.os.Looper;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public interface DrmSessionManager {

    /* JADX INFO: renamed from: a */
    public static final DrmSessionManager f75165a;

    /* JADX INFO: renamed from: b */
    public static final DrmSessionManager f75166b;

    public interface DrmSessionReference {

        /* JADX INFO: renamed from: a */
        public static final DrmSessionReference f75167a = new DrmSessionReference() { // from class: com.google.android.exoplayer2.drm.r
            @Override // com.google.android.exoplayer2.drm.DrmSessionManager.DrmSessionReference
            public final void release() {
                AbstractC9854s.m69261a();
            }
        };

        void release();
    }

    static {
        DrmSessionManager drmSessionManager = new DrmSessionManager() { // from class: com.google.android.exoplayer2.drm.DrmSessionManager.1
            @Override // com.google.android.exoplayer2.drm.DrmSessionManager
            /* JADX INFO: renamed from: a */
            public DrmSession mo69155a(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
                if (format.f73600q == null) {
                    return null;
                }
                return new ErrorStateDrmSession(new DrmSession.DrmSessionException(new UnsupportedDrmException(1), 6001));
            }

            @Override // com.google.android.exoplayer2.drm.DrmSessionManager
            /* JADX INFO: renamed from: b */
            public /* synthetic */ DrmSessionReference mo69156b(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
                return AbstractC9852q.m69258a(this, eventDispatcher, format);
            }

            @Override // com.google.android.exoplayer2.drm.DrmSessionManager
            /* JADX INFO: renamed from: c */
            public int mo69157c(Format format) {
                return format.f73600q != null ? 1 : 0;
            }

            @Override // com.google.android.exoplayer2.drm.DrmSessionManager
            /* JADX INFO: renamed from: d */
            public void mo69158d(Looper looper, PlayerId playerId) {
            }

            @Override // com.google.android.exoplayer2.drm.DrmSessionManager
            public /* synthetic */ void prepare() {
                AbstractC9852q.m69259b(this);
            }

            @Override // com.google.android.exoplayer2.drm.DrmSessionManager
            public /* synthetic */ void release() {
                AbstractC9852q.m69260c(this);
            }
        };
        f75165a = drmSessionManager;
        f75166b = drmSessionManager;
    }

    /* JADX INFO: renamed from: a */
    DrmSession mo69155a(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format);

    /* JADX INFO: renamed from: b */
    DrmSessionReference mo69156b(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format);

    /* JADX INFO: renamed from: c */
    int mo69157c(Format format);

    /* JADX INFO: renamed from: d */
    void mo69158d(Looper looper, PlayerId playerId);

    void prepare();

    void release();
}
