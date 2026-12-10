package androidx.media3.exoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.upstream.Allocator;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class MetadataRetriever {

    /* JADX INFO: loaded from: classes5.dex */
    private static final class MetadataRetrieverInternal {

        /* JADX INFO: renamed from: a */
        private final MediaSource.Factory f40735a;

        /* JADX INFO: renamed from: b */
        private final HandlerThread f40736b;

        /* JADX INFO: renamed from: c */
        private final HandlerWrapper f40737c;

        /* JADX INFO: renamed from: d */
        private final SettableFuture f40738d;

        /* JADX INFO: loaded from: classes14.dex */
        private final class MediaSourceHandlerCallback implements Handler.Callback {

            /* JADX INFO: renamed from: b */
            private final MediaSourceCaller f40739b;

            /* JADX INFO: renamed from: c */
            private MediaSource f40740c;

            /* JADX INFO: renamed from: d */
            private MediaPeriod f40741d;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ MetadataRetrieverInternal f40742f;

            /* JADX INFO: loaded from: classes2.dex */
            private final class MediaSourceCaller implements MediaSource.MediaSourceCaller {

                /* JADX INFO: renamed from: b */
                private final MediaPeriodCallback f40743b;

                /* JADX INFO: renamed from: c */
                private final Allocator f40744c;

                /* JADX INFO: renamed from: d */
                private boolean f40745d;

                /* JADX INFO: renamed from: f */
                final /* synthetic */ MediaSourceHandlerCallback f40746f;

                /* JADX INFO: loaded from: classes6.dex */
                private final class MediaPeriodCallback implements MediaPeriod.Callback {

                    /* JADX INFO: renamed from: b */
                    final /* synthetic */ MediaSourceCaller f40747b;

                    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void mo33809h(MediaPeriod mediaPeriod) {
                        this.f40747b.f40746f.f40742f.f40737c.obtainMessage(2).mo32741a();
                    }

                    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
                    /* JADX INFO: renamed from: g */
                    public void mo33808g(MediaPeriod mediaPeriod) {
                        this.f40747b.f40746f.f40742f.f40738d.mo81938B(mediaPeriod.getTrackGroups());
                        this.f40747b.f40746f.f40742f.f40737c.obtainMessage(3).mo32741a();
                    }
                }

                @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
                /* JADX INFO: renamed from: P */
                public void mo33985P(MediaSource mediaSource, Timeline timeline) {
                    if (this.f40745d) {
                        return;
                    }
                    this.f40745d = true;
                    this.f40746f.f40741d = mediaSource.mo35147L(new MediaSource.MediaPeriodId(timeline.mo32288q(0)), this.f40744c, 0L);
                    this.f40746f.f40741d.mo35133f(this.f40743b, 0L);
                }
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i3 = message.what;
                if (i3 == 0) {
                    MediaSource mediaSourceMo35154d = this.f40742f.f40735a.mo35154d((MediaItem) message.obj);
                    this.f40740c = mediaSourceMo35154d;
                    mediaSourceMo35154d.mo35857S(this.f40739b, null, PlayerId.f41025b);
                    this.f40742f.f40737c.sendEmptyMessage(1);
                    return true;
                }
                if (i3 == 1) {
                    try {
                        MediaPeriod mediaPeriod = this.f40741d;
                        if (mediaPeriod == null) {
                            ((MediaSource) Assertions.m32644e(this.f40740c)).maybeThrowSourceInfoRefreshError();
                        } else {
                            mediaPeriod.maybeThrowPrepareError();
                        }
                        this.f40742f.f40737c.mo32738a(1, 100);
                    } catch (Exception e3) {
                        this.f40742f.f40738d.mo81939C(e3);
                        this.f40742f.f40737c.obtainMessage(3).mo32741a();
                    }
                    return true;
                }
                if (i3 == 2) {
                    ((MediaPeriod) Assertions.m32644e(this.f40741d)).mo35129b(new LoadingInfo.Builder().m33839f(0L).m33837d());
                    return true;
                }
                if (i3 != 3) {
                    return false;
                }
                if (this.f40741d != null) {
                    ((MediaSource) Assertions.m32644e(this.f40740c)).mo35145A(this.f40741d);
                }
                ((MediaSource) Assertions.m32644e(this.f40740c)).mo35854E(this.f40739b);
                this.f40742f.f40737c.removeCallbacksAndMessages(null);
                this.f40742f.f40736b.quit();
                return true;
            }
        }
    }
}
