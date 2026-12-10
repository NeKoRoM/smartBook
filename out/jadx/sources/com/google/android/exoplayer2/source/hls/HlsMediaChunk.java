package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
final class HlsMediaChunk extends MediaChunk {

    /* JADX INFO: renamed from: N */
    private static final AtomicInteger f77832N = new AtomicInteger();

    /* JADX INFO: renamed from: A */
    private final boolean f77833A;

    /* JADX INFO: renamed from: B */
    private final boolean f77834B;

    /* JADX INFO: renamed from: C */
    private final PlayerId f77835C;

    /* JADX INFO: renamed from: D */
    private final long f77836D;

    /* JADX INFO: renamed from: E */
    private HlsMediaChunkExtractor f77837E;

    /* JADX INFO: renamed from: F */
    private HlsSampleStreamWrapper f77838F;

    /* JADX INFO: renamed from: G */
    private int f77839G;

    /* JADX INFO: renamed from: H */
    private boolean f77840H;

    /* JADX INFO: renamed from: I */
    private volatile boolean f77841I;

    /* JADX INFO: renamed from: J */
    private boolean f77842J;

    /* JADX INFO: renamed from: K */
    private ImmutableList f77843K;

    /* JADX INFO: renamed from: L */
    private boolean f77844L;

    /* JADX INFO: renamed from: M */
    private boolean f77845M;

    /* JADX INFO: renamed from: k */
    public final int f77846k;

    /* JADX INFO: renamed from: l */
    public final int f77847l;

    /* JADX INFO: renamed from: m */
    public final Uri f77848m;

    /* JADX INFO: renamed from: n */
    public final boolean f77849n;

    /* JADX INFO: renamed from: o */
    public final int f77850o;

    /* JADX INFO: renamed from: p */
    private final DataSource f77851p;

    /* JADX INFO: renamed from: q */
    private final DataSpec f77852q;

    /* JADX INFO: renamed from: r */
    private final HlsMediaChunkExtractor f77853r;

    /* JADX INFO: renamed from: s */
    private final boolean f77854s;

    /* JADX INFO: renamed from: t */
    private final boolean f77855t;

    /* JADX INFO: renamed from: u */
    private final TimestampAdjuster f77856u;

    /* JADX INFO: renamed from: v */
    private final HlsExtractorFactory f77857v;

    /* JADX INFO: renamed from: w */
    private final List f77858w;

    /* JADX INFO: renamed from: x */
    private final DrmInitData f77859x;

    /* JADX INFO: renamed from: y */
    private final Id3Decoder f77860y;

    /* JADX INFO: renamed from: z */
    private final ParsableByteArray f77861z;

    private HlsMediaChunk(HlsExtractorFactory hlsExtractorFactory, DataSource dataSource, DataSpec dataSpec, Format format, boolean z2, DataSource dataSource2, DataSpec dataSpec2, boolean z3, Uri uri, List list, int i3, Object obj, long j3, long j4, long j5, int i4, boolean z4, int i5, boolean z5, boolean z6, TimestampAdjuster timestampAdjuster, long j6, DrmInitData drmInitData, HlsMediaChunkExtractor hlsMediaChunkExtractor, Id3Decoder id3Decoder, ParsableByteArray parsableByteArray, boolean z7, PlayerId playerId) {
        super(dataSource, dataSpec, format, i3, obj, j3, j4, j5);
        this.f77833A = z2;
        this.f77850o = i4;
        this.f77845M = z4;
        this.f77847l = i5;
        this.f77852q = dataSpec2;
        this.f77851p = dataSource2;
        this.f77840H = dataSpec2 != null;
        this.f77834B = z3;
        this.f77848m = uri;
        this.f77854s = z6;
        this.f77856u = timestampAdjuster;
        this.f77836D = j6;
        this.f77855t = z5;
        this.f77857v = hlsExtractorFactory;
        this.f77858w = list;
        this.f77859x = drmInitData;
        this.f77853r = hlsMediaChunkExtractor;
        this.f77860y = id3Decoder;
        this.f77861z = parsableByteArray;
        this.f77849n = z7;
        this.f77835C = playerId;
        this.f77843K = ImmutableList.m80208z();
        this.f77846k = f77832N.getAndIncrement();
    }

    /* JADX INFO: renamed from: g */
    private static DataSource m71544g(DataSource dataSource, byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return dataSource;
        }
        Assertions.m73586e(bArr2);
        return new Aes128DataSource(dataSource, bArr, bArr2);
    }

    /* JADX INFO: renamed from: h */
    public static HlsMediaChunk m71545h(HlsExtractorFactory hlsExtractorFactory, DataSource dataSource, Format format, long j3, HlsMediaPlaylist hlsMediaPlaylist, HlsChunkSource.SegmentBaseHolder segmentBaseHolder, Uri uri, List list, int i3, Object obj, boolean z2, TimestampAdjusterProvider timestampAdjusterProvider, long j4, HlsMediaChunk hlsMediaChunk, byte[] bArr, byte[] bArr2, boolean z3, PlayerId playerId, CmcdHeadersFactory cmcdHeadersFactory) {
        DataSpec dataSpecM73294a;
        DataSource dataSourceM71544g;
        boolean z4;
        Id3Decoder id3Decoder;
        ParsableByteArray parsableByteArray;
        HlsMediaChunkExtractor hlsMediaChunkExtractor;
        HlsMediaPlaylist.SegmentBase segmentBase = segmentBaseHolder.f77825a;
        DataSpec dataSpecM73294a2 = new DataSpec.Builder().m73302i(UriUtil.m73956e(hlsMediaPlaylist.f78114a, segmentBase.f78077b)).m73301h(segmentBase.f78085k).m73300g(segmentBase.f78086l).m73295b(segmentBaseHolder.f77828d ? 8 : 0).m73298e(cmcdHeadersFactory == null ? ImmutableMap.m80234p() : cmcdHeadersFactory.m73242d(segmentBase.f78079d).m73241a()).m73294a();
        boolean z5 = bArr != null;
        DataSource dataSourceM71544g2 = m71544g(dataSource, bArr, z5 ? m71547j((String) Assertions.m73586e(segmentBase.f78084j)) : null);
        HlsMediaPlaylist.Segment segment = segmentBase.f78078c;
        if (segment != null) {
            boolean z6 = bArr2 != null;
            byte[] bArrM71547j = z6 ? m71547j((String) Assertions.m73586e(segment.f78084j)) : null;
            dataSpecM73294a = new DataSpec.Builder().m73302i(UriUtil.m73956e(hlsMediaPlaylist.f78114a, segment.f78077b)).m73301h(segment.f78085k).m73300g(segment.f78086l).m73298e(cmcdHeadersFactory == null ? ImmutableMap.m80234p() : cmcdHeadersFactory.m73243e("i").m73241a()).m73294a();
            dataSourceM71544g = m71544g(dataSource, bArr2, bArrM71547j);
            z4 = z6;
        } else {
            dataSpecM73294a = null;
            dataSourceM71544g = null;
            z4 = false;
        }
        long j5 = j3 + segmentBase.f78081g;
        long j6 = j5 + segmentBase.f78079d;
        int i4 = hlsMediaPlaylist.f78057j + segmentBase.f78080f;
        if (hlsMediaChunk != null) {
            DataSpec dataSpec = hlsMediaChunk.f77852q;
            boolean z7 = dataSpecM73294a == dataSpec || (dataSpecM73294a != null && dataSpec != null && dataSpecM73294a.f80035a.equals(dataSpec.f80035a) && dataSpecM73294a.f80041g == hlsMediaChunk.f77852q.f80041g);
            boolean z8 = uri.equals(hlsMediaChunk.f77848m) && hlsMediaChunk.f77842J;
            id3Decoder = hlsMediaChunk.f77860y;
            parsableByteArray = hlsMediaChunk.f77861z;
            hlsMediaChunkExtractor = (z7 && z8 && !hlsMediaChunk.f77844L && hlsMediaChunk.f77847l == i4) ? hlsMediaChunk.f77837E : null;
        } else {
            id3Decoder = new Id3Decoder();
            parsableByteArray = new ParsableByteArray(10);
            hlsMediaChunkExtractor = null;
        }
        return new HlsMediaChunk(hlsExtractorFactory, dataSourceM71544g2, dataSpecM73294a2, format, z5, dataSourceM71544g, dataSpecM73294a, z4, uri, list, i3, obj, j5, j6, segmentBaseHolder.f77826b, segmentBaseHolder.f77827c, !segmentBaseHolder.f77828d, i4, segmentBase.f78087m, z2, timestampAdjusterProvider.m71655a(i4), j4, segmentBase.f78082h, hlsMediaChunkExtractor, id3Decoder, parsableByteArray, z3, playerId);
    }

    /* JADX INFO: renamed from: i */
    private void m71546i(DataSource dataSource, DataSpec dataSpec, boolean z2, boolean z3) {
        DataSpec dataSpecM73292e;
        long position;
        long j3;
        boolean z4 = false;
        if (z2) {
            z4 = this.f77839G != 0;
            dataSpecM73292e = dataSpec;
        } else {
            dataSpecM73292e = dataSpec.m73292e(this.f77839G);
        }
        try {
            DefaultExtractorInput defaultExtractorInputM71552s = m71552s(dataSource, dataSpecM73292e, z3);
            if (z4) {
                defaultExtractorInputM71552s.skipFully(this.f77839G);
            }
            while (!this.f77841I && this.f77837E.mo71500a(defaultExtractorInputM71552s)) {
                try {
                    try {
                    } catch (EOFException e3) {
                        if ((this.f77442d.f73590g & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                            throw e3;
                        }
                        this.f77837E.mo71501b();
                        position = defaultExtractorInputM71552s.getPosition();
                        j3 = dataSpec.f80041g;
                    }
                } catch (Throwable th) {
                    this.f77839G = (int) (defaultExtractorInputM71552s.getPosition() - dataSpec.f80041g);
                    throw th;
                }
            }
            position = defaultExtractorInputM71552s.getPosition();
            j3 = dataSpec.f80041g;
            this.f77839G = (int) (position - j3);
            DataSourceUtil.m73287a(dataSource);
        } catch (Throwable th2) {
            DataSourceUtil.m73287a(dataSource);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    private static byte[] m71547j(String str) {
        if (Ascii.m79169e(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    /* JADX INFO: renamed from: n */
    private static boolean m71548n(HlsChunkSource.SegmentBaseHolder segmentBaseHolder, HlsMediaPlaylist hlsMediaPlaylist) {
        HlsMediaPlaylist.SegmentBase segmentBase = segmentBaseHolder.f77825a;
        if (segmentBase instanceof HlsMediaPlaylist.Part) {
            return ((HlsMediaPlaylist.Part) segmentBase).f78070n || (segmentBaseHolder.f77827c == 0 && hlsMediaPlaylist.f78116c);
        }
        return hlsMediaPlaylist.f78116c;
    }

    /* JADX INFO: renamed from: p */
    private void m71549p() {
        m71546i(this.f77447i, this.f77440b, this.f77833A, true);
    }

    /* JADX INFO: renamed from: q */
    private void m71550q() {
        if (this.f77840H) {
            Assertions.m73586e(this.f77851p);
            Assertions.m73586e(this.f77852q);
            m71546i(this.f77851p, this.f77852q, this.f77834B, false);
            this.f77839G = 0;
            this.f77840H = false;
        }
    }

    /* JADX INFO: renamed from: r */
    private long m71551r(ExtractorInput extractorInput) {
        extractorInput.resetPeekPosition();
        try {
            this.f77861z.m73849Q(10);
            extractorInput.peekFully(this.f77861z.m73858e(), 0, 10);
            if (this.f77861z.m73843K() != 4801587) {
                return C16907C.TIME_UNSET;
            }
            this.f77861z.m73854V(3);
            int iM73839G = this.f77861z.m73839G();
            int i3 = iM73839G + 10;
            if (i3 > this.f77861z.m73856b()) {
                byte[] bArrM73858e = this.f77861z.m73858e();
                this.f77861z.m73849Q(i3);
                System.arraycopy(bArrM73858e, 0, this.f77861z.m73858e(), 0, 10);
            }
            extractorInput.peekFully(this.f77861z.m73858e(), 10, iM73839G);
            Metadata metadataM70345e = this.f77860y.m70345e(this.f77861z.m73858e(), iM73839G);
            if (metadataM70345e == null) {
                return C16907C.TIME_UNSET;
            }
            int iM70272e = metadataM70345e.m70272e();
            for (int i4 = 0; i4 < iM70272e; i4++) {
                Metadata.Entry entryM70271d = metadataM70345e.m70271d(i4);
                if (entryM70271d instanceof PrivFrame) {
                    PrivFrame privFrame = (PrivFrame) entryM70271d;
                    if ("com.apple.streaming.transportStreamTimestamp".equals(privFrame.f76629c)) {
                        System.arraycopy(privFrame.f76630d, 0, this.f77861z.m73858e(), 0, 8);
                        this.f77861z.m73853U(0);
                        this.f77861z.m73852T(8);
                        return this.f77861z.m73833A() & 8589934591L;
                    }
                }
            }
            return C16907C.TIME_UNSET;
        } catch (EOFException unused) {
        }
    }

    /* JADX INFO: renamed from: s */
    private DefaultExtractorInput m71552s(DataSource dataSource, DataSpec dataSpec, boolean z2) throws IOException {
        long jMo70779b = dataSource.mo70779b(dataSpec);
        if (z2) {
            try {
                this.f77856u.m73947i(this.f77854s, this.f77445g, this.f77836D);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e3) {
                throw new IOException(e3);
            }
        }
        DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(dataSource, dataSpec.f80041g, jMo70779b);
        if (this.f77837E == null) {
            long jM71551r = m71551r(defaultExtractorInput);
            defaultExtractorInput.resetPeekPosition();
            HlsMediaChunkExtractor hlsMediaChunkExtractor = this.f77853r;
            HlsMediaChunkExtractor hlsMediaChunkExtractorMo71505g = hlsMediaChunkExtractor != null ? hlsMediaChunkExtractor.mo71505g() : this.f77857v.mo71513a(dataSpec.f80035a, this.f77442d, this.f77858w, this.f77856u, dataSource.getResponseHeaders(), defaultExtractorInput, this.f77835C);
            this.f77837E = hlsMediaChunkExtractorMo71505g;
            if (hlsMediaChunkExtractorMo71505g.mo71504f()) {
                this.f77838F.m71635a0(jM71551r != C16907C.TIME_UNSET ? this.f77856u.m73941b(jM71551r) : this.f77445g);
            } else {
                this.f77838F.m71635a0(0L);
            }
            this.f77838F.m71625L();
            this.f77837E.mo71502c(this.f77838F);
        }
        this.f77838F.m71633X(this.f77859x);
        return defaultExtractorInput;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m71553u(HlsMediaChunk hlsMediaChunk, Uri uri, HlsMediaPlaylist hlsMediaPlaylist, HlsChunkSource.SegmentBaseHolder segmentBaseHolder, long j3) {
        if (hlsMediaChunk == null) {
            return false;
        }
        if (uri.equals(hlsMediaChunk.f77848m) && hlsMediaChunk.f77842J) {
            return false;
        }
        return !m71548n(segmentBaseHolder, hlsMediaPlaylist) || j3 + segmentBaseHolder.f77825a.f78081g < hlsMediaChunk.f77446h;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void cancelLoad() {
        this.f77841I = true;
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunk
    /* JADX INFO: renamed from: f */
    public boolean mo71219f() {
        return this.f77842J;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public int m71554k(int i3) {
        Assertions.m73588g(!this.f77849n);
        if (i3 >= this.f77843K.size()) {
            return 0;
        }
        return ((Integer) this.f77843K.get(i3)).intValue();
    }

    /* JADX INFO: renamed from: l */
    public void m71555l(HlsSampleStreamWrapper hlsSampleStreamWrapper, ImmutableList immutableList) {
        this.f77838F = hlsSampleStreamWrapper;
        this.f77843K = immutableList;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void load() {
        HlsMediaChunkExtractor hlsMediaChunkExtractor;
        Assertions.m73586e(this.f77838F);
        if (this.f77837E == null && (hlsMediaChunkExtractor = this.f77853r) != null && hlsMediaChunkExtractor.mo71503d()) {
            this.f77837E = this.f77853r;
            this.f77840H = false;
        }
        m71550q();
        if (this.f77841I) {
            return;
        }
        if (!this.f77855t) {
            m71549p();
        }
        this.f77842J = !this.f77841I;
    }

    /* JADX INFO: renamed from: m */
    public void m71556m() {
        this.f77844L = true;
    }

    /* JADX INFO: renamed from: o */
    public boolean m71557o() {
        return this.f77845M;
    }

    /* JADX INFO: renamed from: t */
    public void m71558t() {
        this.f77845M = true;
    }
}
