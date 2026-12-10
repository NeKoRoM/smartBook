package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface BandwidthMeter {

    /* JADX INFO: loaded from: classes10.dex */
    public interface EventListener {

        /* JADX INFO: loaded from: classes11.dex */
        public static final class EventDispatcher {

            /* JADX INFO: renamed from: a */
            private final CopyOnWriteArrayList f79958a;

            /* JADX INFO: Access modifiers changed from: private */
            static final class HandlerAndListener {

                /* JADX INFO: renamed from: a */
                private final Handler f79959a;

                /* JADX INFO: renamed from: b */
                private final EventListener f79960b;

                /* JADX INFO: renamed from: c */
                private boolean f79961c;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static /* synthetic */ void m73208c(HandlerAndListener handlerAndListener, int i3, long j3, long j4) {
                handlerAndListener.f79960b.onBandwidthSample(i3, j3, j4);
            }

            /* JADX INFO: renamed from: b */
            public void m73209b(final int i3, final long j3, final long j4) {
                for (final HandlerAndListener handlerAndListener : this.f79958a) {
                    if (!handlerAndListener.f79961c) {
                        handlerAndListener.f79959a.post(new Runnable() { // from class: com.google.android.exoplayer2.upstream.b
                            @Override // java.lang.Runnable
                            public final void run() {
                                BandwidthMeter.EventListener.EventDispatcher.m73208c(handlerAndListener, i3, j3, j4);
                            }
                        });
                    }
                }
            }
        }

        void onBandwidthSample(int i3, long j3, long j4);
    }

    /* JADX INFO: renamed from: a */
    long mo70472a();

    /* JADX INFO: renamed from: d */
    TransferListener mo70473d();

    long getBitrateEstimate();
}
