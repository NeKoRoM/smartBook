package androidx.media3.exoplayer.drm;

import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public interface DrmSessionEventListener {

    /* JADX INFO: loaded from: classes8.dex */
    public static class EventDispatcher {

        /* JADX INFO: renamed from: a */
        public final int f41608a;

        /* JADX INFO: renamed from: b */
        public final MediaSource.MediaPeriodId f41609b;

        /* JADX INFO: renamed from: c */
        private final CopyOnWriteArrayList f41610c;

        /* JADX INFO: loaded from: classes13.dex */
        private static final class ListenerAndHandler {

            /* JADX INFO: renamed from: a */
            public Handler f41611a;

            /* JADX INFO: renamed from: b */
            public DrmSessionEventListener f41612b;

            public ListenerAndHandler(Handler handler, DrmSessionEventListener drmSessionEventListener) {
                this.f41611a = handler;
                this.f41612b = drmSessionEventListener;
            }
        }

        public EventDispatcher() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private EventDispatcher(CopyOnWriteArrayList copyOnWriteArrayList, int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f41610c = copyOnWriteArrayList;
            this.f41608a = i3;
            this.f41609b = mediaPeriodId;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public /* synthetic */ void m34973n(DrmSessionEventListener drmSessionEventListener) {
            drmSessionEventListener.mo33976u(this.f41608a, this.f41609b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public /* synthetic */ void m34974o(DrmSessionEventListener drmSessionEventListener) {
            drmSessionEventListener.mo33972Q(this.f41608a, this.f41609b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public /* synthetic */ void m34975p(DrmSessionEventListener drmSessionEventListener) {
            drmSessionEventListener.mo33975W(this.f41608a, this.f41609b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public /* synthetic */ void m34976q(DrmSessionEventListener drmSessionEventListener, int i3) {
            drmSessionEventListener.mo33971N(this.f41608a, this.f41609b);
            drmSessionEventListener.mo33970M(this.f41608a, this.f41609b, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public /* synthetic */ void m34977r(DrmSessionEventListener drmSessionEventListener, Exception exc) {
            drmSessionEventListener.mo33973R(this.f41608a, this.f41609b, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public /* synthetic */ void m34978s(DrmSessionEventListener drmSessionEventListener) {
            drmSessionEventListener.mo33967F(this.f41608a, this.f41609b);
        }

        /* JADX INFO: renamed from: g */
        public void m34979g(Handler handler, DrmSessionEventListener drmSessionEventListener) {
            Assertions.m32644e(handler);
            Assertions.m32644e(drmSessionEventListener);
            this.f41610c.add(new ListenerAndHandler(handler, drmSessionEventListener));
        }

        /* JADX INFO: renamed from: h */
        public void m34980h() {
            for (ListenerAndHandler listenerAndHandler : this.f41610c) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f41612b;
                Util.m32952O0(listenerAndHandler.f41611a, new Runnable() { // from class: androidx.media3.exoplayer.drm.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41662b.m34973n(drmSessionEventListener);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: i */
        public void m34981i() {
            for (ListenerAndHandler listenerAndHandler : this.f41610c) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f41612b;
                Util.m32952O0(listenerAndHandler.f41611a, new Runnable() { // from class: androidx.media3.exoplayer.drm.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41658b.m34974o(drmSessionEventListener);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: j */
        public void m34982j() {
            for (ListenerAndHandler listenerAndHandler : this.f41610c) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f41612b;
                Util.m32952O0(listenerAndHandler.f41611a, new Runnable() { // from class: androidx.media3.exoplayer.drm.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41660b.m34975p(drmSessionEventListener);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: k */
        public void m34983k(final int i3) {
            for (ListenerAndHandler listenerAndHandler : this.f41610c) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f41612b;
                Util.m32952O0(listenerAndHandler.f41611a, new Runnable() { // from class: androidx.media3.exoplayer.drm.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41653b.m34976q(drmSessionEventListener, i3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: l */
        public void m34984l(final Exception exc) {
            for (ListenerAndHandler listenerAndHandler : this.f41610c) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f41612b;
                Util.m32952O0(listenerAndHandler.f41611a, new Runnable() { // from class: androidx.media3.exoplayer.drm.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41650b.m34977r(drmSessionEventListener, exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: m */
        public void m34985m() {
            for (ListenerAndHandler listenerAndHandler : this.f41610c) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f41612b;
                Util.m32952O0(listenerAndHandler.f41611a, new Runnable() { // from class: androidx.media3.exoplayer.drm.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41656b.m34978s(drmSessionEventListener);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: t */
        public void m34986t(DrmSessionEventListener drmSessionEventListener) {
            for (ListenerAndHandler listenerAndHandler : this.f41610c) {
                if (listenerAndHandler.f41612b == drmSessionEventListener) {
                    this.f41610c.remove(listenerAndHandler);
                }
            }
        }

        /* JADX INFO: renamed from: u */
        public EventDispatcher m34987u(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            return new EventDispatcher(this.f41610c, i3, mediaPeriodId);
        }
    }

    /* JADX INFO: renamed from: F */
    void mo33967F(int i3, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: M */
    void mo33970M(int i3, MediaSource.MediaPeriodId mediaPeriodId, int i4);

    /* JADX INFO: renamed from: N */
    void mo33971N(int i3, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: Q */
    void mo33972Q(int i3, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: R */
    void mo33973R(int i3, MediaSource.MediaPeriodId mediaPeriodId, Exception exc);

    /* JADX INFO: renamed from: W */
    void mo33975W(int i3, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: u */
    void mo33976u(int i3, MediaSource.MediaPeriodId mediaPeriodId);
}
