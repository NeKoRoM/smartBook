package androidx.media3.exoplayer.source.mediaparser;

import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaParser;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import androidx.media3.common.DataReader;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.MediaFormatUtil;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.AbstractC2951j;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.DummyExtractorOutput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.TrackOutput;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
@RequiresApi
@SuppressLint({"Override"})
@UnstableApi
public final class OutputConsumerAdapterV30 implements MediaParser.OutputConsumer {

    /* JADX INFO: renamed from: u */
    private static final Pair f43081u = Pair.create(MediaParser.SeekPoint.START, MediaParser.SeekPoint.START);

    /* JADX INFO: renamed from: v */
    private static final Pattern f43082v = Pattern.compile("pattern \\(encrypt: (\\d+), skip: (\\d+)\\)");

    /* JADX INFO: renamed from: a */
    private final ArrayList f43083a;

    /* JADX INFO: renamed from: b */
    private final ArrayList f43084b;

    /* JADX INFO: renamed from: c */
    private final ArrayList f43085c;

    /* JADX INFO: renamed from: d */
    private final ArrayList f43086d;

    /* JADX INFO: renamed from: e */
    private final DataReaderAdapter f43087e;

    /* JADX INFO: renamed from: f */
    private final boolean f43088f;

    /* JADX INFO: renamed from: g */
    private final int f43089g;

    /* JADX INFO: renamed from: h */
    private final Format f43090h;

    /* JADX INFO: renamed from: i */
    private ExtractorOutput f43091i;

    /* JADX INFO: renamed from: j */
    private MediaParser.SeekMap f43092j;

    /* JADX INFO: renamed from: k */
    private MediaParser.SeekMap f43093k;

    /* JADX INFO: renamed from: l */
    private String f43094l;

    /* JADX INFO: renamed from: m */
    private ChunkIndex f43095m;

    /* JADX INFO: renamed from: n */
    private TimestampAdjuster f43096n;

    /* JADX INFO: renamed from: o */
    private List f43097o;

    /* JADX INFO: renamed from: p */
    private int f43098p;

    /* JADX INFO: renamed from: q */
    private long f43099q;

    /* JADX INFO: renamed from: r */
    private boolean f43100r;

    /* JADX INFO: renamed from: s */
    private boolean f43101s;

    /* JADX INFO: renamed from: t */
    private boolean f43102t;

    /* JADX INFO: loaded from: classes10.dex */
    private static final class DataReaderAdapter implements DataReader {

        /* JADX INFO: renamed from: a */
        public MediaParser.InputReader f43103a;

        private DataReaderAdapter() {
        }

        @Override // androidx.media3.common.DataReader
        public int read(byte[] bArr, int i3, int i4) {
            return AbstractC2969n.m36409a(Util.m32999i(this.f43103a)).read(bArr, i3, i4);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class SeekMapAdapter implements SeekMap {

        /* JADX INFO: renamed from: a */
        private final MediaParser.SeekMap f43104a;

        public SeekMapAdapter(MediaParser.SeekMap seekMap) {
            this.f43104a = seekMap;
        }

        /* JADX INFO: renamed from: b */
        private static SeekPoint m36395b(MediaParser.SeekPoint seekPoint) {
            return new SeekPoint(seekPoint.timeMicros, seekPoint.position);
        }

        @Override // androidx.media3.extractor.SeekMap
        public long getDurationUs() {
            long durationMicros = this.f43104a.getDurationMicros();
            return durationMicros != -2147483648L ? durationMicros : C16907C.TIME_UNSET;
        }

        @Override // androidx.media3.extractor.SeekMap
        public SeekMap.SeekPoints getSeekPoints(long j3) {
            Pair seekPoints = this.f43104a.getSeekPoints(j3);
            Object obj = seekPoints.first;
            return obj == seekPoints.second ? new SeekMap.SeekPoints(m36395b(AbstractC2951j.m36366a(obj))) : new SeekMap.SeekPoints(m36395b(AbstractC2951j.m36366a(obj)), m36395b(AbstractC2951j.m36366a(seekPoints.second)));
        }

        @Override // androidx.media3.extractor.SeekMap
        public boolean isSeekable() {
            return this.f43104a.isSeekable();
        }
    }

    public OutputConsumerAdapterV30() {
        this(null, -2, false);
    }

    public OutputConsumerAdapterV30(Format format, int i3, boolean z2) {
        this.f43088f = z2;
        this.f43090h = format;
        this.f43089g = i3;
        this.f43083a = new ArrayList();
        this.f43084b = new ArrayList();
        this.f43085c = new ArrayList();
        this.f43086d = new ArrayList();
        this.f43087e = new DataReaderAdapter();
        this.f43091i = new DummyExtractorOutput();
        this.f43099q = C16907C.TIME_UNSET;
        this.f43097o = ImmutableList.m80208z();
    }

    /* JADX INFO: renamed from: b */
    private void m36375b(int i3) {
        for (int size = this.f43083a.size(); size <= i3; size++) {
            this.f43083a.add(null);
            this.f43084b.add(null);
            this.f43085c.add(null);
            this.f43086d.add(null);
        }
    }

    /* JADX INFO: renamed from: d */
    private static int m36376d(MediaFormat mediaFormat, String str, int i3) {
        if (mediaFormat.getInteger(str, 0) != 0) {
            return i3;
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    private static List m36377e(MediaFormat mediaFormat) {
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (true) {
            StringBuilder sb = new StringBuilder();
            sb.append("csd-");
            int i4 = i3 + 1;
            sb.append(i3);
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer(sb.toString());
            if (byteBuffer == null) {
                return arrayList;
            }
            arrayList.add(MediaFormatUtil.m32783a(byteBuffer));
            i3 = i4;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: f */
    private static String m36378f(String str) {
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case -2063506020:
                if (str.equals("android.media.mediaparser.Mp4Parser")) {
                    b3 = 0;
                }
                break;
            case -1870824006:
                if (str.equals("android.media.mediaparser.OggParser")) {
                    b3 = 1;
                }
                break;
            case -1566427438:
                if (str.equals("android.media.mediaparser.TsParser")) {
                    b3 = 2;
                }
                break;
            case -900207883:
                if (str.equals("android.media.mediaparser.AdtsParser")) {
                    b3 = 3;
                }
                break;
            case -589864617:
                if (str.equals("android.media.mediaparser.WavParser")) {
                    b3 = 4;
                }
                break;
            case 52265814:
                if (str.equals("android.media.mediaparser.PsParser")) {
                    b3 = 5;
                }
                break;
            case 116768877:
                if (str.equals("android.media.mediaparser.FragmentedMp4Parser")) {
                    b3 = 6;
                }
                break;
            case 376876796:
                if (str.equals("android.media.mediaparser.Ac3Parser")) {
                    b3 = 7;
                }
                break;
            case 703268017:
                if (str.equals("android.media.mediaparser.AmrParser")) {
                    b3 = 8;
                }
                break;
            case 768643067:
                if (str.equals("android.media.mediaparser.FlacParser")) {
                    b3 = 9;
                }
                break;
            case 965962719:
                if (str.equals("android.media.mediaparser.MatroskaParser")) {
                    b3 = 10;
                }
                break;
            case 1264380477:
                if (str.equals("android.media.mediaparser.Ac4Parser")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1343957595:
                if (str.equals("android.media.mediaparser.Mp3Parser")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 2063134683:
                if (str.equals("android.media.mediaparser.FlvParser")) {
                    b3 = Ascii.f52480CR;
                }
                break;
        }
        switch (b3) {
            case 0:
            case 6:
                return MimeTypes.VIDEO_MP4;
            case 1:
                return "audio/ogg";
            case 2:
                return "video/mp2t";
            case 3:
                return MimeTypes.AUDIO_AAC;
            case 4:
                return MimeTypes.AUDIO_RAW;
            case 5:
                return "video/mp2p";
            case 7:
                return MimeTypes.AUDIO_AC3;
            case 8:
                return "audio/amr";
            case 9:
                return MimeTypes.AUDIO_FLAC;
            case 10:
                return "video/webm";
            case 11:
                return "audio/ac4";
            case 12:
                return MimeTypes.AUDIO_MPEG;
            case 13:
                return "video/x-flv";
            default:
                throw new IllegalArgumentException("Illegal parser name: " + str);
        }
    }

    /* JADX INFO: renamed from: i */
    private static int m36379i(MediaFormat mediaFormat) {
        return m36376d(mediaFormat, "is-forced-subtitle", 2) | m36376d(mediaFormat, "is-autoselect", 4) | m36376d(mediaFormat, "is-default", 1);
    }

    /* JADX INFO: renamed from: j */
    private void m36380j() {
        if (!this.f43100r || this.f43101s) {
            return;
        }
        int size = this.f43083a.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.f43083a.get(i3) == null) {
                return;
            }
        }
        this.f43091i.endTracks();
        this.f43101s = true;
    }

    /* JADX INFO: renamed from: k */
    private boolean m36381k(MediaFormat mediaFormat) {
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("chunk-index-int-sizes");
        if (byteBuffer == null) {
            return false;
        }
        IntBuffer intBufferAsIntBuffer = byteBuffer.asIntBuffer();
        LongBuffer longBufferAsLongBuffer = ((ByteBuffer) Assertions.m32644e(mediaFormat.getByteBuffer("chunk-index-long-offsets"))).asLongBuffer();
        LongBuffer longBufferAsLongBuffer2 = ((ByteBuffer) Assertions.m32644e(mediaFormat.getByteBuffer("chunk-index-long-us-durations"))).asLongBuffer();
        LongBuffer longBufferAsLongBuffer3 = ((ByteBuffer) Assertions.m32644e(mediaFormat.getByteBuffer("chunk-index-long-us-times"))).asLongBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        long[] jArr = new long[longBufferAsLongBuffer.remaining()];
        long[] jArr2 = new long[longBufferAsLongBuffer2.remaining()];
        long[] jArr3 = new long[longBufferAsLongBuffer3.remaining()];
        intBufferAsIntBuffer.get(iArr);
        longBufferAsLongBuffer.get(jArr);
        longBufferAsLongBuffer2.get(jArr2);
        longBufferAsLongBuffer3.get(jArr3);
        ChunkIndex chunkIndex = new ChunkIndex(iArr, jArr, jArr2, jArr3);
        this.f43095m = chunkIndex;
        this.f43091i.mo35208c(chunkIndex);
        return true;
    }

    /* JADX INFO: renamed from: q */
    private TrackOutput.CryptoData m36382q(int i3, MediaCodec.CryptoInfo cryptoInfo) {
        int i4;
        int i5;
        if (cryptoInfo == null) {
            return null;
        }
        if (((MediaCodec.CryptoInfo) this.f43085c.get(i3)) == cryptoInfo) {
            return (TrackOutput.CryptoData) Assertions.m32644e((TrackOutput.CryptoData) this.f43086d.get(i3));
        }
        try {
            Matcher matcher = f43082v.matcher(cryptoInfo.toString());
            matcher.find();
            i4 = Integer.parseInt((String) Util.m32999i(matcher.group(1)));
            i5 = Integer.parseInt((String) Util.m32999i(matcher.group(2)));
        } catch (RuntimeException e3) {
            Log.m32762d("OConsumerAdapterV30", "Unexpected error while parsing CryptoInfo: " + cryptoInfo, e3);
            i4 = 0;
            i5 = 0;
        }
        TrackOutput.CryptoData cryptoData = new TrackOutput.CryptoData(cryptoInfo.mode, cryptoInfo.key, i4, i5);
        this.f43085c.set(i3, cryptoInfo);
        this.f43086d.set(i3, cryptoData);
        return cryptoData;
    }

    /* JADX INFO: renamed from: r */
    private static DrmInitData m36383r(String str, android.media.DrmInitData drmInitData) {
        if (drmInitData == null) {
            return null;
        }
        int schemeInitDataCount = drmInitData.getSchemeInitDataCount();
        DrmInitData.SchemeData[] schemeDataArr = new DrmInitData.SchemeData[schemeInitDataCount];
        for (int i3 = 0; i3 < schemeInitDataCount; i3++) {
            android.media.DrmInitData.SchemeInitData schemeInitDataAt = drmInitData.getSchemeInitDataAt(i3);
            schemeDataArr[i3] = new DrmInitData.SchemeData(schemeInitDataAt.uuid, schemeInitDataAt.mimeType, schemeInitDataAt.data);
        }
        return new DrmInitData(str, schemeDataArr);
    }

    /* JADX INFO: renamed from: s */
    private Format m36384s(MediaParser.TrackData trackData) {
        MediaFormat mediaFormat = trackData.mediaFormat;
        String string = mediaFormat.getString("mime");
        int integer = mediaFormat.getInteger("caption-service-number", -1);
        Format.Builder builderM31883I = new Format.Builder().m31891Q(m36383r(mediaFormat.getString("crypto-mode-fourcc"), trackData.drmInitData)).m31888N(this.f43094l).m31904d0(mediaFormat.getInteger("bitrate", -1)).m31885K(mediaFormat.getInteger("channel-count", -1)).m31887M(MediaFormatUtil.m32784b(mediaFormat)).m31909i0(string).m31886L(mediaFormat.getString("codecs-string")).m31894T(mediaFormat.getFloat("frame-rate", -1.0f)).m31916p0(mediaFormat.getInteger("width", -1)).m31895U(mediaFormat.getInteger("height", -1)).m31898X(m36377e(mediaFormat)).m31900Z(mediaFormat.getString("language")).m31901a0(mediaFormat.getInteger("max-input-size", -1)).m31903c0(mediaFormat.getInteger("exo-pcm-encoding", -1)).m31908h0(mediaFormat.getInteger("rotation-degrees", 0)).m31910j0(mediaFormat.getInteger("sample-rate", -1)).m31911k0(m36379i(mediaFormat)).m31892R(mediaFormat.getInteger("encoder-delay", 0)).m31893S(mediaFormat.getInteger("encoder-padding", 0)).m31905e0(mediaFormat.getFloat("pixel-width-height-ratio-float", 1.0f)).m31913m0(mediaFormat.getLong("subsample-offset-us-long", Long.MAX_VALUE)).m31883I(integer);
        for (int i3 = 0; i3 < this.f43097o.size(); i3++) {
            Format format = (Format) this.f43097o.get(i3);
            if (Util.m32981c(format.f38947n, string) && format.f38930F == integer) {
                builderM31883I.m31900Z(format.f38938d).m31907g0(format.f38940g).m31911k0(format.f38939f).m31899Y(format.f38937c).m31902b0(format.f38945l);
                break;
            }
        }
        return builderM31883I.m31882H();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    /* JADX INFO: renamed from: t */
    private static int m36385t(String str) {
        if (str == null) {
            return -1;
        }
        switch (str) {
            case "metadata":
                return 5;
            case "unknown":
                return -1;
            case "text":
                return 3;
            case "audio":
                return 1;
            case "video":
                return 2;
            default:
                return androidx.media3.common.MimeTypes.m32123k(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m36386a() {
        this.f43102t = true;
    }

    /* JADX INFO: renamed from: c */
    public MediaParser.SeekMap m36387c() {
        return this.f43092j;
    }

    /* JADX INFO: renamed from: g */
    public Format[] m36388g() {
        if (!this.f43100r) {
            return null;
        }
        Format[] formatArr = new Format[this.f43084b.size()];
        for (int i3 = 0; i3 < this.f43084b.size(); i3++) {
            formatArr[i3] = (Format) Assertions.m32644e((Format) this.f43084b.get(i3));
        }
        return formatArr;
    }

    /* JADX INFO: renamed from: h */
    public Pair m36389h(long j3) {
        MediaParser.SeekMap seekMap = this.f43093k;
        return seekMap != null ? seekMap.getSeekPoints(j3) : f43081u;
    }

    /* JADX INFO: renamed from: l */
    public void m36390l(ExtractorOutput extractorOutput) {
        this.f43091i = extractorOutput;
    }

    /* JADX INFO: renamed from: m */
    public void m36391m(List list) {
        this.f43097o = list;
    }

    /* JADX INFO: renamed from: n */
    public void m36392n(long j3) {
        this.f43099q = j3;
    }

    /* JADX INFO: renamed from: o */
    public void m36393o(String str) {
        this.f43094l = m36378f(str);
    }

    @Override // android.media.MediaParser.OutputConsumer
    public void onSampleCompleted(int i3, long j3, int i4, int i5, int i6, MediaCodec.CryptoInfo cryptoInfo) {
        long j4 = this.f43099q;
        if (j4 == C16907C.TIME_UNSET || j3 < j4) {
            TimestampAdjuster timestampAdjuster = this.f43096n;
            if (timestampAdjuster != null) {
                j3 = timestampAdjuster.m32905a(j3);
            }
            ((TrackOutput) Assertions.m32644e((TrackOutput) this.f43083a.get(i3))).mo35225f(j3, i4, i5, i6, m36382q(i3, cryptoInfo));
        }
    }

    @Override // android.media.MediaParser.OutputConsumer
    public void onSampleDataFound(int i3, MediaParser.InputReader inputReader) {
        m36375b(i3);
        this.f43087e.f43103a = inputReader;
        TrackOutput trackOutputTrack = (TrackOutput) this.f43083a.get(i3);
        if (trackOutputTrack == null) {
            trackOutputTrack = this.f43091i.track(i3, -1);
            this.f43083a.set(i3, trackOutputTrack);
        }
        trackOutputTrack.mo35224e(this.f43087e, (int) inputReader.getLength(), true);
    }

    @Override // android.media.MediaParser.OutputConsumer
    public void onSeekMapFound(MediaParser.SeekMap seekMap) {
        SeekMap seekMapAdapter;
        if (this.f43088f && this.f43092j == null) {
            this.f43092j = seekMap;
            return;
        }
        this.f43093k = seekMap;
        long durationMicros = seekMap.getDurationMicros();
        ExtractorOutput extractorOutput = this.f43091i;
        if (this.f43102t) {
            if (durationMicros == -2147483648L) {
                durationMicros = C16907C.TIME_UNSET;
            }
            seekMapAdapter = new SeekMap.Unseekable(durationMicros);
        } else {
            seekMapAdapter = new SeekMapAdapter(seekMap);
        }
        extractorOutput.mo35208c(seekMapAdapter);
    }

    @Override // android.media.MediaParser.OutputConsumer
    public void onTrackCountFound(int i3) {
        this.f43100r = true;
        m36380j();
    }

    @Override // android.media.MediaParser.OutputConsumer
    public void onTrackDataFound(int i3, MediaParser.TrackData trackData) {
        if (m36381k(trackData.mediaFormat)) {
            return;
        }
        m36375b(i3);
        TrackOutput trackOutput = (TrackOutput) this.f43083a.get(i3);
        if (trackOutput == null) {
            String string = trackData.mediaFormat.getString("track-type-string");
            int iM36385t = m36385t(string != null ? string : trackData.mediaFormat.getString("mime"));
            if (iM36385t == this.f43089g) {
                this.f43098p = i3;
            }
            TrackOutput trackOutputTrack = this.f43091i.track(i3, iM36385t);
            this.f43083a.set(i3, trackOutputTrack);
            if (string != null) {
                return;
            } else {
                trackOutput = trackOutputTrack;
            }
        }
        Format formatM36384s = m36384s(trackData);
        Format format = this.f43090h;
        trackOutput.mo35223d((format == null || i3 != this.f43098p) ? formatM36384s : formatM36384s.m31848k(format));
        this.f43084b.set(i3, formatM36384s);
        m36380j();
    }

    /* JADX INFO: renamed from: p */
    public void m36394p(TimestampAdjuster timestampAdjuster) {
        this.f43096n = timestampAdjuster;
    }
}
