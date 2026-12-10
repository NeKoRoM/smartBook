package androidx.media3.exoplayer.hls;

import android.os.Looper;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManagerProvider;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.hls.playlist.DefaultHlsPlaylistParserFactory;
import androidx.media3.exoplayer.hls.playlist.DefaultHlsPlaylistTracker;
import androidx.media3.exoplayer.hls.playlist.FilteringHlsPlaylistParserFactory;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistParserFactory;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.source.BaseMediaSource;
import androidx.media3.exoplayer.source.CompositeSequenceableLoaderFactory;
import androidx.media3.exoplayer.source.DefaultCompositeSequenceableLoaderFactory;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.MediaSourceFactory;
import androidx.media3.exoplayer.source.SinglePeriodTimeline;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class HlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.PrimaryPlaylistListener {

    /* JADX INFO: renamed from: j */
    private final HlsExtractorFactory f41793j;

    /* JADX INFO: renamed from: k */
    private final HlsDataSourceFactory f41794k;

    /* JADX INFO: renamed from: l */
    private final CompositeSequenceableLoaderFactory f41795l;

    /* JADX INFO: renamed from: m */
    private final CmcdConfiguration f41796m;

    /* JADX INFO: renamed from: n */
    private final DrmSessionManager f41797n;

    /* JADX INFO: renamed from: o */
    private final LoadErrorHandlingPolicy f41798o;

    /* JADX INFO: renamed from: p */
    private final boolean f41799p;

    /* JADX INFO: renamed from: q */
    private final int f41800q;

    /* JADX INFO: renamed from: r */
    private final boolean f41801r;

    /* JADX INFO: renamed from: s */
    private final HlsPlaylistTracker f41802s;

    /* JADX INFO: renamed from: t */
    private final long f41803t;

    /* JADX INFO: renamed from: u */
    private final long f41804u;

    /* JADX INFO: renamed from: v */
    private MediaItem.LiveConfiguration f41805v;

    /* JADX INFO: renamed from: w */
    private TransferListener f41806w;

    /* JADX INFO: renamed from: x */
    private MediaItem f41807x;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Factory implements MediaSourceFactory {

        /* JADX INFO: renamed from: a */
        private final HlsDataSourceFactory f41808a;

        /* JADX INFO: renamed from: b */
        private HlsExtractorFactory f41809b;

        /* JADX INFO: renamed from: c */
        private HlsPlaylistParserFactory f41810c;

        /* JADX INFO: renamed from: d */
        private HlsPlaylistTracker.Factory f41811d;

        /* JADX INFO: renamed from: e */
        private CompositeSequenceableLoaderFactory f41812e;

        /* JADX INFO: renamed from: f */
        private CmcdConfiguration.Factory f41813f;

        /* JADX INFO: renamed from: g */
        private DrmSessionManagerProvider f41814g;

        /* JADX INFO: renamed from: h */
        private LoadErrorHandlingPolicy f41815h;

        /* JADX INFO: renamed from: i */
        private boolean f41816i;

        /* JADX INFO: renamed from: j */
        private int f41817j;

        /* JADX INFO: renamed from: k */
        private boolean f41818k;

        /* JADX INFO: renamed from: l */
        private long f41819l;

        /* JADX INFO: renamed from: m */
        private long f41820m;

        public Factory(DataSource.Factory factory) {
            this(new DefaultHlsDataSourceFactory(factory));
        }

        public Factory(HlsDataSourceFactory hlsDataSourceFactory) {
            this.f41808a = (HlsDataSourceFactory) Assertions.m32644e(hlsDataSourceFactory);
            this.f41814g = new DefaultDrmSessionManagerProvider();
            this.f41810c = new DefaultHlsPlaylistParserFactory();
            this.f41811d = DefaultHlsPlaylistTracker.f41923r;
            this.f41809b = HlsExtractorFactory.f41732a;
            this.f41815h = new DefaultLoadErrorHandlingPolicy();
            this.f41812e = new DefaultCompositeSequenceableLoaderFactory();
            this.f41817j = 1;
            this.f41819l = C16907C.TIME_UNSET;
            this.f41816i = true;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public HlsMediaSource mo35154d(MediaItem mediaItem) {
            Assertions.m32644e(mediaItem.f39027c);
            HlsPlaylistParserFactory hlsPlaylistParserFactory = this.f41810c;
            List list = mediaItem.f39027c.f39130g;
            HlsPlaylistParserFactory filteringHlsPlaylistParserFactory = !list.isEmpty() ? new FilteringHlsPlaylistParserFactory(hlsPlaylistParserFactory, list) : hlsPlaylistParserFactory;
            CmcdConfiguration.Factory factory = this.f41813f;
            CmcdConfiguration cmcdConfigurationM36693a = factory == null ? null : factory.m36693a(mediaItem);
            HlsDataSourceFactory hlsDataSourceFactory = this.f41808a;
            HlsExtractorFactory hlsExtractorFactory = this.f41809b;
            CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory = this.f41812e;
            DrmSessionManager drmSessionManagerMo34966a = this.f41814g.mo34966a(mediaItem);
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.f41815h;
            return new HlsMediaSource(mediaItem, hlsDataSourceFactory, hlsExtractorFactory, compositeSequenceableLoaderFactory, cmcdConfigurationM36693a, drmSessionManagerMo34966a, loadErrorHandlingPolicy, this.f41811d.mo35366a(this.f41808a, loadErrorHandlingPolicy, filteringHlsPlaylistParserFactory), this.f41819l, this.f41816i, this.f41817j, this.f41818k, this.f41820m);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Factory mo35153c(CmcdConfiguration.Factory factory) {
            this.f41813f = (CmcdConfiguration.Factory) Assertions.m32644e(factory);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Factory mo35151a(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.f41814g = (DrmSessionManagerProvider) Assertions.m32645f(drmSessionManagerProvider, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public int[] getSupportedTypes() {
            return new int[]{2};
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory mo35152b(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.f41815h = (LoadErrorHandlingPolicy) Assertions.m32645f(loadErrorHandlingPolicy, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MetadataType {
    }

    static {
        MediaLibraryInfo.m32026a("media3.exoplayer.hls");
    }

    private HlsMediaSource(MediaItem mediaItem, HlsDataSourceFactory hlsDataSourceFactory, HlsExtractorFactory hlsExtractorFactory, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistTracker hlsPlaylistTracker, long j3, boolean z2, int i3, boolean z3, long j4) {
        this.f41807x = mediaItem;
        this.f41805v = mediaItem.f39029f;
        this.f41794k = hlsDataSourceFactory;
        this.f41793j = hlsExtractorFactory;
        this.f41795l = compositeSequenceableLoaderFactory;
        this.f41796m = cmcdConfiguration;
        this.f41797n = drmSessionManager;
        this.f41798o = loadErrorHandlingPolicy;
        this.f41802s = hlsPlaylistTracker;
        this.f41803t = j3;
        this.f41799p = z2;
        this.f41800q = i3;
        this.f41801r = z3;
        this.f41804u = j4;
    }

    /* JADX INFO: renamed from: j0 */
    private SinglePeriodTimeline m35137j0(HlsMediaPlaylist hlsMediaPlaylist, long j3, long j4, HlsManifest hlsManifest) {
        long jMo35288a = hlsMediaPlaylist.f41957h - this.f41802s.mo35288a();
        long j5 = hlsMediaPlaylist.f41964o ? jMo35288a + hlsMediaPlaylist.f41970u : -9223372036854775807L;
        long jM35141n0 = m35141n0(hlsMediaPlaylist);
        long j6 = this.f41805v.f39107b;
        m35144q0(hlsMediaPlaylist, Util.m33022q(j6 != C16907C.TIME_UNSET ? Util.m32936G0(j6) : m35143p0(hlsMediaPlaylist, jM35141n0), jM35141n0, hlsMediaPlaylist.f41970u + jM35141n0));
        return new SinglePeriodTimeline(j3, j4, C16907C.TIME_UNSET, j5, hlsMediaPlaylist.f41970u, jMo35288a, m35142o0(hlsMediaPlaylist, jM35141n0), true, !hlsMediaPlaylist.f41964o, hlsMediaPlaylist.f41953d == 2 && hlsMediaPlaylist.f41955f, hlsManifest, getMediaItem(), this.f41805v);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX INFO: renamed from: k0 */
    private SinglePeriodTimeline m35138k0(HlsMediaPlaylist hlsMediaPlaylist, long j3, long j4, HlsManifest hlsManifest) {
        long j5;
        if (hlsMediaPlaylist.f41954e == C16907C.TIME_UNSET || hlsMediaPlaylist.f41967r.isEmpty()) {
            j5 = 0;
        } else if (hlsMediaPlaylist.f41956g) {
            j5 = hlsMediaPlaylist.f41954e;
        } else {
            long j6 = hlsMediaPlaylist.f41954e;
            if (j6 == hlsMediaPlaylist.f41970u) {
                j5 = hlsMediaPlaylist.f41954e;
            } else {
                j5 = m35140m0(hlsMediaPlaylist.f41967r, j6).f41983g;
            }
        }
        long j7 = j5;
        long j8 = hlsMediaPlaylist.f41970u;
        return new SinglePeriodTimeline(j3, j4, C16907C.TIME_UNSET, j8, j8, 0L, j7, true, false, true, hlsManifest, getMediaItem(), null);
    }

    /* JADX INFO: renamed from: l0 */
    private static HlsMediaPlaylist.Part m35139l0(List list, long j3) {
        HlsMediaPlaylist.Part part = null;
        for (int i3 = 0; i3 < list.size(); i3++) {
            HlsMediaPlaylist.Part part2 = (HlsMediaPlaylist.Part) list.get(i3);
            long j4 = part2.f41983g;
            if (j4 > j3 || !part2.f41972n) {
                if (j4 > j3) {
                    break;
                }
            } else {
                part = part2;
            }
        }
        return part;
    }

    /* JADX INFO: renamed from: m0 */
    private static HlsMediaPlaylist.Segment m35140m0(List list, long j3) {
        return (HlsMediaPlaylist.Segment) list.get(Util.m32990f(list, Long.valueOf(j3), true, true));
    }

    /* JADX INFO: renamed from: n0 */
    private long m35141n0(HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMediaPlaylist.f41965p) {
            return Util.m32936G0(Util.m32982c0(this.f41803t)) - hlsMediaPlaylist.m35324d();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: o0 */
    private long m35142o0(HlsMediaPlaylist hlsMediaPlaylist, long j3) {
        long jM32936G0 = hlsMediaPlaylist.f41954e;
        if (jM32936G0 == C16907C.TIME_UNSET) {
            jM32936G0 = (hlsMediaPlaylist.f41970u + j3) - Util.m32936G0(this.f41805v.f39107b);
        }
        if (hlsMediaPlaylist.f41956g) {
            return jM32936G0;
        }
        HlsMediaPlaylist.Part partM35139l0 = m35139l0(hlsMediaPlaylist.f41968s, jM32936G0);
        if (partM35139l0 != null) {
            return partM35139l0.f41983g;
        }
        if (hlsMediaPlaylist.f41967r.isEmpty()) {
            return 0L;
        }
        HlsMediaPlaylist.Segment segmentM35140m0 = m35140m0(hlsMediaPlaylist.f41967r, jM32936G0);
        HlsMediaPlaylist.Part partM35139l1 = m35139l0(segmentM35140m0.f41978o, jM32936G0);
        return partM35139l1 != null ? partM35139l1.f41983g : segmentM35140m0.f41983g;
    }

    /* JADX INFO: renamed from: p0 */
    private static long m35143p0(HlsMediaPlaylist hlsMediaPlaylist, long j3) {
        long j4;
        HlsMediaPlaylist.ServerControl serverControl = hlsMediaPlaylist.f41971v;
        long j5 = hlsMediaPlaylist.f41954e;
        if (j5 != C16907C.TIME_UNSET) {
            j4 = hlsMediaPlaylist.f41970u - j5;
        } else {
            long j6 = serverControl.f41993d;
            if (j6 == C16907C.TIME_UNSET || hlsMediaPlaylist.f41963n == C16907C.TIME_UNSET) {
                long j7 = serverControl.f41992c;
                j4 = j7 != C16907C.TIME_UNSET ? j7 : hlsMediaPlaylist.f41962m * 3;
            } else {
                j4 = j6;
            }
        }
        return j4 + j3;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    /* JADX INFO: renamed from: q0 */
    private void m35144q0(HlsMediaPlaylist hlsMediaPlaylist, long j3) {
        boolean z2;
        MediaItem.LiveConfiguration liveConfiguration = getMediaItem().f39029f;
        if (liveConfiguration.f39110f == -3.4028235E38f && liveConfiguration.f39111g == -3.4028235E38f) {
            HlsMediaPlaylist.ServerControl serverControl = hlsMediaPlaylist.f41971v;
            if (serverControl.f41992c == C16907C.TIME_UNSET && serverControl.f41993d == C16907C.TIME_UNSET) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.f41805v = new MediaItem.LiveConfiguration.Builder().m31995k(Util.m33016n1(j3)).m31994j(z2 ? 1.0f : this.f41805v.f39110f).m31992h(z2 ? 1.0f : this.f41805v.f39111g).m31990f();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: A */
    public void mo35145A(MediaPeriod mediaPeriod) {
        ((HlsMediaPeriod) mediaPeriod).m35134s();
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.PrimaryPlaylistListener
    /* JADX INFO: renamed from: J */
    public void mo35146J(HlsMediaPlaylist hlsMediaPlaylist) {
        long jM33016n1 = hlsMediaPlaylist.f41965p ? Util.m33016n1(hlsMediaPlaylist.f41957h) : -9223372036854775807L;
        int i3 = hlsMediaPlaylist.f41953d;
        long j3 = (i3 == 2 || i3 == 1) ? jM33016n1 : -9223372036854775807L;
        HlsManifest hlsManifest = new HlsManifest((HlsMultivariantPlaylist) Assertions.m32644e(this.f41802s.mo35290c()), hlsMediaPlaylist);
        m35868h0(this.f41802s.mo35293f() ? m35137j0(hlsMediaPlaylist, j3, jM33016n1, hlsManifest) : m35138k0(hlsMediaPlaylist, j3, jM33016n1, hlsManifest));
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: L */
    public MediaPeriod mo35147L(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        MediaSourceEventListener.EventDispatcher eventDispatcherM35863b0 = m35863b0(mediaPeriodId);
        return new HlsMediaPeriod(this.f41793j, this.f41802s, this.f41794k, this.f41806w, this.f41796m, this.f41797n, m35861Z(mediaPeriodId), this.f41798o, eventDispatcherM35863b0, allocator, this.f41795l, this.f41799p, this.f41800q, this.f41801r, m35866e0(), this.f41804u);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: U */
    public synchronized void mo35148U(MediaItem mediaItem) {
        this.f41807x = mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: g0 */
    protected void mo35149g0(TransferListener transferListener) {
        this.f41806w = transferListener;
        this.f41797n.mo34948b((Looper) Assertions.m32644e(Looper.myLooper()), m35866e0());
        this.f41797n.prepare();
        this.f41802s.mo35299n(((MediaItem.LocalConfiguration) Assertions.m32644e(getMediaItem().f39027c)).f39126b, m35863b0(null), this);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public synchronized MediaItem getMediaItem() {
        return this.f41807x;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    /* JADX INFO: renamed from: i0 */
    protected void mo35150i0() {
        this.f41802s.stop();
        this.f41797n.release();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
        this.f41802s.mo35295h();
    }
}
