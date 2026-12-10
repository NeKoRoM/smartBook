package androidx.media3.exoplayer.hls;

import android.net.Uri;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UriUtil;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import androidx.media3.extractor.metadata.id3.PrivFrame;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes8.dex */
final class HlsMediaChunk extends MediaChunk {

    /* JADX INFO: renamed from: N */
    private static final AtomicInteger f41735N = new AtomicInteger();

    /* JADX INFO: renamed from: A */
    private final boolean f41736A;

    /* JADX INFO: renamed from: B */
    private final boolean f41737B;

    /* JADX INFO: renamed from: C */
    private final PlayerId f41738C;

    /* JADX INFO: renamed from: D */
    private final long f41739D;

    /* JADX INFO: renamed from: E */
    private HlsMediaChunkExtractor f41740E;

    /* JADX INFO: renamed from: F */
    private HlsSampleStreamWrapper f41741F;

    /* JADX INFO: renamed from: G */
    private int f41742G;

    /* JADX INFO: renamed from: H */
    private boolean f41743H;

    /* JADX INFO: renamed from: I */
    private volatile boolean f41744I;

    /* JADX INFO: renamed from: J */
    private boolean f41745J;

    /* JADX INFO: renamed from: K */
    private ImmutableList f41746K;

    /* JADX INFO: renamed from: L */
    private boolean f41747L;

    /* JADX INFO: renamed from: M */
    private boolean f41748M;

    /* JADX INFO: renamed from: k */
    public final int f41749k;

    /* JADX INFO: renamed from: l */
    public final int f41750l;

    /* JADX INFO: renamed from: m */
    public final Uri f41751m;

    /* JADX INFO: renamed from: n */
    public final boolean f41752n;

    /* JADX INFO: renamed from: o */
    public final int f41753o;

    /* JADX INFO: renamed from: p */
    private final DataSource f41754p;

    /* JADX INFO: renamed from: q */
    private final DataSpec f41755q;

    /* JADX INFO: renamed from: r */
    private final HlsMediaChunkExtractor f41756r;

    /* JADX INFO: renamed from: s */
    private final boolean f41757s;

    /* JADX INFO: renamed from: t */
    private final boolean f41758t;

    /* JADX INFO: renamed from: u */
    private final TimestampAdjuster f41759u;

    /* JADX INFO: renamed from: v */
    private final HlsExtractorFactory f41760v;

    /* JADX INFO: renamed from: w */
    private final List f41761w;

    /* JADX INFO: renamed from: x */
    private final DrmInitData f41762x;

    /* JADX INFO: renamed from: y */
    private final Id3Decoder f41763y;

    /* JADX INFO: renamed from: z */
    private final ParsableByteArray f41764z;

    private HlsMediaChunk(HlsExtractorFactory hlsExtractorFactory, DataSource dataSource, DataSpec dataSpec, Format format, boolean z2, DataSource dataSource2, DataSpec dataSpec2, boolean z3, Uri uri, List list, int i3, Object obj, long j3, long j4, long j5, int i4, boolean z4, int i5, boolean z5, boolean z6, TimestampAdjuster timestampAdjuster, long j6, DrmInitData drmInitData, HlsMediaChunkExtractor hlsMediaChunkExtractor, Id3Decoder id3Decoder, ParsableByteArray parsableByteArray, boolean z7, PlayerId playerId) {
        super(dataSource, dataSpec, format, i3, obj, j3, j4, j5);
        this.f41736A = z2;
        this.f41753o = i4;
        this.f41748M = z4;
        this.f41750l = i5;
        this.f41755q = dataSpec2;
        this.f41754p = dataSource2;
        this.f41743H = dataSpec2 != null;
        this.f41737B = z3;
        this.f41751m = uri;
        this.f41757s = z6;
        this.f41759u = timestampAdjuster;
        this.f41739D = j6;
        this.f41758t = z5;
        this.f41760v = hlsExtractorFactory;
        this.f41761w = list;
        this.f41762x = drmInitData;
        this.f41756r = hlsMediaChunkExtractor;
        this.f41763y = id3Decoder;
        this.f41764z = parsableByteArray;
        this.f41752n = z7;
        this.f41738C = playerId;
        this.f41746K = ImmutableList.m80208z();
        this.f41749k = f41735N.getAndIncrement();
    }

    /* JADX INFO: renamed from: g */
    private static DataSource m35100g(DataSource dataSource, byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return dataSource;
        }
        Assertions.m32644e(bArr2);
        return new Aes128DataSource(dataSource, bArr, bArr2);
    }

    /* JADX INFO: renamed from: h */
    public static HlsMediaChunk m35101h(HlsExtractorFactory hlsExtractorFactory, DataSource dataSource, Format format, long j3, HlsMediaPlaylist hlsMediaPlaylist, HlsChunkSource.SegmentBaseHolder segmentBaseHolder, Uri uri, List list, int i3, Object obj, boolean z2, TimestampAdjusterProvider timestampAdjusterProvider, long j4, HlsMediaChunk hlsMediaChunk, byte[] bArr, byte[] bArr2, boolean z3, PlayerId playerId, CmcdData.Factory factory) {
        DataSource dataSourceM35100g;
        DataSpec dataSpecM33130a;
        boolean z4;
        Id3Decoder id3Decoder;
        ParsableByteArray parsableByteArray;
        HlsMediaChunkExtractor hlsMediaChunkExtractor;
        HlsMediaPlaylist.SegmentBase segmentBase = segmentBaseHolder.f41728a;
        DataSpec dataSpecM33130a2 = new DataSpec.Builder().m33138i(UriUtil.m32922e(hlsMediaPlaylist.f42016a, segmentBase.f41979b)).m33137h(segmentBase.f41987k).m33136g(segmentBase.f41988l).m33131b(segmentBaseHolder.f41731d ? 8 : 0).m33130a();
        if (factory != null) {
            dataSpecM33130a2 = factory.m36752d(segmentBase.f41981d).m36751a().m36697a(dataSpecM33130a2);
        }
        DataSpec dataSpec = dataSpecM33130a2;
        boolean z5 = bArr != null;
        DataSource dataSourceM35100g2 = m35100g(dataSource, bArr, z5 ? m35103j((String) Assertions.m32644e(segmentBase.f41986j)) : null);
        HlsMediaPlaylist.Segment segment = segmentBase.f41980c;
        if (segment != null) {
            boolean z6 = bArr2 != null;
            byte[] bArrM35103j = z6 ? m35103j((String) Assertions.m32644e(segment.f41986j)) : null;
            boolean z7 = z6;
            dataSpecM33130a = new DataSpec.Builder().m33138i(UriUtil.m32922e(hlsMediaPlaylist.f42016a, segment.f41979b)).m33137h(segment.f41987k).m33136g(segment.f41988l).m33130a();
            if (factory != null) {
                dataSpecM33130a = factory.m36755g("i").m36751a().m36697a(dataSpec);
            }
            dataSourceM35100g = m35100g(dataSource, bArr2, bArrM35103j);
            z4 = z7;
        } else {
            dataSourceM35100g = null;
            dataSpecM33130a = null;
            z4 = false;
        }
        long j5 = j3 + segmentBase.f41983g;
        long j6 = j5 + segmentBase.f41981d;
        int i4 = hlsMediaPlaylist.f41959j + segmentBase.f41982f;
        if (hlsMediaChunk != null) {
            DataSpec dataSpec2 = hlsMediaChunk.f41755q;
            boolean z8 = dataSpecM33130a == dataSpec2 || (dataSpecM33130a != null && dataSpec2 != null && dataSpecM33130a.f40074a.equals(dataSpec2.f40074a) && dataSpecM33130a.f40080g == hlsMediaChunk.f41755q.f40080g);
            boolean z9 = uri.equals(hlsMediaChunk.f41751m) && hlsMediaChunk.f41745J;
            id3Decoder = hlsMediaChunk.f41763y;
            parsableByteArray = hlsMediaChunk.f41764z;
            hlsMediaChunkExtractor = (z8 && z9 && !hlsMediaChunk.f41747L && hlsMediaChunk.f41750l == i4) ? hlsMediaChunk.f41740E : null;
        } else {
            id3Decoder = new Id3Decoder();
            parsableByteArray = new ParsableByteArray(10);
            hlsMediaChunkExtractor = null;
        }
        return new HlsMediaChunk(hlsExtractorFactory, dataSourceM35100g2, dataSpec, format, z5, dataSourceM35100g, dataSpecM33130a, z4, uri, list, i3, obj, j5, j6, segmentBaseHolder.f41729b, segmentBaseHolder.f41730c, !segmentBaseHolder.f41731d, i4, segmentBase.f41989m, z2, timestampAdjusterProvider.m35238a(i4), j4, segmentBase.f41984h, hlsMediaChunkExtractor, id3Decoder, parsableByteArray, z3, playerId);
    }

    /* JADX INFO: renamed from: i */
    private void m35102i(DataSource dataSource, DataSpec dataSpec, boolean z2, boolean z3) {
        DataSpec dataSpecM33127e;
        long position;
        long j3;
        boolean z4 = false;
        if (z2) {
            z4 = this.f41742G != 0;
            dataSpecM33127e = dataSpec;
        } else {
            dataSpecM33127e = dataSpec.m33127e(this.f41742G);
        }
        try {
            DefaultExtractorInput defaultExtractorInputM35108s = m35108s(dataSource, dataSpecM33127e, z3);
            if (z4) {
                defaultExtractorInputM35108s.skipFully(this.f41742G);
            }
            while (!this.f41744I && this.f41740E.mo35052a(defaultExtractorInputM35108s)) {
                try {
                    try {
                    } catch (EOFException e3) {
                        if ((this.f43005d.f38940g & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                            throw e3;
                        }
                        this.f41740E.mo35053b();
                        position = defaultExtractorInputM35108s.getPosition();
                        j3 = dataSpec.f40080g;
                    }
                } catch (Throwable th) {
                    this.f41742G = (int) (defaultExtractorInputM35108s.getPosition() - dataSpec.f40080g);
                    throw th;
                }
            }
            position = defaultExtractorInputM35108s.getPosition();
            j3 = dataSpec.f40080g;
            this.f41742G = (int) (position - j3);
            DataSourceUtil.m33122a(dataSource);
        } catch (Throwable th2) {
            DataSourceUtil.m33122a(dataSource);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    private static byte[] m35103j(String str) {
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
    private static boolean m35104n(HlsChunkSource.SegmentBaseHolder segmentBaseHolder, HlsMediaPlaylist hlsMediaPlaylist) {
        HlsMediaPlaylist.SegmentBase segmentBase = segmentBaseHolder.f41728a;
        if (segmentBase instanceof HlsMediaPlaylist.Part) {
            return ((HlsMediaPlaylist.Part) segmentBase).f41972n || (segmentBaseHolder.f41730c == 0 && hlsMediaPlaylist.f42018c);
        }
        return hlsMediaPlaylist.f42018c;
    }

    /* JADX INFO: renamed from: p */
    private void m35105p() {
        m35102i(this.f43010i, this.f43003b, this.f41736A, true);
    }

    /* JADX INFO: renamed from: q */
    private void m35106q() {
        if (this.f41743H) {
            Assertions.m32644e(this.f41754p);
            Assertions.m32644e(this.f41755q);
            m35102i(this.f41754p, this.f41755q, this.f41737B, false);
            this.f41742G = 0;
            this.f41743H = false;
        }
    }

    /* JADX INFO: renamed from: r */
    private long m35107r(ExtractorInput extractorInput) {
        extractorInput.resetPeekPosition();
        try {
            this.f41764z.m32848Q(10);
            extractorInput.peekFully(this.f41764z.m32857e(), 0, 10);
            if (this.f41764z.m32842K() != 4801587) {
                return C16907C.TIME_UNSET;
            }
            this.f41764z.m32853V(3);
            int iM32838G = this.f41764z.m32838G();
            int i3 = iM32838G + 10;
            if (i3 > this.f41764z.m32855b()) {
                byte[] bArrM32857e = this.f41764z.m32857e();
                this.f41764z.m32848Q(i3);
                System.arraycopy(bArrM32857e, 0, this.f41764z.m32857e(), 0, 10);
            }
            extractorInput.peekFully(this.f41764z.m32857e(), 10, iM32838G);
            Metadata metadataM37525e = this.f41763y.m37525e(this.f41764z.m32857e(), iM32838G);
            if (metadataM37525e == null) {
                return C16907C.TIME_UNSET;
            }
            int iM32107e = metadataM37525e.m32107e();
            for (int i4 = 0; i4 < iM32107e; i4++) {
                Metadata.Entry entryM32106d = metadataM37525e.m32106d(i4);
                if (entryM32106d instanceof PrivFrame) {
                    PrivFrame privFrame = (PrivFrame) entryM32106d;
                    if ("com.apple.streaming.transportStreamTimestamp".equals(privFrame.f44349c)) {
                        System.arraycopy(privFrame.f44350d, 0, this.f41764z.m32857e(), 0, 8);
                        this.f41764z.m32852U(0);
                        this.f41764z.m32851T(8);
                        return this.f41764z.m32832A() & 8589934591L;
                    }
                }
            }
            return C16907C.TIME_UNSET;
        } catch (EOFException unused) {
        }
    }

    /* JADX INFO: renamed from: s */
    private DefaultExtractorInput m35108s(DataSource dataSource, DataSpec dataSpec, boolean z2) throws IOException {
        long jMo33106b = dataSource.mo33106b(dataSpec);
        if (z2) {
            try {
                this.f41759u.m32913j(this.f41757s, this.f43008g, this.f41739D);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e3) {
                throw new IOException(e3);
            }
        }
        DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(dataSource, dataSpec.f40080g, jMo33106b);
        if (this.f41740E == null) {
            long jM35107r = m35107r(defaultExtractorInput);
            defaultExtractorInput.resetPeekPosition();
            HlsMediaChunkExtractor hlsMediaChunkExtractor = this.f41756r;
            HlsMediaChunkExtractor hlsMediaChunkExtractorMo35057g = hlsMediaChunkExtractor != null ? hlsMediaChunkExtractor.mo35057g() : this.f41760v.mo35065a(dataSpec.f40074a, this.f43005d, this.f41761w, this.f41759u, dataSource.getResponseHeaders(), defaultExtractorInput, this.f41738C);
            this.f41740E = hlsMediaChunkExtractorMo35057g;
            if (hlsMediaChunkExtractorMo35057g.mo35056f()) {
                this.f41741F.m35207b0(jM35107r != C16907C.TIME_UNSET ? this.f41759u.m32906b(jM35107r) : this.f43008g);
            } else {
                this.f41741F.m35207b0(0L);
            }
            this.f41741F.m35196N();
            this.f41740E.mo35055e(this.f41741F);
        }
        this.f41741F.m35204Y(this.f41762x);
        return defaultExtractorInput;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m35109u(HlsMediaChunk hlsMediaChunk, Uri uri, HlsMediaPlaylist hlsMediaPlaylist, HlsChunkSource.SegmentBaseHolder segmentBaseHolder, long j3) {
        if (hlsMediaChunk == null) {
            return false;
        }
        if (uri.equals(hlsMediaChunk.f41751m) && hlsMediaChunk.f41745J) {
            return false;
        }
        return !m35104n(segmentBaseHolder, hlsMediaPlaylist) || j3 + segmentBaseHolder.f41728a.f41983g < hlsMediaChunk.f43009h;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public void cancelLoad() {
        this.f41744I = true;
    }

    @Override // androidx.media3.exoplayer.source.chunk.MediaChunk
    /* JADX INFO: renamed from: f */
    public boolean mo35110f() {
        return this.f41745J;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public int m35111k(int i3) {
        Assertions.m32646g(!this.f41752n);
        if (i3 >= this.f41746K.size()) {
            return 0;
        }
        return ((Integer) this.f41746K.get(i3)).intValue();
    }

    /* JADX INFO: renamed from: l */
    public void m35112l(HlsSampleStreamWrapper hlsSampleStreamWrapper, ImmutableList immutableList) {
        this.f41741F = hlsSampleStreamWrapper;
        this.f41746K = immutableList;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public void load() {
        HlsMediaChunkExtractor hlsMediaChunkExtractor;
        Assertions.m32644e(this.f41741F);
        if (this.f41740E == null && (hlsMediaChunkExtractor = this.f41756r) != null && hlsMediaChunkExtractor.mo35054d()) {
            this.f41740E = this.f41756r;
            this.f41743H = false;
        }
        m35106q();
        if (this.f41744I) {
            return;
        }
        if (!this.f41758t) {
            m35105p();
        }
        this.f41745J = !this.f41744I;
    }

    /* JADX INFO: renamed from: m */
    public void m35113m() {
        this.f41747L = true;
    }

    /* JADX INFO: renamed from: o */
    public boolean m35114o() {
        return this.f41748M;
    }

    /* JADX INFO: renamed from: t */
    public void m35115t() {
        this.f41748M = true;
    }
}
