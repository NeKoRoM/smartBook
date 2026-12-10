package com.google.android.exoplayer2.source.mediaparser;

import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaParser;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.source.AbstractC2951j;
import androidx.media3.exoplayer.source.mediaparser.AbstractC2969n;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.DummyExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MediaFormatUtil;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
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

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
@SuppressLint({"Override"})
@Deprecated
public final class OutputConsumerAdapterV30 implements MediaParser.OutputConsumer {

    /* JADX INFO: renamed from: u */
    private static final Pair f78188u = Pair.create(MediaParser.SeekPoint.START, MediaParser.SeekPoint.START);

    /* JADX INFO: renamed from: v */
    private static final Pattern f78189v = Pattern.compile("pattern \\(encrypt: (\\d+), skip: (\\d+)\\)");

    /* JADX INFO: renamed from: a */
    private final ArrayList f78190a;

    /* JADX INFO: renamed from: b */
    private final ArrayList f78191b;

    /* JADX INFO: renamed from: c */
    private final ArrayList f78192c;

    /* JADX INFO: renamed from: d */
    private final ArrayList f78193d;

    /* JADX INFO: renamed from: e */
    private final DataReaderAdapter f78194e;

    /* JADX INFO: renamed from: f */
    private final boolean f78195f;

    /* JADX INFO: renamed from: g */
    private final int f78196g;

    /* JADX INFO: renamed from: h */
    private final Format f78197h;

    /* JADX INFO: renamed from: i */
    private ExtractorOutput f78198i;

    /* JADX INFO: renamed from: j */
    private MediaParser.SeekMap f78199j;

    /* JADX INFO: renamed from: k */
    private MediaParser.SeekMap f78200k;

    /* JADX INFO: renamed from: l */
    private String f78201l;

    /* JADX INFO: renamed from: m */
    private ChunkIndex f78202m;

    /* JADX INFO: renamed from: n */
    private TimestampAdjuster f78203n;

    /* JADX INFO: renamed from: o */
    private List f78204o;

    /* JADX INFO: renamed from: p */
    private int f78205p;

    /* JADX INFO: renamed from: q */
    private long f78206q;

    /* JADX INFO: renamed from: r */
    private boolean f78207r;

    /* JADX INFO: renamed from: s */
    private boolean f78208s;

    /* JADX INFO: renamed from: t */
    private boolean f78209t;

    /* JADX INFO: loaded from: classes7.dex */
    private static final class DataReaderAdapter implements DataReader {

        /* JADX INFO: renamed from: a */
        public MediaParser.InputReader f78210a;

        private DataReaderAdapter() {
        }

        @Override // com.google.android.exoplayer2.upstream.DataReader
        public int read(byte[] bArr, int i3, int i4) {
            return AbstractC2969n.m36409a(Util.m74036j(this.f78210a)).read(bArr, i3, i4);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class SeekMapAdapter implements SeekMap {

        /* JADX INFO: renamed from: a */
        private final MediaParser.SeekMap f78211a;

        public SeekMapAdapter(MediaParser.SeekMap seekMap) {
            this.f78211a = seekMap;
        }

        /* JADX INFO: renamed from: b */
        private static SeekPoint m71802b(MediaParser.SeekPoint seekPoint) {
            return new SeekPoint(seekPoint.timeMicros, seekPoint.position);
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public long getDurationUs() {
            long durationMicros = this.f78211a.getDurationMicros();
            return durationMicros != -2147483648L ? durationMicros : C16907C.TIME_UNSET;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public SeekMap.SeekPoints getSeekPoints(long j3) {
            Pair seekPoints = this.f78211a.getSeekPoints(j3);
            Object obj = seekPoints.first;
            return obj == seekPoints.second ? new SeekMap.SeekPoints(m71802b(AbstractC2951j.m36366a(obj))) : new SeekMap.SeekPoints(m71802b(AbstractC2951j.m36366a(obj)), m71802b(AbstractC2951j.m36366a(seekPoints.second)));
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public boolean isSeekable() {
            return this.f78211a.isSeekable();
        }
    }

    public OutputConsumerAdapterV30() {
        this(null, -2, false);
    }

    public OutputConsumerAdapterV30(Format format, int i3, boolean z2) {
        this.f78195f = z2;
        this.f78197h = format;
        this.f78196g = i3;
        this.f78190a = new ArrayList();
        this.f78191b = new ArrayList();
        this.f78192c = new ArrayList();
        this.f78193d = new ArrayList();
        this.f78194e = new DataReaderAdapter();
        this.f78198i = new DummyExtractorOutput();
        this.f78206q = C16907C.TIME_UNSET;
        this.f78204o = ImmutableList.m80208z();
    }

    /* JADX INFO: renamed from: b */
    private void m71781b(int i3) {
        for (int size = this.f78190a.size(); size <= i3; size++) {
            this.f78190a.add(null);
            this.f78191b.add(null);
            this.f78192c.add(null);
            this.f78193d.add(null);
        }
    }

    /* JADX INFO: renamed from: e */
    private static int m71782e(MediaFormat mediaFormat, String str, int i3) {
        if (mediaFormat.getInteger(str, 0) != 0) {
            return i3;
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    private static List m71783f(MediaFormat mediaFormat) {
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
            arrayList.add(MediaFormatUtil.m73752a(byteBuffer));
            i3 = i4;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: g */
    private static String m71784g(String str) {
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

    /* JADX INFO: renamed from: j */
    private static int m71785j(MediaFormat mediaFormat) {
        return m71782e(mediaFormat, "is-forced-subtitle", 2) | m71782e(mediaFormat, "is-autoselect", 4) | m71782e(mediaFormat, "is-default", 1);
    }

    /* JADX INFO: renamed from: k */
    private void m71786k() {
        if (!this.f78207r || this.f78208s) {
            return;
        }
        int size = this.f78190a.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.f78190a.get(i3) == null) {
                return;
            }
        }
        this.f78198i.endTracks();
        this.f78208s = true;
    }

    /* JADX INFO: renamed from: l */
    private boolean m71787l(MediaFormat mediaFormat) {
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("chunk-index-int-sizes");
        if (byteBuffer == null) {
            return false;
        }
        IntBuffer intBufferAsIntBuffer = byteBuffer.asIntBuffer();
        LongBuffer longBufferAsLongBuffer = ((ByteBuffer) Assertions.m73586e(mediaFormat.getByteBuffer("chunk-index-long-offsets"))).asLongBuffer();
        LongBuffer longBufferAsLongBuffer2 = ((ByteBuffer) Assertions.m73586e(mediaFormat.getByteBuffer("chunk-index-long-us-durations"))).asLongBuffer();
        LongBuffer longBufferAsLongBuffer3 = ((ByteBuffer) Assertions.m73586e(mediaFormat.getByteBuffer("chunk-index-long-us-times"))).asLongBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        long[] jArr = new long[longBufferAsLongBuffer.remaining()];
        long[] jArr2 = new long[longBufferAsLongBuffer2.remaining()];
        long[] jArr3 = new long[longBufferAsLongBuffer3.remaining()];
        intBufferAsIntBuffer.get(iArr);
        longBufferAsLongBuffer.get(jArr);
        longBufferAsLongBuffer2.get(jArr2);
        longBufferAsLongBuffer3.get(jArr3);
        ChunkIndex chunkIndex = new ChunkIndex(iArr, jArr, jArr2, jArr3);
        this.f78202m = chunkIndex;
        this.f78198i.mo69328e(chunkIndex);
        return true;
    }

    /* JADX INFO: renamed from: r */
    private TrackOutput.CryptoData m71788r(int i3, MediaCodec.CryptoInfo cryptoInfo) {
        int i4;
        int i5;
        if (cryptoInfo == null) {
            return null;
        }
        if (((MediaCodec.CryptoInfo) this.f78192c.get(i3)) == cryptoInfo) {
            return (TrackOutput.CryptoData) Assertions.m73586e((TrackOutput.CryptoData) this.f78193d.get(i3));
        }
        try {
            Matcher matcher = f78189v.matcher(cryptoInfo.toString());
            matcher.find();
            i4 = Integer.parseInt((String) Util.m74036j(matcher.group(1)));
            i5 = Integer.parseInt((String) Util.m74036j(matcher.group(2)));
        } catch (RuntimeException e3) {
            Log.m73737d("OConsumerAdapterV30", "Unexpected error while parsing CryptoInfo: " + cryptoInfo, e3);
            i4 = 0;
            i5 = 0;
        }
        TrackOutput.CryptoData cryptoData = new TrackOutput.CryptoData(cryptoInfo.mode, cryptoInfo.key, i4, i5);
        this.f78192c.set(i3, cryptoInfo);
        this.f78193d.set(i3, cryptoData);
        return cryptoData;
    }

    /* JADX INFO: renamed from: s */
    private static DrmInitData m71789s(String str, android.media.DrmInitData drmInitData) {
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

    /* JADX INFO: renamed from: t */
    private Format m71790t(MediaParser.TrackData trackData) {
        MediaFormat mediaFormat = trackData.mediaFormat;
        String string = mediaFormat.getString("mime");
        int integer = mediaFormat.getInteger("caption-service-number", -1);
        Format.Builder builderM67609H = new Format.Builder().m67616O(m71789s(mediaFormat.getString("crypto-mode-fourcc"), trackData.drmInitData)).m67614M(this.f78201l).m67629b0(mediaFormat.getInteger("bitrate", -1)).m67611J(mediaFormat.getInteger("channel-count", -1)).m67613L(MediaFormatUtil.m73753b(mediaFormat)).m67634g0(string).m67612K(mediaFormat.getString("codecs-string")).m67619R(mediaFormat.getFloat("frame-rate", -1.0f)).m67641n0(mediaFormat.getInteger("width", -1)).m67620S(mediaFormat.getInteger("height", -1)).m67623V(m71783f(mediaFormat)).m67625X(mediaFormat.getString("language")).m67626Y(mediaFormat.getInteger("max-input-size", -1)).m67628a0(mediaFormat.getInteger("exo-pcm-encoding", -1)).m67633f0(mediaFormat.getInteger("rotation-degrees", 0)).m67635h0(mediaFormat.getInteger("sample-rate", -1)).m67636i0(m71785j(mediaFormat)).m67617P(mediaFormat.getInteger("encoder-delay", 0)).m67618Q(mediaFormat.getInteger("encoder-padding", 0)).m67630c0(mediaFormat.getFloat("pixel-width-height-ratio-float", 1.0f)).m67638k0(mediaFormat.getLong("subsample-offset-us-long", Long.MAX_VALUE)).m67609H(integer);
        for (int i3 = 0; i3 < this.f78204o.size(); i3++) {
            Format format = (Format) this.f78204o.get(i3);
            if (Util.m74015c(format.f73597n, string) && format.f73581F == integer) {
                builderM67609H.m67625X(format.f73588d).m67632e0(format.f73590g).m67636i0(format.f73589f).m67624W(format.f73587c).m67627Z(format.f73595l);
                break;
            }
        }
        return builderM67609H.m67608G();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    /* JADX INFO: renamed from: u */
    private static int m71791u(String str) {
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
                return com.google.android.exoplayer2.util.MimeTypes.m73774k(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m71792a() {
        this.f78209t = true;
    }

    /* JADX INFO: renamed from: c */
    public ChunkIndex m71793c() {
        return this.f78202m;
    }

    /* JADX INFO: renamed from: d */
    public MediaParser.SeekMap m71794d() {
        return this.f78199j;
    }

    /* JADX INFO: renamed from: h */
    public Format[] m71795h() {
        if (!this.f78207r) {
            return null;
        }
        Format[] formatArr = new Format[this.f78191b.size()];
        for (int i3 = 0; i3 < this.f78191b.size(); i3++) {
            formatArr[i3] = (Format) Assertions.m73586e((Format) this.f78191b.get(i3));
        }
        return formatArr;
    }

    /* JADX INFO: renamed from: i */
    public Pair m71796i(long j3) {
        MediaParser.SeekMap seekMap = this.f78200k;
        return seekMap != null ? seekMap.getSeekPoints(j3) : f78188u;
    }

    /* JADX INFO: renamed from: m */
    public void m71797m(ExtractorOutput extractorOutput) {
        this.f78198i = extractorOutput;
    }

    /* JADX INFO: renamed from: n */
    public void m71798n(List list) {
        this.f78204o = list;
    }

    /* JADX INFO: renamed from: o */
    public void m71799o(long j3) {
        this.f78206q = j3;
    }

    @Override // android.media.MediaParser.OutputConsumer
    public void onSampleCompleted(int i3, long j3, int i4, int i5, int i6, MediaCodec.CryptoInfo cryptoInfo) {
        long j4 = this.f78206q;
        if (j4 == C16907C.TIME_UNSET || j3 < j4) {
            TimestampAdjuster timestampAdjuster = this.f78203n;
            if (timestampAdjuster != null) {
                j3 = timestampAdjuster.m73940a(j3);
            }
            ((TrackOutput) Assertions.m73586e((TrackOutput) this.f78190a.get(i3))).mo69333e(j3, i4, i5, i6, m71788r(i3, cryptoInfo));
        }
    }

    @Override // android.media.MediaParser.OutputConsumer
    public void onSampleDataFound(int i3, MediaParser.InputReader inputReader) {
        m71781b(i3);
        this.f78194e.f78210a = inputReader;
        TrackOutput trackOutputTrack = (TrackOutput) this.f78190a.get(i3);
        if (trackOutputTrack == null) {
            trackOutputTrack = this.f78198i.track(i3, -1);
            this.f78190a.set(i3, trackOutputTrack);
        }
        trackOutputTrack.mo69330b(this.f78194e, (int) inputReader.getLength(), true);
    }

    @Override // android.media.MediaParser.OutputConsumer
    public void onSeekMapFound(MediaParser.SeekMap seekMap) {
        SeekMap seekMapAdapter;
        if (this.f78195f && this.f78199j == null) {
            this.f78199j = seekMap;
            return;
        }
        this.f78200k = seekMap;
        long durationMicros = seekMap.getDurationMicros();
        ExtractorOutput extractorOutput = this.f78198i;
        if (this.f78209t) {
            if (durationMicros == -2147483648L) {
                durationMicros = C16907C.TIME_UNSET;
            }
            seekMapAdapter = new SeekMap.Unseekable(durationMicros);
        } else {
            seekMapAdapter = new SeekMapAdapter(seekMap);
        }
        extractorOutput.mo69328e(seekMapAdapter);
    }

    @Override // android.media.MediaParser.OutputConsumer
    public void onTrackCountFound(int i3) {
        this.f78207r = true;
        m71786k();
    }

    @Override // android.media.MediaParser.OutputConsumer
    public void onTrackDataFound(int i3, MediaParser.TrackData trackData) {
        if (m71787l(trackData.mediaFormat)) {
            return;
        }
        m71781b(i3);
        TrackOutput trackOutput = (TrackOutput) this.f78190a.get(i3);
        if (trackOutput == null) {
            String string = trackData.mediaFormat.getString("track-type-string");
            int iM71791u = m71791u(string != null ? string : trackData.mediaFormat.getString("mime"));
            if (iM71791u == this.f78196g) {
                this.f78205p = i3;
            }
            TrackOutput trackOutputTrack = this.f78198i.track(i3, iM71791u);
            this.f78190a.set(i3, trackOutputTrack);
            if (string != null) {
                return;
            } else {
                trackOutput = trackOutputTrack;
            }
        }
        Format formatM71790t = m71790t(trackData);
        Format format = this.f78197h;
        trackOutput.mo69332d((format == null || i3 != this.f78205p) ? formatM71790t : formatM71790t.m67575k(format));
        this.f78191b.set(i3, formatM71790t);
        m71786k();
    }

    /* JADX INFO: renamed from: p */
    public void m71800p(String str) {
        this.f78201l = m71784g(str);
    }

    /* JADX INFO: renamed from: q */
    public void m71801q(TimestampAdjuster timestampAdjuster) {
        this.f78203n = timestampAdjuster;
    }
}
