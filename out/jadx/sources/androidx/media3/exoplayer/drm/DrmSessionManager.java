package androidx.media3.exoplayer.drm;

import android.os.Looper;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.analytics.PlayerId;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public interface DrmSessionManager {

    /* JADX INFO: renamed from: a */
    public static final DrmSessionManager f41613a;

    /* JADX INFO: renamed from: b */
    public static final DrmSessionManager f41614b;

    /* JADX INFO: loaded from: classes3.dex */
    public interface DrmSessionReference {

        /* JADX INFO: renamed from: a */
        public static final DrmSessionReference f41615a = new DrmSessionReference() { // from class: androidx.media3.exoplayer.drm.r
            @Override // androidx.media3.exoplayer.drm.DrmSessionManager.DrmSessionReference
            public final void release() {
                AbstractC2794s.m35041a();
            }
        };

        void release();
    }

    static {
        DrmSessionManager drmSessionManager = new DrmSessionManager() { // from class: androidx.media3.exoplayer.drm.DrmSessionManager.1
            @Override // androidx.media3.exoplayer.drm.DrmSessionManager
            /* JADX INFO: renamed from: a */
            public int mo34947a(Format format) {
                return format.f38950q != null ? 1 : 0;
            }

            @Override // androidx.media3.exoplayer.drm.DrmSessionManager
            /* JADX INFO: renamed from: b */
            public void mo34948b(Looper looper, PlayerId playerId) {
            }

            @Override // androidx.media3.exoplayer.drm.DrmSessionManager
            /* JADX INFO: renamed from: c */
            public DrmSession mo34949c(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
                if (format.f38950q == null) {
                    return null;
                }
                return new ErrorStateDrmSession(new DrmSession.DrmSessionException(new UnsupportedDrmException(1), 6001));
            }

            @Override // androidx.media3.exoplayer.drm.DrmSessionManager
            /* JADX INFO: renamed from: d */
            public /* synthetic */ DrmSessionReference mo34950d(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format) {
                return AbstractC2792q.m35038a(this, eventDispatcher, format);
            }

            @Override // androidx.media3.exoplayer.drm.DrmSessionManager
            public /* synthetic */ void prepare() {
                AbstractC2792q.m35039b(this);
            }

            @Override // androidx.media3.exoplayer.drm.DrmSessionManager
            public /* synthetic */ void release() {
                AbstractC2792q.m35040c(this);
            }
        };
        f41613a = drmSessionManager;
        f41614b = drmSessionManager;
    }

    /* JADX INFO: renamed from: a */
    int mo34947a(Format format);

    /* JADX INFO: renamed from: b */
    void mo34948b(Looper looper, PlayerId playerId);

    /* JADX INFO: renamed from: c */
    DrmSession mo34949c(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format);

    /* JADX INFO: renamed from: d */
    DrmSessionReference mo34950d(DrmSessionEventListener.EventDispatcher eventDispatcher, Format format);

    void prepare();

    void release();
}
