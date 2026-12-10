package com.google.android.exoplayer2.source.dash;

import android.os.SystemClock;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.chunk.BaseMediaChunkIterator;
import com.google.android.exoplayer2.source.chunk.BundledChunkExtractor;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.source.chunk.ChunkHolder;
import com.google.android.exoplayer2.source.chunk.ContainerMediaChunk;
import com.google.android.exoplayer2.source.chunk.InitializationChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.source.chunk.SingleSampleMediaChunk;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.BaseUrl;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.RangedUri;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class DefaultDashChunkSource implements DashChunkSource {

    /* JADX INFO: renamed from: a */
    private final LoaderErrorThrower f77608a;

    /* JADX INFO: renamed from: b */
    private final BaseUrlExclusionList f77609b;

    /* JADX INFO: renamed from: c */
    private final int[] f77610c;

    /* JADX INFO: renamed from: d */
    private final int f77611d;

    /* JADX INFO: renamed from: e */
    private final DataSource f77612e;

    /* JADX INFO: renamed from: f */
    private final long f77613f;

    /* JADX INFO: renamed from: g */
    private final int f77614g;

    /* JADX INFO: renamed from: h */
    private final PlayerEmsgHandler.PlayerTrackEmsgHandler f77615h;

    /* JADX INFO: renamed from: i */
    private final CmcdConfiguration f77616i;

    /* JADX INFO: renamed from: j */
    protected final RepresentationHolder[] f77617j;

    /* JADX INFO: renamed from: k */
    private ExoTrackSelection f77618k;

    /* JADX INFO: renamed from: l */
    private DashManifest f77619l;

    /* JADX INFO: renamed from: m */
    private int f77620m;

    /* JADX INFO: renamed from: n */
    private IOException f77621n;

    /* JADX INFO: renamed from: o */
    private boolean f77622o;

    /* JADX INFO: loaded from: classes.dex */
    public static final class Factory implements DashChunkSource.Factory {

        /* JADX INFO: renamed from: a */
        private final DataSource.Factory f77623a;

        /* JADX INFO: renamed from: b */
        private final int f77624b;

        /* JADX INFO: renamed from: c */
        private final ChunkExtractor.Factory f77625c;

        public Factory(ChunkExtractor.Factory factory, DataSource.Factory factory2, int i3) {
            this.f77625c = factory;
            this.f77623a = factory2;
            this.f77624b = i3;
        }

        public Factory(DataSource.Factory factory) {
            this(factory, 1);
        }

        public Factory(DataSource.Factory factory, int i3) {
            this(BundledChunkExtractor.f77421l, factory, i3);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashChunkSource.Factory
        /* JADX INFO: renamed from: a */
        public DashChunkSource mo71247a(LoaderErrorThrower loaderErrorThrower, DashManifest dashManifest, BaseUrlExclusionList baseUrlExclusionList, int i3, int[] iArr, ExoTrackSelection exoTrackSelection, int i4, long j3, boolean z2, List list, PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler, TransferListener transferListener, PlayerId playerId, CmcdConfiguration cmcdConfiguration) {
            DataSource dataSourceCreateDataSource = this.f77623a.createDataSource();
            if (transferListener != null) {
                dataSourceCreateDataSource.mo70780d(transferListener);
            }
            return new DefaultDashChunkSource(this.f77625c, loaderErrorThrower, dashManifest, baseUrlExclusionList, i3, iArr, exoTrackSelection, i4, dataSourceCreateDataSource, j3, this.f77624b, z2, list, playerTrackEmsgHandler, playerId, cmcdConfiguration);
        }
    }

    protected static final class RepresentationHolder {

        /* JADX INFO: renamed from: a */
        final ChunkExtractor f77626a;

        /* JADX INFO: renamed from: b */
        public final Representation f77627b;

        /* JADX INFO: renamed from: c */
        public final BaseUrl f77628c;

        /* JADX INFO: renamed from: d */
        public final DashSegmentIndex f77629d;

        /* JADX INFO: renamed from: e */
        private final long f77630e;

        /* JADX INFO: renamed from: f */
        private final long f77631f;

        RepresentationHolder(long j3, Representation representation, BaseUrl baseUrl, ChunkExtractor chunkExtractor, long j4, DashSegmentIndex dashSegmentIndex) {
            this.f77630e = j3;
            this.f77627b = representation;
            this.f77628c = baseUrl;
            this.f77631f = j4;
            this.f77626a = chunkExtractor;
            this.f77629d = dashSegmentIndex;
        }

        /* JADX INFO: renamed from: b */
        RepresentationHolder m71348b(long j3, Representation representation) throws BehindLiveWindowException {
            long jMo71326d;
            DashSegmentIndex dashSegmentIndexMo71475k = this.f77627b.mo71475k();
            DashSegmentIndex dashSegmentIndexMo71475k2 = representation.mo71475k();
            if (dashSegmentIndexMo71475k == null) {
                return new RepresentationHolder(j3, representation, this.f77628c, this.f77626a, this.f77631f, dashSegmentIndexMo71475k);
            }
            if (!dashSegmentIndexMo71475k.mo71330h()) {
                return new RepresentationHolder(j3, representation, this.f77628c, this.f77626a, this.f77631f, dashSegmentIndexMo71475k2);
            }
            long jMo71327e = dashSegmentIndexMo71475k.mo71327e(j3);
            if (jMo71327e == 0) {
                return new RepresentationHolder(j3, representation, this.f77628c, this.f77626a, this.f77631f, dashSegmentIndexMo71475k2);
            }
            long jMo71328f = dashSegmentIndexMo71475k.mo71328f();
            long timeUs = dashSegmentIndexMo71475k.getTimeUs(jMo71328f);
            long jMo71326d2 = jMo71327e + jMo71328f;
            long j4 = jMo71326d2 - 1;
            long timeUs2 = dashSegmentIndexMo71475k.getTimeUs(j4) + dashSegmentIndexMo71475k.mo71323a(j4, j3);
            long jMo71328f2 = dashSegmentIndexMo71475k2.mo71328f();
            long timeUs3 = dashSegmentIndexMo71475k2.getTimeUs(jMo71328f2);
            long j5 = this.f77631f;
            if (timeUs2 == timeUs3) {
                jMo71326d = j5 + (jMo71326d2 - jMo71328f2);
            } else {
                if (timeUs2 < timeUs3) {
                    throw new BehindLiveWindowException();
                }
                if (timeUs3 < timeUs) {
                    jMo71326d = j5 - (dashSegmentIndexMo71475k2.mo71326d(timeUs, j3) - jMo71328f);
                } else {
                    jMo71326d2 = dashSegmentIndexMo71475k.mo71326d(timeUs3, j3);
                    jMo71326d = j5 + (jMo71326d2 - jMo71328f2);
                }
            }
            return new RepresentationHolder(j3, representation, this.f77628c, this.f77626a, jMo71326d, dashSegmentIndexMo71475k2);
        }

        /* JADX INFO: renamed from: c */
        RepresentationHolder m71349c(DashSegmentIndex dashSegmentIndex) {
            return new RepresentationHolder(this.f77630e, this.f77627b, this.f77628c, this.f77626a, this.f77631f, dashSegmentIndex);
        }

        /* JADX INFO: renamed from: d */
        RepresentationHolder m71350d(BaseUrl baseUrl) {
            return new RepresentationHolder(this.f77630e, this.f77627b, baseUrl, this.f77626a, this.f77631f, this.f77629d);
        }

        /* JADX INFO: renamed from: e */
        public long m71351e(long j3) {
            return this.f77629d.mo71324b(this.f77630e, j3) + this.f77631f;
        }

        /* JADX INFO: renamed from: f */
        public long m71352f() {
            return this.f77629d.mo71328f() + this.f77631f;
        }

        /* JADX INFO: renamed from: g */
        public long m71353g(long j3) {
            return (m71351e(j3) + this.f77629d.mo71331i(this.f77630e, j3)) - 1;
        }

        /* JADX INFO: renamed from: h */
        public long m71354h() {
            return this.f77629d.mo71327e(this.f77630e);
        }

        /* JADX INFO: renamed from: i */
        public long m71355i(long j3) {
            return m71357k(j3) + this.f77629d.mo71323a(j3 - this.f77631f, this.f77630e);
        }

        /* JADX INFO: renamed from: j */
        public long m71356j(long j3) {
            return this.f77629d.mo71326d(j3, this.f77630e) + this.f77631f;
        }

        /* JADX INFO: renamed from: k */
        public long m71357k(long j3) {
            return this.f77629d.getTimeUs(j3 - this.f77631f);
        }

        /* JADX INFO: renamed from: l */
        public RangedUri m71358l(long j3) {
            return this.f77629d.mo71329g(j3 - this.f77631f);
        }

        /* JADX INFO: renamed from: m */
        public boolean m71359m(long j3, long j4) {
            return this.f77629d.mo71330h() || j4 == C16907C.TIME_UNSET || m71355i(j3) <= j4;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    protected static final class RepresentationSegmentIterator extends BaseMediaChunkIterator {

        /* JADX INFO: renamed from: e */
        private final RepresentationHolder f77632e;

        /* JADX INFO: renamed from: f */
        private final long f77633f;

        public RepresentationSegmentIterator(RepresentationHolder representationHolder, long j3, long j4, long j5) {
            super(j3, j4);
            this.f77632e = representationHolder;
            this.f77633f = j5;
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        /* JADX INFO: renamed from: a */
        public long mo71225a() {
            m71165c();
            return this.f77632e.m71355i(m71166d());
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        /* JADX INFO: renamed from: b */
        public long mo71226b() {
            m71165c();
            return this.f77632e.m71357k(m71166d());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultDashChunkSource(ChunkExtractor.Factory factory, LoaderErrorThrower loaderErrorThrower, DashManifest dashManifest, BaseUrlExclusionList baseUrlExclusionList, int i3, int[] iArr, ExoTrackSelection exoTrackSelection, int i4, DataSource dataSource, long j3, int i5, boolean z2, List list, PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler, PlayerId playerId, CmcdConfiguration cmcdConfiguration) {
        this.f77608a = loaderErrorThrower;
        this.f77619l = dashManifest;
        this.f77609b = baseUrlExclusionList;
        this.f77610c = iArr;
        this.f77618k = exoTrackSelection;
        this.f77611d = i4;
        this.f77612e = dataSource;
        this.f77620m = i3;
        this.f77613f = j3;
        this.f77614g = i5;
        this.f77615h = playerTrackEmsgHandler;
        this.f77616i = cmcdConfiguration;
        long jM71393f = dashManifest.m71393f(i3);
        ArrayList arrayListM71342l = m71342l();
        this.f77617j = new RepresentationHolder[exoTrackSelection.length()];
        int i6 = 0;
        while (i6 < this.f77617j.length) {
            Representation representation = (Representation) arrayListM71342l.get(exoTrackSelection.getIndexInTrackGroup(i6));
            BaseUrl baseUrlM71244j = baseUrlExclusionList.m71244j(representation.f77728c);
            int i7 = i6;
            this.f77617j[i7] = new RepresentationHolder(jM71393f, representation, baseUrlM71244j == null ? (BaseUrl) representation.f77728c.get(0) : baseUrlM71244j, factory.mo71182a(i4, representation.f77727b, z2, list, playerTrackEmsgHandler, playerId), 0L, representation.mo71475k());
            i6 = i7 + 1;
        }
    }

    /* JADX INFO: renamed from: i */
    private LoadErrorHandlingPolicy.FallbackOptions m71339i(ExoTrackSelection exoTrackSelection, List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = exoTrackSelection.length();
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (exoTrackSelection.mo70846b(i4, jElapsedRealtime)) {
                i3++;
            }
        }
        int iM71238f = BaseUrlExclusionList.m71238f(list);
        return new LoadErrorHandlingPolicy.FallbackOptions(iM71238f, iM71238f - this.f77609b.m71242g(list), length, i3);
    }

    /* JADX INFO: renamed from: j */
    private long m71340j(long j3, long j4) {
        if (!this.f77619l.f77680d || this.f77617j[0].m71354h() == 0) {
            return C16907C.TIME_UNSET;
        }
        return Math.max(0L, Math.min(m71341k(j3), this.f77617j[0].m71355i(this.f77617j[0].m71353g(j3))) - j4);
    }

    /* JADX INFO: renamed from: k */
    private long m71341k(long j3) {
        DashManifest dashManifest = this.f77619l;
        long j4 = dashManifest.f77677a;
        return j4 == C16907C.TIME_UNSET ? C16907C.TIME_UNSET : j3 - Util.m73960B0(j4 + dashManifest.m71390c(this.f77620m).f77713b);
    }

    /* JADX INFO: renamed from: l */
    private ArrayList m71342l() {
        List list = this.f77619l.m71390c(this.f77620m).f77714c;
        ArrayList arrayList = new ArrayList();
        for (int i3 : this.f77610c) {
            arrayList.addAll(((AdaptationSet) list.get(i3)).f77669c);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    private long m71343m(RepresentationHolder representationHolder, MediaChunk mediaChunk, long j3, long j4, long j5) {
        return mediaChunk != null ? mediaChunk.mo71218e() : Util.m74052r(representationHolder.m71356j(j3), j4, j5);
    }

    /* JADX INFO: renamed from: p */
    private RepresentationHolder m71344p(int i3) {
        RepresentationHolder representationHolder = this.f77617j[i3];
        BaseUrl baseUrlM71244j = this.f77609b.m71244j(representationHolder.f77627b.f77728c);
        if (baseUrlM71244j == null || baseUrlM71244j.equals(representationHolder.f77628c)) {
            return representationHolder;
        }
        RepresentationHolder representationHolderM71350d = representationHolder.m71350d(baseUrlM71244j);
        this.f77617j[i3] = representationHolderM71350d;
        return representationHolderM71350d;
    }

    @Override // com.google.android.exoplayer2.source.dash.DashChunkSource
    /* JADX INFO: renamed from: a */
    public void mo71245a(ExoTrackSelection exoTrackSelection) {
        this.f77618k = exoTrackSelection;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* JADX INFO: renamed from: b */
    public long mo71213b(long j3, SeekParameters seekParameters) {
        for (RepresentationHolder representationHolder : this.f77617j) {
            if (representationHolder.f77629d != null) {
                long jM71354h = representationHolder.m71354h();
                if (jM71354h != 0) {
                    long jM71356j = representationHolder.m71356j(j3);
                    long jM71357k = representationHolder.m71357k(jM71356j);
                    return seekParameters.m68037a(j3, jM71357k, (jM71357k >= j3 || (jM71354h != -1 && jM71356j >= (representationHolder.m71352f() + jM71354h) - 1)) ? jM71357k : representationHolder.m71357k(jM71356j + 1));
                }
            }
        }
        return j3;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* JADX INFO: renamed from: c */
    public boolean mo71214c(long j3, Chunk chunk, List list) {
        if (this.f77621n != null) {
            return false;
        }
        return this.f77618k.mo70851g(j3, chunk, list);
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* JADX INFO: renamed from: d */
    public boolean mo71215d(Chunk chunk, boolean z2, LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo, LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
        LoadErrorHandlingPolicy.FallbackSelection fallbackSelectionMo73343d;
        if (!z2) {
            return false;
        }
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler = this.f77615h;
        if (playerTrackEmsgHandler != null && playerTrackEmsgHandler.m71386j(chunk)) {
            return true;
        }
        if (!this.f77619l.f77680d && (chunk instanceof MediaChunk)) {
            IOException iOException = loadErrorInfo.f80146c;
            if ((iOException instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) iOException).f80130f == 404) {
                RepresentationHolder representationHolder = this.f77617j[this.f77618k.mo70852i(chunk.f77442d)];
                long jM71354h = representationHolder.m71354h();
                if (jM71354h != -1 && jM71354h != 0) {
                    if (((MediaChunk) chunk).mo71218e() > (representationHolder.m71352f() + jM71354h) - 1) {
                        this.f77622o = true;
                        return true;
                    }
                }
            }
        }
        RepresentationHolder representationHolder2 = this.f77617j[this.f77618k.mo70852i(chunk.f77442d)];
        BaseUrl baseUrlM71244j = this.f77609b.m71244j(representationHolder2.f77627b.f77728c);
        if (baseUrlM71244j != null && !representationHolder2.f77628c.equals(baseUrlM71244j)) {
            return true;
        }
        LoadErrorHandlingPolicy.FallbackOptions fallbackOptionsM71339i = m71339i(this.f77618k, representationHolder2.f77627b.f77728c);
        if ((!fallbackOptionsM71339i.m73357a(2) && !fallbackOptionsM71339i.m73357a(1)) || (fallbackSelectionMo73343d = loadErrorHandlingPolicy.mo73343d(fallbackOptionsM71339i, loadErrorInfo)) == null || !fallbackOptionsM71339i.m73357a(fallbackSelectionMo73343d.f80142a)) {
            return false;
        }
        int i3 = fallbackSelectionMo73343d.f80142a;
        if (i3 == 2) {
            ExoTrackSelection exoTrackSelection = this.f77618k;
            return exoTrackSelection.mo70847c(exoTrackSelection.mo70852i(chunk.f77442d), fallbackSelectionMo73343d.f80143b);
        }
        if (i3 != 1) {
            return false;
        }
        this.f77609b.m71241e(representationHolder2.f77628c, fallbackSelectionMo73343d.f80143b);
        return true;
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* JADX INFO: renamed from: f */
    public void mo71216f(Chunk chunk) {
        ChunkIndex chunkIndexMo71175c;
        if (chunk instanceof InitializationChunk) {
            int iMo70852i = this.f77618k.mo70852i(((InitializationChunk) chunk).f77442d);
            RepresentationHolder representationHolder = this.f77617j[iMo70852i];
            if (representationHolder.f77629d == null && (chunkIndexMo71175c = representationHolder.f77626a.mo71175c()) != null) {
                this.f77617j[iMo70852i] = representationHolder.m71349c(new DashWrappingSegmentIndex(chunkIndexMo71175c, representationHolder.f77627b.f77729d));
            }
        }
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler = this.f77615h;
        if (playerTrackEmsgHandler != null) {
            playerTrackEmsgHandler.m71385i(chunk);
        }
    }

    @Override // com.google.android.exoplayer2.source.dash.DashChunkSource
    /* JADX INFO: renamed from: g */
    public void mo71246g(DashManifest dashManifest, int i3) {
        try {
            this.f77619l = dashManifest;
            this.f77620m = i3;
            long jM71393f = dashManifest.m71393f(i3);
            ArrayList arrayListM71342l = m71342l();
            for (int i4 = 0; i4 < this.f77617j.length; i4++) {
                Representation representation = (Representation) arrayListM71342l.get(this.f77618k.getIndexInTrackGroup(i4));
                RepresentationHolder[] representationHolderArr = this.f77617j;
                representationHolderArr[i4] = representationHolderArr[i4].m71348b(jM71393f, representation);
            }
        } catch (BehindLiveWindowException e3) {
            this.f77621n = e3;
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    public int getPreferredQueueSize(long j3, List list) {
        return (this.f77621n != null || this.f77618k.length() < 2) ? list.size() : this.f77618k.evaluateQueueSize(j3, list);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0160  */
    /* JADX WARN: Code duplicated, block: B:58:0x016b  */
    /* JADX WARN: Code duplicated, block: B:60:0x016e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0178  */
    /* JADX WARN: Code duplicated, block: B:64:0x0187  */
    /* JADX WARN: Code duplicated, block: B:65:0x0189  */
    /* JADX WARN: Code duplicated, block: B:69:0x019e  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a6  */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    /* JADX INFO: renamed from: h */
    public void mo71217h(long j3, long j4, List list, ChunkHolder chunkHolder) {
        boolean z2;
        ?? r10;
        boolean z3;
        boolean z4;
        long jM71351e;
        long jM71353g;
        boolean z5;
        long jM71343m;
        long jM71355i;
        boolean z6;
        int i3;
        int i4;
        MediaChunkIterator[] mediaChunkIteratorArr;
        long j5;
        long j6;
        if (this.f77621n != null) {
            return;
        }
        long j7 = j4 - j3;
        long jM73960B0 = Util.m73960B0(this.f77619l.f77677a) + Util.m73960B0(this.f77619l.m71390c(this.f77620m).f77713b) + j4;
        PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler = this.f77615h;
        if (playerTrackEmsgHandler == null || !playerTrackEmsgHandler.m71384h(jM73960B0)) {
            long jM73960B1 = Util.m73960B0(Util.m74003X(this.f77613f));
            long jM71341k = m71341k(jM73960B1);
            MediaChunk mediaChunk = list.isEmpty() ? null : (MediaChunk) list.get(list.size() - 1);
            int length = this.f77618k.length();
            MediaChunkIterator[] mediaChunkIteratorArr2 = new MediaChunkIterator[length];
            int i5 = 0;
            while (i5 < length) {
                RepresentationHolder representationHolder = this.f77617j[i5];
                if (representationHolder.f77629d == null) {
                    mediaChunkIteratorArr2[i5] = MediaChunkIterator.f77491a;
                    i3 = i5;
                    i4 = length;
                    mediaChunkIteratorArr = mediaChunkIteratorArr2;
                    j5 = j7;
                    j6 = jM73960B1;
                } else {
                    long jM71351e2 = representationHolder.m71351e(jM73960B1);
                    long jM71353g2 = representationHolder.m71353g(jM73960B1);
                    i3 = i5;
                    i4 = length;
                    mediaChunkIteratorArr = mediaChunkIteratorArr2;
                    j5 = j7;
                    j6 = jM73960B1;
                    long jM71343m2 = m71343m(representationHolder, mediaChunk, j4, jM71351e2, jM71353g2);
                    if (jM71343m2 < jM71351e2) {
                        mediaChunkIteratorArr[i3] = MediaChunkIterator.f77491a;
                    } else {
                        mediaChunkIteratorArr[i3] = new RepresentationSegmentIterator(m71344p(i3), jM71343m2, jM71353g2, jM71341k);
                    }
                }
                i5 = i3 + 1;
                jM73960B1 = j6;
                length = i4;
                mediaChunkIteratorArr2 = mediaChunkIteratorArr;
                j7 = j5;
            }
            long j8 = j7;
            long j9 = jM73960B1;
            this.f77618k.mo70470h(j3, j8, m71340j(j9, j3), list, mediaChunkIteratorArr2);
            int selectedIndex = this.f77618k.getSelectedIndex();
            CmcdConfiguration cmcdConfiguration = this.f77616i;
            CmcdHeadersFactory cmcdHeadersFactory = cmcdConfiguration == null ? null : new CmcdHeadersFactory(cmcdConfiguration, this.f77618k, j8, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, this.f77619l.f77680d);
            RepresentationHolder representationHolderM71344p = m71344p(selectedIndex);
            ChunkExtractor chunkExtractor = representationHolderM71344p.f77626a;
            if (chunkExtractor != null) {
                Representation representation = representationHolderM71344p.f77627b;
                RangedUri rangedUriM71477m = chunkExtractor.mo71176d() == null ? representation.m71477m() : null;
                RangedUri rangedUriMo71476l = representationHolderM71344p.f77629d == null ? representation.mo71476l() : null;
                if (rangedUriM71477m != null || rangedUriMo71476l != null) {
                    chunkHolder.f77448a = m71345n(representationHolderM71344p, this.f77612e, this.f77618k.getSelectedFormat(), this.f77618k.getSelectionReason(), this.f77618k.getSelectionData(), rangedUriM71477m, rangedUriMo71476l, cmcdHeadersFactory);
                    return;
                }
            }
            long j10 = representationHolderM71344p.f77630e;
            DashManifest dashManifest = this.f77619l;
            if (dashManifest.f77680d) {
                z2 = true;
                r10 = 1;
                z3 = this.f77620m == dashManifest.m71391d() - 1;
                long j11 = C16907C.TIME_UNSET;
                if (z3 || j10 != C16907C.TIME_UNSET) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (representationHolderM71344p.m71354h() == 0) {
                    chunkHolder.f77449b = z4;
                    return;
                }
                jM71351e = representationHolderM71344p.m71351e(j9);
                jM71353g = representationHolderM71344p.m71353g(j9);
                if (z3) {
                    jM71355i = representationHolderM71344p.m71355i(jM71353g);
                    if (jM71355i + (jM71355i - representationHolderM71344p.m71357k(jM71353g)) >= j10) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z4 &= z6;
                }
                z5 = z4;
                jM71343m = m71343m(representationHolderM71344p, mediaChunk, j4, jM71351e, jM71353g);
                if (jM71343m < jM71351e) {
                    this.f77621n = new BehindLiveWindowException();
                }
                if (jM71343m <= jM71353g || (this.f77622o && jM71343m >= jM71353g)) {
                    chunkHolder.f77449b = z5;
                }
                if (z5 && representationHolderM71344p.m71357k(jM71343m) >= j10) {
                    chunkHolder.f77449b = r10;
                    return;
                }
                int iMin = (int) Math.min(this.f77614g, (jM71353g - jM71343m) + 1);
                if (j10 != C16907C.TIME_UNSET) {
                    while (iMin > r10 && representationHolderM71344p.m71357k((((long) iMin) + jM71343m) - 1) >= j10) {
                        iMin--;
                    }
                }
                int i6 = iMin;
                if (list.isEmpty()) {
                    j11 = j4;
                }
                chunkHolder.f77448a = m71346o(representationHolderM71344p, this.f77612e, this.f77611d, this.f77618k.getSelectedFormat(), this.f77618k.getSelectionReason(), this.f77618k.getSelectionData(), jM71343m, i6, j11, jM71341k, cmcdHeadersFactory);
                return;
            }
            z2 = true;
            r10 = z2;
            long j12 = C16907C.TIME_UNSET;
            if (z3) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (representationHolderM71344p.m71354h() == 0) {
                chunkHolder.f77449b = z4;
                return;
            }
            jM71351e = representationHolderM71344p.m71351e(j9);
            jM71353g = representationHolderM71344p.m71353g(j9);
            if (z3) {
                jM71355i = representationHolderM71344p.m71355i(jM71353g);
                if (jM71355i + (jM71355i - representationHolderM71344p.m71357k(jM71353g)) >= j10) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z4 &= z6;
            }
            z5 = z4;
            jM71343m = m71343m(representationHolderM71344p, mediaChunk, j4, jM71351e, jM71353g);
            if (jM71343m < jM71351e) {
                this.f77621n = new BehindLiveWindowException();
            } else {
                if (jM71343m <= jM71353g) {
                }
                chunkHolder.f77449b = z5;
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    public void maybeThrowError() throws IOException {
        IOException iOException = this.f77621n;
        if (iOException != null) {
            throw iOException;
        }
        this.f77608a.maybeThrowError();
    }

    /* JADX INFO: renamed from: n */
    protected Chunk m71345n(RepresentationHolder representationHolder, DataSource dataSource, Format format, int i3, Object obj, RangedUri rangedUri, RangedUri rangedUri2, CmcdHeadersFactory cmcdHeadersFactory) {
        RangedUri rangedUri3 = rangedUri;
        Representation representation = representationHolder.f77627b;
        if (rangedUri3 != null) {
            RangedUri rangedUriM71470a = rangedUri3.m71470a(rangedUri2, representationHolder.f77628c.f77673a);
            if (rangedUriM71470a != null) {
                rangedUri3 = rangedUriM71470a;
            }
        } else {
            rangedUri3 = rangedUri2;
        }
        return new InitializationChunk(dataSource, DashUtil.m71332a(representation, representationHolder.f77628c.f77673a, rangedUri3, 0, cmcdHeadersFactory == null ? ImmutableMap.m80234p() : cmcdHeadersFactory.m73243e("i").m73241a()), format, i3, obj, representationHolder.f77626a);
    }

    /* JADX INFO: renamed from: o */
    protected Chunk m71346o(RepresentationHolder representationHolder, DataSource dataSource, int i3, Format format, int i4, Object obj, long j3, int i5, long j4, long j5, CmcdHeadersFactory cmcdHeadersFactory) {
        Representation representation = representationHolder.f77627b;
        long jM71357k = representationHolder.m71357k(j3);
        RangedUri rangedUriM71358l = representationHolder.m71358l(j3);
        if (representationHolder.f77626a == null) {
            long jM71355i = representationHolder.m71355i(j3);
            return new SingleSampleMediaChunk(dataSource, DashUtil.m71332a(representation, representationHolder.f77628c.f77673a, rangedUriM71358l, representationHolder.m71359m(j3, j5) ? 0 : 8, cmcdHeadersFactory == null ? ImmutableMap.m80234p() : cmcdHeadersFactory.m73242d(jM71355i - jM71357k).m73243e(CmcdHeadersFactory.m73240c(this.f77618k)).m73241a()), format, i4, obj, jM71357k, jM71355i, j3, i3, format);
        }
        int i6 = 1;
        int i7 = 1;
        while (i6 < i5) {
            RangedUri rangedUriM71470a = rangedUriM71358l.m71470a(representationHolder.m71358l(((long) i6) + j3), representationHolder.f77628c.f77673a);
            if (rangedUriM71470a == null) {
                break;
            }
            i7++;
            i6++;
            rangedUriM71358l = rangedUriM71470a;
        }
        long j6 = (((long) i7) + j3) - 1;
        long jM71355i2 = representationHolder.m71355i(j6);
        long j7 = representationHolder.f77630e;
        return new ContainerMediaChunk(dataSource, DashUtil.m71332a(representation, representationHolder.f77628c.f77673a, rangedUriM71358l, representationHolder.m71359m(j6, j5) ? 0 : 8, cmcdHeadersFactory == null ? ImmutableMap.m80234p() : cmcdHeadersFactory.m73242d(jM71355i2 - jM71357k).m73243e(CmcdHeadersFactory.m73240c(this.f77618k)).m73241a()), format, i4, obj, jM71357k, jM71355i2, j4, (j7 == C16907C.TIME_UNSET || j7 > jM71355i2) ? -9223372036854775807L : j7, j3, i7, -representation.f77729d, representationHolder.f77626a);
    }

    @Override // com.google.android.exoplayer2.source.chunk.ChunkSource
    public void release() {
        for (RepresentationHolder representationHolder : this.f77617j) {
            ChunkExtractor chunkExtractor = representationHolder.f77626a;
            if (chunkExtractor != null) {
                chunkExtractor.release();
            }
        }
    }
}
