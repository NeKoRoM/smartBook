package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class MetadataRetriever {

    private static final class MetadataRetrieverInternal {

        /* JADX INFO: renamed from: a */
        private final MediaSource.Factory f73961a;

        /* JADX INFO: renamed from: b */
        private final HandlerThread f73962b;

        /* JADX INFO: renamed from: c */
        private final HandlerWrapper f73963c;

        /* JADX INFO: renamed from: d */
        private final SettableFuture f73964d;

        /* JADX INFO: loaded from: classes6.dex */
        private final class MediaSourceHandlerCallback implements Handler.Callback {

            /* JADX INFO: renamed from: b */
            private final MediaSourceCaller f73965b;

            /* JADX INFO: renamed from: c */
            private MediaSource f73966c;

            /* JADX INFO: renamed from: d */
            private MediaPeriod f73967d;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ MetadataRetrieverInternal f73968f;

            /* JADX INFO: loaded from: classes3.dex */
            private final class MediaSourceCaller implements MediaSource.MediaSourceCaller {

                /* JADX INFO: renamed from: b */
                private final MediaPeriodCallback f73969b;

                /* JADX INFO: renamed from: c */
                private final Allocator f73970c;

                /* JADX INFO: renamed from: d */
                private boolean f73971d;

                /* JADX INFO: renamed from: f */
                final /* synthetic */ MediaSourceHandlerCallback f73972f;

                /* JADX INFO: loaded from: classes12.dex */
                private final class MediaPeriodCallback implements MediaPeriod.Callback {

                    /* JADX INFO: renamed from: b */
                    final /* synthetic */ MediaSourceCaller f73973b;

                    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void mo67543e(MediaPeriod mediaPeriod) {
                        this.f73973b.f73972f.f73968f.f73963c.obtainMessage(2).mo73722a();
                    }

                    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
                    /* JADX INFO: renamed from: g */
                    public void mo67545g(MediaPeriod mediaPeriod) {
                        this.f73973b.f73972f.f73968f.f73964d.mo81938B(mediaPeriod.getTrackGroups());
                        this.f73973b.f73972f.f73968f.f73963c.obtainMessage(3).mo73722a();
                    }
                }

                @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
                /* JADX INFO: renamed from: y */
                public void mo67964y(MediaSource mediaSource, Timeline timeline) {
                    if (this.f73971d) {
                        return;
                    }
                    this.f73971d = true;
                    this.f73972f.f73967d = mediaSource.mo70684E(new MediaSource.MediaPeriodId(timeline.mo67162q(0)), this.f73970c, 0L);
                    this.f73972f.f73967d.mo70676f(this.f73969b, 0L);
                }
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i3 = message.what;
                if (i3 == 0) {
                    MediaSource mediaSourceMo70756d = this.f73968f.f73961a.mo70756d((MediaItem) message.obj);
                    this.f73966c = mediaSourceMo70756d;
                    mediaSourceMo70756d.mo70648K(this.f73965b, null, PlayerId.f74424b);
                    this.f73968f.f73963c.sendEmptyMessage(1);
                    return true;
                }
                if (i3 == 1) {
                    try {
                        MediaPeriod mediaPeriod = this.f73967d;
                        if (mediaPeriod == null) {
                            ((MediaSource) Assertions.m73586e(this.f73966c)).maybeThrowSourceInfoRefreshError();
                        } else {
                            mediaPeriod.maybeThrowPrepareError();
                        }
                        this.f73968f.f73963c.mo73719a(1, 100);
                    } catch (Exception e3) {
                        this.f73968f.f73964d.mo81939C(e3);
                        this.f73968f.f73963c.obtainMessage(3).mo73722a();
                    }
                    return true;
                }
                if (i3 == 2) {
                    ((MediaPeriod) Assertions.m73586e(this.f73967d)).continueLoading(0L);
                    return true;
                }
                if (i3 != 3) {
                    return false;
                }
                if (this.f73967d != null) {
                    ((MediaSource) Assertions.m73586e(this.f73966c)).mo70685N(this.f73967d);
                }
                ((MediaSource) Assertions.m73586e(this.f73966c)).mo70666u(this.f73965b);
                this.f73968f.f73963c.removeCallbacksAndMessages(null);
                this.f73968f.f73962b.quit();
                return true;
            }
        }
    }
}
