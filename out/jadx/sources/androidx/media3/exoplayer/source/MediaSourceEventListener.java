package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public interface MediaSourceEventListener {

    public static class EventDispatcher {

        /* JADX INFO: renamed from: a */
        public final int f42659a;

        /* JADX INFO: renamed from: b */
        public final MediaSource.MediaPeriodId f42660b;

        /* JADX INFO: renamed from: c */
        private final CopyOnWriteArrayList f42661c;

        private static final class ListenerAndHandler {

            /* JADX INFO: renamed from: a */
            public Handler f42662a;

            /* JADX INFO: renamed from: b */
            public MediaSourceEventListener f42663b;

            public ListenerAndHandler(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
                this.f42662a = handler;
                this.f42663b = mediaSourceEventListener;
            }
        }

        public EventDispatcher() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private EventDispatcher(CopyOnWriteArrayList copyOnWriteArrayList, int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            this.f42661c = copyOnWriteArrayList;
            this.f42659a = i3;
            this.f42660b = mediaPeriodId;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void m36015j(MediaSourceEventListener mediaSourceEventListener, MediaLoadData mediaLoadData) {
            mediaSourceEventListener.mo33966D(this.f42659a, this.f42660b, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public /* synthetic */ void m36016k(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            mediaSourceEventListener.mo33965B(this.f42659a, this.f42660b, loadEventInfo, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public /* synthetic */ void m36017l(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            mediaSourceEventListener.mo33974V(this.f42659a, this.f42660b, loadEventInfo, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public /* synthetic */ void m36018m(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2) {
            mediaSourceEventListener.mo33977z(this.f42659a, this.f42660b, loadEventInfo, mediaLoadData, iOException, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public /* synthetic */ void m36019n(MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            mediaSourceEventListener.mo33969K(this.f42659a, this.f42660b, loadEventInfo, mediaLoadData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public /* synthetic */ void m36020o(MediaSourceEventListener mediaSourceEventListener, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
            mediaSourceEventListener.mo33968H(this.f42659a, mediaPeriodId, mediaLoadData);
        }

        /* JADX INFO: renamed from: A */
        public void m36021A(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.f42661c) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f42663b;
                Util.m32952O0(listenerAndHandler.f42662a, new Runnable() { // from class: androidx.media3.exoplayer.source.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43108b.m36019n(mediaSourceEventListener, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: B */
        public void m36022B(MediaSourceEventListener mediaSourceEventListener) {
            for (ListenerAndHandler listenerAndHandler : this.f42661c) {
                if (listenerAndHandler.f42663b == mediaSourceEventListener) {
                    this.f42661c.remove(listenerAndHandler);
                }
            }
        }

        /* JADX INFO: renamed from: C */
        public void m36023C(int i3, long j3, long j4) {
            m36024D(new MediaLoadData(1, i3, null, 3, null, Util.m33016n1(j3), Util.m33016n1(j4)));
        }

        /* JADX INFO: renamed from: D */
        public void m36024D(final MediaLoadData mediaLoadData) {
            final MediaSource.MediaPeriodId mediaPeriodId = (MediaSource.MediaPeriodId) Assertions.m32644e(this.f42660b);
            for (ListenerAndHandler listenerAndHandler : this.f42661c) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f42663b;
                Util.m32952O0(listenerAndHandler.f42662a, new Runnable() { // from class: androidx.media3.exoplayer.source.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43126b.m36020o(mediaSourceEventListener, mediaPeriodId, mediaLoadData);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: E */
        public EventDispatcher m36025E(int i3, MediaSource.MediaPeriodId mediaPeriodId) {
            return new EventDispatcher(this.f42661c, i3, mediaPeriodId);
        }

        /* JADX INFO: renamed from: g */
        public void m36026g(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
            Assertions.m32644e(handler);
            Assertions.m32644e(mediaSourceEventListener);
            this.f42661c.add(new ListenerAndHandler(handler, mediaSourceEventListener));
        }

        /* JADX INFO: renamed from: h */
        public void m36027h(int i3, Format format, int i4, Object obj, long j3) {
            m36028i(new MediaLoadData(1, i3, format, i4, obj, Util.m33016n1(j3), C16907C.TIME_UNSET));
        }

        /* JADX INFO: renamed from: i */
        public void m36028i(final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.f42661c) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f42663b;
                Util.m32952O0(listenerAndHandler.f42662a, new Runnable() { // from class: androidx.media3.exoplayer.source.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43105b.m36015j(mediaSourceEventListener, mediaLoadData);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: p */
        public void m36029p(LoadEventInfo loadEventInfo, int i3) {
            m36030q(loadEventInfo, i3, -1, null, 0, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        }

        /* JADX INFO: renamed from: q */
        public void m36030q(LoadEventInfo loadEventInfo, int i3, int i4, Format format, int i5, Object obj, long j3, long j4) {
            m36031r(loadEventInfo, new MediaLoadData(i3, i4, format, i5, obj, Util.m33016n1(j3), Util.m33016n1(j4)));
        }

        /* JADX INFO: renamed from: r */
        public void m36031r(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.f42661c) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f42663b;
                Util.m32952O0(listenerAndHandler.f42662a, new Runnable() { // from class: androidx.media3.exoplayer.source.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43122b.m36016k(mediaSourceEventListener, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: s */
        public void m36032s(LoadEventInfo loadEventInfo, int i3) {
            m36033t(loadEventInfo, i3, -1, null, 0, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        }

        /* JADX INFO: renamed from: t */
        public void m36033t(LoadEventInfo loadEventInfo, int i3, int i4, Format format, int i5, Object obj, long j3, long j4) {
            m36034u(loadEventInfo, new MediaLoadData(i3, i4, format, i5, obj, Util.m33016n1(j3), Util.m33016n1(j4)));
        }

        /* JADX INFO: renamed from: u */
        public void m36034u(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
            for (ListenerAndHandler listenerAndHandler : this.f42661c) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f42663b;
                Util.m32952O0(listenerAndHandler.f42662a, new Runnable() { // from class: androidx.media3.exoplayer.source.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43112b.m36017l(mediaSourceEventListener, loadEventInfo, mediaLoadData);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: v */
        public void m36035v(LoadEventInfo loadEventInfo, int i3, int i4, Format format, int i5, Object obj, long j3, long j4, IOException iOException, boolean z2) {
            m36037x(loadEventInfo, new MediaLoadData(i3, i4, format, i5, obj, Util.m33016n1(j3), Util.m33016n1(j4)), iOException, z2);
        }

        /* JADX INFO: renamed from: w */
        public void m36036w(LoadEventInfo loadEventInfo, int i3, IOException iOException, boolean z2) {
            m36035v(loadEventInfo, i3, -1, null, 0, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET, iOException, z2);
        }

        /* JADX INFO: renamed from: x */
        public void m36037x(final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData, final IOException iOException, final boolean z2) {
            for (ListenerAndHandler listenerAndHandler : this.f42661c) {
                final MediaSourceEventListener mediaSourceEventListener = listenerAndHandler.f42663b;
                Util.m32952O0(listenerAndHandler.f42662a, new Runnable() { // from class: androidx.media3.exoplayer.source.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43116b.m36018m(mediaSourceEventListener, loadEventInfo, mediaLoadData, iOException, z2);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: y */
        public void m36038y(LoadEventInfo loadEventInfo, int i3) {
            m36039z(loadEventInfo, i3, -1, null, 0, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        }

        /* JADX INFO: renamed from: z */
        public void m36039z(LoadEventInfo loadEventInfo, int i3, int i4, Format format, int i5, Object obj, long j3, long j4) {
            m36021A(loadEventInfo, new MediaLoadData(i3, i4, format, i5, obj, Util.m33016n1(j3), Util.m33016n1(j4)));
        }
    }

    /* JADX INFO: renamed from: B */
    void mo33965B(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: D */
    void mo33966D(int i3, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: H */
    void mo33968H(int i3, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: K */
    void mo33969K(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: V */
    void mo33974V(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* JADX INFO: renamed from: z */
    void mo33977z(int i3, MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z2);
}
