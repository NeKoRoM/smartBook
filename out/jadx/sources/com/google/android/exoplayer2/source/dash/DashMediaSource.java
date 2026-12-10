package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.Timeline;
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
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.DashManifestParser;
import com.google.android.exoplayer2.source.dash.manifest.Period;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.source.dash.manifest.ServiceDescriptionElement;
import com.google.android.exoplayer2.source.dash.manifest.UtcTimingElement;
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
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.SntpClient;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import com.google.common.math.LongMath;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public final class DashMediaSource extends BaseMediaSource {

    /* JADX INFO: renamed from: A */
    private final Runnable f77545A;

    /* JADX INFO: renamed from: B */
    private final PlayerEmsgHandler.PlayerEmsgCallback f77546B;

    /* JADX INFO: renamed from: C */
    private final LoaderErrorThrower f77547C;

    /* JADX INFO: renamed from: D */
    private DataSource f77548D;

    /* JADX INFO: renamed from: E */
    private Loader f77549E;

    /* JADX INFO: renamed from: F */
    private TransferListener f77550F;

    /* JADX INFO: renamed from: G */
    private IOException f77551G;

    /* JADX INFO: renamed from: H */
    private Handler f77552H;

    /* JADX INFO: renamed from: I */
    private MediaItem.LiveConfiguration f77553I;

    /* JADX INFO: renamed from: J */
    private Uri f77554J;

    /* JADX INFO: renamed from: K */
    private Uri f77555K;

    /* JADX INFO: renamed from: L */
    private DashManifest f77556L;

    /* JADX INFO: renamed from: M */
    private boolean f77557M;

    /* JADX INFO: renamed from: N */
    private long f77558N;

    /* JADX INFO: renamed from: O */
    private long f77559O;

    /* JADX INFO: renamed from: P */
    private long f77560P;

    /* JADX INFO: renamed from: Q */
    private int f77561Q;

    /* JADX INFO: renamed from: R */
    private long f77562R;

    /* JADX INFO: renamed from: S */
    private int f77563S;

    /* JADX INFO: renamed from: j */
    private final MediaItem f77564j;

    /* JADX INFO: renamed from: k */
    private final boolean f77565k;

    /* JADX INFO: renamed from: l */
    private final DataSource.Factory f77566l;

    /* JADX INFO: renamed from: m */
    private final DashChunkSource.Factory f77567m;

    /* JADX INFO: renamed from: n */
    private final CompositeSequenceableLoaderFactory f77568n;

    /* JADX INFO: renamed from: o */
    private final CmcdConfiguration f77569o;

    /* JADX INFO: renamed from: p */
    private final DrmSessionManager f77570p;

    /* JADX INFO: renamed from: q */
    private final LoadErrorHandlingPolicy f77571q;

    /* JADX INFO: renamed from: r */
    private final BaseUrlExclusionList f77572r;

    /* JADX INFO: renamed from: s */
    private final long f77573s;

    /* JADX INFO: renamed from: t */
    private final long f77574t;

    /* JADX INFO: renamed from: u */
    private final MediaSourceEventListener.EventDispatcher f77575u;

    /* JADX INFO: renamed from: v */
    private final ParsingLoadable.Parser f77576v;

    /* JADX INFO: renamed from: w */
    private final ManifestCallback f77577w;

    /* JADX INFO: renamed from: x */
    private final Object f77578x;

    /* JADX INFO: renamed from: y */
    private final SparseArray f77579y;

    /* JADX INFO: renamed from: z */
    private final Runnable f77580z;

    /* JADX INFO: loaded from: classes5.dex */
    private static final class DashTimeline extends Timeline {

        /* JADX INFO: renamed from: h */
        private final long f77582h;

        /* JADX INFO: renamed from: i */
        private final long f77583i;

        /* JADX INFO: renamed from: j */
        private final long f77584j;

        /* JADX INFO: renamed from: k */
        private final int f77585k;

        /* JADX INFO: renamed from: l */
        private final long f77586l;

        /* JADX INFO: renamed from: m */
        private final long f77587m;

        /* JADX INFO: renamed from: n */
        private final long f77588n;

        /* JADX INFO: renamed from: o */
        private final DashManifest f77589o;

        /* JADX INFO: renamed from: p */
        private final MediaItem f77590p;

        /* JADX INFO: renamed from: q */
        private final MediaItem.LiveConfiguration f77591q;

        public DashTimeline(long j3, long j4, long j5, int i3, long j6, long j7, long j8, DashManifest dashManifest, MediaItem mediaItem, MediaItem.LiveConfiguration liveConfiguration) {
            Assertions.m73588g(dashManifest.f77680d == (liveConfiguration != null));
            this.f77582h = j3;
            this.f77583i = j4;
            this.f77584j = j5;
            this.f77585k = i3;
            this.f77586l = j6;
            this.f77587m = j7;
            this.f77588n = j8;
            this.f77589o = dashManifest;
            this.f77590p = mediaItem;
            this.f77591q = liveConfiguration;
        }

        /* JADX INFO: renamed from: w */
        private long m71306w(long j3) {
            DashSegmentIndex dashSegmentIndexMo71475k;
            long j4 = this.f77588n;
            if (!m71307x(this.f77589o)) {
                return j4;
            }
            if (j3 > 0) {
                j4 += j3;
                if (j4 > this.f77587m) {
                    return C16907C.TIME_UNSET;
                }
            }
            long j5 = this.f77586l + j4;
            long jM71393f = this.f77589o.m71393f(0);
            int i3 = 0;
            while (i3 < this.f77589o.m71391d() - 1 && j5 >= jM71393f) {
                j5 -= jM71393f;
                i3++;
                jM71393f = this.f77589o.m71393f(i3);
            }
            Period periodM71390c = this.f77589o.m71390c(i3);
            int iM71469a = periodM71390c.m71469a(2);
            return (iM71469a == -1 || (dashSegmentIndexMo71475k = ((Representation) ((AdaptationSet) periodM71390c.f77714c.get(iM71469a)).f77669c.get(0)).mo71475k()) == null || dashSegmentIndexMo71475k.mo71327e(jM71393f) == 0) ? j4 : (j4 + dashSegmentIndexMo71475k.getTimeUs(dashSegmentIndexMo71475k.mo71326d(j5, jM71393f))) - j5;
        }

        /* JADX INFO: renamed from: x */
        private static boolean m71307x(DashManifest dashManifest) {
            return dashManifest.f77680d && dashManifest.f77681e != C16907C.TIME_UNSET && dashManifest.f77678b == C16907C.TIME_UNSET;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: f */
        public int mo67156f(Object obj) {
            int iIntValue;
            if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.f77585k) >= 0 && iIntValue < mo68032m()) {
                return iIntValue;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: k */
        public Timeline.Period mo67159k(int i3, Timeline.Period period, boolean z2) {
            Assertions.m73584c(i3, 0, mo68032m());
            return period.m68285w(z2 ? this.f77589o.m71390c(i3).f77712a : null, z2 ? Integer.valueOf(this.f77585k + i3) : null, 0, this.f77589o.m71393f(i3), Util.m73960B0(this.f77589o.m71390c(i3).f77713b - this.f77589o.m71390c(0).f77713b) - this.f77586l);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: m */
        public int mo68032m() {
            return this.f77589o.m71391d();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: q */
        public Object mo67162q(int i3) {
            Assertions.m73584c(i3, 0, mo68032m());
            return Integer.valueOf(this.f77585k + i3);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: s */
        public Timeline.Window mo67163s(int i3, Timeline.Window window, long j3) {
            Assertions.m73584c(i3, 0, 1);
            long jM71306w = m71306w(j3);
            Object obj = Timeline.Window.f74253t;
            MediaItem mediaItem = this.f77590p;
            DashManifest dashManifest = this.f77589o;
            return window.m68295i(obj, mediaItem, dashManifest, this.f77582h, this.f77583i, this.f77584j, true, m71307x(dashManifest), this.f77591q, jM71306w, this.f77587m, 0, mo68032m() - 1, this.f77586l);
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* JADX INFO: renamed from: t */
        public int mo68033t() {
            return 1;
        }
    }

    private final class DefaultPlayerEmsgCallback implements PlayerEmsgHandler.PlayerEmsgCallback {
        private DefaultPlayerEmsgCallback() {
        }

        @Override // com.google.android.exoplayer2.source.dash.PlayerEmsgHandler.PlayerEmsgCallback
        /* JADX INFO: renamed from: a */
        public void mo71308a(long j3) {
            DashMediaSource.this.m71300w0(j3);
        }

        @Override // com.google.android.exoplayer2.source.dash.PlayerEmsgHandler.PlayerEmsgCallback
        /* JADX INFO: renamed from: b */
        public void mo71309b() {
            DashMediaSource.this.m71301x0();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Factory implements MediaSourceFactory {

        /* JADX INFO: renamed from: a */
        private final DashChunkSource.Factory f77593a;

        /* JADX INFO: renamed from: b */
        private final DataSource.Factory f77594b;

        /* JADX INFO: renamed from: c */
        private CmcdConfiguration.Factory f77595c;

        /* JADX INFO: renamed from: d */
        private DrmSessionManagerProvider f77596d;

        /* JADX INFO: renamed from: e */
        private CompositeSequenceableLoaderFactory f77597e;

        /* JADX INFO: renamed from: f */
        private LoadErrorHandlingPolicy f77598f;

        /* JADX INFO: renamed from: g */
        private long f77599g;

        /* JADX INFO: renamed from: h */
        private long f77600h;

        /* JADX INFO: renamed from: i */
        private ParsingLoadable.Parser f77601i;

        public Factory(DashChunkSource.Factory factory, DataSource.Factory factory2) {
            this.f77593a = (DashChunkSource.Factory) Assertions.m73586e(factory);
            this.f77594b = factory2;
            this.f77596d = new DefaultDrmSessionManagerProvider();
            this.f77598f = new DefaultLoadErrorHandlingPolicy();
            this.f77599g = 30000L;
            this.f77600h = 5000000L;
            this.f77597e = new DefaultCompositeSequenceableLoaderFactory();
        }

        public Factory(DataSource.Factory factory) {
            this(new DefaultDashChunkSource.Factory(factory), factory);
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public DashMediaSource mo70756d(MediaItem mediaItem) {
            Assertions.m73586e(mediaItem.f73661c);
            ParsingLoadable.Parser dashManifestParser = this.f77601i;
            if (dashManifestParser == null) {
                dashManifestParser = new DashManifestParser();
            }
            List list = mediaItem.f73661c.f73762g;
            ParsingLoadable.Parser filteringManifestParser = !list.isEmpty() ? new FilteringManifestParser(dashManifestParser, list) : dashManifestParser;
            CmcdConfiguration.Factory factory = this.f77595c;
            return new DashMediaSource(mediaItem, null, this.f77594b, filteringManifestParser, this.f77593a, this.f77597e, factory == null ? null : factory.m73235a(mediaItem), this.f77596d.mo69174a(mediaItem), this.f77598f, this.f77599g, this.f77600h);
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Factory mo70753a(CmcdConfiguration.Factory factory) {
            this.f77595c = (CmcdConfiguration.Factory) Assertions.m73586e(factory);
            return this;
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Factory mo70754b(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.f77596d = (DrmSessionManagerProvider) Assertions.m73587f(drmSessionManagerProvider, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        public int[] getSupportedTypes() {
            return new int[]{0};
        }

        @Override // com.google.android.exoplayer2.source.MediaSource.Factory
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory mo70755c(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.f77598f = (LoadErrorHandlingPolicy) Assertions.m73587f(loadErrorHandlingPolicy, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class Iso8601Parser implements ParsingLoadable.Parser<Long> {

        /* JADX INFO: renamed from: a */
        private static final Pattern f77602a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        Iso8601Parser() {
        }

        @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long parse(Uri uri, InputStream inputStream) throws IOException {
            String line = new BufferedReader(new InputStreamReader(inputStream, Charsets.f85968c)).readLine();
            try {
                Matcher matcher = f77602a.matcher(line);
                if (!matcher.matches()) {
                    throw ParserException.m67976c("Couldn't parse timestamp: " + line, null);
                }
                String strGroup = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                long time = simpleDateFormat.parse(strGroup).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j3 = "+".equals(matcher.group(4)) ? 1L : -1L;
                    long j4 = Long.parseLong(matcher.group(5));
                    String strGroup2 = matcher.group(7);
                    time -= j3 * (((j4 * 60) + (TextUtils.isEmpty(strGroup2) ? 0L : Long.parseLong(strGroup2))) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                }
                return Long.valueOf(time);
            } catch (ParseException e3) {
                throw ParserException.m67976c(null, e3);
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private final class ManifestCallback implements Loader.Callback<ParsingLoadable<DashManifest>> {
        private ManifestCallback() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo70894F(ParsingLoadable parsingLoadable, long j3, long j4, boolean z2) {
            DashMediaSource.this.m71302y0(parsingLoadable, j3, j4);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo70895I(ParsingLoadable parsingLoadable, long j3, long j4) {
            DashMediaSource.this.m71303z0(parsingLoadable, j3, j4);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Loader.LoadErrorAction mo70901P(ParsingLoadable parsingLoadable, long j3, long j4, IOException iOException, int i3) {
            return DashMediaSource.this.m71297A0(parsingLoadable, j3, j4, iOException, i3);
        }
    }

    final class ManifestLoadErrorThrower implements LoaderErrorThrower {
        ManifestLoadErrorThrower() {
        }

        /* JADX INFO: renamed from: a */
        private void m71318a() throws IOException {
            if (DashMediaSource.this.f77551G != null) {
                throw DashMediaSource.this.f77551G;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
        public void maybeThrowError() throws IOException {
            DashMediaSource.this.f77549E.maybeThrowError();
            m71318a();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private final class UtcTimestampCallback implements Loader.Callback<ParsingLoadable<Long>> {
        private UtcTimestampCallback() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo70894F(ParsingLoadable parsingLoadable, long j3, long j4, boolean z2) {
            DashMediaSource.this.m71302y0(parsingLoadable, j3, j4);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo70895I(ParsingLoadable parsingLoadable, long j3, long j4) {
            DashMediaSource.this.m71298B0(parsingLoadable, j3, j4);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Loader.LoadErrorAction mo70901P(ParsingLoadable parsingLoadable, long j3, long j4, IOException iOException, int i3) {
            return DashMediaSource.this.m71299C0(parsingLoadable, j3, j4, iOException);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class XsDateTimeParser implements ParsingLoadable.Parser<Long> {
        private XsDateTimeParser() {
        }

        @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long parse(Uri uri, InputStream inputStream) {
            return Long.valueOf(Util.m73974I0(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        ExoPlayerLibraryInfo.m67563a("goog.exo.dash");
    }

    private DashMediaSource(MediaItem mediaItem, DashManifest dashManifest, DataSource.Factory factory, ParsingLoadable.Parser parser, DashChunkSource.Factory factory2, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, long j3, long j4) {
        this.f77564j = mediaItem;
        this.f77553I = mediaItem.f73663f;
        this.f77554J = ((MediaItem.LocalConfiguration) Assertions.m73586e(mediaItem.f73661c)).f73758b;
        this.f77555K = mediaItem.f73661c.f73758b;
        this.f77556L = dashManifest;
        this.f77566l = factory;
        this.f77576v = parser;
        this.f77567m = factory2;
        this.f77569o = cmcdConfiguration;
        this.f77570p = drmSessionManager;
        this.f77571q = loadErrorHandlingPolicy;
        this.f77573s = j3;
        this.f77574t = j4;
        this.f77568n = compositeSequenceableLoaderFactory;
        this.f77572r = new BaseUrlExclusionList();
        boolean z2 = dashManifest != null;
        this.f77565k = z2;
        this.f77575u = m70656a0(null);
        this.f77578x = new Object();
        this.f77579y = new SparseArray();
        this.f77546B = new DefaultPlayerEmsgCallback();
        this.f77562R = C16907C.TIME_UNSET;
        this.f77560P = C16907C.TIME_UNSET;
        if (!z2) {
            this.f77577w = new ManifestCallback();
            this.f77547C = new ManifestLoadErrorThrower();
            this.f77580z = new Runnable() { // from class: com.google.android.exoplayer2.source.dash.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77665b.m71281L0();
                }
            };
            this.f77545A = new Runnable() { // from class: com.google.android.exoplayer2.source.dash.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77666b.m71295u0();
                }
            };
            return;
        }
        Assertions.m73588g(true ^ dashManifest.f77680d);
        this.f77577w = null;
        this.f77580z = null;
        this.f77545A = null;
        this.f77547C = new LoaderErrorThrower.Placeholder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public void m71273D0(IOException iOException) {
        Log.m73737d("DashMediaSource", "Failed to resolve time offset.", iOException);
        m71275F0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public void m71274E0(long j3) {
        this.f77560P = j3;
        m71275F0(true);
    }

    /* JADX INFO: renamed from: F0 */
    private void m71275F0(boolean z2) {
        long j3;
        long j4;
        for (int i3 = 0; i3 < this.f77579y.size(); i3++) {
            int iKeyAt = this.f77579y.keyAt(i3);
            if (iKeyAt >= this.f77563S) {
                ((DashMediaPeriod) this.f77579y.valueAt(i3)).m71266B(this.f77556L, iKeyAt - this.f77563S);
            }
        }
        Period periodM71390c = this.f77556L.m71390c(0);
        int iM71391d = this.f77556L.m71391d() - 1;
        Period periodM71390c2 = this.f77556L.m71390c(iM71391d);
        long jM71393f = this.f77556L.m71393f(iM71391d);
        long jM73960B0 = Util.m73960B0(Util.m74003X(this.f77560P));
        long jM71290p0 = m71290p0(periodM71390c, this.f77556L.m71393f(0), jM73960B0);
        long jM71289o0 = m71289o0(periodM71390c2, jM71393f, jM73960B0);
        boolean z3 = this.f77556L.f77680d && !m71294t0(periodM71390c2);
        if (z3) {
            long j5 = this.f77556L.f77682f;
            if (j5 != C16907C.TIME_UNSET) {
                jM71290p0 = Math.max(jM71290p0, jM71289o0 - Util.m73960B0(j5));
            }
        }
        long j6 = jM71289o0 - jM71290p0;
        DashManifest dashManifest = this.f77556L;
        if (dashManifest.f77680d) {
            Assertions.m73588g(dashManifest.f77677a != C16907C.TIME_UNSET);
            long jM73960B1 = (jM73960B0 - Util.m73960B0(this.f77556L.f77677a)) - jM71290p0;
            m71282M0(jM73960B1, j6);
            long jM74032h1 = this.f77556L.f77677a + Util.m74032h1(jM71290p0);
            long jM73960B2 = jM73960B1 - Util.m73960B0(this.f77553I.f73740b);
            long jMin = Math.min(this.f77574t, j6 / 2);
            j3 = jM74032h1;
            j4 = jM73960B2 < jMin ? jMin : jM73960B2;
        } else {
            j3 = C16907C.TIME_UNSET;
            j4 = 0;
        }
        long jM73960B3 = jM71290p0 - Util.m73960B0(periodM71390c.f77713b);
        DashManifest dashManifest2 = this.f77556L;
        m70662g0(new DashTimeline(dashManifest2.f77677a, j3, this.f77560P, this.f77563S, jM73960B3, j6, j4, dashManifest2, this.f77564j, dashManifest2.f77680d ? this.f77553I : null));
        if (this.f77565k) {
            return;
        }
        this.f77552H.removeCallbacks(this.f77545A);
        if (z3) {
            this.f77552H.postDelayed(this.f77545A, m71291q0(this.f77556L, Util.m74003X(this.f77560P)));
        }
        if (this.f77557M) {
            m71281L0();
            return;
        }
        if (z2) {
            DashManifest dashManifest3 = this.f77556L;
            if (dashManifest3.f77680d) {
                long j7 = dashManifest3.f77681e;
                if (j7 != C16907C.TIME_UNSET) {
                    if (j7 == 0) {
                        j7 = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
                    }
                    m71279J0(Math.max(0L, (this.f77558N + j7) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: G0 */
    private void m71276G0(UtcTimingElement utcTimingElement) {
        String str = utcTimingElement.f77767a;
        if (Util.m74015c(str, "urn:mpeg:dash:utc:direct:2014") || Util.m74015c(str, "urn:mpeg:dash:utc:direct:2012")) {
            m71277H0(utcTimingElement);
            return;
        }
        if (Util.m74015c(str, "urn:mpeg:dash:utc:http-iso:2014") || Util.m74015c(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            m71278I0(utcTimingElement, new Iso8601Parser());
            return;
        }
        if (Util.m74015c(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Util.m74015c(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            m71278I0(utcTimingElement, new XsDateTimeParser());
        } else if (Util.m74015c(str, "urn:mpeg:dash:utc:ntp:2014") || Util.m74015c(str, "urn:mpeg:dash:utc:ntp:2012")) {
            m71296v0();
        } else {
            m71273D0(new IOException("Unsupported UTC timing scheme"));
        }
    }

    /* JADX INFO: renamed from: H0 */
    private void m71277H0(UtcTimingElement utcTimingElement) {
        try {
            m71274E0(Util.m73974I0(utcTimingElement.f77768b) - this.f77559O);
        } catch (ParserException e3) {
            m71273D0(e3);
        }
    }

    /* JADX INFO: renamed from: I0 */
    private void m71278I0(UtcTimingElement utcTimingElement, ParsingLoadable.Parser parser) {
        m71280K0(new ParsingLoadable(this.f77548D, Uri.parse(utcTimingElement.f77768b), 5, parser), new UtcTimestampCallback(), 1);
    }

    /* JADX INFO: renamed from: J0 */
    private void m71279J0(long j3) {
        this.f77552H.postDelayed(this.f77580z, j3);
    }

    /* JADX INFO: renamed from: K0 */
    private void m71280K0(ParsingLoadable parsingLoadable, Loader.Callback callback, int i3) {
        this.f77575u.m70839y(new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, this.f77549E.m73370m(parsingLoadable, callback, i3)), parsingLoadable.f80170c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public void m71281L0() {
        Uri uri;
        this.f77552H.removeCallbacks(this.f77580z);
        if (this.f77549E.m73365h()) {
            return;
        }
        if (this.f77549E.m73366i()) {
            this.f77557M = true;
            return;
        }
        synchronized (this.f77578x) {
            uri = this.f77554J;
        }
        this.f77557M = false;
        m71280K0(new ParsingLoadable(this.f77548D, uri, 4, this.f77576v), this.f77577w, this.f77571q.mo73341b(4));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0039  */
    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0079  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x0087  */
    /* JADX WARN: Code duplicated, block: B:42:0x008e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0094  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e0  */
    /* JADX INFO: renamed from: M0 */
    private void m71282M0(long j3, long j4) {
        long j5;
        long jMin;
        long jM74032h1;
        long j6;
        long jM74052r;
        long j7;
        ServiceDescriptionElement serviceDescriptionElement;
        long j8;
        long jM74052r2;
        float f3;
        float f4;
        ServiceDescriptionElement serviceDescriptionElement2;
        ServiceDescriptionElement serviceDescriptionElement3;
        ServiceDescriptionElement serviceDescriptionElement4;
        DashManifest dashManifest;
        ServiceDescriptionElement serviceDescriptionElement5;
        long j9;
        long jM74032h2 = Util.m74032h1(j3);
        long j10 = this.f77564j.f73663f.f73742d;
        if (j10 == C16907C.TIME_UNSET) {
            ServiceDescriptionElement serviceDescriptionElement6 = this.f77556L.f77686j;
            if (serviceDescriptionElement6 != null) {
                long j11 = serviceDescriptionElement6.f77759c;
                if (j11 != C16907C.TIME_UNSET) {
                    jMin = Math.min(jM74032h2, j11);
                }
                jM74032h1 = Util.m74032h1(j3 - j4);
                if (jM74032h1 < 0 && j5 > 0) {
                    jM74032h1 = 0;
                }
                j6 = this.f77556L.f77679c;
                if (j6 != C16907C.TIME_UNSET) {
                    jM74032h1 = Math.min(jM74032h1 + j6, jM74032h2);
                }
                jM74052r = jM74032h1;
                j7 = this.f77564j.f73663f.f73741c;
                if (j7 != C16907C.TIME_UNSET) {
                    jM74052r = Util.m74052r(j7, jM74052r, jM74032h2);
                } else {
                    serviceDescriptionElement = this.f77556L.f77686j;
                    if (serviceDescriptionElement != null) {
                        j8 = serviceDescriptionElement.f77758b;
                        if (j8 != C16907C.TIME_UNSET) {
                            jM74052r = Util.m74052r(j8, jM74052r, jM74032h2);
                        }
                    }
                }
                if (jM74052r > j5) {
                    j5 = jM74052r;
                }
                jM74052r2 = this.f77553I.f73740b;
                if (jM74052r2 == C16907C.TIME_UNSET) {
                    dashManifest = this.f77556L;
                    serviceDescriptionElement5 = dashManifest.f77686j;
                    if (serviceDescriptionElement5 != null) {
                        j9 = serviceDescriptionElement5.f77757a;
                        if (j9 != C16907C.TIME_UNSET) {
                            jM74052r2 = j9;
                        } else {
                            jM74052r2 = dashManifest.f77683g;
                            if (jM74052r2 == C16907C.TIME_UNSET) {
                                jM74052r2 = this.f77573s;
                            }
                        }
                    } else {
                        jM74052r2 = dashManifest.f77683g;
                        if (jM74052r2 == C16907C.TIME_UNSET) {
                            jM74052r2 = this.f77573s;
                        }
                    }
                }
                if (jM74052r2 < jM74052r) {
                    jM74052r2 = jM74052r;
                }
                if (jM74052r2 > j5) {
                    jM74052r2 = Util.m74052r(Util.m74032h1(j3 - Math.min(this.f77574t, j4 / 2)), jM74052r, j5);
                }
                MediaItem.LiveConfiguration liveConfiguration = this.f77564j.f73663f;
                f3 = liveConfiguration.f73743f;
                if (f3 == -3.4028235E38f) {
                    serviceDescriptionElement4 = this.f77556L.f77686j;
                    if (serviceDescriptionElement4 != null) {
                        f3 = serviceDescriptionElement4.f77760d;
                    } else {
                        f3 = -3.4028235E38f;
                    }
                }
                f4 = liveConfiguration.f73744g;
                if (f4 == -3.4028235E38f) {
                    serviceDescriptionElement3 = this.f77556L.f77686j;
                    if (serviceDescriptionElement3 != null) {
                        f4 = serviceDescriptionElement3.f77761e;
                    } else {
                        f4 = -3.4028235E38f;
                    }
                }
                if (f3 == -3.4028235E38f && f4 == -3.4028235E38f && ((serviceDescriptionElement2 = this.f77556L.f77686j) == null || serviceDescriptionElement2.f77757a == C16907C.TIME_UNSET)) {
                    f3 = 1.0f;
                    f4 = 1.0f;
                }
                this.f77553I = new MediaItem.LiveConfiguration.Builder().m67715k(jM74052r2).m67713i(jM74052r).m67711g(j5).m67714j(f3).m67712h(f4).m67710f();
            }
            j5 = jM74032h2;
            jM74032h1 = Util.m74032h1(j3 - j4);
            if (jM74032h1 < 0) {
                jM74032h1 = 0;
            }
            j6 = this.f77556L.f77679c;
            if (j6 != C16907C.TIME_UNSET) {
                jM74032h1 = Math.min(jM74032h1 + j6, jM74032h2);
            }
            jM74052r = jM74032h1;
            j7 = this.f77564j.f73663f.f73741c;
            if (j7 != C16907C.TIME_UNSET) {
                jM74052r = Util.m74052r(j7, jM74052r, jM74032h2);
            } else {
                serviceDescriptionElement = this.f77556L.f77686j;
                if (serviceDescriptionElement != null) {
                    j8 = serviceDescriptionElement.f77758b;
                    if (j8 != C16907C.TIME_UNSET) {
                        jM74052r = Util.m74052r(j8, jM74052r, jM74032h2);
                    }
                }
            }
            if (jM74052r > j5) {
                j5 = jM74052r;
            }
            jM74052r2 = this.f77553I.f73740b;
            if (jM74052r2 == C16907C.TIME_UNSET) {
                dashManifest = this.f77556L;
                serviceDescriptionElement5 = dashManifest.f77686j;
                if (serviceDescriptionElement5 != null) {
                    j9 = serviceDescriptionElement5.f77757a;
                    if (j9 != C16907C.TIME_UNSET) {
                        jM74052r2 = j9;
                    } else {
                        jM74052r2 = dashManifest.f77683g;
                        if (jM74052r2 == C16907C.TIME_UNSET) {
                            jM74052r2 = this.f77573s;
                        }
                    }
                } else {
                    jM74052r2 = dashManifest.f77683g;
                    if (jM74052r2 == C16907C.TIME_UNSET) {
                        jM74052r2 = this.f77573s;
                    }
                }
            }
            if (jM74052r2 < jM74052r) {
                jM74052r2 = jM74052r;
            }
            if (jM74052r2 > j5) {
                jM74052r2 = Util.m74052r(Util.m74032h1(j3 - Math.min(this.f77574t, j4 / 2)), jM74052r, j5);
            }
            MediaItem.LiveConfiguration liveConfiguration2 = this.f77564j.f73663f;
            f3 = liveConfiguration2.f73743f;
            if (f3 == -3.4028235E38f) {
                serviceDescriptionElement4 = this.f77556L.f77686j;
                if (serviceDescriptionElement4 != null) {
                    f3 = serviceDescriptionElement4.f77760d;
                } else {
                    f3 = -3.4028235E38f;
                }
            }
            f4 = liveConfiguration2.f73744g;
            if (f4 == -3.4028235E38f) {
                serviceDescriptionElement3 = this.f77556L.f77686j;
                if (serviceDescriptionElement3 != null) {
                    f4 = serviceDescriptionElement3.f77761e;
                } else {
                    f4 = -3.4028235E38f;
                }
            }
            if (f3 == -3.4028235E38f) {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            this.f77553I = new MediaItem.LiveConfiguration.Builder().m67715k(jM74052r2).m67713i(jM74052r).m67711g(j5).m67714j(f3).m67712h(f4).m67710f();
        }
        jMin = Math.min(jM74032h2, j10);
        j5 = jMin;
        jM74032h1 = Util.m74032h1(j3 - j4);
        if (jM74032h1 < 0) {
            jM74032h1 = 0;
        }
        j6 = this.f77556L.f77679c;
        if (j6 != C16907C.TIME_UNSET) {
            jM74032h1 = Math.min(jM74032h1 + j6, jM74032h2);
        }
        jM74052r = jM74032h1;
        j7 = this.f77564j.f73663f.f73741c;
        if (j7 != C16907C.TIME_UNSET) {
            jM74052r = Util.m74052r(j7, jM74052r, jM74032h2);
        } else {
            serviceDescriptionElement = this.f77556L.f77686j;
            if (serviceDescriptionElement != null) {
                j8 = serviceDescriptionElement.f77758b;
                if (j8 != C16907C.TIME_UNSET) {
                    jM74052r = Util.m74052r(j8, jM74052r, jM74032h2);
                }
            }
        }
        if (jM74052r > j5) {
            j5 = jM74052r;
        }
        jM74052r2 = this.f77553I.f73740b;
        if (jM74052r2 == C16907C.TIME_UNSET) {
            dashManifest = this.f77556L;
            serviceDescriptionElement5 = dashManifest.f77686j;
            if (serviceDescriptionElement5 != null) {
                j9 = serviceDescriptionElement5.f77757a;
                if (j9 != C16907C.TIME_UNSET) {
                    jM74052r2 = j9;
                } else {
                    jM74052r2 = dashManifest.f77683g;
                    if (jM74052r2 == C16907C.TIME_UNSET) {
                        jM74052r2 = this.f77573s;
                    }
                }
            } else {
                jM74052r2 = dashManifest.f77683g;
                if (jM74052r2 == C16907C.TIME_UNSET) {
                    jM74052r2 = this.f77573s;
                }
            }
        }
        if (jM74052r2 < jM74052r) {
            jM74052r2 = jM74052r;
        }
        if (jM74052r2 > j5) {
            jM74052r2 = Util.m74052r(Util.m74032h1(j3 - Math.min(this.f77574t, j4 / 2)), jM74052r, j5);
        }
        MediaItem.LiveConfiguration liveConfiguration3 = this.f77564j.f73663f;
        f3 = liveConfiguration3.f73743f;
        if (f3 == -3.4028235E38f) {
            serviceDescriptionElement4 = this.f77556L.f77686j;
            if (serviceDescriptionElement4 != null) {
                f3 = serviceDescriptionElement4.f77760d;
            } else {
                f3 = -3.4028235E38f;
            }
        }
        f4 = liveConfiguration3.f73744g;
        if (f4 == -3.4028235E38f) {
            serviceDescriptionElement3 = this.f77556L.f77686j;
            if (serviceDescriptionElement3 != null) {
                f4 = serviceDescriptionElement3.f77761e;
            } else {
                f4 = -3.4028235E38f;
            }
        }
        if (f3 == -3.4028235E38f) {
            f3 = 1.0f;
            f4 = 1.0f;
        }
        this.f77553I = new MediaItem.LiveConfiguration.Builder().m67715k(jM74052r2).m67713i(jM74052r).m67711g(j5).m67714j(f3).m67712h(f4).m67710f();
    }

    /* JADX INFO: renamed from: o0 */
    private static long m71289o0(Period period, long j3, long j4) {
        long jM73960B0 = Util.m73960B0(period.f77713b);
        boolean zM71293s0 = m71293s0(period);
        long jMin = Long.MAX_VALUE;
        for (int i3 = 0; i3 < period.f77714c.size(); i3++) {
            AdaptationSet adaptationSet = (AdaptationSet) period.f77714c.get(i3);
            List list = adaptationSet.f77669c;
            int i4 = adaptationSet.f77668b;
            boolean z2 = (i4 == 1 || i4 == 2) ? false : true;
            if ((!zM71293s0 || !z2) && !list.isEmpty()) {
                DashSegmentIndex dashSegmentIndexMo71475k = ((Representation) list.get(0)).mo71475k();
                if (dashSegmentIndexMo71475k == null) {
                    return jM73960B0 + j3;
                }
                long jMo71331i = dashSegmentIndexMo71475k.mo71331i(j3, j4);
                if (jMo71331i == 0) {
                    return jM73960B0;
                }
                long jMo71324b = (dashSegmentIndexMo71475k.mo71324b(j3, j4) + jMo71331i) - 1;
                jMin = Math.min(jMin, dashSegmentIndexMo71475k.mo71323a(jMo71324b, j3) + dashSegmentIndexMo71475k.getTimeUs(jMo71324b) + jM73960B0);
            }
        }
        return jMin;
    }

    /* JADX INFO: renamed from: p0 */
    private static long m71290p0(Period period, long j3, long j4) {
        long jM73960B0 = Util.m73960B0(period.f77713b);
        boolean zM71293s0 = m71293s0(period);
        long jMax = jM73960B0;
        for (int i3 = 0; i3 < period.f77714c.size(); i3++) {
            AdaptationSet adaptationSet = (AdaptationSet) period.f77714c.get(i3);
            List list = adaptationSet.f77669c;
            int i4 = adaptationSet.f77668b;
            boolean z2 = (i4 == 1 || i4 == 2) ? false : true;
            if ((!zM71293s0 || !z2) && !list.isEmpty()) {
                DashSegmentIndex dashSegmentIndexMo71475k = ((Representation) list.get(0)).mo71475k();
                if (dashSegmentIndexMo71475k == null || dashSegmentIndexMo71475k.mo71331i(j3, j4) == 0) {
                    return jM73960B0;
                }
                jMax = Math.max(jMax, dashSegmentIndexMo71475k.getTimeUs(dashSegmentIndexMo71475k.mo71324b(j3, j4)) + jM73960B0);
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: q0 */
    private static long m71291q0(DashManifest dashManifest, long j3) {
        DashSegmentIndex dashSegmentIndexMo71475k;
        int iM71391d = dashManifest.m71391d() - 1;
        Period periodM71390c = dashManifest.m71390c(iM71391d);
        long jM73960B0 = Util.m73960B0(periodM71390c.f77713b);
        long jM71393f = dashManifest.m71393f(iM71391d);
        long jM73960B1 = Util.m73960B0(j3);
        long jM73960B2 = Util.m73960B0(dashManifest.f77677a);
        long jM73960B3 = Util.m73960B0(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        for (int i3 = 0; i3 < periodM71390c.f77714c.size(); i3++) {
            List list = ((AdaptationSet) periodM71390c.f77714c.get(i3)).f77669c;
            if (!list.isEmpty() && (dashSegmentIndexMo71475k = ((Representation) list.get(0)).mo71475k()) != null) {
                long jMo71325c = ((jM73960B2 + jM73960B0) + dashSegmentIndexMo71475k.mo71325c(jM71393f, jM73960B1)) - jM73960B1;
                if (jMo71325c < jM73960B3 - 100000 || (jMo71325c > jM73960B3 && jMo71325c < jM73960B3 + 100000)) {
                    jM73960B3 = jMo71325c;
                }
            }
        }
        return LongMath.m81584a(jM73960B3, 1000L, RoundingMode.CEILING);
    }

    /* JADX INFO: renamed from: r0 */
    private long m71292r0() {
        return Math.min((this.f77561Q - 1) * 1000, 5000);
    }

    /* JADX INFO: renamed from: s0 */
    private static boolean m71293s0(Period period) {
        for (int i3 = 0; i3 < period.f77714c.size(); i3++) {
            int i4 = ((AdaptationSet) period.f77714c.get(i3)).f77668b;
            if (i4 == 1 || i4 == 2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t0 */
    private static boolean m71294t0(Period period) {
        for (int i3 = 0; i3 < period.f77714c.size(); i3++) {
            DashSegmentIndex dashSegmentIndexMo71475k = ((Representation) ((AdaptationSet) period.f77714c.get(i3)).f77669c.get(0)).mo71475k();
            if (dashSegmentIndexMo71475k == null || dashSegmentIndexMo71475k.mo71330h()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public /* synthetic */ void m71295u0() {
        m71275F0(false);
    }

    /* JADX INFO: renamed from: v0 */
    private void m71296v0() {
        SntpClient.m73910j(this.f77549E, new SntpClient.InitializationCallback() { // from class: com.google.android.exoplayer2.source.dash.DashMediaSource.1
            @Override // com.google.android.exoplayer2.util.SntpClient.InitializationCallback
            /* JADX INFO: renamed from: a */
            public void mo71304a(IOException iOException) {
                DashMediaSource.this.m71273D0(iOException);
            }

            @Override // com.google.android.exoplayer2.util.SntpClient.InitializationCallback
            /* JADX INFO: renamed from: b */
            public void mo71305b() {
                DashMediaSource.this.m71274E0(SntpClient.m73908h());
            }
        });
    }

    /* JADX INFO: renamed from: A0 */
    Loader.LoadErrorAction m71297A0(ParsingLoadable parsingLoadable, long j3, long j4, IOException iOException, int i3) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, parsingLoadable.m73384d(), parsingLoadable.m73382b(), j3, j4, parsingLoadable.m73381a());
        long jMo73342c = this.f77571q.mo73342c(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(parsingLoadable.f80170c), iOException, i3));
        Loader.LoadErrorAction loadErrorActionM73362g = jMo73342c == C16907C.TIME_UNSET ? Loader.f80151g : Loader.m73362g(false, jMo73342c);
        boolean zM73373c = loadErrorActionM73362g.m73373c();
        this.f77575u.m70837w(loadEventInfo, parsingLoadable.f80170c, iOException, !zM73373c);
        if (!zM73373c) {
            this.f77571q.mo73340a(parsingLoadable.f80168a);
        }
        return loadErrorActionM73362g;
    }

    /* JADX INFO: renamed from: B0 */
    void m71298B0(ParsingLoadable parsingLoadable, long j3, long j4) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, parsingLoadable.m73384d(), parsingLoadable.m73382b(), j3, j4, parsingLoadable.m73381a());
        this.f77571q.mo73340a(parsingLoadable.f80168a);
        this.f77575u.m70833s(loadEventInfo, parsingLoadable.f80170c);
        m71274E0(((Long) parsingLoadable.m73383c()).longValue() - j3);
    }

    /* JADX INFO: renamed from: C0 */
    Loader.LoadErrorAction m71299C0(ParsingLoadable parsingLoadable, long j3, long j4, IOException iOException) {
        this.f77575u.m70837w(new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, parsingLoadable.m73384d(), parsingLoadable.m73382b(), j3, j4, parsingLoadable.m73381a()), parsingLoadable.f80170c, iOException, true);
        this.f77571q.mo73340a(parsingLoadable.f80168a);
        m71273D0(iOException);
        return Loader.f80150f;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: E */
    public MediaPeriod mo70684E(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j3) {
        int iIntValue = ((Integer) mediaPeriodId.f77055a).intValue() - this.f77563S;
        MediaSourceEventListener.EventDispatcher eventDispatcherM70656a0 = m70656a0(mediaPeriodId);
        DashMediaPeriod dashMediaPeriod = new DashMediaPeriod(iIntValue + this.f77563S, this.f77556L, this.f77572r, iIntValue, this.f77567m, this.f77550F, this.f77569o, this.f77570p, m70654Y(mediaPeriodId), this.f77571q, eventDispatcherM70656a0, this.f77560P, this.f77547C, allocator, this.f77568n, this.f77546B, m70659d0());
        this.f77579y.put(dashMediaPeriod.f77514b, dashMediaPeriod);
        return dashMediaPeriod;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* JADX INFO: renamed from: N */
    public void mo70685N(MediaPeriod mediaPeriod) {
        DashMediaPeriod dashMediaPeriod = (DashMediaPeriod) mediaPeriod;
        dashMediaPeriod.m71268x();
        this.f77579y.remove(dashMediaPeriod.f77514b);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: f0 */
    protected void mo70661f0(TransferListener transferListener) {
        this.f77550F = transferListener;
        this.f77570p.mo69158d(Looper.myLooper(), m70659d0());
        this.f77570p.prepare();
        if (this.f77565k) {
            m71275F0(false);
            return;
        }
        this.f77548D = this.f77566l.createDataSource();
        this.f77549E = new Loader("DashMediaSource");
        this.f77552H = Util.m74062w();
        m71281L0();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaItem getMediaItem() {
        return this.f77564j;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    /* JADX INFO: renamed from: h0 */
    protected void mo70663h0() {
        this.f77557M = false;
        this.f77548D = null;
        Loader loader = this.f77549E;
        if (loader != null) {
            loader.m73368k();
            this.f77549E = null;
        }
        this.f77558N = 0L;
        this.f77559O = 0L;
        this.f77556L = this.f77565k ? this.f77556L : null;
        this.f77554J = this.f77555K;
        this.f77551G = null;
        Handler handler = this.f77552H;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f77552H = null;
        }
        this.f77560P = C16907C.TIME_UNSET;
        this.f77561Q = 0;
        this.f77562R = C16907C.TIME_UNSET;
        this.f77579y.clear();
        this.f77572r.m71243i();
        this.f77570p.release();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() {
        this.f77547C.maybeThrowError();
    }

    /* JADX INFO: renamed from: w0 */
    void m71300w0(long j3) {
        long j4 = this.f77562R;
        if (j4 == C16907C.TIME_UNSET || j4 < j3) {
            this.f77562R = j3;
        }
    }

    /* JADX INFO: renamed from: x0 */
    void m71301x0() {
        this.f77552H.removeCallbacks(this.f77545A);
        m71281L0();
    }

    /* JADX INFO: renamed from: y0 */
    void m71302y0(ParsingLoadable parsingLoadable, long j3, long j4) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, parsingLoadable.m73384d(), parsingLoadable.m73382b(), j3, j4, parsingLoadable.m73381a());
        this.f77571q.mo73340a(parsingLoadable.f80168a);
        this.f77575u.m70830p(loadEventInfo, parsingLoadable.f80170c);
    }

    /* JADX INFO: renamed from: z0 */
    void m71303z0(ParsingLoadable parsingLoadable, long j3, long j4) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, parsingLoadable.m73384d(), parsingLoadable.m73382b(), j3, j4, parsingLoadable.m73381a());
        this.f77571q.mo73340a(parsingLoadable.f80168a);
        this.f77575u.m70833s(loadEventInfo, parsingLoadable.f80170c);
        DashManifest dashManifest = (DashManifest) parsingLoadable.m73383c();
        DashManifest dashManifest2 = this.f77556L;
        int iM71391d = dashManifest2 == null ? 0 : dashManifest2.m71391d();
        long j5 = dashManifest.m71390c(0).f77713b;
        int i3 = 0;
        while (i3 < iM71391d && this.f77556L.m71390c(i3).f77713b < j5) {
            i3++;
        }
        if (dashManifest.f77680d) {
            if (iM71391d - i3 > dashManifest.m71391d()) {
                Log.m73742i("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j6 = this.f77562R;
                if (j6 == C16907C.TIME_UNSET || dashManifest.f77684h * 1000 > j6) {
                    this.f77561Q = 0;
                } else {
                    Log.m73742i("DashMediaSource", "Loaded stale dynamic manifest: " + dashManifest.f77684h + ", " + this.f77562R);
                }
            }
            int i4 = this.f77561Q;
            this.f77561Q = i4 + 1;
            if (i4 < this.f77571q.mo73341b(parsingLoadable.f80170c)) {
                m71279J0(m71292r0());
                return;
            } else {
                this.f77551G = new DashManifestStaleException();
                return;
            }
        }
        this.f77556L = dashManifest;
        this.f77557M = dashManifest.f77680d & this.f77557M;
        this.f77558N = j3 - j4;
        this.f77559O = j3;
        synchronized (this.f77578x) {
            try {
                if (parsingLoadable.f80169b.f80035a == this.f77554J) {
                    Uri uriM73384d = this.f77556L.f77687k;
                    if (uriM73384d == null) {
                        uriM73384d = parsingLoadable.m73384d();
                    }
                    this.f77554J = uriM73384d;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iM71391d != 0) {
            this.f77563S += i3;
            m71275F0(true);
            return;
        }
        DashManifest dashManifest3 = this.f77556L;
        if (!dashManifest3.f77680d) {
            m71275F0(true);
            return;
        }
        UtcTimingElement utcTimingElement = dashManifest3.f77685i;
        if (utcTimingElement != null) {
            m71276G0(utcTimingElement);
        } else {
            m71296v0();
        }
    }
}
