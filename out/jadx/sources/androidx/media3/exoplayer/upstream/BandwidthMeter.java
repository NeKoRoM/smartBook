package androidx.media3.exoplayer.upstream;

import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.TransferListener;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public interface BandwidthMeter {

    /* JADX INFO: loaded from: classes2.dex */
    public interface EventListener {

        /* JADX INFO: loaded from: classes.dex */
        public static final class EventDispatcher {

            /* JADX INFO: renamed from: a */
            private final CopyOnWriteArrayList f43364a = new CopyOnWriteArrayList();

            /* JADX INFO: Access modifiers changed from: private */
            static final class HandlerAndListener {

                /* JADX INFO: renamed from: a */
                private final Handler f43365a;

                /* JADX INFO: renamed from: b */
                private final EventListener f43366b;

                /* JADX INFO: renamed from: c */
                private boolean f43367c;

                public HandlerAndListener(Handler handler, EventListener eventListener) {
                    this.f43365a = handler;
                    this.f43366b = eventListener;
                }

                /* JADX INFO: renamed from: d */
                public void m36672d() {
                    this.f43367c = true;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: d */
            public static /* synthetic */ void m36665d(HandlerAndListener handlerAndListener, int i3, long j3, long j4) {
                handlerAndListener.f43366b.onBandwidthSample(i3, j3, j4);
            }

            /* JADX INFO: renamed from: b */
            public void m36666b(Handler handler, EventListener eventListener) {
                Assertions.m32644e(handler);
                Assertions.m32644e(eventListener);
                m36668e(eventListener);
                this.f43364a.add(new HandlerAndListener(handler, eventListener));
            }

            /* JADX INFO: renamed from: c */
            public void m36667c(final int i3, final long j3, final long j4) {
                for (final HandlerAndListener handlerAndListener : this.f43364a) {
                    if (!handlerAndListener.f43367c) {
                        handlerAndListener.f43365a.post(new Runnable() { // from class: androidx.media3.exoplayer.upstream.b
                            @Override // java.lang.Runnable
                            public final void run() {
                                BandwidthMeter.EventListener.EventDispatcher.m36665d(handlerAndListener, i3, j3, j4);
                            }
                        });
                    }
                }
            }

            /* JADX INFO: renamed from: e */
            public void m36668e(EventListener eventListener) {
                for (HandlerAndListener handlerAndListener : this.f43364a) {
                    if (handlerAndListener.f43366b == eventListener) {
                        handlerAndListener.m36672d();
                        this.f43364a.remove(handlerAndListener);
                    }
                }
            }
        }

        void onBandwidthSample(int i3, long j3, long j4);
    }

    /* JADX INFO: renamed from: a */
    long mo35671a();

    /* JADX INFO: renamed from: b */
    void mo35672b(EventListener eventListener);

    /* JADX INFO: renamed from: c */
    void mo35673c(Handler handler, EventListener eventListener);

    /* JADX INFO: renamed from: d */
    TransferListener mo35674d();

    long getBitrateEstimate();
}
