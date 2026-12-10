package com.google.android.exoplayer2.source;

import android.os.Looper;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManagerProvider;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class ProgressiveMediaSource extends BaseMediaSource implements ProgressiveMediaPeriod.Listener {

    /* JADX INFO: renamed from: j */
    private final MediaItem f77158j;

    /* JADX INFO: renamed from: k */
    private final MediaItem.LocalConfiguration f77159k;

    /* JADX INFO: renamed from: l */
    private final DataSource.Factory f77160l;

    /* JADX INFO: renamed from: m */
    private final ProgressiveMediaExtractor.Factory f77161m;

    /* JADX INFO: renamed from: n */
    private final DrmSessionManager f77162n;

    /* JADX INFO: renamed from: o */
    private final LoadErrorHandlingPolicy f77163o;

    /* JADX INFO: renamed from: p */
    private final int f77164p;

    /* JADX INFO: renamed from: q */
    private boolean f77165q;

    /* JADX INFO: renamed from: r */
    private long f77166r;

    /* JADX INFO: renamed from: s */
    private boolean f77167s;

    /* JADX INFO: renamed from: t */
    private boolean f77168t;

    /* JADX INFO: renamed from: u */
    private TransferListener f77169u;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Factory implements MediaSourceFactory {

        /* JADX INFO: renamed from: a */
        private final DataSource.Factory f77171a;

        /* JADX INFO: renamed from: b */
        private ProgressiveMediaExtractor.Factory f77172b;

        /* JADX INFO: renamed from: c */
        private DrmSessionManagerProvider f77173c;

        /* JADX INFO: renamed from: d */
        private LoadErrorHandlingPolicy f77174d;

        /* JADX INFO: renamed from: e */
        private int f77175e;

        public Factory(DataSource.Factory factory, final ExtractorsFactory extractorsFactory) {
            this(factory, new ProgressiveMediaExtractor.Factory() { // from class: com.google.android.exoplayer2.source.w
                @Override // com.google.android.exoplayer2.source.ProgressiveMediaExtractor.Factory
                /* JADX INFO: renamed from: a */
                public final ProgressiveMediaExtractor mo70860a(PlayerId playerId) {
                    return ProgressiveMediaSource.Factory.m70918g(extractorsFactory, playerId);
                }
            });
        }

        public Factory(DataSource.Factory factory, ProgressiveMediaExtractor.Factory factory2) {
            this(factory, factory2, new DefaultDrmSessionManagerProvider(), new DefaultLoadErrorHandlingPolicy(), ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
        }

        public Factory(DataSource.Factory factory, ProgressiveMediaExtractor.Factory factory2, DrmSessionManagerProvider drmSessionManagerProvider, LoadErrorHandlingPolicy loadErrorHandlingPolicy, int i3) {
            this.f77171a = factory;
            this.f77172b = factory2;
            this.f77173c = drmSessionManagerProvider;
            this.f77174d = loadErrorHandlingPolicy;
            this.f77175e = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static /* synthetic */ ProgressiveMediaExtractor m70918g(ExtractorsFactory extractorsFactory, PlayerId playerId) {
            return new BundledExtractorsAdapter(extractorsFactory);
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ MediaSource.Factory mo70753a(CmcdConfiguration.Factory factory) {
            return AbstractC10084l.m71774a(this, factory);
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public ProgressiveMediaSource mo70756d(MediaItem mediaItem) {
            Assertions.m73586e(mediaItem.f73661c);
            return new ProgressiveMediaSource(mediaItem, this.f77171a, this.f77172b, this.f77173c.mo69174a(mediaItem), this.f77174d, this.f77175e);
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        public int[] getSupportedTypes() {
            return new int[]{4};
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory mo70754b(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.f77173c = (DrmSessionManagerProvider) Assertions.m73587f(drmSessionManagerProvider, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Factory mo70755c(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.f77174d = (LoadErrorHandlingPolicy) Assertions.m73587f(loadErrorHandlingPolicy, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }
    }

    private ProgressiveMediaSource(MediaItem mediaItem, DataSource.Factory factory, ProgressiveMediaExtractor.Factory factory2, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, int i3) {
        this.f77159k = (MediaItem.LocalConfiguration) Assertions.m73586e(mediaItem.f73661c);
        this.f77158j = mediaItem;
        this.f77160l = factory;
        this.f77161m = factory2;
        this.f77162n = drmSessionManager;
        this.f77163o = loadErrorHandlingPolicy;
        this.f77164p = i3;
        this.f77165q = true;
        this.f77166r = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: i0 */
    private void m70916i0() {
        Timeline singlePeriodTimeline = new SinglePeriodTimeline(this.f77166r, this.f77167s, false, this.f77168t, null, this.f77158j);
        if (this.f77165q) {
            singlePeriodTimeline = new ForwardingTimeline(singlePeriodTimeline) { // from class: com.google.android.exoplayer2.source.ProgressiveMediaSource.1
                @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
                /* JADX INFO: renamed from: k */
                public Timeline.Period mo67159k(int i3, Timeline.Period period, boolean z2) {
                    super.mo67159k(i3, period, z2);
                    period.f74237h = true;
                    return period;
                }

                @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
                /* JADX INFO: renamed from: s */
                public Timeline.Window mo67163s(int i3, Timeline.Window window, long j3) {
                    super.mo67163s(i3, window, j3);
                    window.f74271n = true;
                    return window;
                }
            };
        }
        m70662g0(singlePeriodTimeline);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        DataSource dataSourceCreateDataSource = this.f77160l.createDataSource();
        TransferListener transferListener = this.f77169u;
        if (transferListener != null) {
            dataSourceCreateDataSource.mo70780d(transferListener);
        }
        return new ProgressiveMediaPeriod(this.f77159k.f73758b, dataSourceCreateDataSource, this.f77161m.mo70860a(m70659d0()), this.f77162n, m70654Y(mediaPeriodId), this.f77163o, m70656a0(mediaPeriodId), this, allocator, this.f77159k.f73763h, this.f77164p);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        ((ProgressiveMediaPeriod) mediaPeriod).m70903S();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: f0 */
    protected void mo70661f0(TransferListener transferListener) {
        this.f77169u = transferListener;
        this.f77162n.mo69158d((Looper) Assertions.m73586e(Looper.myLooper()), m70659d0());
        this.f77162n.prepare();
        m70916i0();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return this.f77158j;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: h0 */
    protected void mo70663h0() {
        this.f77162n.release();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // com.google.android.exoplayer2.source.ProgressiveMediaPeriod.Listener
    /* JADX INFO: renamed from: r */
    public void mo70914r(long j3, boolean z2, boolean z3) {
        if (j3 == C16907C.TIME_UNSET) {
            j3 = this.f77166r;
        }
        if (!this.f77165q && this.f77166r == j3 && this.f77167s == z2 && this.f77168t == z3) {
            return;
        }
        this.f77166r = j3;
        this.f77167s = z2;
        this.f77168t = z3;
        this.f77165q = false;
        m70916i0();
    }
}
