package com.google.android.exoplayer2.drm;

import android.os.Handler;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface DrmSessionEventListener {

    /* JADX INFO: loaded from: classes14.dex */
    public static class EventDispatcher {

        /* JADX INFO: renamed from: a */
        public final int f75160a;

        /* JADX INFO: renamed from: b */
        public final MediaSource.MediaPeriodId f75161b;

        /* JADX INFO: renamed from: c */
        private final CopyOnWriteArrayList f75162c;

        /* JADX INFO: loaded from: classes5.dex */
        private static final class ListenerAndHandler {

            /* JADX INFO: renamed from: a */
            public Handler f75163a;

            /* JADX INFO: renamed from: b */
            public DrmSessionEventListener f75164b;

            public ListenerAndHandler(Handler handler, DrmSessionEventListener drmSessionEventListener) {
                this.f75163a = handler;
                this.f75164b = drmSessionEventListener;
            }
        }

        public EventDispatcher() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private EventDispatcher(CopyOnWriteArrayList copyOnWriteArrayList, int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f75162c = copyOnWriteArrayList;
            this.f75160a = i3;
            this.f75161b = mediaPeriodId;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public /* synthetic */ void m69195n(DrmSessionEventListener drmSessionEventListener) {
            drmSessionEventListener.mo67956z(this.f75160a, this.f75161b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public /* synthetic */ void m69196o(DrmSessionEventListener drmSessionEventListener) {
            drmSessionEventListener.mo67949L(this.f75160a, this.f75161b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public /* synthetic */ void m69197p(DrmSessionEventListener drmSessionEventListener) {
            drmSessionEventListener.mo67946C(this.f75160a, this.f75161b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public /* synthetic */ void m69198q(DrmSessionEventListener drmSessionEventListener, int i3) {
            drmSessionEventListener.mo67950M(this.f75160a, this.f75161b);
            drmSessionEventListener.mo67944A(this.f75160a, this.f75161b, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public /* synthetic */ void m69199r(DrmSessionEventListener drmSessionEventListener, Exception exc) {
            drmSessionEventListener.mo67951Q(this.f75160a, this.f75161b, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public /* synthetic */ void m69200s(DrmSessionEventListener drmSessionEventListener) {
            drmSessionEventListener.mo67953W(this.f75160a, this.f75161b);
        }

        /* JADX INFO: renamed from: g */
        public void m69201g(Handler handler, DrmSessionEventListener drmSessionEventListener) {
            Assertions.m73586e(handler);
            Assertions.m73586e(drmSessionEventListener);
            this.f75162c.add(new ListenerAndHandler(handler, drmSessionEventListener));
        }

        /* JADX INFO: renamed from: h */
        public void m69202h() {
            for (ListenerAndHandler listenerAndHandler : this.f75162c) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f75164b;
                Util.m73978K0(listenerAndHandler.f75163a, new Runnable() { // from class: com.google.android.exoplayer2.drm.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f75214b.m69195n(drmSessionEventListener);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: i */
        public void m69203i() {
            for (ListenerAndHandler listenerAndHandler : this.f75162c) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f75164b;
                Util.m73978K0(listenerAndHandler.f75163a, new Runnable() { // from class: com.google.android.exoplayer2.drm.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f75210b.m69196o(drmSessionEventListener);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: j */
        public void m69204j() {
            for (ListenerAndHandler listenerAndHandler : this.f75162c) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f75164b;
                Util.m73978K0(listenerAndHandler.f75163a, new Runnable() { // from class: com.google.android.exoplayer2.drm.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f75212b.m69197p(drmSessionEventListener);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: k */
        public void m69205k(final int i3) {
            for (ListenerAndHandler listenerAndHandler : this.f75162c) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f75164b;
                Util.m73978K0(listenerAndHandler.f75163a, new Runnable() { // from class: com.google.android.exoplayer2.drm.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f75207b.m69198q(drmSessionEventListener, i3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: l */
        public void m69206l(final Exception exc) {
            for (ListenerAndHandler listenerAndHandler : this.f75162c) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f75164b;
                Util.m73978K0(listenerAndHandler.f75163a, new Runnable() { // from class: com.google.android.exoplayer2.drm.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f75202b.m69199r(drmSessionEventListener, exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: m */
        public void m69207m() {
            for (ListenerAndHandler listenerAndHandler : this.f75162c) {
                final DrmSessionEventListener drmSessionEventListener = listenerAndHandler.f75164b;
                Util.m73978K0(listenerAndHandler.f75163a, new Runnable() { // from class: com.google.android.exoplayer2.drm.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f75205b.m69200s(drmSessionEventListener);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: t */
        public void m69208t(DrmSessionEventListener drmSessionEventListener) {
            for (ListenerAndHandler listenerAndHandler : this.f75162c) {
                if (listenerAndHandler.f75164b == drmSessionEventListener) {
                    this.f75162c.remove(listenerAndHandler);
                }
            }
        }

        /* JADX INFO: renamed from: u */
        public EventDispatcher m69209u(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            return new EventDispatcher(this.f75162c, i3, mediaPeriodId);
        }
    }

    /* JADX INFO: renamed from: A */
    void mo67944A(int i3, MediaSource.MediaPeriodId mediaPeriodId, int i4);

    /* JADX INFO: renamed from: C */
    void mo67946C(int i3, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: L */
    void mo67949L(int i3, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: M */
    void mo67950M(int i3, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: Q */
    void mo67951Q(int i3, MediaSource.MediaPeriodId mediaPeriodId, Exception exc);

    /* JADX INFO: renamed from: W */
    void mo67953W(int i3, MediaSource.MediaPeriodId mediaPeriodId);

    /* JADX INFO: renamed from: z */
    void mo67956z(int i3, MediaSource.MediaPeriodId mediaPeriodId);
}
