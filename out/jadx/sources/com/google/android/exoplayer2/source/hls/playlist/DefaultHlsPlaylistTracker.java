package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.hls.HlsDataSourceFactory;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.Iterables;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class DefaultHlsPlaylistTracker implements HlsPlaylistTracker, Loader.Callback<ParsingLoadable<HlsPlaylist>> {

    /* JADX INFO: renamed from: r */
    public static final HlsPlaylistTracker.Factory f78021r = new HlsPlaylistTracker.Factory() { // from class: com.google.android.exoplayer2.source.hls.playlist.a
        @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.Factory
        /* JADX INFO: renamed from: a */
        public final HlsPlaylistTracker mo71771a(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory) {
            return new DefaultHlsPlaylistTracker(hlsDataSourceFactory, loadErrorHandlingPolicy, hlsPlaylistParserFactory);
        }
    };

    /* JADX INFO: renamed from: b */
    private final HlsDataSourceFactory f78022b;

    /* JADX INFO: renamed from: c */
    private final HlsPlaylistParserFactory f78023c;

    /* JADX INFO: renamed from: d */
    private final LoadErrorHandlingPolicy f78024d;

    /* JADX INFO: renamed from: f */
    private final HashMap f78025f;

    /* JADX INFO: renamed from: g */
    private final CopyOnWriteArrayList f78026g;

    /* JADX INFO: renamed from: h */
    private final double f78027h;

    /* JADX INFO: renamed from: i */
    private MediaSourceEventListener.EventDispatcher f78028i;

    /* JADX INFO: renamed from: j */
    private Loader f78029j;

    /* JADX INFO: renamed from: k */
    private Handler f78030k;

    /* JADX INFO: renamed from: l */
    private HlsPlaylistTracker.PrimaryPlaylistListener f78031l;

    /* JADX INFO: renamed from: m */
    private HlsMultivariantPlaylist f78032m;

    /* JADX INFO: renamed from: n */
    private Uri f78033n;

    /* JADX INFO: renamed from: o */
    private HlsMediaPlaylist f78034o;

    /* JADX INFO: renamed from: p */
    private boolean f78035p;

    /* JADX INFO: renamed from: q */
    private long f78036q;

    /* JADX INFO: loaded from: classes3.dex */
    private class FirstPrimaryMediaPlaylistListener implements HlsPlaylistTracker.PlaylistEventListener {
        private FirstPrimaryMediaPlaylistListener() {
        }

        @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
        /* JADX INFO: renamed from: a */
        public void mo71571a() {
            DefaultHlsPlaylistTracker.this.f78026g.remove(this);
        }

        @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
        /* JADX INFO: renamed from: c */
        public boolean mo71572c(Uri uri, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, boolean z2) {
            MediaPlaylistBundle mediaPlaylistBundle;
            if (DefaultHlsPlaylistTracker.this.f78034o == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List list = ((HlsMultivariantPlaylist) Util.m74036j(DefaultHlsPlaylistTracker.this.f78032m)).f78095e;
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    MediaPlaylistBundle mediaPlaylistBundle2 = (MediaPlaylistBundle) DefaultHlsPlaylistTracker.this.f78025f.get(((HlsMultivariantPlaylist.Variant) list.get(i4)).f78108a);
                    if (mediaPlaylistBundle2 != null && jElapsedRealtime < mediaPlaylistBundle2.f78045j) {
                        i3++;
                    }
                }
                LoadErrorHandlingPolicy.FallbackSelection fallbackSelectionMo73343d = DefaultHlsPlaylistTracker.this.f78024d.mo73343d(new LoadErrorHandlingPolicy.FallbackOptions(1, 0, DefaultHlsPlaylistTracker.this.f78032m.f78095e.size(), i3), loadErrorInfo);
                if (fallbackSelectionMo73343d != null && fallbackSelectionMo73343d.f80142a == 2 && (mediaPlaylistBundle = (MediaPlaylistBundle) DefaultHlsPlaylistTracker.this.f78025f.get(uri)) != null) {
                    mediaPlaylistBundle.m71712h(fallbackSelectionMo73343d.f80143b);
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes14.dex */
    final class MediaPlaylistBundle implements Loader.Callback<ParsingLoadable<HlsPlaylist>> {

        /* JADX INFO: renamed from: b */
        private final Uri f78038b;

        /* JADX INFO: renamed from: c */
        private final Loader f78039c = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* JADX INFO: renamed from: d */
        private final DataSource f78040d;

        /* JADX INFO: renamed from: f */
        private HlsMediaPlaylist f78041f;

        /* JADX INFO: renamed from: g */
        private long f78042g;

        /* JADX INFO: renamed from: h */
        private long f78043h;

        /* JADX INFO: renamed from: i */
        private long f78044i;

        /* JADX INFO: renamed from: j */
        private long f78045j;

        /* JADX INFO: renamed from: k */
        private boolean f78046k;

        /* JADX INFO: renamed from: l */
        private IOException f78047l;

        public MediaPlaylistBundle(Uri uri) {
            this.f78038b = uri;
            this.f78040d = DefaultHlsPlaylistTracker.this.f78022b.mo71506a(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public boolean m71712h(long j3) {
            this.f78045j = SystemClock.elapsedRealtime() + j3;
            return this.f78038b.equals(DefaultHlsPlaylistTracker.this.f78033n) && !DefaultHlsPlaylistTracker.this.m71672K();
        }

        /* JADX INFO: renamed from: i */
        private Uri m71713i() {
            HlsMediaPlaylist hlsMediaPlaylist = this.f78041f;
            if (hlsMediaPlaylist != null) {
                HlsMediaPlaylist.ServerControl serverControl = hlsMediaPlaylist.f78069v;
                if (serverControl.f78088a != C16907C.TIME_UNSET || serverControl.f78092e) {
                    Uri.Builder builderBuildUpon = this.f78038b.buildUpon();
                    HlsMediaPlaylist hlsMediaPlaylist2 = this.f78041f;
                    if (hlsMediaPlaylist2.f78069v.f78092e) {
                        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(hlsMediaPlaylist2.f78058k + ((long) hlsMediaPlaylist2.f78065r.size())));
                        HlsMediaPlaylist hlsMediaPlaylist3 = this.f78041f;
                        if (hlsMediaPlaylist3.f78061n != C16907C.TIME_UNSET) {
                            List list = hlsMediaPlaylist3.f78066s;
                            int size = list.size();
                            if (!list.isEmpty() && ((HlsMediaPlaylist.Part) Iterables.m80393i(list)).f78071o) {
                                size--;
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    HlsMediaPlaylist.ServerControl serverControl2 = this.f78041f.f78069v;
                    if (serverControl2.f78088a != C16907C.TIME_UNSET) {
                        builderBuildUpon.appendQueryParameter("_HLS_skip", serverControl2.f78089b ? "v2" : "YES");
                    }
                    return builderBuildUpon.build();
                }
            }
            return this.f78038b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public /* synthetic */ void m71714l(Uri uri) {
            this.f78046k = false;
            m71715n(uri);
        }

        /* JADX INFO: renamed from: n */
        private void m71715n(Uri uri) {
            ParsingLoadable parsingLoadable = new ParsingLoadable(this.f78040d, uri, 4, DefaultHlsPlaylistTracker.this.f78023c.mo71663b(DefaultHlsPlaylistTracker.this.f78032m, this.f78041f));
            DefaultHlsPlaylistTracker.this.f78028i.m70839y(new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, this.f78039c.m73370m(parsingLoadable, this, DefaultHlsPlaylistTracker.this.f78024d.mo73341b(parsingLoadable.f80170c))), parsingLoadable.f80170c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public void m71716o(final Uri uri) {
            this.f78045j = 0L;
            if (this.f78046k || this.f78039c.m73366i() || this.f78039c.m73365h()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= this.f78044i) {
                m71715n(uri);
            } else {
                this.f78046k = true;
                DefaultHlsPlaylistTracker.this.f78030k.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.source.hls.playlist.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f78176b.m71714l(uri);
                    }
                }, this.f78044i - jElapsedRealtime);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public void m71717t(HlsMediaPlaylist hlsMediaPlaylist, LoadEventInfo loadEventInfo) {
            boolean z2;
            long j3;
            HlsMediaPlaylist hlsMediaPlaylist2 = this.f78041f;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f78042g = jElapsedRealtime;
            HlsMediaPlaylist hlsMediaPlaylistM71667D = DefaultHlsPlaylistTracker.this.m71667D(hlsMediaPlaylist2, hlsMediaPlaylist);
            this.f78041f = hlsMediaPlaylistM71667D;
            IOException playlistStuckException = null;
            if (hlsMediaPlaylistM71667D != hlsMediaPlaylist2) {
                this.f78047l = null;
                this.f78043h = jElapsedRealtime;
                DefaultHlsPlaylistTracker.this.m71675R(this.f78038b, hlsMediaPlaylistM71667D);
            } else if (!hlsMediaPlaylistM71667D.f78062o) {
                long size = hlsMediaPlaylist.f78058k + ((long) hlsMediaPlaylist.f78065r.size());
                HlsMediaPlaylist hlsMediaPlaylist3 = this.f78041f;
                if (size < hlsMediaPlaylist3.f78058k) {
                    playlistStuckException = new HlsPlaylistTracker.PlaylistResetException(this.f78038b);
                    z2 = true;
                } else {
                    double d3 = jElapsedRealtime - this.f78043h;
                    double dM74032h1 = Util.m74032h1(hlsMediaPlaylist3.f78060m) * DefaultHlsPlaylistTracker.this.f78027h;
                    z2 = false;
                    if (d3 > dM74032h1) {
                        playlistStuckException = new HlsPlaylistTracker.PlaylistStuckException(this.f78038b);
                    }
                }
                if (playlistStuckException != null) {
                    this.f78047l = playlistStuckException;
                    DefaultHlsPlaylistTracker.this.m71674M(this.f78038b, new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(4), playlistStuckException, 1), z2);
                }
            }
            HlsMediaPlaylist hlsMediaPlaylist4 = this.f78041f;
            if (hlsMediaPlaylist4.f78069v.f78092e) {
                j3 = 0;
            } else {
                j3 = hlsMediaPlaylist4 != hlsMediaPlaylist2 ? hlsMediaPlaylist4.f78060m : hlsMediaPlaylist4.f78060m / 2;
            }
            this.f78044i = jElapsedRealtime + Util.m74032h1(j3);
            if ((this.f78041f.f78061n != C16907C.TIME_UNSET || this.f78038b.equals(DefaultHlsPlaylistTracker.this.f78033n)) && !this.f78041f.f78062o) {
                m71716o(m71713i());
            }
        }

        /* JADX INFO: renamed from: j */
        public HlsMediaPlaylist m71718j() {
            return this.f78041f;
        }

        /* JADX INFO: renamed from: k */
        public boolean m71719k() {
            int i3;
            if (this.f78041f == null) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jMax = Math.max(30000L, Util.m74032h1(this.f78041f.f78068u));
            HlsMediaPlaylist hlsMediaPlaylist = this.f78041f;
            return hlsMediaPlaylist.f78062o || (i3 = hlsMediaPlaylist.f78051d) == 2 || i3 == 1 || this.f78042g + jMax > jElapsedRealtime;
        }

        /* JADX INFO: renamed from: m */
        public void m71720m() {
            m71716o(this.f78038b);
        }

        /* JADX INFO: renamed from: p */
        public void m71721p() throws IOException {
            this.f78039c.maybeThrowError();
            IOException iOException = this.f78047l;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo70894F(ParsingLoadable parsingLoadable, long j3, long j4, boolean z2) {
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, parsingLoadable.m73384d(), parsingLoadable.m73382b(), j3, j4, parsingLoadable.m73381a());
            DefaultHlsPlaylistTracker.this.f78024d.mo73340a(parsingLoadable.f80168a);
            DefaultHlsPlaylistTracker.this.f78028i.m70830p(loadEventInfo, 4);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public void mo70895I(ParsingLoadable parsingLoadable, long j3, long j4) {
            HlsPlaylist hlsPlaylist = (HlsPlaylist) parsingLoadable.m73383c();
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, parsingLoadable.m73384d(), parsingLoadable.m73382b(), j3, j4, parsingLoadable.m73381a());
            if (hlsPlaylist instanceof HlsMediaPlaylist) {
                m71717t((HlsMediaPlaylist) hlsPlaylist, loadEventInfo);
                DefaultHlsPlaylistTracker.this.f78028i.m70833s(loadEventInfo, 4);
            } else {
                this.f78047l = ParserException.m67976c("Loaded playlist has unexpected type.", null);
                DefaultHlsPlaylistTracker.this.f78028i.m70837w(loadEventInfo, 4, this.f78047l, true);
            }
            DefaultHlsPlaylistTracker.this.f78024d.mo73340a(parsingLoadable.f80168a);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.Callback
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public Loader.LoadErrorAction mo70901P(ParsingLoadable parsingLoadable, long j3, long j4, IOException iOException, int i3) {
            Loader.LoadErrorAction loadErrorActionM73362g;
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, parsingLoadable.m73384d(), parsingLoadable.m73382b(), j3, j4, parsingLoadable.m73381a());
            boolean z2 = iOException instanceof HlsPlaylistParser.DeltaUpdateException;
            if ((parsingLoadable.m73384d().getQueryParameter("_HLS_msn") != null) || z2) {
                int i4 = iOException instanceof HttpDataSource.InvalidResponseCodeException ? ((HttpDataSource.InvalidResponseCodeException) iOException).f80130f : Integer.MAX_VALUE;
                if (z2 || i4 == 400 || i4 == 503) {
                    this.f78044i = SystemClock.elapsedRealtime();
                    m71720m();
                    ((MediaSourceEventListener.EventDispatcher) Util.m74036j(DefaultHlsPlaylistTracker.this.f78028i)).m70837w(loadEventInfo, parsingLoadable.f80170c, iOException, true);
                    return Loader.f80150f;
                }
            }
            LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo = new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(parsingLoadable.f80170c), iOException, i3);
            if (DefaultHlsPlaylistTracker.this.m71674M(this.f78038b, loadErrorInfo, false)) {
                long jMo73342c = DefaultHlsPlaylistTracker.this.f78024d.mo73342c(loadErrorInfo);
                loadErrorActionM73362g = jMo73342c != C16907C.TIME_UNSET ? Loader.m73362g(false, jMo73342c) : Loader.f80151g;
            } else {
                loadErrorActionM73362g = Loader.f80150f;
            }
            boolean zM73373c = loadErrorActionM73362g.m73373c();
            DefaultHlsPlaylistTracker.this.f78028i.m70837w(loadEventInfo, parsingLoadable.f80170c, iOException, !zM73373c);
            if (!zM73373c) {
                DefaultHlsPlaylistTracker.this.f78024d.mo73340a(parsingLoadable.f80168a);
            }
            return loadErrorActionM73362g;
        }

        /* JADX INFO: renamed from: u */
        public void m71725u() {
            this.f78039c.m73368k();
        }
    }

    public DefaultHlsPlaylistTracker(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory) {
        this(hlsDataSourceFactory, loadErrorHandlingPolicy, hlsPlaylistParserFactory, 3.5d);
    }

    public DefaultHlsPlaylistTracker(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory, double d3) {
        this.f78022b = hlsDataSourceFactory;
        this.f78023c = hlsPlaylistParserFactory;
        this.f78024d = loadErrorHandlingPolicy;
        this.f78027h = d3;
        this.f78026g = new CopyOnWriteArrayList();
        this.f78025f = new HashMap();
        this.f78036q = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: B */
    private void m71665B(List list) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Uri uri = (Uri) list.get(i3);
            this.f78025f.put(uri, new MediaPlaylistBundle(uri));
        }
    }

    /* JADX INFO: renamed from: C */
    private static HlsMediaPlaylist.Segment m71666C(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        int i3 = (int) (hlsMediaPlaylist2.f78058k - hlsMediaPlaylist.f78058k);
        List list = hlsMediaPlaylist.f78065r;
        if (i3 < list.size()) {
            return (HlsMediaPlaylist.Segment) list.get(i3);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public HlsMediaPlaylist m71667D(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (hlsMediaPlaylist2.m71730e(hlsMediaPlaylist)) {
            return hlsMediaPlaylist2.m71727b(m71669G(hlsMediaPlaylist, hlsMediaPlaylist2), m71668E(hlsMediaPlaylist, hlsMediaPlaylist2));
        }
        return hlsMediaPlaylist2.f78062o ? hlsMediaPlaylist.m71728c() : hlsMediaPlaylist;
    }

    /* JADX INFO: renamed from: E */
    private int m71668E(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        HlsMediaPlaylist.Segment segmentM71666C;
        if (hlsMediaPlaylist2.f78056i) {
            return hlsMediaPlaylist2.f78057j;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.f78034o;
        int i3 = hlsMediaPlaylist3 != null ? hlsMediaPlaylist3.f78057j : 0;
        return (hlsMediaPlaylist == null || (segmentM71666C = m71666C(hlsMediaPlaylist, hlsMediaPlaylist2)) == null) ? i3 : (hlsMediaPlaylist.f78057j + segmentM71666C.f78080f) - ((HlsMediaPlaylist.Segment) hlsMediaPlaylist2.f78065r.get(0)).f78080f;
    }

    /* JADX INFO: renamed from: G */
    private long m71669G(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist hlsMediaPlaylist2) {
        if (hlsMediaPlaylist2.f78063p) {
            return hlsMediaPlaylist2.f78055h;
        }
        HlsMediaPlaylist hlsMediaPlaylist3 = this.f78034o;
        long j3 = hlsMediaPlaylist3 != null ? hlsMediaPlaylist3.f78055h : 0L;
        if (hlsMediaPlaylist == null) {
            return j3;
        }
        int size = hlsMediaPlaylist.f78065r.size();
        HlsMediaPlaylist.Segment segmentM71666C = m71666C(hlsMediaPlaylist, hlsMediaPlaylist2);
        if (segmentM71666C != null) {
            return hlsMediaPlaylist.f78055h + segmentM71666C.f78081g;
        }
        return ((long) size) == hlsMediaPlaylist2.f78058k - hlsMediaPlaylist.f78058k ? hlsMediaPlaylist.m71729d() : j3;
    }

    /* JADX INFO: renamed from: H */
    private Uri m71670H(Uri uri) {
        HlsMediaPlaylist.RenditionReport renditionReport;
        HlsMediaPlaylist hlsMediaPlaylist = this.f78034o;
        if (hlsMediaPlaylist == null || !hlsMediaPlaylist.f78069v.f78092e || (renditionReport = (HlsMediaPlaylist.RenditionReport) hlsMediaPlaylist.f78067t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(renditionReport.f78073b));
        int i3 = renditionReport.f78074c;
        if (i3 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i3));
        }
        return builderBuildUpon.build();
    }

    /* JADX INFO: renamed from: J */
    private boolean m71671J(Uri uri) {
        List list = this.f78032m.f78095e;
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (uri.equals(((HlsMultivariantPlaylist.Variant) list.get(i3)).f78108a)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public boolean m71672K() {
        List list = this.f78032m.f78095e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i3 = 0; i3 < size; i3++) {
            MediaPlaylistBundle mediaPlaylistBundle = (MediaPlaylistBundle) Assertions.m73586e((MediaPlaylistBundle) this.f78025f.get(((HlsMultivariantPlaylist.Variant) list.get(i3)).f78108a));
            if (jElapsedRealtime > mediaPlaylistBundle.f78045j) {
                Uri uri = mediaPlaylistBundle.f78038b;
                this.f78033n = uri;
                mediaPlaylistBundle.m71716o(m71670H(uri));
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L */
    private void m71673L(Uri uri) {
        if (uri.equals(this.f78033n) || !m71671J(uri)) {
            return;
        }
        HlsMediaPlaylist hlsMediaPlaylist = this.f78034o;
        if (hlsMediaPlaylist == null || !hlsMediaPlaylist.f78062o) {
            this.f78033n = uri;
            MediaPlaylistBundle mediaPlaylistBundle = (MediaPlaylistBundle) this.f78025f.get(uri);
            HlsMediaPlaylist hlsMediaPlaylist2 = mediaPlaylistBundle.f78041f;
            if (hlsMediaPlaylist2 == null || !hlsMediaPlaylist2.f78062o) {
                mediaPlaylistBundle.m71716o(m71670H(uri));
            } else {
                this.f78034o = hlsMediaPlaylist2;
                this.f78031l.mo71584H(hlsMediaPlaylist2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public boolean m71674M(Uri uri, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, boolean z2) {
        Iterator it = this.f78026g.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((HlsPlaylistTracker.PlaylistEventListener) it.next()).mo71572c(uri, loadErrorInfo, z2);
        }
        return z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public void m71675R(Uri uri, HlsMediaPlaylist hlsMediaPlaylist) {
        if (uri.equals(this.f78033n)) {
            if (this.f78034o == null) {
                this.f78035p = !hlsMediaPlaylist.f78062o;
                this.f78036q = hlsMediaPlaylist.f78055h;
            }
            this.f78034o = hlsMediaPlaylist;
            this.f78031l.mo71584H(hlsMediaPlaylist);
        }
        Iterator it = this.f78026g.iterator();
        while (it.hasNext()) {
            ((HlsPlaylistTracker.PlaylistEventListener) it.next()).mo71571a();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public void mo70894F(ParsingLoadable parsingLoadable, long j3, long j4, boolean z2) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, parsingLoadable.m73384d(), parsingLoadable.m73382b(), j3, j4, parsingLoadable.m73381a());
        this.f78024d.mo73340a(parsingLoadable.f80168a);
        this.f78028i.m70830p(loadEventInfo, 4);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void mo70895I(ParsingLoadable parsingLoadable, long j3, long j4) {
        HlsPlaylist hlsPlaylist = (HlsPlaylist) parsingLoadable.m73383c();
        boolean z2 = hlsPlaylist instanceof HlsMediaPlaylist;
        HlsMultivariantPlaylist hlsMultivariantPlaylistM71736d = z2 ? HlsMultivariantPlaylist.m71736d(hlsPlaylist.f78114a) : (HlsMultivariantPlaylist) hlsPlaylist;
        this.f78032m = hlsMultivariantPlaylistM71736d;
        this.f78033n = ((HlsMultivariantPlaylist.Variant) hlsMultivariantPlaylistM71736d.f78095e.get(0)).f78108a;
        this.f78026g.add(new FirstPrimaryMediaPlaylistListener());
        m71665B(hlsMultivariantPlaylistM71736d.f78094d);
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, parsingLoadable.m73384d(), parsingLoadable.m73382b(), j3, j4, parsingLoadable.m73381a());
        MediaPlaylistBundle mediaPlaylistBundle = (MediaPlaylistBundle) this.f78025f.get(this.f78033n);
        if (z2) {
            mediaPlaylistBundle.m71717t((HlsMediaPlaylist) hlsPlaylist, loadEventInfo);
        } else {
            mediaPlaylistBundle.m71720m();
        }
        this.f78024d.mo73340a(parsingLoadable.f80168a);
        this.f78028i.m70833s(loadEventInfo, 4);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Callback
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public Loader.LoadErrorAction mo70901P(ParsingLoadable parsingLoadable, long j3, long j4, IOException iOException, int i3) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, parsingLoadable.m73384d(), parsingLoadable.m73382b(), j3, j4, parsingLoadable.m73381a());
        long jMo73342c = this.f78024d.mo73342c(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(parsingLoadable.f80170c), iOException, i3));
        boolean z2 = jMo73342c == C16907C.TIME_UNSET;
        this.f78028i.m70837w(loadEventInfo, parsingLoadable.f80170c, iOException, z2);
        if (z2) {
            this.f78024d.mo73340a(parsingLoadable.f80168a);
        }
        return z2 ? Loader.f80151g : Loader.m73362g(false, jMo73342c);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: a */
    public long mo71693a() {
        return this.f78036q;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: b */
    public void mo71694b(Uri uri) throws IOException {
        ((MediaPlaylistBundle) this.f78025f.get(uri)).m71721p();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: c */
    public HlsMultivariantPlaylist mo71695c() {
        return this.f78032m;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: d */
    public void mo71696d(Uri uri) {
        ((MediaPlaylistBundle) this.f78025f.get(uri)).m71720m();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: e */
    public boolean mo71697e(Uri uri) {
        return ((MediaPlaylistBundle) this.f78025f.get(uri)).m71719k();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: f */
    public boolean mo71698f() {
        return this.f78035p;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: g */
    public boolean mo71699g(Uri uri, long j3) {
        MediaPlaylistBundle mediaPlaylistBundle = (MediaPlaylistBundle) this.f78025f.get(uri);
        if (mediaPlaylistBundle != null) {
            return !mediaPlaylistBundle.m71712h(j3);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: h */
    public void mo71700h() throws IOException {
        Loader loader = this.f78029j;
        if (loader != null) {
            loader.maybeThrowError();
        }
        Uri uri = this.f78033n;
        if (uri != null) {
            mo71694b(uri);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: i */
    public HlsMediaPlaylist mo71701i(Uri uri, boolean z2) {
        HlsMediaPlaylist hlsMediaPlaylistM71718j = ((MediaPlaylistBundle) this.f78025f.get(uri)).m71718j();
        if (hlsMediaPlaylistM71718j != null && z2) {
            m71673L(uri);
        }
        return hlsMediaPlaylistM71718j;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: j */
    public void mo71702j(HlsPlaylistTracker.PlaylistEventListener playlistEventListener) {
        this.f78026g.remove(playlistEventListener);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: k */
    public void mo71703k(Uri uri, MediaSourceEventListener.EventDispatcher eventDispatcher, HlsPlaylistTracker.PrimaryPlaylistListener primaryPlaylistListener) {
        this.f78030k = Util.m74062w();
        this.f78028i = eventDispatcher;
        this.f78031l = primaryPlaylistListener;
        ParsingLoadable parsingLoadable = new ParsingLoadable(this.f78022b.mo71506a(4), uri, 4, this.f78023c.mo71662a());
        Assertions.m73588g(this.f78029j == null);
        Loader loader = new Loader("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        this.f78029j = loader;
        eventDispatcher.m70839y(new LoadEventInfo(parsingLoadable.f80168a, parsingLoadable.f80169b, loader.m73370m(parsingLoadable, this, this.f78024d.mo73341b(parsingLoadable.f80170c))), parsingLoadable.f80170c);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    /* JADX INFO: renamed from: l */
    public void mo71704l(HlsPlaylistTracker.PlaylistEventListener playlistEventListener) {
        Assertions.m73586e(playlistEventListener);
        this.f78026g.add(playlistEventListener);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void stop() {
        this.f78033n = null;
        this.f78034o = null;
        this.f78032m = null;
        this.f78036q = C16907C.TIME_UNSET;
        this.f78029j.m73368k();
        this.f78029j = null;
        Iterator it = this.f78025f.values().iterator();
        while (it.hasNext()) {
            ((MediaPlaylistBundle) it.next()).m71725u();
        }
        this.f78030k.removeCallbacksAndMessages(null);
        this.f78030k = null;
        this.f78025f.clear();
    }
}
