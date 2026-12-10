package androidx.media3.exoplayer.source;

import android.os.Looper;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManagerProvider;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.extractor.DefaultExtractorsFactory;
import androidx.media3.extractor.ExtractorsFactory;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ProgressiveMediaSource extends BaseMediaSource implements ProgressiveMediaPeriod.Listener {

    /* JADX INFO: renamed from: j */
    private final DataSource.Factory f42754j;

    /* JADX INFO: renamed from: k */
    private final ProgressiveMediaExtractor.Factory f42755k;

    /* JADX INFO: renamed from: l */
    private final DrmSessionManager f42756l;

    /* JADX INFO: renamed from: m */
    private final LoadErrorHandlingPolicy f42757m;

    /* JADX INFO: renamed from: n */
    private final int f42758n;

    /* JADX INFO: renamed from: o */
    private boolean f42759o;

    /* JADX INFO: renamed from: p */
    private long f42760p;

    /* JADX INFO: renamed from: q */
    private boolean f42761q;

    /* JADX INFO: renamed from: r */
    private boolean f42762r;

    /* JADX INFO: renamed from: s */
    private TransferListener f42763s;

    /* JADX INFO: renamed from: t */
    private MediaItem f42764t;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Factory implements MediaSourceFactory {

        /* JADX INFO: renamed from: a */
        private final DataSource.Factory f42766a;

        /* JADX INFO: renamed from: b */
        private ProgressiveMediaExtractor.Factory f42767b;

        /* JADX INFO: renamed from: c */
        private DrmSessionManagerProvider f42768c;

        /* JADX INFO: renamed from: d */
        private LoadErrorHandlingPolicy f42769d;

        /* JADX INFO: renamed from: e */
        private int f42770e;

        public Factory(DataSource.Factory factory) {
            this(factory, new DefaultExtractorsFactory());
        }

        public Factory(DataSource.Factory factory, ProgressiveMediaExtractor.Factory factory2) {
            this(factory, factory2, new DefaultDrmSessionManagerProvider(), new DefaultLoadErrorHandlingPolicy(), ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
        }

        public Factory(DataSource.Factory factory, ProgressiveMediaExtractor.Factory factory2, DrmSessionManagerProvider drmSessionManagerProvider, LoadErrorHandlingPolicy loadErrorHandlingPolicy, int i3) {
            this.f42766a = factory;
            this.f42767b = factory2;
            this.f42768c = drmSessionManagerProvider;
            this.f42769d = loadErrorHandlingPolicy;
            this.f42770e = i3;
        }

        public Factory(DataSource.Factory factory, final ExtractorsFactory extractorsFactory) {
            this(factory, new ProgressiveMediaExtractor.Factory() { // from class: androidx.media3.exoplayer.source.z
                @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor.Factory
                /* JADX INFO: renamed from: a */
                public final ProgressiveMediaExtractor mo36004a(PlayerId playerId) {
                    return ProgressiveMediaSource.Factory.m36110g(extractorsFactory, playerId);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static /* synthetic */ ProgressiveMediaExtractor m36110g(ExtractorsFactory extractorsFactory, PlayerId playerId) {
            return new BundledExtractorsAdapter(extractorsFactory);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: c */
        public /* synthetic */ MediaSource.Factory mo35153c(CmcdConfiguration.Factory factory) {
            return AbstractC2974o.m36416a(this, factory);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public ProgressiveMediaSource mo35154d(MediaItem mediaItem) {
            Assertions.m32644e(mediaItem.f39027c);
            return new ProgressiveMediaSource(mediaItem, this.f42766a, this.f42767b, this.f42768c.mo34966a(mediaItem), this.f42769d, this.f42770e);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public int[] getSupportedTypes() {
            return new int[]{4};
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory mo35151a(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.f42768c = (DrmSessionManagerProvider) Assertions.m32645f(drmSessionManagerProvider, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Factory mo35152b(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.f42769d = (LoadErrorHandlingPolicy) Assertions.m32645f(loadErrorHandlingPolicy, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }
    }

    private ProgressiveMediaSource(MediaItem mediaItem, DataSource.Factory factory, ProgressiveMediaExtractor.Factory factory2, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, int i3) {
        this.f42764t = mediaItem;
        this.f42754j = factory;
        this.f42755k = factory2;
        this.f42756l = drmSessionManager;
        this.f42757m = loadErrorHandlingPolicy;
        this.f42758n = i3;
        this.f42759o = true;
        this.f42760p = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: j0 */
    private MediaItem.LocalConfiguration m36107j0() {
        return (MediaItem.LocalConfiguration) Assertions.m32644e(getMediaItem().f39027c);
    }

    /* JADX INFO: renamed from: k0 */
    private void m36108k0() {
        Timeline singlePeriodTimeline = new SinglePeriodTimeline(this.f42760p, this.f42761q, false, this.f42762r, null, getMediaItem());
        if (this.f42759o) {
            singlePeriodTimeline = new ForwardingTimeline(singlePeriodTimeline) { // from class: androidx.media3.exoplayer.source.ProgressiveMediaSource.1
                @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
                /* JADX INFO: renamed from: k */
                public Timeline.Period mo32284k(int i3, Timeline.Period period, boolean z2) {
                    super.mo32284k(i3, period, z2);
                    period.f39480h = true;
                    return period;
                }

                @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
                /* JADX INFO: renamed from: s */
                public Timeline.Window mo32289s(int i3, Timeline.Window window, long j3) {
                    super.mo32289s(i3, window, j3);
                    window.f39514n = true;
                    return window;
                }
            };
        }
        m35868h0(singlePeriodTimeline);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: A */
    public void mo35145A(MediaPeriod mediaPeriod) {
        ((ProgressiveMediaPeriod) mediaPeriod).m36096U();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: L */
    public MediaPeriod mo35147L(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        DataSource dataSourceCreateDataSource = this.f42754j.createDataSource();
        TransferListener transferListener = this.f42763s;
        if (transferListener != null) {
            dataSourceCreateDataSource.mo33107c(transferListener);
        }
        MediaItem.LocalConfiguration localConfigurationM36107j0 = m36107j0();
        return new ProgressiveMediaPeriod(localConfigurationM36107j0.f39126b, dataSourceCreateDataSource, this.f42755k.mo36004a(m35866e0()), this.f42756l, m35861Z(mediaPeriodId), this.f42757m, m35863b0(mediaPeriodId), this, allocator, localConfigurationM36107j0.f39131h, this.f42758n, Util.m32936G0(localConfigurationM36107j0.f39135l));
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: U */
    public synchronized void mo35148U(MediaItem mediaItem) {
        this.f42764t = mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: g0 */
    protected void mo35149g0(TransferListener transferListener) {
        this.f42763s = transferListener;
        this.f42756l.mo34948b((Looper) Assertions.m32644e(Looper.myLooper()), m35866e0());
        this.f42756l.prepare();
        m36108k0();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public synchronized MediaItem getMediaItem() {
        return this.f42764t;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: i0 */
    protected void mo35150i0() {
        this.f42756l.release();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaPeriod.Listener
    /* JADX INFO: renamed from: r */
    public void mo36105r(long j3, boolean z2, boolean z3) {
        if (j3 == C16907C.TIME_UNSET) {
            j3 = this.f42760p;
        }
        if (!this.f42759o && this.f42760p == j3 && this.f42761q == z2 && this.f42762r == z3) {
            return;
        }
        this.f42760p = j3;
        this.f42761q = z2;
        this.f42762r = z3;
        this.f42759o = false;
        m36108k0();
    }
}
