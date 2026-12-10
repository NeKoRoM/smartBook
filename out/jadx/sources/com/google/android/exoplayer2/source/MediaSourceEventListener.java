package com.google.android.exoplayer2.source;

import android.os.Handler;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public interface MediaSourceEventListener {

    public static class EventDispatcher {

        /* JADX INFO: renamed from: a */
        public final int f77060a;

        /* JADX INFO: renamed from: b */
        public final MediaSource.MediaPeriodId f77061b;

        /* JADX INFO: renamed from: c */
        private final CopyOnWriteArrayList f77062c;

        /* JADX INFO: loaded from: classes4.dex */
        private static final class ListenerAndHandler {

            /* JADX INFO: renamed from: a */
            public Handler f77063a;

            /* JADX INFO: renamed from: b */
            public MediaSourceEventListener f77064b;

            public ListenerAndHandler(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
                this.f77063a = handler;
                this.f77064b = mediaSourceEventListener;
            }
        }

        public EventDispatcher() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private EventDispatcher(CopyOnWriteArrayList copyOnWriteArrayList, int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f77062c = copyOnWriteArrayList;
            this.f77060a = i3;
            this.f77061b = mediaPeriodId;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void m70816j(MediaSourceEventListener mediaSourceEventListener, MediaLoadData mediaLoadData) {
            mediaSourceEventListener.mo67947D(this.f77060a, this.f77061b, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public /* synthetic */ void m70817k(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            mediaSourceEventListener.mo67954t(this.f77060a, this.f77061b, loadEventInfo, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public /* synthetic */ void m70818l(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            mediaSourceEventListener.mo67952V(this.f77060a, this.f77061b, loadEventInfo, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public /* synthetic */ void m70819m(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2) {
            mediaSourceEventListener.mo67945B(this.f77060a, this.f77061b, loadEventInfo, mediaLoadData, iOException, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public /* synthetic */ void m70820n(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            mediaSourceEventListener.mo67948G(this.f77060a, this.f77061b, loadEventInfo, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public /* synthetic */ void m70821o(MediaSourceEventListener mediaSourceEventListener, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            mediaSourceEventListener.mo67955x(this.f77060a, mediaPeriodId, mediaLoadData);
        }

        /* JADX INFO: renamed from: A */
        public void m70822A(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.f77062c) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f77064b;
                Util.m73978K0(listenerAndHandler.f77063a, new Runnable() { // from class: com.google.android.exoplayer2.source.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f78222b.m70820n(mediaSourceEventListener, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: B */
        public void m70823B(MediaSourceEventListener mediaSourceEventListener) {
            for (ListenerAndHandler listenerAndHandler : this.f77062c) {
                if (listenerAndHandler.f77064b == mediaSourceEventListener) {
                    this.f77062c.remove(listenerAndHandler);
                }
            }
        }

        /* JADX INFO: renamed from: C */
        public void m70824C(int i3, long j3, long j4) {
            m70825D(new MediaLoadData(1, i3, null, 3, null, Util.m74032h1(j3), Util.m74032h1(j4)));
        }

        /* JADX INFO: renamed from: D */
        public void m70825D(final MediaLoadData mediaLoadData) {
            final MediaSource.MediaPeriodId mediaPeriodId = (MediaSource.MediaPeriodId) Assertions.m73586e(this.f77061b);
            for (ListenerAndHandler listenerAndHandler : this.f77062c) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f77064b;
                Util.m73978K0(listenerAndHandler.f77063a, new Runnable() { // from class: com.google.android.exoplayer2.source.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f78226b.m70821o(mediaSourceEventListener, mediaPeriodId, mediaLoadData);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: E */
        public EventDispatcher m70826E(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            return new EventDispatcher(this.f77062c, i3, mediaPeriodId);
        }

        /* JADX INFO: renamed from: g */
        public void m70827g(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
            Assertions.m73586e(handler);
            Assertions.m73586e(mediaSourceEventListener);
            this.f77062c.add(new ListenerAndHandler(handler, mediaSourceEventListener));
        }

        /* JADX INFO: renamed from: h */
        public void m70828h(int i3, Format format, int i4, Object obj, long j3) {
            m70829i(new MediaLoadData(1, i3, format, i4, obj, Util.m74032h1(j3), C16907C.TIME_UNSET));
        }

        /* JADX INFO: renamed from: i */
        public void m70829i(final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.f77062c) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f77064b;
                Util.m73978K0(listenerAndHandler.f77063a, new Runnable() { // from class: com.google.android.exoplayer2.source.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f78230b.m70816j(mediaSourceEventListener, mediaLoadData);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: p */
        public void m70830p(LoadEventInfo loadEventInfo, int i3) {
            m70831q(loadEventInfo, i3, -1, null, 0, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        }

        /* JADX INFO: renamed from: q */
        public void m70831q(LoadEventInfo loadEventInfo, int i3, int i4, Format format, int i5, Object obj, long j3, long j4) {
            m70832r(loadEventInfo, new MediaLoadData(i3, i4, format, i5, obj, Util.m74032h1(j3), Util.m74032h1(j4)));
        }

        /* JADX INFO: renamed from: r */
        public void m70832r(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.f77062c) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f77064b;
                Util.m73978K0(listenerAndHandler.f77063a, new Runnable() { // from class: com.google.android.exoplayer2.source.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f78218b.m70817k(mediaSourceEventListener, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: s */
        public void m70833s(LoadEventInfo loadEventInfo, int i3) {
            m70834t(loadEventInfo, i3, -1, null, 0, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        }

        /* JADX INFO: renamed from: t */
        public void m70834t(LoadEventInfo loadEventInfo, int i3, int i4, Format format, int i5, Object obj, long j3, long j4) {
            m70835u(loadEventInfo, new MediaLoadData(i3, i4, format, i5, obj, Util.m74032h1(j3), Util.m74032h1(j4)));
        }

        /* JADX INFO: renamed from: u */
        public void m70835u(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.f77062c) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f77064b;
                Util.m73978K0(listenerAndHandler.f77063a, new Runnable() { // from class: com.google.android.exoplayer2.source.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f78180b.m70818l(mediaSourceEventListener, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: v */
        public void m70836v(LoadEventInfo loadEventInfo, int i3, int i4, Format format, int i5, Object obj, long j3, long j4, IOException iOException, boolean z2) {
            m70838x(loadEventInfo, new MediaLoadData(i3, i4, format, i5, obj, Util.m74032h1(j3), Util.m74032h1(j4)), iOException, z2);
        }

        /* JADX INFO: renamed from: w */
        public void m70837w(LoadEventInfo loadEventInfo, int i3, IOException iOException, boolean z2) {
            m70836v(loadEventInfo, i3, -1, null, 0, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET, iOException, z2);
        }

        /* JADX INFO: renamed from: x */
        public void m70838x(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData, final IOException iOException, final boolean z2) {
            for (ListenerAndHandler listenerAndHandler : this.f77062c) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f77064b;
                Util.m73978K0(listenerAndHandler.f77063a, new Runnable() { // from class: com.google.android.exoplayer2.source.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f78212b.m70819m(mediaSourceEventListener, loadEventInfo, mediaLoadData, iOException, z2);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: y */
        public void m70839y(LoadEventInfo loadEventInfo, int i3) {
            m70840z(loadEventInfo, i3, -1, null, 0, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        }

        /* JADX INFO: renamed from: z */
        public void m70840z(LoadEventInfo loadEventInfo, int i3, int i4, Format format, int i5, Object obj, long j3, long j4) {
            m70822A(loadEventInfo, new MediaLoadData(i3, i4, format, i5, obj, Util.m74032h1(j3), Util.m74032h1(j4)));
        }
    }

    /* JADX INFO: renamed from: B */
    void mo67945B(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2);

    /* JADX INFO: renamed from: D */
    void mo67947D(int i3, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: G */
    void mo67948G(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: V */
    void mo67952V(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: t */
    void mo67954t(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: x */
    void mo67955x(int i3, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData);
}
