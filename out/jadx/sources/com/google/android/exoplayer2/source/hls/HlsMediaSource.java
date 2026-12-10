package com.google.android.exoplayer2.source.hls;

import android.os.Looper;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManagerProvider;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.DefaultCompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.SinglePeriodTimeline;
import com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistParserFactory;
import com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.FilteringHlsPlaylistParserFactory;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMultivariantPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class HlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.PrimaryPlaylistListener {

    /* JADX INFO: renamed from: j */
    private final HlsExtractorFactory f77890j;

    /* JADX INFO: renamed from: k */
    private final MediaItem.LocalConfiguration f77891k;

    /* JADX INFO: renamed from: l */
    private final HlsDataSourceFactory f77892l;

    /* JADX INFO: renamed from: m */
    private final CompositeSequenceableLoaderFactory f77893m;

    /* JADX INFO: renamed from: n */
    private final CmcdConfiguration f77894n;

    /* JADX INFO: renamed from: o */
    private final DrmSessionManager f77895o;

    /* JADX INFO: renamed from: p */
    private final LoadErrorHandlingPolicy f77896p;

    /* JADX INFO: renamed from: q */
    private final boolean f77897q;

    /* JADX INFO: renamed from: r */
    private final int f77898r;

    /* JADX INFO: renamed from: s */
    private final boolean f77899s;

    /* JADX INFO: renamed from: t */
    private final HlsPlaylistTracker f77900t;

    /* JADX INFO: renamed from: u */
    private final long f77901u;

    /* JADX INFO: renamed from: v */
    private final MediaItem f77902v;

    /* JADX INFO: renamed from: w */
    private final long f77903w;

    /* JADX INFO: renamed from: x */
    private MediaItem.LiveConfiguration f77904x;

    /* JADX INFO: renamed from: y */
    private TransferListener f77905y;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Factory implements MediaSourceFactory {

        /* JADX INFO: renamed from: a */
        private final HlsDataSourceFactory f77906a;

        /* JADX INFO: renamed from: b */
        private HlsExtractorFactory f77907b;

        /* JADX INFO: renamed from: c */
        private HlsPlaylistParserFactory f77908c;

        /* JADX INFO: renamed from: d */
        private HlsPlaylistTracker.Factory f77909d;

        /* JADX INFO: renamed from: e */
        private CompositeSequenceableLoaderFactory f77910e;

        /* JADX INFO: renamed from: f */
        private CmcdConfiguration.Factory f77911f;

        /* JADX INFO: renamed from: g */
        private DrmSessionManagerProvider f77912g;

        /* JADX INFO: renamed from: h */
        private LoadErrorHandlingPolicy f77913h;

        /* JADX INFO: renamed from: i */
        private boolean f77914i;

        /* JADX INFO: renamed from: j */
        private int f77915j;

        /* JADX INFO: renamed from: k */
        private boolean f77916k;

        /* JADX INFO: renamed from: l */
        private long f77917l;

        /* JADX INFO: renamed from: m */
        private long f77918m;

        public Factory(HlsDataSourceFactory hlsDataSourceFactory) {
            this.f77906a = (HlsDataSourceFactory) Assertions.m73586e(hlsDataSourceFactory);
            this.f77912g = new DefaultDrmSessionManagerProvider();
            this.f77908c = new DefaultHlsPlaylistParserFactory();
            this.f77909d = DefaultHlsPlaylistTracker.f78021r;
            this.f77907b = HlsExtractorFactory.f77829a;
            this.f77913h = new DefaultLoadErrorHandlingPolicy();
            this.f77910e = new DefaultCompositeSequenceableLoaderFactory();
            this.f77915j = 1;
            this.f77917l = C16907C.TIME_UNSET;
            this.f77914i = true;
        }

        public Factory(DataSource.Factory factory) {
            this(new DefaultHlsDataSourceFactory(factory));
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public HlsMediaSource mo70756d(MediaItem mediaItem) {
            Assertions.m73586e(mediaItem.f73661c);
            HlsPlaylistParserFactory hlsPlaylistParserFactory = this.f77908c;
            List list = mediaItem.f73661c.f73762g;
            HlsPlaylistParserFactory filteringHlsPlaylistParserFactory = !list.isEmpty() ? new FilteringHlsPlaylistParserFactory(hlsPlaylistParserFactory, list) : hlsPlaylistParserFactory;
            CmcdConfiguration.Factory factory = this.f77911f;
            CmcdConfiguration cmcdConfigurationM73235a = factory == null ? null : factory.m73235a(mediaItem);
            HlsDataSourceFactory hlsDataSourceFactory = this.f77906a;
            HlsExtractorFactory hlsExtractorFactory = this.f77907b;
            CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory = this.f77910e;
            DrmSessionManager drmSessionManagerMo69174a = this.f77912g.mo69174a(mediaItem);
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.f77913h;
            return new HlsMediaSource(mediaItem, hlsDataSourceFactory, hlsExtractorFactory, compositeSequenceableLoaderFactory, cmcdConfigurationM73235a, drmSessionManagerMo69174a, loadErrorHandlingPolicy, this.f77909d.mo71771a(this.f77906a, loadErrorHandlingPolicy, filteringHlsPlaylistParserFactory), this.f77917l, this.f77914i, this.f77915j, this.f77916k, this.f77918m);
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Factory mo70753a(CmcdConfiguration.Factory factory) {
            this.f77911f = (CmcdConfiguration.Factory) Assertions.m73586e(factory);
            return this;
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Factory mo70754b(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.f77912g = (DrmSessionManagerProvider) Assertions.m73587f(drmSessionManagerProvider, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        public int[] getSupportedTypes() {
            return new int[]{2};
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory mo70755c(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.f77913h = (LoadErrorHandlingPolicy) Assertions.m73587f(loadErrorHandlingPolicy, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MetadataType {
    }

    static {
        ExoPlayerLibraryInfo.m67563a("goog.exo.hls");
    }

    private HlsMediaSource(MediaItem mediaItem, HlsDataSourceFactory hlsDataSourceFactory, HlsExtractorFactory hlsExtractorFactory, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistTracker hlsPlaylistTracker, long j3, boolean z2, int i3, boolean z3, long j4) {
        this.f77891k = (MediaItem.LocalConfiguration) Assertions.m73586e(mediaItem.f73661c);
        this.f77902v = mediaItem;
        this.f77904x = mediaItem.f73663f;
        this.f77892l = hlsDataSourceFactory;
        this.f77890j = hlsExtractorFactory;
        this.f77893m = compositeSequenceableLoaderFactory;
        this.f77894n = cmcdConfiguration;
        this.f77895o = drmSessionManager;
        this.f77896p = loadErrorHandlingPolicy;
        this.f77900t = hlsPlaylistTracker;
        this.f77901u = j3;
        this.f77897q = z2;
        this.f77898r = i3;
        this.f77899s = z3;
        this.f77903w = j4;
    }

    /* JADX INFO: renamed from: i0 */
    private SinglePeriodTimeline m71576i0(HlsMediaPlaylist hlsMediaPlaylist, long j3, long j4, HlsManifest hlsManifest) {
        long jMo71693a = hlsMediaPlaylist.f78055h - this.f77900t.mo71693a();
        long j5 = hlsMediaPlaylist.f78062o ? jMo71693a + hlsMediaPlaylist.f78068u : -9223372036854775807L;
        long jM71580m0 = m71580m0(hlsMediaPlaylist);
        long j6 = this.f77904x.f73740b;
        m71583p0(hlsMediaPlaylist, Util.m74052r(j6 != C16907C.TIME_UNSET ? Util.m73960B0(j6) : m71582o0(hlsMediaPlaylist, jM71580m0), jM71580m0, hlsMediaPlaylist.f78068u + jM71580m0));
        return new SinglePeriodTimeline(j3, j4, C16907C.TIME_UNSET, j5, hlsMediaPlaylist.f78068u, jMo71693a, m71581n0(hlsMediaPlaylist, jM71580m0), true, !hlsMediaPlaylist.f78062o, hlsMediaPlaylist.f78051d == 2 && hlsMediaPlaylist.f78053f, hlsManifest, this.f77902v, this.f77904x);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX INFO: renamed from: j0 */
    private SinglePeriodTimeline m71577j0(HlsMediaPlaylist hlsMediaPlaylist, long j3, long j4, HlsManifest hlsManifest) {
        long j5;
        if (hlsMediaPlaylist.f78052e == C16907C.TIME_UNSET || hlsMediaPlaylist.f78065r.isEmpty()) {
            j5 = 0;
        } else if (hlsMediaPlaylist.f78054g) {
            j5 = hlsMediaPlaylist.f78052e;
        } else {
            long j6 = hlsMediaPlaylist.f78052e;
            if (j6 == hlsMediaPlaylist.f78068u) {
                j5 = hlsMediaPlaylist.f78052e;
            } else {
                j5 = m71579l0(hlsMediaPlaylist.f78065r, j6).f78081g;
            }
        }
        long j7 = j5;
        long j8 = hlsMediaPlaylist.f78068u;
        return new SinglePeriodTimeline(j3, j4, C16907C.TIME_UNSET, j8, j8, 0L, j7, true, false, true, hlsManifest, this.f77902v, null);
    }

    /* JADX INFO: renamed from: k0 */
    private static HlsMediaPlaylist.Part m71578k0(List list, long j3) {
        HlsMediaPlaylist.Part part = null;
        for (int i3 = 0; i3 < list.size(); i3++) {
            HlsMediaPlaylist.Part part2 = (HlsMediaPlaylist.Part) list.get(i3);
            long j4 = part2.f78081g;
            if (j4 > j3 || !part2.f78070n) {
                if (j4 > j3) {
                    break;
                }
            } else {
                part = part2;
            }
        }
        return part;
    }

    /* JADX INFO: renamed from: l0 */
    private static HlsMediaPlaylist.Segment m71579l0(List list, long j3) {
        return (HlsMediaPlaylist.Segment) list.get(Util.m74027g(list, Long.valueOf(j3), true, true));
    }

    /* JADX INFO: renamed from: m0 */
    private long m71580m0(HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMediaPlaylist.f78063p) {
            return Util.m73960B0(Util.m74003X(this.f77901u)) - hlsMediaPlaylist.m71729d();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: n0 */
    private long m71581n0(HlsMediaPlaylist hlsMediaPlaylist, long j3) {
        long jM73960B0 = hlsMediaPlaylist.f78052e;
        if (jM73960B0 == C16907C.TIME_UNSET) {
            jM73960B0 = (hlsMediaPlaylist.f78068u + j3) - Util.m73960B0(this.f77904x.f73740b);
        }
        if (hlsMediaPlaylist.f78054g) {
            return jM73960B0;
        }
        HlsMediaPlaylist.Part partM71578k0 = m71578k0(hlsMediaPlaylist.f78066s, jM73960B0);
        if (partM71578k0 != null) {
            return partM71578k0.f78081g;
        }
        if (hlsMediaPlaylist.f78065r.isEmpty()) {
            return 0L;
        }
        HlsMediaPlaylist.Segment segmentM71579l0 = m71579l0(hlsMediaPlaylist.f78065r, jM73960B0);
        HlsMediaPlaylist.Part partM71578k1 = m71578k0(segmentM71579l0.f78076o, jM73960B0);
        return partM71578k1 != null ? partM71578k1.f78081g : segmentM71579l0.f78081g;
    }

    /* JADX INFO: renamed from: o0 */
    private static long m71582o0(HlsMediaPlaylist hlsMediaPlaylist, long j3) {
        long j4;
        HlsMediaPlaylist.ServerControl serverControl = hlsMediaPlaylist.f78069v;
        long j5 = hlsMediaPlaylist.f78052e;
        if (j5 != C16907C.TIME_UNSET) {
            j4 = hlsMediaPlaylist.f78068u - j5;
        } else {
            long j6 = serverControl.f78091d;
            if (j6 == C16907C.TIME_UNSET || hlsMediaPlaylist.f78061n == C16907C.TIME_UNSET) {
                long j7 = serverControl.f78090c;
                j4 = j7 != C16907C.TIME_UNSET ? j7 : hlsMediaPlaylist.f78060m * 3;
            } else {
                j4 = j6;
            }
        }
        return j4 + j3;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    /* JADX INFO: renamed from: p0 */
    private void m71583p0(HlsMediaPlaylist hlsMediaPlaylist, long j3) {
        boolean z2;
        MediaItem.LiveConfiguration liveConfiguration = this.f77902v.f73663f;
        if (liveConfiguration.f73743f == -3.4028235E38f && liveConfiguration.f73744g == -3.4028235E38f) {
            HlsMediaPlaylist.ServerControl serverControl = hlsMediaPlaylist.f78069v;
            if (serverControl.f78090c == C16907C.TIME_UNSET && serverControl.f78091d == C16907C.TIME_UNSET) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.f77904x = new MediaItem.LiveConfiguration.Builder().m67715k(Util.m74032h1(j3)).m67714j(z2 ? 1.0f : this.f77904x.f73743f).m67712h(z2 ? 1.0f : this.f77904x.f73744g).m67710f();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        MediaSourceEventListener.EventDispatcher eventDispatcherM70656a0 = m70656a0(mediaPeriodId);
        return new HlsMediaPeriod(this.f77890j, this.f77900t, this.f77892l, this.f77905y, this.f77894n, this.f77895o, m70654Y(mediaPeriodId), this.f77896p, eventDispatcherM70656a0, allocator, this.f77893m, this.f77897q, this.f77898r, this.f77899s, m70659d0(), this.f77903w);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PrimaryPlaylistListener
    /* JADX INFO: renamed from: H */
    public void mo71584H(HlsMediaPlaylist hlsMediaPlaylist) {
        long jM74032h1 = hlsMediaPlaylist.f78063p ? Util.m74032h1(hlsMediaPlaylist.f78055h) : -9223372036854775807L;
        int i3 = hlsMediaPlaylist.f78051d;
        long j3 = (i3 == 2 || i3 == 1) ? jM74032h1 : -9223372036854775807L;
        HlsManifest hlsManifest = new HlsManifest((HlsMultivariantPlaylist) Assertions.m73586e(this.f77900t.mo71695c()), hlsMediaPlaylist);
        m70662g0(this.f77900t.mo71698f() ? m71576i0(hlsMediaPlaylist, j3, jM74032h1, hlsManifest) : m71577j0(hlsMediaPlaylist, j3, jM74032h1, hlsManifest));
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        ((HlsMediaPeriod) mediaPeriod).m71573r();
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: f0 */
    protected void mo70661f0(TransferListener transferListener) {
        this.f77905y = transferListener;
        this.f77895o.mo69158d((Looper) Assertions.m73586e(Looper.myLooper()), m70659d0());
        this.f77895o.prepare();
        this.f77900t.mo71703k(this.f77891k.f73758b, m70656a0(null), this);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return this.f77902v;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: h0 */
    protected void mo70663h0() {
        this.f77900t.stop();
        this.f77895o.release();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
        this.f77900t.mo71700h();
    }
}
