package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManagerProvider;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.offline.FilteringManifestParser;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.SinglePeriodTimeline;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public final class SsMediaSource extends BaseMediaSource implements Loader.Callback<ParsingLoadable<SsManifest>> {

    /* JADX INFO: renamed from: A */
    private TransferListener f78648A;

    /* JADX INFO: renamed from: B */
    private long f78649B;

    /* JADX INFO: renamed from: C */
    private SsManifest f78650C;

    /* JADX INFO: renamed from: D */
    private Handler f78651D;

    /* JADX INFO: renamed from: j */
    private final boolean f78652j;

    /* JADX INFO: renamed from: k */
    private final Uri f78653k;

    /* JADX INFO: renamed from: l */
    private final MediaItem.LocalConfiguration f78654l;

    /* JADX INFO: renamed from: m */
    private final MediaItem f78655m;

    /* JADX INFO: renamed from: n */
    private final DataSource.Factory f78656n;

    /* JADX INFO: renamed from: o */
    private final SsChunkSource.Factory f78657o;

    /* JADX INFO: renamed from: p */
    private final CompositeSequenceableLoaderFactory f78658p;

    /* JADX INFO: renamed from: q */
    private final CmcdConfiguration f78659q;

    /* JADX INFO: renamed from: r */
    private final DrmSessionManager f78660r;

    /* JADX INFO: renamed from: s */
    private final LoadErrorHandlingPolicy f78661s;

    /* JADX INFO: renamed from: t */
    private final long f78662t;

    /* JADX INFO: renamed from: u */
    private final MediaSourceEventListener.EventDispatcher f78663u;

    /* JADX INFO: renamed from: v */
    private final ParsingLoadable.Parser f78664v;

    /* JADX INFO: renamed from: w */
    private final ArrayList f78665w;

    /* JADX INFO: renamed from: x */
    private DataSource f78666x;

    /* JADX INFO: renamed from: y */
    private Loader f78667y;

    /* JADX INFO: renamed from: z */
    private LoaderErrorThrower f78668z;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Factory implements MediaSourceFactory {

        /* JADX INFO: renamed from: a */
        private final SsChunkSource.Factory f78669a;

        /* JADX INFO: renamed from: b */
        private final DataSource.Factory f78670b;

        /* JADX INFO: renamed from: c */
        private CompositeSequenceableLoaderFactory f78671c;

        /* JADX INFO: renamed from: d */
        private CmcdConfiguration.Factory f78672d;

        /* JADX INFO: renamed from: e */
        private DrmSessionManagerProvider f78673e;

        /* JADX INFO: renamed from: f */
        private LoadErrorHandlingPolicy f78674f;

        /* JADX INFO: renamed from: g */
        private long f78675g;

        /* JADX INFO: renamed from: h */
        private ParsingLoadable.Parser f78676h;

        public Factory(SsChunkSource.Factory factory, DataSource.Factory factory2) {
            this.f78669a = (SsChunkSource.Factory) Assertions.m73586e(factory);
            this.f78670b = factory2;
            this.f78673e = new DefaultDrmSessionManagerProvider();
            this.f78674f = new DefaultLoadErrorHandlingPolicy();
            this.f78675g = 30000L;
            this.f78671c = new DefaultCompositeSequenceableLoaderFactory();
        }

        public Factory(DataSource.Factory factory) {
            this(new DefaultSsChunkSource.Factory(factory), factory);
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public SsMediaSource mo70756d(MediaItem mediaItem) {
            Assertions.m73586e(mediaItem.f73661c);
            ParsingLoadable.Parser ssManifestParser = this.f78676h;
            if (ssManifestParser == null) {
                ssManifestParser = new SsManifestParser();
            }
            List list = mediaItem.f73661c.f73762g;
            ParsingLoadable.Parser filteringManifestParser = !list.isEmpty() ? new FilteringManifestParser(ssManifestParser, list) : ssManifestParser;
            CmcdConfiguration.Factory factory = this.f78672d;
            return new SsMediaSource(mediaItem, null, this.f78670b, filteringManifestParser, this.f78669a, this.f78671c, factory == null ? null : factory.m73235a(mediaItem), this.f78673e.mo69174a(mediaItem), this.f78674f, this.f78675g);
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Factory mo70753a(CmcdConfiguration.Factory factory) {
            this.f78672d = (CmcdConfiguration.Factory) Assertions.m73586e(factory);
            return this;
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Factory mo70754b(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.f78673e = (DrmSessionManagerProvider) Assertions.m73587f(drmSessionManagerProvider, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        public int[] getSupportedTypes() {
            return new int[]{1};
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory mo70755c(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.f78674f = (LoadErrorHandlingPolicy) Assertions.m73587f(loadErrorHandlingPolicy, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }
    }

    static {
        ExoPlayerLibraryInfo.m67563a("goog.exo.smoothstreaming");
    }

    private SsMediaSource(MediaItem mediaItem, SsManifest ssManifest, DataSource.Factory factory, ParsingLoadable.Parser parser, SsChunkSource.Factory factory2, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, long j3) {
        Assertions.m73588g(ssManifest == null || !ssManifest.f78681d);
        this.f78655m = mediaItem;
        MediaItem.LocalConfiguration localConfiguration = (MediaItem.LocalConfiguration) Assertions.m73586e(mediaItem.f73661c);
        this.f78654l = localConfiguration;
        this.f78650C = ssManifest;
        this.f78653k = localConfiguration.f73758b.equals(Uri.EMPTY) ? null : Util.m73961C(localConfiguration.f73758b);
        this.f78656n = factory;
        this.f78664v = parser;
        this.f78657o = factory2;
        this.f78658p = compositeSequenceableLoaderFactory;
        this.f78659q = cmcdConfiguration;
        this.f78660r = drmSessionManager;
        this.f78661s = loadErrorHandlingPolicy;
        this.f78662t = j3;
        this.f78663u = m70656a0(null);
        this.f78652j = ssManifest != null;
        this.f78665w = new ArrayList();
    }

    /* JADX INFO: renamed from: m0 */
    private void m72163m0() {
        SinglePeriodTimeline singlePeriodTimeline;
        for (int i3 = 0; i3 < this.f78665w.size(); i3++) {
            ((SsMediaPeriod) this.f78665w.get(i3)).m72161l(this.f78650C);
        }
        long jMax = Long.MIN_VALUE;
        long jMax2 = Long.MAX_VALUE;
        for (SsManifest.StreamElement streamElement : this.f78650C.f78683f) {
            if (streamElement.f78699k > 0) {
                jMax2 = Math.min(jMax2, streamElement.m72178e(0));
                jMax = Math.max(jMax, streamElement.m72178e(streamElement.f78699k - 1) + streamElement.m72176c(streamElement.f78699k - 1));
            }
        }
        if (jMax2 == Long.MAX_VALUE) {
            long j3 = this.f78650C.f78681d ? -9223372036854775807L : 0L;
            SsManifest ssManifest = this.f78650C;
            boolean z2 = ssManifest.f78681d;
            singlePeriodTimeline = new SinglePeriodTimeline(j3, 0L, 0L, 0L, true, z2, z2, ssManifest, this.f78655m);
        } else {
            SsManifest ssManifest2 = this.f78650C;
            if (ssManifest2.f78681d) {
                long j4 = ssManifest2.f78685h;
                if (j4 != C16907C.TIME_UNSET && j4 > 0) {
                    jMax2 = Math.max(jMax2, jMax - j4);
                }
                long j5 = jMax2;
                long j6 = jMax - j5;
                long jM73960B0 = j6 - Util.m73960B0(this.f78662t);
                if (jM73960B0 < 5000000) {
                    jM73960B0 = Math.min(5000000L, j6 / 2);
                }
                singlePeriodTimeline = new SinglePeriodTimeline(C16907C.TIME_UNSET, j6, j5, jM73960B0, true, true, true, this.f78650C, this.f78655m);
            } else {
                long j7 = ssManifest2.f78684g;
                long j8 = j7 != C16907C.TIME_UNSET ? j7 : jMax - jMax2;
                singlePeriodTimeline = new SinglePeriodTimeline(jMax2 + j8, j8, jMax2, 0L, true, false, false, this.f78650C, this.f78655m);
            }
        }
        m70662g0(singlePeriodTimeline);
    }

    /* JADX INFO: renamed from: n0 */
    private void m72164n0() {
        if (this.f78650C.f78681d) {
            this.f78651D.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.source.smoothstreaming.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f78677b.m72165o0();
                }
            }, Math.max(0L, (this.f78649B + DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) - SystemClock.elapsedRealtime()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public void m72165o0() {
        if (this.f78667y.m73365h()) {
            return;
        }
        ParsingLoadable parsingLoadable = new ParsingLoadable(this.f78666x, this.f78653k, 4, this.f78664v);
        this.f78663u.m70839y(new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, this.f78667y.m73370m(parsingLoadable, this, this.f78661s.mo73341b(parsingLoadable.f80170c))), parsingLoadable.f80170c);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        MediaSourceEventListener.EventDispatcher eventDispatcherM70656a0 = m70656a0(mediaPeriodId);
        SsMediaPeriod ssMediaPeriod = new SsMediaPeriod(this.f78650C, this.f78657o, this.f78648A, this.f78658p, this.f78659q, this.f78660r, m70654Y(mediaPeriodId), this.f78661s, eventDispatcherM70656a0, this.f78668z, allocator);
        this.f78665w.add(ssMediaPeriod);
        return ssMediaPeriod;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        ((SsMediaPeriod) mediaPeriod).m72160k();
        this.f78665w.remove(mediaPeriod);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: f0 */
    protected void mo70661f0(TransferListener transferListener) {
        this.f78648A = transferListener;
        this.f78660r.mo69158d(Looper.myLooper(), m70659d0());
        this.f78660r.prepare();
        if (this.f78652j) {
            this.f78668z = new LoaderErrorThrower.Placeholder();
            m72163m0();
            return;
        }
        this.f78666x = this.f78656n.createDataSource();
        Loader loader = new Loader("SsMediaSource");
        this.f78667y = loader;
        this.f78668z = loader;
        this.f78651D = Util.m74062w();
        m72165o0();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return this.f78655m;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: h0 */
    protected void mo70663h0() {
        this.f78650C = this.f78652j ? this.f78650C : null;
        this.f78666x = null;
        this.f78649B = 0L;
        Loader loader = this.f78667y;
        if (loader != null) {
            loader.m73368k();
            this.f78667y = null;
        }
        Handler handler = this.f78651D;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f78651D = null;
        }
        this.f78660r.release();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public void mo70894F(ParsingLoadable parsingLoadable, long j3, long j4, boolean z2) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, parsingLoadable.m73384d(), parsingLoadable.m73382b(), j3, j4, parsingLoadable.m73381a());
        this.f78661s.mo73340a(parsingLoadable.f80168a);
        this.f78663u.m70830p(loadEventInfo, parsingLoadable.f80170c);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public void mo70895I(ParsingLoadable parsingLoadable, long j3, long j4) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, parsingLoadable.m73384d(), parsingLoadable.m73382b(), j3, j4, parsingLoadable.m73381a());
        this.f78661s.mo73340a(parsingLoadable.f80168a);
        this.f78663u.m70833s(loadEventInfo, parsingLoadable.f80170c);
        this.f78650C = (SsManifest) parsingLoadable.m73383c();
        this.f78649B = j3 - j4;
        m72163m0();
        m72164n0();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction mo70901P(ParsingLoadable parsingLoadable, long j3, long j4, IOException iOException, int i3) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, parsingLoadable.m73384d(), parsingLoadable.m73382b(), j3, j4, parsingLoadable.m73381a());
        long jMo73342c = this.f78661s.mo73342c(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(parsingLoadable.f80170c), iOException, i3));
        Loader.LoadErrorAction loadErrorActionM73362g = jMo73342c == C16907C.TIME_UNSET ? Loader.f80151g : Loader.m73362g(false, jMo73342c);
        boolean zM73373c = loadErrorActionM73362g.m73373c();
        this.f78663u.m70837w(loadEventInfo, parsingLoadable.f80170c, iOException, !zM73373c);
        if (!zM73373c) {
            this.f78661s.mo73340a(parsingLoadable.f80168a);
        }
        return loadErrorActionM73362g;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
        this.f78668z.maybeThrowError();
    }
}
