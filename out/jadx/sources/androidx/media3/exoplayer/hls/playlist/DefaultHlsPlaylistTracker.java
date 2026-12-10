package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.exoplayer.hls.HlsDataSourceFactory;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import com.google.common.collect.Iterables;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public final class DefaultHlsPlaylistTracker implements HlsPlaylistTracker, Loader.Callback<ParsingLoadable<HlsPlaylist>> {

    /* JADX INFO: renamed from: r */
    public static final HlsPlaylistTracker.Factory f41923r = new HlsPlaylistTracker.Factory() { // from class: androidx.media3.exoplayer.hls.playlist.a
        @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.Factory
        /* JADX INFO: renamed from: a */
        public final HlsPlaylistTracker mo35366a(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory) {
            return new DefaultHlsPlaylistTracker(hlsDataSourceFactory, loadErrorHandlingPolicy, hlsPlaylistParserFactory);
        }
    };

    /* JADX INFO: renamed from: b */
    private final HlsDataSourceFactory f41924b;

    /* JADX INFO: renamed from: c */
    private final HlsPlaylistParserFactory f41925c;

    /* JADX INFO: renamed from: d */
    private final LoadErrorHandlingPolicy f41926d;

    /* JADX INFO: renamed from: f */
    private final HashMap f41927f;

    /* JADX INFO: renamed from: g */
    private final CopyOnWriteArrayList f41928g;

    /* JADX INFO: renamed from: h */
    private final double f41929h;

    /* JADX INFO: renamed from: i */
    private MediaSourceEventListener.EventDispatcher f41930i;

    /* JADX INFO: renamed from: j */
    private Loader f41931j;

    /* JADX INFO: renamed from: k */
    private Handler f41932k;

    /* JADX INFO: renamed from: l */
    private HlsPlaylistTracker.PrimaryPlaylistListener f41933l;

    /* JADX INFO: renamed from: m */
    private HlsMultivariantPlaylist f41934m;

    /* JADX INFO: renamed from: n */
    private Uri f41935n;

    /* JADX INFO: renamed from: o */
    private HlsMediaPlaylist f41936o;

    /* JADX INFO: renamed from: p */
    private boolean f41937p;

    /* JADX INFO: renamed from: q */
    private long f41938q;

    /* JADX INFO: loaded from: classes.dex */
    private class FirstPrimaryMediaPlaylistListener implements HlsPlaylistTracker.PlaylistEventListener {
        private FirstPrimaryMediaPlaylistListener() {
        }

        @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
        /* JADX INFO: renamed from: a */
        public void mo35128a() {
            DefaultHlsPlaylistTracker.this.f41928g.remove(this);
        }

        @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
        /* JADX INFO: renamed from: c */
        public boolean mo35130c(Uri uri, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, boolean z2) {
            MediaPlaylistBundle mediaPlaylistBundle;
            if (DefaultHlsPlaylistTracker.this.f41936o == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List list = ((HlsMultivariantPlaylist) Util.m32999i(DefaultHlsPlaylistTracker.this.f41934m)).f41997e;
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    MediaPlaylistBundle mediaPlaylistBundle2 = (MediaPlaylistBundle) DefaultHlsPlaylistTracker.this.f41927f.get(((HlsMultivariantPlaylist.Variant) list.get(i4)).f42010a);
                    if (mediaPlaylistBundle2 != null && jElapsedRealtime < mediaPlaylistBundle2.f41947j) {
                        i3++;
                    }
                }
                LoadErrorHandlingPolicy.FallbackSelection fallbackSelectionMo36771c = DefaultHlsPlaylistTracker.this.f41926d.mo36771c(new LoadErrorHandlingPolicy.FallbackOptions(1, 0, DefaultHlsPlaylistTracker.this.f41934m.f41997e.size(), i3), loadErrorInfo);
                if (fallbackSelectionMo36771c != null && fallbackSelectionMo36771c.f43477a == 2 && (mediaPlaylistBundle = (MediaPlaylistBundle) DefaultHlsPlaylistTracker.this.f41927f.get(uri)) != null) {
                    mediaPlaylistBundle.m35307h(fallbackSelectionMo36771c.f43478b);
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes8.dex */
    final class MediaPlaylistBundle implements Loader.Callback<ParsingLoadable<HlsPlaylist>> {

        /* JADX INFO: renamed from: b */
        private final Uri f41940b;

        /* JADX INFO: renamed from: c */
        private final Loader f41941c = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* JADX INFO: renamed from: d */
        private final DataSource f41942d;

        /* JADX INFO: renamed from: f */
        private HlsMediaPlaylist f41943f;

        /* JADX INFO: renamed from: g */
        private long f41944g;

        /* JADX INFO: renamed from: h */
        private long f41945h;

        /* JADX INFO: renamed from: i */
        private long f41946i;

        /* JADX INFO: renamed from: j */
        private long f41947j;

        /* JADX INFO: renamed from: k */
        private boolean f41948k;

        /* JADX INFO: renamed from: l */
        private IOException f41949l;

        public MediaPlaylistBundle(Uri uri) {
            this.f41940b = uri;
            this.f41942d = DefaultHlsPlaylistTracker.this.f41924b.mo35058a(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public boolean m35307h(long j3) {
            this.f41947j = SystemClock.elapsedRealtime() + j3;
            return this.f41940b.equals(DefaultHlsPlaylistTracker.this.f41935n) && !DefaultHlsPlaylistTracker.this.m35270L();
        }

        /* JADX INFO: renamed from: i */
        private Uri m35308i() {
            HlsMediaPlaylist hlsMediaPlaylist = this.f41943f;
            if (hlsMediaPlaylist != null) {
                HlsMediaPlaylist.ServerControl serverControl = hlsMediaPlaylist.f41971v;
                if (serverControl.f41990a != C16907C.TIME_UNSET || serverControl.f41994e) {
                    Uri.Builder builderBuildUpon = this.f41940b.buildUpon();
                    HlsMediaPlaylist hlsMediaPlaylist2 = this.f41943f;
                    if (hlsMediaPlaylist2.f41971v.f41994e) {
                        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(hlsMediaPlaylist2.f41960k + ((long) hlsMediaPlaylist2.f41967r.size())));
                        HlsMediaPlaylist hlsMediaPlaylist3 = this.f41943f;
                        if (hlsMediaPlaylist3.f41963n != C16907C.TIME_UNSET) {
                            List list = hlsMediaPlaylist3.f41968s;
                            int size = list.size();
                            if (!list.isEmpty() && ((HlsMediaPlaylist.Part) Iterables.m80393i(list)).f41973o) {
                                size--;
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    HlsMediaPlaylist.ServerControl serverControl2 = this.f41943f.f41971v;
                    if (serverControl2.f41990a != C16907C.TIME_UNSET) {
                        builderBuildUpon.appendQueryParameter("_HLS_skip", serverControl2.f41991b ? "v2" : "YES");
                    }
                    return builderBuildUpon.build();
                }
            }
            return this.f41940b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public /* synthetic */ void m35309n(Uri uri) {
            this.f41948k = false;
            m35310q(uri);
        }

        /* JADX INFO: renamed from: q */
        private void m35310q(Uri uri) {
            ParsingLoadable parsingLoadable = new ParsingLoadable(this.f41942d, uri, 4, DefaultHlsPlaylistTracker.this.f41925c.mo35258b(DefaultHlsPlaylistTracker.this.f41934m, this.f41943f));
            DefaultHlsPlaylistTracker.this.f41930i.m36038y(new LoadEventInfo(parsingLoadable.f43503a, parsingLoadable.f43504b, this.f41941c.m36788n(parsingLoadable, this, DefaultHlsPlaylistTracker.this.f41926d.mo36770b(parsingLoadable.f43505c))), parsingLoadable.f43505c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public void m35311r(final Uri uri) {
            this.f41947j = 0L;
            if (this.f41948k || this.f41941c.m36783i() || this.f41941c.m36782h()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= this.f41946i) {
                m35310q(uri);
            } else {
                this.f41948k = true;
                DefaultHlsPlaylistTracker.this.f41932k.postDelayed(new Runnable() { // from class: androidx.media3.exoplayer.hls.playlist.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f42078b.m35309n(uri);
                    }
                }, this.f41946i - jElapsedRealtime);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: w */
        public void m35312w(HlsMediaPlaylist hlsMediaPlaylist, LoadEventInfo loadEventInfo) {
            boolean z2;
            long j3;
            HlsMediaPlaylist hlsMediaPlaylist2 = this.f41943f;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f41944g = jElapsedRealtime;
            HlsMediaPlaylist hlsMediaPlaylistM35265G = DefaultHlsPlaylistTracker.this.m35265G(hlsMediaPlaylist2, hlsMediaPlaylist);
            this.f41943f = hlsMediaPlaylistM35265G;
            IOException playlistStuckException = null;
            if (hlsMediaPlaylistM35265G != hlsMediaPlaylist2) {
                this.f41949l = null;
                this.f41945h = jElapsedRealtime;
                DefaultHlsPlaylistTracker.this.m35273R(this.f41940b, hlsMediaPlaylistM35265G);
            } else if (!hlsMediaPlaylistM35265G.f41964o) {
                long size = hlsMediaPlaylist.f41960k + ((long) hlsMediaPlaylist.f41967r.size());
                HlsMediaPlaylist hlsMediaPlaylist3 = this.f41943f;
                if (size < hlsMediaPlaylist3.f41960k) {
                    playlistStuckException = new HlsPlaylistTracker.PlaylistResetException(this.f41940b);
                    z2 = true;
                } else {
                    double d3 = jElapsedRealtime - this.f41945h;
                    double dM33016n1 = Util.m33016n1(hlsMediaPlaylist3.f41962m) * DefaultHlsPlaylistTracker.this.f41929h;
                    z2 = false;
                    if (d3 > dM33016n1) {
                        playlistStuckException = new HlsPlaylistTracker.PlaylistStuckException(this.f41940b);
                    }
                }
                if (playlistStuckException != null) {
                    this.f41949l = playlistStuckException;
                    DefaultHlsPlaylistTracker.this.m35272N(this.f41940b, new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(4), playlistStuckException, 1), z2);
                }
            }
            HlsMediaPlaylist hlsMediaPlaylist4 = this.f41943f;
            if (hlsMediaPlaylist4.f41971v.f41994e) {
                j3 = 0;
            } else {
                j3 = hlsMediaPlaylist4 != hlsMediaPlaylist2 ? hlsMediaPlaylist4.f41962m : hlsMediaPlaylist4.f41962m / 2;
            }
            this.f41946i = (jElapsedRealtime + Util.m33016n1(j3)) - loadEventInfo.f42611f;
            if ((this.f41943f.f41963n != C16907C.TIME_UNSET || this.f41940b.equals(DefaultHlsPlaylistTracker.this.f41935n)) && !this.f41943f.f41964o) {
                m35311r(m35308i());
            }
        }

        /* JADX INFO: renamed from: k */
        public HlsMediaPlaylist m35313k() {
            return this.f41943f;
        }

        /* JADX INFO: renamed from: l */
        public boolean m35314l() {
            int i3;
            if (this.f41943f == null) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jMax = Math.max(30000L, Util.m33016n1(this.f41943f.f41970u));
            HlsMediaPlaylist hlsMediaPlaylist = this.f41943f;
            return hlsMediaPlaylist.f41964o || (i3 = hlsMediaPlaylist.f41953d) == 2 || i3 == 1 || this.f41944g + jMax > jElapsedRealtime;
        }

        /* JADX INFO: renamed from: p */
        public void m35315p() {
            m35311r(this.f41940b);
        }

        /* JADX INFO: renamed from: s */
        public void m35316s() throws IOException {
            this.f41941c.m36784j();
            IOException iOException = this.f41949l;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void mo35214m(ParsingLoadable parsingLoadable, long j3, long j4, boolean z2) {
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f43503a, parsingLoadable.f43504b, parsingLoadable.m36802d(), parsingLoadable.m36800b(), j3, j4, parsingLoadable.m36799a());
            DefaultHlsPlaylistTracker.this.f41926d.mo36769a(parsingLoadable.f43503a);
            DefaultHlsPlaylistTracker.this.f41930i.m36029p(loadEventInfo, 4);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void mo35215o(ParsingLoadable parsingLoadable, long j3, long j4) {
            HlsPlaylist hlsPlaylist = (HlsPlaylist) parsingLoadable.m36801c();
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f43503a, parsingLoadable.f43504b, parsingLoadable.m36802d(), parsingLoadable.m36800b(), j3, j4, parsingLoadable.m36799a());
            if (hlsPlaylist instanceof HlsMediaPlaylist) {
                m35312w((HlsMediaPlaylist) hlsPlaylist, loadEventInfo);
                DefaultHlsPlaylistTracker.this.f41930i.m36032s(loadEventInfo, 4);
            } else {
                this.f41949l = ParserException.m32135c("Loaded playlist has unexpected type.", null);
                DefaultHlsPlaylistTracker.this.f41930i.m36036w(loadEventInfo, 4, this.f41949l, true);
            }
            DefaultHlsPlaylistTracker.this.f41926d.mo36769a(parsingLoadable.f43503a);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Loader.LoadErrorAction mo35212j(ParsingLoadable parsingLoadable, long j3, long j4, IOException iOException, int i3) {
            Loader.LoadErrorAction loadErrorActionM36779g;
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f43503a, parsingLoadable.f43504b, parsingLoadable.m36802d(), parsingLoadable.m36800b(), j3, j4, parsingLoadable.m36799a());
            boolean z2 = iOException instanceof HlsPlaylistParser.DeltaUpdateException;
            if ((parsingLoadable.m36802d().getQueryParameter("_HLS_msn") != null) || z2) {
                int i4 = iOException instanceof HttpDataSource.InvalidResponseCodeException ? ((HttpDataSource.InvalidResponseCodeException) iOException).f40145f : Integer.MAX_VALUE;
                if (z2 || i4 == 400 || i4 == 503) {
                    this.f41946i = SystemClock.elapsedRealtime();
                    m35315p();
                    ((MediaSourceEventListener.EventDispatcher) Util.m32999i(DefaultHlsPlaylistTracker.this.f41930i)).m36036w(loadEventInfo, parsingLoadable.f43505c, iOException, true);
                    return Loader.f43485f;
                }
            }
            LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo = new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(parsingLoadable.f43505c), iOException, i3);
            if (DefaultHlsPlaylistTracker.this.m35272N(this.f41940b, loadErrorInfo, false)) {
                long jMo36772d = DefaultHlsPlaylistTracker.this.f41926d.mo36772d(loadErrorInfo);
                loadErrorActionM36779g = jMo36772d != C16907C.TIME_UNSET ? Loader.m36779g(false, jMo36772d) : Loader.f43486g;
            } else {
                loadErrorActionM36779g = Loader.f43485f;
            }
            boolean zM36791c = loadErrorActionM36779g.m36791c();
            DefaultHlsPlaylistTracker.this.f41930i.m36036w(loadEventInfo, parsingLoadable.f43505c, iOException, !zM36791c);
            if (!zM36791c) {
                DefaultHlsPlaylistTracker.this.f41926d.mo36769a(parsingLoadable.f43503a);
            }
            return loadErrorActionM36779g;
        }

        /* JADX INFO: renamed from: x */
        public void m35320x() {
            this.f41941c.m36786l();
        }
    }

    public DefaultHlsPlaylistTracker(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory) {
        this(hlsDataSourceFactory, loadErrorHandlingPolicy, hlsPlaylistParserFactory, 3.5d);
    }

    public DefaultHlsPlaylistTracker(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory, double d3) {
        this.f41924b = hlsDataSourceFactory;
        this.f41925c = hlsPlaylistParserFactory;
        this.f41926d = loadErrorHandlingPolicy;
        this.f41929h = d3;
        this.f41928g = new CopyOnWriteArrayList();
        this.f41927f = new HashMap();
        this.f41938q = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: E */
    private void m35263E(List list) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Uri uri = (Uri) list.get(i3);
            this.f41927f.put(uri, new MediaPlaylistBundle(uri));
        }
    }

    /* JADX INFO: renamed from: F */
    private static HlsMediaPlaylist.Segment m35264F(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        int i3 = (int) (hlsMediaPlaylist2.f41960k - hlsMediaPlaylist.f41960k);
        List list = hlsMediaPlaylist.f41967r;
        if (i3 < list.size()) {
            return (HlsMediaPlaylist.Segment) list.get(i3);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public HlsMediaPlaylist m35265G(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (hlsMediaPlaylist2.m35325e(hlsMediaPlaylist)) {
            return hlsMediaPlaylist2.m35322b(m35267I(hlsMediaPlaylist, hlsMediaPlaylist2), m35266H(hlsMediaPlaylist, hlsMediaPlaylist2));
        }
        return hlsMediaPlaylist2.f41964o ? hlsMediaPlaylist.m35323c() : hlsMediaPlaylist;
    }

    /* JADX INFO: renamed from: H */
    private int m35266H(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        HlsMediaPlaylist.Segment segmentM35264F;
        if (hlsMediaPlaylist2.f41958i) {
            return hlsMediaPlaylist2.f41959j;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.f41936o;
        int i3 = hlsMediaPlaylist3 != null ? hlsMediaPlaylist3.f41959j : 0;
        return (hlsMediaPlaylist == null || (segmentM35264F = m35264F(hlsMediaPlaylist, hlsMediaPlaylist2)) == null) ? i3 : (hlsMediaPlaylist.f41959j + segmentM35264F.f41982f) - ((HlsMediaPlaylist.Segment) hlsMediaPlaylist2.f41967r.get(0)).f41982f;
    }

    /* JADX INFO: renamed from: I */
    private long m35267I(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (hlsMediaPlaylist2.f41965p) {
            return hlsMediaPlaylist2.f41957h;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.f41936o;
        long j3 = hlsMediaPlaylist3 != null ? hlsMediaPlaylist3.f41957h : 0L;
        if (hlsMediaPlaylist == null) {
            return j3;
        }
        int size = hlsMediaPlaylist.f41967r.size();
        HlsMediaPlaylist.Segment segmentM35264F = m35264F(hlsMediaPlaylist, hlsMediaPlaylist2);
        if (segmentM35264F != null) {
            return hlsMediaPlaylist.f41957h + segmentM35264F.f41983g;
        }
        return ((long) size) == hlsMediaPlaylist2.f41960k - hlsMediaPlaylist.f41960k ? hlsMediaPlaylist.m35324d() : j3;
    }

    /* JADX INFO: renamed from: J */
    private Uri m35268J(Uri uri) {
        HlsMediaPlaylist.RenditionReport renditionReport;
        HlsMediaPlaylist hlsMediaPlaylist = this.f41936o;
        if (hlsMediaPlaylist == null || !hlsMediaPlaylist.f41971v.f41994e || (renditionReport = (HlsMediaPlaylist.RenditionReport) hlsMediaPlaylist.f41969t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(renditionReport.f41975b));
        int i3 = renditionReport.f41976c;
        if (i3 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i3));
        }
        return builderBuildUpon.build();
    }

    /* JADX INFO: renamed from: K */
    private boolean m35269K(Uri uri) {
        List list = this.f41934m.f41997e;
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (uri.equals(((HlsMultivariantPlaylist.Variant) list.get(i3)).f42010a)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public boolean m35270L() {
        List list = this.f41934m.f41997e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i3 = 0; i3 < size; i3++) {
            MediaPlaylistBundle mediaPlaylistBundle = (MediaPlaylistBundle) Assertions.m32644e((MediaPlaylistBundle) this.f41927f.get(((HlsMultivariantPlaylist.Variant) list.get(i3)).f42010a));
            if (jElapsedRealtime > mediaPlaylistBundle.f41947j) {
                Uri uri = mediaPlaylistBundle.f41940b;
                this.f41935n = uri;
                mediaPlaylistBundle.m35311r(m35268J(uri));
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: M */
    private void m35271M(Uri uri) {
        if (uri.equals(this.f41935n) || !m35269K(uri)) {
            return;
        }
        HlsMediaPlaylist hlsMediaPlaylist = this.f41936o;
        if (hlsMediaPlaylist == null || !hlsMediaPlaylist.f41964o) {
            this.f41935n = uri;
            MediaPlaylistBundle mediaPlaylistBundle = (MediaPlaylistBundle) this.f41927f.get(uri);
            HlsMediaPlaylist hlsMediaPlaylist2 = mediaPlaylistBundle.f41943f;
            if (hlsMediaPlaylist2 == null || !hlsMediaPlaylist2.f41964o) {
                mediaPlaylistBundle.m35311r(m35268J(uri));
            } else {
                this.f41936o = hlsMediaPlaylist2;
                this.f41933l.mo35146J(hlsMediaPlaylist2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public boolean m35272N(Uri uri, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, boolean z2) {
        Iterator it = this.f41928g.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((HlsPlaylistTracker.PlaylistEventListener) it.next()).mo35130c(uri, loadErrorInfo, z2);
        }
        return z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public void m35273R(Uri uri, HlsMediaPlaylist hlsMediaPlaylist) {
        if (uri.equals(this.f41935n)) {
            if (this.f41936o == null) {
                this.f41937p = !hlsMediaPlaylist.f41964o;
                this.f41938q = hlsMediaPlaylist.f41957h;
            }
            this.f41936o = hlsMediaPlaylist;
            this.f41933l.mo35146J(hlsMediaPlaylist);
        }
        Iterator it = this.f41928g.iterator();
        while (it.hasNext()) {
            ((HlsPlaylistTracker.PlaylistEventListener) it.next()).mo35128a();
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void mo35214m(ParsingLoadable parsingLoadable, long j3, long j4, boolean z2) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f43503a, parsingLoadable.f43504b, parsingLoadable.m36802d(), parsingLoadable.m36800b(), j3, j4, parsingLoadable.m36799a());
        this.f41926d.mo36769a(parsingLoadable.f43503a);
        this.f41930i.m36029p(loadEventInfo, 4);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void mo35215o(ParsingLoadable parsingLoadable, long j3, long j4) {
        HlsPlaylist hlsPlaylist = (HlsPlaylist) parsingLoadable.m36801c();
        boolean z2 = hlsPlaylist instanceof HlsMediaPlaylist;
        HlsMultivariantPlaylist hlsMultivariantPlaylistM35331d = z2 ? HlsMultivariantPlaylist.m35331d(hlsPlaylist.f42016a) : (HlsMultivariantPlaylist) hlsPlaylist;
        this.f41934m = hlsMultivariantPlaylistM35331d;
        this.f41935n = ((HlsMultivariantPlaylist.Variant) hlsMultivariantPlaylistM35331d.f41997e.get(0)).f42010a;
        this.f41928g.add(new FirstPrimaryMediaPlaylistListener());
        m35263E(hlsMultivariantPlaylistM35331d.f41996d);
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f43503a, parsingLoadable.f43504b, parsingLoadable.m36802d(), parsingLoadable.m36800b(), j3, j4, parsingLoadable.m36799a());
        MediaPlaylistBundle mediaPlaylistBundle = (MediaPlaylistBundle) this.f41927f.get(this.f41935n);
        if (z2) {
            mediaPlaylistBundle.m35312w((HlsMediaPlaylist) hlsPlaylist, loadEventInfo);
        } else {
            mediaPlaylistBundle.m35315p();
        }
        this.f41926d.mo36769a(parsingLoadable.f43503a);
        this.f41930i.m36032s(loadEventInfo, 4);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction mo35212j(ParsingLoadable parsingLoadable, long j3, long j4, IOException iOException, int i3) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f43503a, parsingLoadable.f43504b, parsingLoadable.m36802d(), parsingLoadable.m36800b(), j3, j4, parsingLoadable.m36799a());
        long jMo36772d = this.f41926d.mo36772d(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(parsingLoadable.f43505c), iOException, i3));
        boolean z2 = jMo36772d == C16907C.TIME_UNSET;
        this.f41930i.m36036w(loadEventInfo, parsingLoadable.f43505c, iOException, z2);
        if (z2) {
            this.f41926d.mo36769a(parsingLoadable.f43503a);
        }
        return z2 ? Loader.f43486g : Loader.m36779g(false, jMo36772d);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: a */
    public long mo35288a() {
        return this.f41938q;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: b */
    public void mo35289b(Uri uri) throws IOException {
        ((MediaPlaylistBundle) this.f41927f.get(uri)).m35316s();
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: c */
    public HlsMultivariantPlaylist mo35290c() {
        return this.f41934m;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: d */
    public void mo35291d(Uri uri) {
        ((MediaPlaylistBundle) this.f41927f.get(uri)).m35315p();
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: e */
    public boolean mo35292e(Uri uri) {
        return ((MediaPlaylistBundle) this.f41927f.get(uri)).m35314l();
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: f */
    public boolean mo35293f() {
        return this.f41937p;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: g */
    public boolean mo35294g(Uri uri, long j3) {
        MediaPlaylistBundle mediaPlaylistBundle = (MediaPlaylistBundle) this.f41927f.get(uri);
        if (mediaPlaylistBundle != null) {
            return !mediaPlaylistBundle.m35307h(j3);
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: h */
    public void mo35295h() throws IOException {
        Loader loader = this.f41931j;
        if (loader != null) {
            loader.m36784j();
        }
        Uri uri = this.f41935n;
        if (uri != null) {
            mo35289b(uri);
        }
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: i */
    public HlsMediaPlaylist mo35296i(Uri uri, boolean z2) {
        HlsMediaPlaylist hlsMediaPlaylistM35313k = ((MediaPlaylistBundle) this.f41927f.get(uri)).m35313k();
        if (hlsMediaPlaylistM35313k != null && z2) {
            m35271M(uri);
        }
        return hlsMediaPlaylistM35313k;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: k */
    public void mo35297k(HlsPlaylistTracker.PlaylistEventListener playlistEventListener) {
        this.f41928g.remove(playlistEventListener);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: l */
    public void mo35298l(HlsPlaylistTracker.PlaylistEventListener playlistEventListener) {
        Assertions.m32644e(playlistEventListener);
        this.f41928g.add(playlistEventListener);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: n */
    public void mo35299n(Uri uri, MediaSourceEventListener.EventDispatcher eventDispatcher, HlsPlaylistTracker.PrimaryPlaylistListener primaryPlaylistListener) {
        this.f41932k = Util.m33032v();
        this.f41930i = eventDispatcher;
        this.f41933l = primaryPlaylistListener;
        ParsingLoadable parsingLoadable = new ParsingLoadable(this.f41924b.mo35058a(4), uri, 4, this.f41925c.mo35257a());
        Assertions.m32646g(this.f41931j == null);
        Loader loader = new Loader("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        this.f41931j = loader;
        eventDispatcher.m36038y(new LoadEventInfo(parsingLoadable.f43503a, parsingLoadable.f43504b, loader.m36788n(parsingLoadable, this, this.f41926d.mo36770b(parsingLoadable.f43505c))), parsingLoadable.f43505c);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public void stop() {
        this.f41935n = null;
        this.f41936o = null;
        this.f41934m = null;
        this.f41938q = C16907C.TIME_UNSET;
        this.f41931j.m36786l();
        this.f41931j = null;
        Iterator it = this.f41927f.values().iterator();
        while (it.hasNext()) {
            ((MediaPlaylistBundle) it.next()).m35320x();
        }
        this.f41932k.removeCallbacksAndMessages(null);
        this.f41932k = null;
        this.f41927f.clear();
    }
}
