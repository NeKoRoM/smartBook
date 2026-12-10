package androidx.media3.extractor.mp4;

import android.util.Pair;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.Mp4LocationData;
import androidx.media3.container.Mp4TimestampData;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.AvcConfig;
import androidx.media3.extractor.DolbyVisionConfig;
import androidx.media3.extractor.ExtractorUtil;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.HevcConfig;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.extractor.VorbisUtil;
import androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry;
import com.google.android.gms.drive.DriveFile;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class AtomParsers {

    /* JADX INFO: renamed from: a */
    private static final byte[] f44579a = Util.m33018o0("OpusHead");

    /* JADX INFO: loaded from: classes8.dex */
    private static final class ChunkIterator {

        /* JADX INFO: renamed from: a */
        public final int f44580a;

        /* JADX INFO: renamed from: b */
        public int f44581b;

        /* JADX INFO: renamed from: c */
        public int f44582c;

        /* JADX INFO: renamed from: d */
        public long f44583d;

        /* JADX INFO: renamed from: e */
        private final boolean f44584e;

        /* JADX INFO: renamed from: f */
        private final ParsableByteArray f44585f;

        /* JADX INFO: renamed from: g */
        private final ParsableByteArray f44586g;

        /* JADX INFO: renamed from: h */
        private int f44587h;

        /* JADX INFO: renamed from: i */
        private int f44588i;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z2) throws ParserException {
            this.f44586g = parsableByteArray;
            this.f44585f = parsableByteArray2;
            this.f44584e = z2;
            parsableByteArray2.m32852U(12);
            this.f44580a = parsableByteArray2.m32843L();
            parsableByteArray.m32852U(12);
            this.f44588i = parsableByteArray.m32843L();
            ExtractorUtil.m37255a(parsableByteArray.m32867q() == 1, "first_chunk must be 1");
            this.f44581b = -1;
        }

        /* JADX INFO: renamed from: a */
        public boolean m37711a() {
            int i3 = this.f44581b + 1;
            this.f44581b = i3;
            if (i3 == this.f44580a) {
                return false;
            }
            this.f44583d = this.f44584e ? this.f44585f.m32844M() : this.f44585f.m32841J();
            if (this.f44581b == this.f44587h) {
                this.f44582c = this.f44586g.m32843L();
                this.f44586g.m32853V(4);
                int i4 = this.f44588i - 1;
                this.f44588i = i4;
                this.f44587h = i4 > 0 ? this.f44586g.m32843L() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class EsdsData {

        /* JADX INFO: renamed from: a */
        private final String f44589a;

        /* JADX INFO: renamed from: b */
        private final byte[] f44590b;

        /* JADX INFO: renamed from: c */
        private final long f44591c;

        /* JADX INFO: renamed from: d */
        private final long f44592d;

        public EsdsData(String str, byte[] bArr, long j3, long j4) {
            this.f44589a = str;
            this.f44590b = bArr;
            this.f44591c = j3;
            this.f44592d = j4;
        }
    }

    private interface SampleSizeBox {
        /* JADX INFO: renamed from: a */
        int mo37716a();

        int getSampleCount();

        int readNextSampleSize();
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class StsdData {

        /* JADX INFO: renamed from: a */
        public final TrackEncryptionBox[] f44593a;

        /* JADX INFO: renamed from: b */
        public Format f44594b;

        /* JADX INFO: renamed from: c */
        public int f44595c;

        /* JADX INFO: renamed from: d */
        public int f44596d = 0;

        public StsdData(int i3) {
            this.f44593a = new TrackEncryptionBox[i3];
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class StszSampleSizeBox implements SampleSizeBox {

        /* JADX INFO: renamed from: a */
        private final int f44597a;

        /* JADX INFO: renamed from: b */
        private final int f44598b;

        /* JADX INFO: renamed from: c */
        private final ParsableByteArray f44599c;

        public StszSampleSizeBox(Atom.LeafAtom leafAtom, Format format) {
            ParsableByteArray parsableByteArray = leafAtom.f44578b;
            this.f44599c = parsableByteArray;
            parsableByteArray.m32852U(12);
            int iM32843L = parsableByteArray.m32843L();
            if (MimeTypes.AUDIO_RAW.equals(format.f38947n)) {
                int iM32991f0 = Util.m32991f0(format.f38927C, format.f38925A);
                if (iM32843L == 0 || iM32843L % iM32991f0 != 0) {
                    Log.m32767i("AtomParsers", "Audio sample size mismatch. stsd sample size: " + iM32991f0 + ", stsz sample size: " + iM32843L);
                    iM32843L = iM32991f0;
                }
            }
            this.f44597a = iM32843L == 0 ? -1 : iM32843L;
            this.f44598b = parsableByteArray.m32843L();
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        /* JADX INFO: renamed from: a */
        public int mo37716a() {
            return this.f44597a;
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.f44598b;
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i3 = this.f44597a;
            return i3 == -1 ? this.f44599c.m32843L() : i3;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class Stz2SampleSizeBox implements SampleSizeBox {

        /* JADX INFO: renamed from: a */
        private final ParsableByteArray f44600a;

        /* JADX INFO: renamed from: b */
        private final int f44601b;

        /* JADX INFO: renamed from: c */
        private final int f44602c;

        /* JADX INFO: renamed from: d */
        private int f44603d;

        /* JADX INFO: renamed from: e */
        private int f44604e;

        public Stz2SampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.f44578b;
            this.f44600a = parsableByteArray;
            parsableByteArray.m32852U(12);
            this.f44602c = parsableByteArray.m32843L() & 255;
            this.f44601b = parsableByteArray.m32843L();
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        /* JADX INFO: renamed from: a */
        public int mo37716a() {
            return -1;
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.f44601b;
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i3 = this.f44602c;
            if (i3 == 8) {
                return this.f44600a.m32839H();
            }
            if (i3 == 16) {
                return this.f44600a.m32845N();
            }
            int i4 = this.f44603d;
            this.f44603d = i4 + 1;
            if (i4 % 2 != 0) {
                return this.f44604e & 15;
            }
            int iM32839H = this.f44600a.m32839H();
            this.f44604e = iM32839H;
            return (iM32839H & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class TkhdData {

        /* JADX INFO: renamed from: a */
        private final int f44605a;

        /* JADX INFO: renamed from: b */
        private final long f44606b;

        /* JADX INFO: renamed from: c */
        private final int f44607c;

        public TkhdData(int i3, long j3, int i4) {
            this.f44605a = i3;
            this.f44606b = j3;
            this.f44607c = i4;
        }
    }

    /* JADX INFO: renamed from: A */
    private static Track m37679A(Atom.ContainerAtom containerAtom, Atom.LeafAtom leafAtom, long j3, DrmInitData drmInitData, boolean z2, boolean z3) throws ParserException {
        long[] jArr;
        long[] jArr2;
        Atom.ContainerAtom containerAtomM37677f;
        Pair pairM37693i;
        Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom) Assertions.m32644e(containerAtom.m37677f(1835297121));
        int iM37689e = m37689e(m37696l(((Atom.LeafAtom) Assertions.m32644e(containerAtom2.m37678g(1751411826))).f44578b));
        if (iM37689e == -1) {
            return null;
        }
        TkhdData tkhdDataM37710z = m37710z(((Atom.LeafAtom) Assertions.m32644e(containerAtom.m37678g(1953196132))).f44578b);
        long jM32960S0 = C16907C.TIME_UNSET;
        long j4 = j3 == C16907C.TIME_UNSET ? tkhdDataM37710z.f44606b : j3;
        long j5 = m37701q(leafAtom.f44578b).f39980d;
        if (j4 != C16907C.TIME_UNSET) {
            jM32960S0 = Util.m32960S0(j4, 1000000L, j5);
        }
        long j6 = jM32960S0;
        Atom.ContainerAtom containerAtom3 = (Atom.ContainerAtom) Assertions.m32644e(((Atom.ContainerAtom) Assertions.m32644e(containerAtom2.m37677f(1835626086))).m37677f(1937007212));
        Pair pairM37698n = m37698n(((Atom.LeafAtom) Assertions.m32644e(containerAtom2.m37678g(1835296868))).f44578b);
        Atom.LeafAtom leafAtomM37678g = containerAtom3.m37678g(1937011556);
        if (leafAtomM37678g == null) {
            throw ParserException.m32133a("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        StsdData stsdDataM37708x = m37708x(leafAtomM37678g.f44578b, tkhdDataM37710z.f44605a, tkhdDataM37710z.f44607c, (String) pairM37698n.second, drmInitData, z3);
        if (z2 || (containerAtomM37677f = containerAtom.m37677f(1701082227)) == null || (pairM37693i = m37693i(containerAtomM37677f)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairM37693i.first;
            jArr2 = (long[]) pairM37693i.second;
            jArr = jArr3;
        }
        if (stsdDataM37708x.f44594b == null) {
            return null;
        }
        return new Track(tkhdDataM37710z.f44605a, iM37689e, ((Long) pairM37698n.first).longValue(), j5, j6, stsdDataM37708x.f44594b, stsdDataM37708x.f44596d, stsdDataM37708x.f44593a, stsdDataM37708x.f44595c, jArr, jArr2);
    }

    /* JADX INFO: renamed from: B */
    public static List m37680B(Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder, long j3, DrmInitData drmInitData, boolean z2, boolean z3, Function function) {
        Track track;
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < containerAtom.f44577d.size(); i3++) {
            Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom) containerAtom.f44577d.get(i3);
            if (containerAtom2.f44574a == 1953653099 && (track = (Track) function.apply(m37679A(containerAtom2, (Atom.LeafAtom) Assertions.m32644e(containerAtom.m37678g(1836476516)), j3, drmInitData, z2, z3))) != null) {
                arrayList.add(m37707w(track, (Atom.ContainerAtom) Assertions.m32644e(((Atom.ContainerAtom) Assertions.m32644e(((Atom.ContainerAtom) Assertions.m32644e(containerAtom2.m37677f(1835297121))).m37677f(1835626086))).m37677f(1937007212)), gaplessInfoHolder));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: C */
    public static Metadata m37681C(Atom.LeafAtom leafAtom) {
        ParsableByteArray parsableByteArray = leafAtom.f44578b;
        parsableByteArray.m32852U(8);
        Metadata metadata = new Metadata(new Metadata.Entry[0]);
        while (parsableByteArray.m32854a() >= 8) {
            int iM32858f = parsableByteArray.m32858f();
            int iM32867q = parsableByteArray.m32867q();
            int iM32867q2 = parsableByteArray.m32867q();
            if (iM32867q2 == 1835365473) {
                parsableByteArray.m32852U(iM32858f);
                metadata = metadata.m32104b(m37682D(parsableByteArray, iM32858f + iM32867q));
            } else if (iM32867q2 == 1936553057) {
                parsableByteArray.m32852U(iM32858f);
                metadata = metadata.m32104b(m37706v(parsableByteArray, iM32858f + iM32867q));
            } else if (iM32867q2 == -1451722374) {
                metadata = metadata.m32104b(m37684F(parsableByteArray));
            }
            parsableByteArray.m32852U(iM32858f + iM32867q);
        }
        return metadata;
    }

    /* JADX INFO: renamed from: D */
    private static Metadata m37682D(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.m32853V(8);
        m37690f(parsableByteArray);
        while (parsableByteArray.m32858f() < i3) {
            int iM32858f = parsableByteArray.m32858f();
            int iM32867q = parsableByteArray.m32867q();
            if (parsableByteArray.m32867q() == 1768715124) {
                parsableByteArray.m32852U(iM32858f);
                return m37697m(parsableByteArray, iM32858f + iM32867q);
            }
            parsableByteArray.m32852U(iM32858f + iM32867q);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:94:0x01ec  */
    /* JADX INFO: renamed from: E */
    private static void m37683E(ParsableByteArray parsableByteArray, int i3, int i4, int i5, int i6, int i7, DrmInitData drmInitData, StsdData stsdData, int i8) throws ParserException {
        String str;
        List list;
        float f3;
        int i9;
        int i10;
        String str2;
        int i11 = i4;
        int i12 = i5;
        DrmInitData drmInitDataM31817c = drmInitData;
        StsdData stsdData2 = stsdData;
        parsableByteArray.m32852U(i11 + 16);
        parsableByteArray.m32853V(16);
        int iM32845N = parsableByteArray.m32845N();
        int iM32845N2 = parsableByteArray.m32845N();
        parsableByteArray.m32853V(50);
        int iM32858f = parsableByteArray.m32858f();
        int iIntValue = i3;
        if (iIntValue == 1701733238) {
            Pair pairM37704t = m37704t(parsableByteArray, i11, i12);
            if (pairM37704t != null) {
                iIntValue = ((Integer) pairM37704t.first).intValue();
                drmInitDataM31817c = drmInitDataM31817c == null ? null : drmInitDataM31817c.m31817c(((TrackEncryptionBox) pairM37704t.second).f44726b);
                stsdData2.f44593a[i8] = (TrackEncryptionBox) pairM37704t.second;
            }
            parsableByteArray.m32852U(iM32858f);
        }
        String str3 = MimeTypes.VIDEO_H263;
        if (iIntValue == 1831958048) {
            str = MimeTypes.VIDEO_MPEG;
        } else {
            str = iIntValue == 1211250227 ? MimeTypes.VIDEO_H263 : null;
        }
        float fM37702r = 1.0f;
        List listM80194A = null;
        String str4 = null;
        byte[] bArrM37703s = null;
        int i13 = -1;
        int iM31788k = -1;
        int i14 = -1;
        int iM31789l = -1;
        ByteBuffer byteBufferM37685a = null;
        int i15 = 8;
        int i16 = 8;
        EsdsData esdsDataM37694j = null;
        boolean z2 = false;
        while (iM32858f - i11 < i12) {
            parsableByteArray.m32852U(iM32858f);
            int iM32858f2 = parsableByteArray.m32858f();
            int iM32867q = parsableByteArray.m32867q();
            if (iM32867q == 0 && parsableByteArray.m32858f() - i11 == i12) {
                break;
            }
            ExtractorUtil.m37255a(iM32867q > 0, "childAtomSize must be positive");
            int iM32867q2 = parsableByteArray.m32867q();
            if (iM32867q2 == 1635148611) {
                ExtractorUtil.m37255a(str == null, null);
                parsableByteArray.m32852U(iM32858f2 + 8);
                AvcConfig avcConfigM37182b = AvcConfig.m37182b(parsableByteArray);
                listM80194A = avcConfigM37182b.f43946a;
                stsdData2.f44595c = avcConfigM37182b.f43947b;
                if (!z2) {
                    fM37702r = avcConfigM37182b.f43955j;
                }
                str4 = avcConfigM37182b.f43956k;
                int i17 = avcConfigM37182b.f43952g;
                int i18 = avcConfigM37182b.f43953h;
                int i19 = avcConfigM37182b.f43954i;
                int i20 = avcConfigM37182b.f43950e;
                i16 = avcConfigM37182b.f43951f;
                i15 = i20;
                drmInitDataM31817c = drmInitDataM31817c;
                iM32845N2 = iM32845N2;
                iIntValue = iIntValue;
                i14 = i18;
                iM31789l = i19;
                iM31788k = i17;
                str = "video/avc";
            } else if (iM32867q2 == 1752589123) {
                ExtractorUtil.m37255a(str == null, null);
                parsableByteArray.m32852U(iM32858f2 + 8);
                HevcConfig hevcConfigM37295a = HevcConfig.m37295a(parsableByteArray);
                listM80194A = hevcConfigM37295a.f44054a;
                stsdData2.f44595c = hevcConfigM37295a.f44055b;
                if (!z2) {
                    fM37702r = hevcConfigM37295a.f44063j;
                }
                str4 = hevcConfigM37295a.f44064k;
                int i21 = hevcConfigM37295a.f44060g;
                int i22 = hevcConfigM37295a.f44061h;
                int i23 = hevcConfigM37295a.f44062i;
                int i24 = hevcConfigM37295a.f44058e;
                i16 = hevcConfigM37295a.f44059f;
                drmInitDataM31817c = drmInitDataM31817c;
                iM32845N2 = iM32845N2;
                i14 = i22;
                iIntValue = iIntValue;
                iM31789l = i23;
                i15 = i24;
                str = "video/hevc";
                iM31788k = i21;
            } else {
                if (iM32867q2 == 1685480259 || iM32867q2 == 1685485123) {
                    drmInitDataM31817c = drmInitDataM31817c;
                    iM32845N2 = iM32845N2;
                    iIntValue = iIntValue;
                    list = listM80194A;
                    f3 = fM37702r;
                    i9 = iM31788k;
                    i10 = iM31789l;
                    DolbyVisionConfig dolbyVisionConfigM37247a = DolbyVisionConfig.m37247a(parsableByteArray);
                    if (dolbyVisionConfigM37247a != null) {
                        str4 = dolbyVisionConfigM37247a.f44024c;
                        str = "video/dolby-vision";
                    }
                } else {
                    if (iM32867q2 == 1987076931) {
                        ExtractorUtil.m37255a(str == null, null);
                        str2 = iIntValue == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                        parsableByteArray.m32852U(iM32858f2 + 12);
                        parsableByteArray.m32853V(2);
                        int iM32839H = parsableByteArray.m32839H();
                        i15 = iM32839H >> 4;
                        boolean z3 = (iM32839H & 1) != 0;
                        int iM32839H2 = parsableByteArray.m32839H();
                        int iM32839H3 = parsableByteArray.m32839H();
                        iM31788k = ColorInfo.m31788k(iM32839H2);
                        i14 = z3 ? 1 : 2;
                        iM31789l = ColorInfo.m31789l(iM32839H3);
                    } else if (iM32867q2 == 1635135811) {
                        ExtractorUtil.m37255a(str == null, null);
                        parsableByteArray.m32852U(iM32858f2 + 8);
                        parsableByteArray.m32853V(1);
                        int iM32839H4 = parsableByteArray.m32839H() >> 5;
                        int iM32839H5 = parsableByteArray.m32839H();
                        boolean z4 = ((iM32839H5 >> 6) & 1) != 0;
                        if (iM32839H4 == 2 && z4) {
                            if ((1 & (iM32839H5 >> 5)) != 0) {
                                i15 = 12;
                            } else {
                                i15 = 10;
                            }
                        } else if (iM32839H4 <= 2) {
                            if (z4) {
                                i15 = 10;
                            } else {
                                i15 = 8;
                            }
                        }
                        str2 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                    } else if (iM32867q2 == 1668050025) {
                        if (byteBufferM37685a == null) {
                            byteBufferM37685a = m37685a();
                        }
                        ByteBuffer byteBuffer = byteBufferM37685a;
                        byteBuffer.position(21);
                        byteBuffer.putShort(parsableByteArray.m32835D());
                        byteBuffer.putShort(parsableByteArray.m32835D());
                        byteBufferM37685a = byteBuffer;
                    } else if (iM32867q2 == 1835295606) {
                        if (byteBufferM37685a == null) {
                            byteBufferM37685a = m37685a();
                        }
                        ByteBuffer byteBuffer2 = byteBufferM37685a;
                        short sM32835D = parsableByteArray.m32835D();
                        short sM32835D2 = parsableByteArray.m32835D();
                        short sM32835D3 = parsableByteArray.m32835D();
                        short sM32835D4 = parsableByteArray.m32835D();
                        short sM32835D5 = parsableByteArray.m32835D();
                        short sM32835D6 = parsableByteArray.m32835D();
                        List list2 = listM80194A;
                        short sM32835D7 = parsableByteArray.m32835D();
                        float f4 = fM37702r;
                        short sM32835D8 = parsableByteArray.m32835D();
                        long jM32841J = parsableByteArray.m32841J();
                        long jM32841J2 = parsableByteArray.m32841J();
                        byteBuffer2.position(1);
                        byteBuffer2.putShort(sM32835D5);
                        byteBuffer2.putShort(sM32835D6);
                        byteBuffer2.putShort(sM32835D);
                        byteBuffer2.putShort(sM32835D2);
                        byteBuffer2.putShort(sM32835D3);
                        byteBuffer2.putShort(sM32835D4);
                        byteBuffer2.putShort(sM32835D7);
                        byteBuffer2.putShort(sM32835D8);
                        byteBuffer2.putShort((short) (jM32841J / 10000));
                        byteBuffer2.putShort((short) (jM32841J2 / 10000));
                        byteBufferM37685a = byteBuffer2;
                        listM80194A = list2;
                        fM37702r = f4;
                    } else {
                        drmInitDataM31817c = drmInitDataM31817c;
                        iM32845N2 = iM32845N2;
                        iIntValue = iIntValue;
                        list = listM80194A;
                        f3 = fM37702r;
                        if (iM32867q2 == 1681012275) {
                            ExtractorUtil.m37255a(str == null, null);
                            str = str3;
                        } else if (iM32867q2 == 1702061171) {
                            ExtractorUtil.m37255a(str == null, null);
                            esdsDataM37694j = m37694j(parsableByteArray, iM32858f2);
                            String str5 = esdsDataM37694j.f44589a;
                            byte[] bArr = esdsDataM37694j.f44590b;
                            listM80194A = bArr != null ? ImmutableList.m80194A(bArr) : list;
                            str = str5;
                            fM37702r = f3;
                        } else if (iM32867q2 == 1885434736) {
                            fM37702r = m37702r(parsableByteArray, iM32858f2);
                            listM80194A = list;
                            z2 = true;
                        } else if (iM32867q2 == 1937126244) {
                            bArrM37703s = m37703s(parsableByteArray, iM32858f2, iM32867q);
                        } else if (iM32867q2 == 1936995172) {
                            int iM32839H6 = parsableByteArray.m32839H();
                            parsableByteArray.m32853V(3);
                            if (iM32839H6 == 0) {
                                int iM32839H7 = parsableByteArray.m32839H();
                                if (iM32839H7 == 0) {
                                    i13 = 0;
                                } else if (iM32839H7 == 1) {
                                    i13 = 1;
                                } else if (iM32839H7 == 2) {
                                    i13 = 2;
                                } else if (iM32839H7 == 3) {
                                    i13 = 3;
                                }
                            }
                        } else {
                            i9 = iM31788k;
                            if (iM32867q2 == 1668246642) {
                                i10 = iM31789l;
                                if (i9 == -1 && i10 == -1) {
                                    int iM32867q3 = parsableByteArray.m32867q();
                                    if (iM32867q3 == 1852009592 || iM32867q3 == 1852009571) {
                                        int iM32845N3 = parsableByteArray.m32845N();
                                        int iM32845N4 = parsableByteArray.m32845N();
                                        parsableByteArray.m32853V(2);
                                        boolean z5 = iM32867q == 19 && (parsableByteArray.m32839H() & 128) != 0;
                                        iM31788k = ColorInfo.m31788k(iM32845N3);
                                        i14 = z5 ? 1 : 2;
                                        iM31789l = ColorInfo.m31789l(iM32845N4);
                                    } else {
                                        Log.m32767i("AtomParsers", "Unsupported color type: " + Atom.m37672a(iM32867q3));
                                    }
                                }
                                listM80194A = list;
                                fM37702r = f3;
                            } else {
                                i10 = iM31789l;
                            }
                        }
                        listM80194A = list;
                        fM37702r = f3;
                    }
                    str = str2;
                    i16 = i15;
                }
                iM31789l = i10;
                iM31788k = i9;
                listM80194A = list;
                fM37702r = f3;
            }
            iM32858f += iM32867q;
            i11 = i4;
            i12 = i5;
            stsdData2 = stsdData;
            str3 = str3;
            iIntValue = iIntValue;
            drmInitDataM31817c = drmInitDataM31817c;
            iM32845N2 = iM32845N2;
        }
        DrmInitData drmInitData2 = drmInitDataM31817c;
        int i25 = iM32845N2;
        List list3 = listM80194A;
        float f5 = fM37702r;
        int i26 = iM31788k;
        int i27 = iM31789l;
        if (str == null) {
            return;
        }
        Format.Builder builderM31887M = new Format.Builder().m31896V(i6).m31909i0(str).m31886L(str4).m31916p0(iM32845N).m31895U(i25).m31905e0(f5).m31908h0(i7).m31906f0(bArrM37703s).m31912l0(i13).m31898X(list3).m31891Q(drmInitData2).m31887M(new ColorInfo.Builder().m31800d(i26).m31799c(i14).m31801e(i27).m31802f(byteBufferM37685a != null ? byteBufferM37685a.array() : null).m31803g(i15).m31798b(i16).m31797a());
        if (esdsDataM37694j != null) {
            builderM31887M.m31884J(Ints.m81719m(esdsDataM37694j.f44591c)).m31904d0(Ints.m81719m(esdsDataM37694j.f44592d));
        }
        stsdData.f44594b = builderM31887M.m31882H();
    }

    /* JADX INFO: renamed from: F */
    private static Metadata m37684F(ParsableByteArray parsableByteArray) {
        short sM32835D = parsableByteArray.m32835D();
        parsableByteArray.m32853V(2);
        String strM32836E = parsableByteArray.m32836E(sM32835D);
        int iMax = Math.max(strM32836E.lastIndexOf(43), strM32836E.lastIndexOf(45));
        try {
            return new Metadata(new Mp4LocationData(Float.parseFloat(strM32836E.substring(0, iMax)), Float.parseFloat(strM32836E.substring(iMax, strM32836E.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static ByteBuffer m37685a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m37686b(long[] jArr, long j3, long j4, long j5) {
        int length = jArr.length - 1;
        return jArr[0] <= j4 && j4 < jArr[Util.m33020p(4, 0, length)] && jArr[Util.m33020p(jArr.length - 4, 0, length)] < j5 && j5 <= j3;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m37687c(int i3) {
        return i3 != 1;
    }

    /* JADX INFO: renamed from: d */
    private static int m37688d(ParsableByteArray parsableByteArray, int i3, int i4, int i5) throws ParserException {
        int iM32858f = parsableByteArray.m32858f();
        ExtractorUtil.m37255a(iM32858f >= i4, null);
        while (iM32858f - i4 < i5) {
            parsableByteArray.m32852U(iM32858f);
            int iM32867q = parsableByteArray.m32867q();
            ExtractorUtil.m37255a(iM32867q > 0, "childAtomSize must be positive");
            if (parsableByteArray.m32867q() == i3) {
                return iM32858f;
            }
            iM32858f += iM32867q;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    private static int m37689e(int i3) {
        if (i3 == 1936684398) {
            return 1;
        }
        if (i3 == 1986618469) {
            return 2;
        }
        if (i3 == 1952807028 || i3 == 1935832172 || i3 == 1937072756 || i3 == 1668047728) {
            return 3;
        }
        return i3 == 1835365473 ? 5 : -1;
    }

    /* JADX INFO: renamed from: f */
    public static void m37690f(ParsableByteArray parsableByteArray) {
        int iM32858f = parsableByteArray.m32858f();
        parsableByteArray.m32853V(4);
        if (parsableByteArray.m32867q() != 1751411826) {
            iM32858f += 4;
        }
        parsableByteArray.m32852U(iM32858f);
    }

    /* JADX WARN: Code duplicated, block: B:132:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:181:0x033c  */
    /* JADX WARN: Code duplicated, block: B:183:0x033f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0346  */
    /* JADX WARN: Code duplicated, block: B:187:0x0354  */
    /* JADX WARN: Code duplicated, block: B:189:0x035c  */
    /* JADX WARN: Code duplicated, block: B:190:0x0361  */
    /* JADX WARN: Code duplicated, block: B:192:0x0369  */
    /* JADX WARN: Code duplicated, block: B:207:0x0377 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0377 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x008a  */
    /* JADX WARN: Code duplicated, block: B:89:0x013d  */
    /* JADX INFO: renamed from: g */
    private static void m37691g(ParsableByteArray parsableByteArray, int i3, int i4, int i5, int i6, String str, boolean z2, DrmInitData drmInitData, StsdData stsdData, int i7) throws ParserException {
        int iM32845N;
        int iM32845N2;
        int iM32840I;
        int iM32867q;
        int i8;
        DrmInitData drmInitDataM31817c;
        String str2;
        int i9;
        String str3;
        EsdsData esdsDataM37694j;
        List listM80194A;
        int iM32867q2;
        boolean z3;
        int iM32867q3;
        int iM37688d;
        byte[] bArr;
        int i10 = i4;
        int i11 = i5;
        parsableByteArray.m32852U(i10 + 16);
        if (z2) {
            iM32845N = parsableByteArray.m32845N();
            parsableByteArray.m32853V(6);
        } else {
            parsableByteArray.m32853V(8);
            iM32845N = 0;
        }
        if (iM32845N == 0 || iM32845N == 1) {
            iM32845N2 = parsableByteArray.m32845N();
            parsableByteArray.m32853V(6);
            iM32840I = parsableByteArray.m32840I();
            parsableByteArray.m32852U(parsableByteArray.m32858f() - 4);
            iM32867q = parsableByteArray.m32867q();
            if (iM32845N == 1) {
                parsableByteArray.m32853V(16);
            }
            i8 = -1;
        } else {
            if (iM32845N != 2) {
                return;
            }
            parsableByteArray.m32853V(16);
            iM32840I = (int) Math.round(parsableByteArray.m32865o());
            iM32845N2 = parsableByteArray.m32843L();
            parsableByteArray.m32853V(4);
            int iM32843L = parsableByteArray.m32843L();
            int iM32843L2 = parsableByteArray.m32843L();
            boolean z4 = (iM32843L2 & 1) != 0;
            boolean z5 = (iM32843L2 & 2) != 0;
            if (z4) {
                if (iM32843L == 32) {
                    i8 = 4;
                } else {
                    i8 = -1;
                }
            } else if (iM32843L == 8) {
                i8 = 3;
            } else if (iM32843L == 16) {
                i8 = z5 ? DriveFile.MODE_READ_ONLY : 2;
            } else if (iM32843L == 24) {
                i8 = z5 ? 1342177280 : DriveFile.MODE_WRITE_ONLY;
            } else if (iM32843L == 32) {
                i8 = z5 ? 1610612736 : DriveFile.MODE_READ_WRITE;
            } else {
                i8 = -1;
            }
            parsableByteArray.m32853V(8);
            iM32867q = 0;
        }
        int iM32858f = parsableByteArray.m32858f();
        int iIntValue = i3;
        if (iIntValue == 1701733217) {
            Pair pairM37704t = m37704t(parsableByteArray, i10, i11);
            if (pairM37704t != null) {
                iIntValue = ((Integer) pairM37704t.first).intValue();
                drmInitDataM31817c = drmInitData == null ? null : drmInitData.m31817c(((TrackEncryptionBox) pairM37704t.second).f44726b);
                stsdData.f44593a[i7] = (TrackEncryptionBox) pairM37704t.second;
            } else {
                drmInitDataM31817c = drmInitData;
            }
            parsableByteArray.m32852U(iM32858f);
        } else {
            drmInitDataM31817c = drmInitData;
        }
        if (iIntValue == 1633889587) {
            str2 = MimeTypes.AUDIO_AC3;
        } else if (iIntValue == 1700998451) {
            str2 = MimeTypes.AUDIO_E_AC3;
        } else if (iIntValue == 1633889588) {
            str2 = "audio/ac4";
        } else if (iIntValue == 1685353315) {
            str2 = MimeTypes.AUDIO_DTS;
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = MimeTypes.AUDIO_DTS_HD;
        } else if (iIntValue == 1685353317) {
            str2 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (iIntValue == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (iIntValue == 1935764850) {
            str2 = MimeTypes.AUDIO_AMR_NB;
        } else {
            if (iIntValue != 1935767394) {
                if (iIntValue == 1936684916) {
                    str2 = MimeTypes.AUDIO_RAW;
                    i9 = 2;
                } else if (iIntValue == 1953984371) {
                    str2 = MimeTypes.AUDIO_RAW;
                    i9 = DriveFile.MODE_READ_ONLY;
                } else if (iIntValue == 1819304813) {
                    if (i8 == -1) {
                        str2 = MimeTypes.AUDIO_RAW;
                        i9 = 2;
                    } else {
                        i9 = i8;
                        str2 = MimeTypes.AUDIO_RAW;
                    }
                } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                    str2 = MimeTypes.AUDIO_MPEG;
                } else if (iIntValue == 1835557169) {
                    str2 = "audio/mha1";
                } else if (iIntValue == 1835560241) {
                    str2 = "audio/mhm1";
                } else if (iIntValue == 1634492771) {
                    str2 = MimeTypes.AUDIO_ALAC;
                } else if (iIntValue == 1634492791) {
                    str2 = MimeTypes.AUDIO_ALAW;
                } else if (iIntValue == 1970037111) {
                    str2 = MimeTypes.AUDIO_MLAW;
                } else if (iIntValue == 1332770163) {
                    str2 = MimeTypes.AUDIO_OPUS;
                } else if (iIntValue == 1716281667) {
                    str2 = MimeTypes.AUDIO_FLAC;
                } else if (iIntValue == 1835823201) {
                    str2 = MimeTypes.AUDIO_TRUEHD;
                } else {
                    i9 = i8;
                    str2 = null;
                }
                str3 = null;
                esdsDataM37694j = null;
                listM80194A = null;
                while (iM32858f - i10 < i11) {
                    parsableByteArray.m32852U(iM32858f);
                    iM32867q2 = parsableByteArray.m32867q();
                    if (iM32867q2 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ExtractorUtil.m37255a(z3, "childAtomSize must be positive");
                    iM32867q3 = parsableByteArray.m32867q();
                    if (iM32867q3 == 1835557187) {
                        int i12 = iM32867q2 - 13;
                        byte[] bArr2 = new byte[i12];
                        parsableByteArray.m32852U(iM32858f + 13);
                        parsableByteArray.m32863l(bArr2, 0, i12);
                        listM80194A = ImmutableList.m80194A(bArr2);
                    } else {
                        if (iM32867q3 != 1702061171 || (z2 && iM32867q3 == 2002876005)) {
                            iM32867q = iM32867q;
                            if (iM32867q3 == 1702061171) {
                                iM37688d = iM32858f;
                            } else {
                                iM37688d = m37688d(parsableByteArray, 1702061171, iM32858f, iM32867q2);
                            }
                            if (iM37688d != -1) {
                                esdsDataM37694j = m37694j(parsableByteArray, iM37688d);
                                str2 = esdsDataM37694j.f44589a;
                                bArr = esdsDataM37694j.f44590b;
                                if (bArr == null) {
                                    if (MimeTypes.AUDIO_VORBIS.equals(str2)) {
                                        listM80194A = VorbisUtil.m37337e(bArr);
                                    } else {
                                        if (MimeTypes.AUDIO_AAC.equals(str2)) {
                                            AacUtil.Config configM37163e = AacUtil.m37163e(bArr);
                                            iM32840I = configM37163e.f43924a;
                                            iM32845N2 = configM37163e.f43925b;
                                            str3 = configM37163e.f43926c;
                                        }
                                        listM80194A = ImmutableList.m80194A(bArr);
                                    }
                                }
                            }
                        } else {
                            if (iM32867q3 == 1684103987) {
                                parsableByteArray.m32852U(iM32858f + 8);
                                stsdData.f44594b = Ac3Util.m37168d(parsableByteArray, Integer.toString(i6), str, drmInitDataM31817c);
                            } else if (iM32867q3 == 1684366131) {
                                parsableByteArray.m32852U(iM32858f + 8);
                                stsdData.f44594b = Ac3Util.m37172h(parsableByteArray, Integer.toString(i6), str, drmInitDataM31817c);
                            } else if (iM32867q3 == 1684103988) {
                                parsableByteArray.m32852U(iM32858f + 8);
                                stsdData.f44594b = Ac4Util.m37176b(parsableByteArray, Integer.toString(i6), str, drmInitDataM31817c);
                            } else if (iM32867q3 == 1684892784) {
                                if (iM32867q <= 0) {
                                    throw ParserException.m32133a("Invalid sample rate for Dolby TrueHD MLP stream: " + iM32867q, null);
                                }
                                iM32840I = iM32867q;
                                iM32867q = iM32840I;
                                iM32845N2 = 2;
                            } else if (iM32867q3 == 1684305011 || iM32867q3 == 1969517683) {
                                iM32867q = iM32867q;
                                stsdData.f44594b = new Format.Builder().m31896V(i6).m31909i0(str2).m31885K(iM32845N2).m31910j0(iM32840I).m31891Q(drmInitDataM31817c).m31900Z(str).m31882H();
                            } else if (iM32867q3 == 1682927731) {
                                int i13 = iM32867q2 - 8;
                                byte[] bArr3 = f44579a;
                                byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i13);
                                parsableByteArray.m32852U(iM32858f + 8);
                                parsableByteArray.m32863l(bArrCopyOf, bArr3.length, i13);
                                listM80194A = OpusUtil.m37311a(bArrCopyOf);
                            } else {
                                iM32867q = iM32867q;
                                if (iM32867q3 == 1684425825) {
                                    byte[] bArr4 = new byte[iM32867q2 - 8];
                                    bArr4[0] = 102;
                                    bArr4[1] = 76;
                                    bArr4[2] = 97;
                                    bArr4[3] = 67;
                                    parsableByteArray.m32852U(iM32858f + 12);
                                    parsableByteArray.m32863l(bArr4, 4, iM32867q2 - 12);
                                    listM80194A = ImmutableList.m80194A(bArr4);
                                } else if (iM32867q3 == 1634492771) {
                                    int i14 = iM32867q2 - 12;
                                    byte[] bArr5 = new byte[i14];
                                    parsableByteArray.m32852U(iM32858f + 12);
                                    parsableByteArray.m32863l(bArr5, 0, i14);
                                    Pair pairM32675e = CodecSpecificDataUtil.m32675e(bArr5);
                                    int iIntValue2 = ((Integer) pairM32675e.first).intValue();
                                    int iIntValue3 = ((Integer) pairM32675e.second).intValue();
                                    listM80194A = ImmutableList.m80194A(bArr5);
                                    iM32845N2 = iIntValue3;
                                    iM32840I = iIntValue2;
                                }
                            }
                            iM32867q = iM32867q;
                        }
                        iM32858f += iM32867q2;
                        i10 = i4;
                        i11 = i5;
                        iM32867q = iM32867q;
                    }
                    iM32858f += iM32867q2;
                    i10 = i4;
                    i11 = i5;
                    iM32867q = iM32867q;
                }
                if (stsdData.f44594b == null || str2 == null) {
                }
                Format.Builder builderM31900Z = new Format.Builder().m31896V(i6).m31909i0(str2).m31886L(str3).m31885K(iM32845N2).m31910j0(iM32840I).m31903c0(i9).m31898X(listM80194A).m31891Q(drmInitDataM31817c).m31900Z(str);
                if (esdsDataM37694j != null) {
                    builderM31900Z.m31884J(Ints.m81719m(esdsDataM37694j.f44591c)).m31904d0(Ints.m81719m(esdsDataM37694j.f44592d));
                }
                stsdData.f44594b = builderM31900Z.m31882H();
                return;
            }
            str2 = MimeTypes.AUDIO_AMR_WB;
        }
        i9 = i8;
        str3 = null;
        esdsDataM37694j = null;
        listM80194A = null;
        while (iM32858f - i10 < i11) {
            parsableByteArray.m32852U(iM32858f);
            iM32867q2 = parsableByteArray.m32867q();
            if (iM32867q2 > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ExtractorUtil.m37255a(z3, "childAtomSize must be positive");
            iM32867q3 = parsableByteArray.m32867q();
            if (iM32867q3 == 1835557187) {
                int i15 = iM32867q2 - 13;
                byte[] bArr6 = new byte[i15];
                parsableByteArray.m32852U(iM32858f + 13);
                parsableByteArray.m32863l(bArr6, 0, i15);
                listM80194A = ImmutableList.m80194A(bArr6);
            } else {
                if (iM32867q3 != 1702061171) {
                }
                iM32867q = iM32867q;
                if (iM32867q3 == 1702061171) {
                    iM37688d = iM32858f;
                } else {
                    iM37688d = m37688d(parsableByteArray, 1702061171, iM32858f, iM32867q2);
                }
                if (iM37688d != -1) {
                    esdsDataM37694j = m37694j(parsableByteArray, iM37688d);
                    str2 = esdsDataM37694j.f44589a;
                    bArr = esdsDataM37694j.f44590b;
                    if (bArr == null) {
                        if (MimeTypes.AUDIO_VORBIS.equals(str2)) {
                            listM80194A = VorbisUtil.m37337e(bArr);
                        } else {
                            if (MimeTypes.AUDIO_AAC.equals(str2)) {
                                AacUtil.Config configM37163e2 = AacUtil.m37163e(bArr);
                                iM32840I = configM37163e2.f43924a;
                                iM32845N2 = configM37163e2.f43925b;
                                str3 = configM37163e2.f43926c;
                            }
                            listM80194A = ImmutableList.m80194A(bArr);
                        }
                    }
                }
                iM32858f += iM32867q2;
                i10 = i4;
                i11 = i5;
                iM32867q = iM32867q;
            }
            iM32858f += iM32867q2;
            i10 = i4;
            i11 = i5;
            iM32867q = iM32867q;
        }
        if (stsdData.f44594b == null) {
        }
    }

    /* JADX INFO: renamed from: h */
    static Pair m37692h(ParsableByteArray parsableByteArray, int i3, int i4) throws ParserException {
        int i5 = i3 + 8;
        String strM32836E = null;
        Integer numValueOf = null;
        int i6 = -1;
        int i7 = 0;
        while (i5 - i3 < i4) {
            parsableByteArray.m32852U(i5);
            int iM32867q = parsableByteArray.m32867q();
            int iM32867q2 = parsableByteArray.m32867q();
            if (iM32867q2 == 1718775137) {
                numValueOf = Integer.valueOf(parsableByteArray.m32867q());
            } else if (iM32867q2 == 1935894637) {
                parsableByteArray.m32853V(4);
                strM32836E = parsableByteArray.m32836E(4);
            } else if (iM32867q2 == 1935894633) {
                i6 = i5;
                i7 = iM32867q;
            }
            i5 += iM32867q;
        }
        if (!C16907C.CENC_TYPE_cenc.equals(strM32836E) && !C16907C.CENC_TYPE_cbc1.equals(strM32836E) && !C16907C.CENC_TYPE_cens.equals(strM32836E) && !C16907C.CENC_TYPE_cbcs.equals(strM32836E)) {
            return null;
        }
        ExtractorUtil.m37255a(numValueOf != null, "frma atom is mandatory");
        ExtractorUtil.m37255a(i6 != -1, "schi atom is mandatory");
        TrackEncryptionBox trackEncryptionBoxM37705u = m37705u(parsableByteArray, i6, i7, strM32836E);
        ExtractorUtil.m37255a(trackEncryptionBoxM37705u != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (TrackEncryptionBox) Util.m32999i(trackEncryptionBoxM37705u));
    }

    /* JADX INFO: renamed from: i */
    private static Pair m37693i(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomM37678g = containerAtom.m37678g(1701606260);
        if (leafAtomM37678g == null) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomM37678g.f44578b;
        parsableByteArray.m32852U(8);
        int iM37674c = Atom.m37674c(parsableByteArray.m32867q());
        int iM32843L = parsableByteArray.m32843L();
        long[] jArr = new long[iM32843L];
        long[] jArr2 = new long[iM32843L];
        for (int i3 = 0; i3 < iM32843L; i3++) {
            jArr[i3] = iM37674c == 1 ? parsableByteArray.m32844M() : parsableByteArray.m32841J();
            jArr2[i3] = iM37674c == 1 ? parsableByteArray.m32832A() : parsableByteArray.m32867q();
            if (parsableByteArray.m32835D() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            parsableByteArray.m32853V(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* JADX INFO: renamed from: j */
    private static EsdsData m37694j(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.m32852U(i3 + 12);
        parsableByteArray.m32853V(1);
        m37695k(parsableByteArray);
        parsableByteArray.m32853V(2);
        int iM32839H = parsableByteArray.m32839H();
        if ((iM32839H & 128) != 0) {
            parsableByteArray.m32853V(2);
        }
        if ((iM32839H & 64) != 0) {
            parsableByteArray.m32853V(parsableByteArray.m32839H());
        }
        if ((iM32839H & 32) != 0) {
            parsableByteArray.m32853V(2);
        }
        parsableByteArray.m32853V(1);
        m37695k(parsableByteArray);
        String strM32120h = androidx.media3.common.MimeTypes.m32120h(parsableByteArray.m32839H());
        if (MimeTypes.AUDIO_MPEG.equals(strM32120h) || MimeTypes.AUDIO_DTS.equals(strM32120h) || MimeTypes.AUDIO_DTS_HD.equals(strM32120h)) {
            return new EsdsData(strM32120h, null, -1L, -1L);
        }
        parsableByteArray.m32853V(4);
        long jM32841J = parsableByteArray.m32841J();
        long jM32841J2 = parsableByteArray.m32841J();
        parsableByteArray.m32853V(1);
        int iM37695k = m37695k(parsableByteArray);
        byte[] bArr = new byte[iM37695k];
        parsableByteArray.m32863l(bArr, 0, iM37695k);
        return new EsdsData(strM32120h, bArr, jM32841J2 > 0 ? jM32841J2 : -1L, jM32841J > 0 ? jM32841J : -1L);
    }

    /* JADX INFO: renamed from: k */
    private static int m37695k(ParsableByteArray parsableByteArray) {
        int iM32839H = parsableByteArray.m32839H();
        int i3 = iM32839H & 127;
        while ((iM32839H & 128) == 128) {
            iM32839H = parsableByteArray.m32839H();
            i3 = (i3 << 7) | (iM32839H & 127);
        }
        return i3;
    }

    /* JADX INFO: renamed from: l */
    private static int m37696l(ParsableByteArray parsableByteArray) {
        parsableByteArray.m32852U(16);
        return parsableByteArray.m32867q();
    }

    /* JADX INFO: renamed from: m */
    private static Metadata m37697m(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.m32853V(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.m32858f() < i3) {
            Metadata.Entry entryM37775c = MetadataUtil.m37775c(parsableByteArray);
            if (entryM37775c != null) {
                arrayList.add(entryM37775c);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* JADX INFO: renamed from: n */
    private static Pair m37698n(ParsableByteArray parsableByteArray) {
        parsableByteArray.m32852U(8);
        int iM37674c = Atom.m37674c(parsableByteArray.m32867q());
        parsableByteArray.m32853V(iM37674c == 0 ? 8 : 16);
        long jM32841J = parsableByteArray.m32841J();
        parsableByteArray.m32853V(iM37674c == 0 ? 4 : 8);
        int iM32845N = parsableByteArray.m32845N();
        return Pair.create(Long.valueOf(jM32841J), "" + ((char) (((iM32845N >> 10) & 31) + 96)) + ((char) (((iM32845N >> 5) & 31) + 96)) + ((char) ((iM32845N & 31) + 96)));
    }

    /* JADX INFO: renamed from: o */
    public static Metadata m37699o(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomM37678g = containerAtom.m37678g(1751411826);
        Atom.LeafAtom leafAtomM37678g2 = containerAtom.m37678g(1801812339);
        Atom.LeafAtom leafAtomM37678g3 = containerAtom.m37678g(1768715124);
        if (leafAtomM37678g == null || leafAtomM37678g2 == null || leafAtomM37678g3 == null || m37696l(leafAtomM37678g.f44578b) != 1835299937) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomM37678g2.f44578b;
        parsableByteArray.m32852U(12);
        int iM32867q = parsableByteArray.m32867q();
        String[] strArr = new String[iM32867q];
        for (int i3 = 0; i3 < iM32867q; i3++) {
            int iM32867q2 = parsableByteArray.m32867q();
            parsableByteArray.m32853V(4);
            strArr[i3] = parsableByteArray.m32836E(iM32867q2 - 8);
        }
        ParsableByteArray parsableByteArray2 = leafAtomM37678g3.f44578b;
        parsableByteArray2.m32852U(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray2.m32854a() > 8) {
            int iM32858f = parsableByteArray2.m32858f();
            int iM32867q3 = parsableByteArray2.m32867q();
            int iM32867q4 = parsableByteArray2.m32867q() - 1;
            if (iM32867q4 < 0 || iM32867q4 >= iM32867q) {
                Log.m32767i("AtomParsers", "Skipped metadata with unknown key index: " + iM32867q4);
            } else {
                MdtaMetadataEntry mdtaMetadataEntryM37778f = MetadataUtil.m37778f(parsableByteArray2, iM32858f + iM32867q3, strArr[iM32867q4]);
                if (mdtaMetadataEntryM37778f != null) {
                    arrayList.add(mdtaMetadataEntryM37778f);
                }
            }
            parsableByteArray2.m32852U(iM32858f + iM32867q3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* JADX INFO: renamed from: p */
    private static void m37700p(ParsableByteArray parsableByteArray, int i3, int i4, int i5, StsdData stsdData) {
        parsableByteArray.m32852U(i4 + 16);
        if (i3 == 1835365492) {
            parsableByteArray.m32833B();
            String strM32833B = parsableByteArray.m32833B();
            if (strM32833B != null) {
                stsdData.f44594b = new Format.Builder().m31896V(i5).m31909i0(strM32833B).m31882H();
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static Mp4TimestampData m37701q(ParsableByteArray parsableByteArray) {
        long jM32832A;
        long jM32832A2;
        parsableByteArray.m32852U(8);
        if (Atom.m37674c(parsableByteArray.m32867q()) == 0) {
            jM32832A = parsableByteArray.m32841J();
            jM32832A2 = parsableByteArray.m32841J();
        } else {
            jM32832A = parsableByteArray.m32832A();
            jM32832A2 = parsableByteArray.m32832A();
        }
        return new Mp4TimestampData(jM32832A, jM32832A2, parsableByteArray.m32841J());
    }

    /* JADX INFO: renamed from: r */
    private static float m37702r(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.m32852U(i3 + 8);
        return parsableByteArray.m32843L() / parsableByteArray.m32843L();
    }

    /* JADX INFO: renamed from: s */
    private static byte[] m37703s(ParsableByteArray parsableByteArray, int i3, int i4) {
        int i5 = i3 + 8;
        while (i5 - i3 < i4) {
            parsableByteArray.m32852U(i5);
            int iM32867q = parsableByteArray.m32867q();
            if (parsableByteArray.m32867q() == 1886547818) {
                return Arrays.copyOfRange(parsableByteArray.m32857e(), i5, iM32867q + i5);
            }
            i5 += iM32867q;
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    private static Pair m37704t(ParsableByteArray parsableByteArray, int i3, int i4) throws ParserException {
        Pair pairM37692h;
        int iM32858f = parsableByteArray.m32858f();
        while (iM32858f - i3 < i4) {
            parsableByteArray.m32852U(iM32858f);
            int iM32867q = parsableByteArray.m32867q();
            ExtractorUtil.m37255a(iM32867q > 0, "childAtomSize must be positive");
            if (parsableByteArray.m32867q() == 1936289382 && (pairM37692h = m37692h(parsableByteArray, iM32858f, iM32867q)) != null) {
                return pairM37692h;
            }
            iM32858f += iM32867q;
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    private static TrackEncryptionBox m37705u(ParsableByteArray parsableByteArray, int i3, int i4, String str) {
        int i5;
        int i6;
        int i7 = i3 + 8;
        while (true) {
            byte[] bArr = null;
            if (i7 - i3 >= i4) {
                return null;
            }
            parsableByteArray.m32852U(i7);
            int iM32867q = parsableByteArray.m32867q();
            if (parsableByteArray.m32867q() == 1952804451) {
                int iM37674c = Atom.m37674c(parsableByteArray.m32867q());
                parsableByteArray.m32853V(1);
                if (iM37674c == 0) {
                    parsableByteArray.m32853V(1);
                    i6 = 0;
                    i5 = 0;
                } else {
                    int iM32839H = parsableByteArray.m32839H();
                    i5 = iM32839H & 15;
                    i6 = (iM32839H & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                }
                boolean z2 = parsableByteArray.m32839H() == 1;
                int iM32839H2 = parsableByteArray.m32839H();
                byte[] bArr2 = new byte[16];
                parsableByteArray.m32863l(bArr2, 0, 16);
                if (z2 && iM32839H2 == 0) {
                    int iM32839H3 = parsableByteArray.m32839H();
                    bArr = new byte[iM32839H3];
                    parsableByteArray.m32863l(bArr, 0, iM32839H3);
                }
                return new TrackEncryptionBox(z2, str, iM32839H2, bArr2, i6, i5, bArr);
            }
            i7 += iM32867q;
        }
    }

    /* JADX INFO: renamed from: v */
    private static Metadata m37706v(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.m32853V(12);
        while (parsableByteArray.m32858f() < i3) {
            int iM32858f = parsableByteArray.m32858f();
            int iM32867q = parsableByteArray.m32867q();
            if (parsableByteArray.m32867q() == 1935766900) {
                if (iM32867q < 14) {
                    return null;
                }
                parsableByteArray.m32853V(5);
                int iM32839H = parsableByteArray.m32839H();
                if (iM32839H != 12 && iM32839H != 13) {
                    return null;
                }
                float f3 = iM32839H == 12 ? 240.0f : 120.0f;
                parsableByteArray.m32853V(1);
                return new Metadata(new SmtaMetadataEntry(f3, parsableByteArray.m32839H()));
            }
            parsableByteArray.m32852U(iM32858f + iM32867q);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0249  */
    /* JADX WARN: Code duplicated, block: B:111:0x028a  */
    /* JADX WARN: Code duplicated, block: B:112:0x028d  */
    /* JADX WARN: Code duplicated, block: B:117:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:119:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:138:0x0361  */
    /* JADX WARN: Code duplicated, block: B:141:0x036a  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:152:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:156:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:158:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:161:0x0401  */
    /* JADX WARN: Code duplicated, block: B:166:0x0413  */
    /* JADX WARN: Code duplicated, block: B:167:0x0415  */
    /* JADX WARN: Code duplicated, block: B:169:0x0419  */
    /* JADX WARN: Code duplicated, block: B:174:0x0435  */
    /* JADX WARN: Code duplicated, block: B:177:0x043a  */
    /* JADX WARN: Code duplicated, block: B:178:0x043d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0440  */
    /* JADX WARN: Code duplicated, block: B:181:0x0443  */
    /* JADX WARN: Code duplicated, block: B:183:0x0446  */
    /* JADX WARN: Code duplicated, block: B:184:0x0448  */
    /* JADX WARN: Code duplicated, block: B:186:0x044c  */
    /* JADX WARN: Code duplicated, block: B:187:0x044f  */
    /* JADX WARN: Code duplicated, block: B:191:0x045e  */
    /* JADX WARN: Code duplicated, block: B:193:0x046c  */
    /* JADX WARN: Code duplicated, block: B:194:0x047c  */
    /* JADX WARN: Code duplicated, block: B:197:0x0484  */
    /* JADX WARN: Code duplicated, block: B:199:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:200:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:203:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:205:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:206:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:216:0x042a A[EDGE_INSN: B:216:0x042a->B:171:0x042a BREAK  A[LOOP:2: B:154:0x03c9->B:170:0x0423], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x040b A[ADDED_TO_REGION, EDGE_INSN: B:219:0x040b->B:164:0x040b BREAK  A[LOOP:3: B:159:0x03fb->B:163:0x0406], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0219 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x017b A[EDGE_INSN: B:228:0x017b->B:63:0x017b BREAK  A[LOOP:7: B:59:0x015e->B:62:0x0166], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0236 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x022e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:50:0x0100  */
    /* JADX WARN: Code duplicated, block: B:53:0x010c A[LOOP:0: B:51:0x0106->B:53:0x010c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0132  */
    /* JADX WARN: Code duplicated, block: B:58:0x0158  */
    /* JADX WARN: Code duplicated, block: B:60:0x0160  */
    /* JADX WARN: Code duplicated, block: B:62:0x0166 A[LOOP:7: B:59:0x015e->B:62:0x0166, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x01a1 A[ADDED_TO_REGION, LOOP:8: B:67:0x01a1->B:69:0x01a5, LOOP_START, PHI: r16 r22 r23
      0x01a1: PHI (r16v7 int) = (r16v3 int), (r16v8 int) binds: [B:66:0x019f, B:69:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r22v5 int) = (r22v1 int), (r22v6 int) binds: [B:66:0x019f, B:69:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01a1: PHI (r23v3 int) = (r23v1 int), (r23v5 int) binds: [B:66:0x019f, B:69:0x01a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x01be  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:80:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:93:0x0226 A[DONT_INVERT, LOOP:9: B:93:0x0226->B:97:0x0230, LOOP_START, PHI: r16
      0x0226: PHI (r16v4 int) = (r16v3 int), (r16v5 int) binds: [B:92:0x0224, B:97:0x0230] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x0228  */
    /* JADX WARN: Code duplicated, block: B:97:0x0230 A[LOOP:9: B:93:0x0226->B:97:0x0230, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x0236 A[EDGE_INSN: B:98:0x0236->B:99:0x0237 BREAK  A[LOOP:9: B:93:0x0226->B:97:0x0230]] */
    /* JADX INFO: renamed from: w */
    private static TrackSampleTable m37707w(Track track, Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        SampleSizeBox stz2SampleSizeBox;
        boolean z2;
        int iM32843L;
        int iM32843L2;
        int iM32843L3;
        int iMo37716a;
        boolean z3;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long[] jArrCopyOf2;
        int[] iArrCopyOf2;
        int iM32843L4;
        int i3;
        int i4;
        int i5;
        int iM32867q;
        int iM32843L5;
        long j3;
        long j4;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z4;
        int i14;
        Track track2;
        String str;
        int i15;
        long[] jArr;
        int[] iArr;
        int i16;
        long j5;
        long[] jArr2;
        int[] iArr2;
        long j6;
        int i17;
        boolean zM37711a;
        int i18;
        int i19;
        int nextSampleSize;
        int i20;
        int iM32843L6;
        int iM32867q2;
        int i21;
        long jM32960S0;
        long[] jArr3;
        int i22;
        int i23;
        long[] jArr4;
        boolean z5;
        int[] iArr3;
        int[] iArr4;
        long[] jArr5;
        int i24;
        boolean z6;
        int i25;
        int i26;
        long[] jArr6;
        long[] jArr7;
        int[] iArr5;
        int i27;
        boolean z7;
        long[] jArr8;
        int[] iArr6;
        int i28;
        int[] iArr7;
        long[] jArr9;
        int i29;
        int[] iArr8;
        long j7;
        int i30;
        long j8;
        int i31;
        int i32;
        int[] iArr9;
        int i33;
        int i34;
        long jM32960S1;
        int i35;
        long j9;
        boolean z8;
        int i36;
        int i37;
        int i38;
        boolean z9;
        long[] jArr10;
        int[] iArr10;
        Atom.LeafAtom leafAtomM37678g = containerAtom.m37678g(1937011578);
        if (leafAtomM37678g != null) {
            stz2SampleSizeBox = new StszSampleSizeBox(leafAtomM37678g, track.f44719f);
        } else {
            Atom.LeafAtom leafAtomM37678g2 = containerAtom.m37678g(1937013298);
            if (leafAtomM37678g2 == null) {
                throw ParserException.m32133a("Track has no sample table size information", null);
            }
            stz2SampleSizeBox = new Stz2SampleSizeBox(leafAtomM37678g2);
        }
        int sampleCount = stz2SampleSizeBox.getSampleCount();
        if (sampleCount == 0) {
            return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        Atom.LeafAtom leafAtomM37678g3 = containerAtom.m37678g(1937007471);
        if (leafAtomM37678g3 == null) {
            leafAtomM37678g3 = (Atom.LeafAtom) Assertions.m32644e(containerAtom.m37678g(1668232756));
            z2 = true;
        } else {
            z2 = false;
        }
        ParsableByteArray parsableByteArray = leafAtomM37678g3.f44578b;
        ParsableByteArray parsableByteArray2 = ((Atom.LeafAtom) Assertions.m32644e(containerAtom.m37678g(1937011555))).f44578b;
        ParsableByteArray parsableByteArray3 = ((Atom.LeafAtom) Assertions.m32644e(containerAtom.m37678g(1937011827))).f44578b;
        Atom.LeafAtom leafAtomM37678g4 = containerAtom.m37678g(1937011571);
        ParsableByteArray parsableByteArray4 = leafAtomM37678g4 != null ? leafAtomM37678g4.f44578b : null;
        Atom.LeafAtom leafAtomM37678g5 = containerAtom.m37678g(1668576371);
        ParsableByteArray parsableByteArray5 = leafAtomM37678g5 != null ? leafAtomM37678g5.f44578b : null;
        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray2, parsableByteArray, z2);
        parsableByteArray3.m32852U(12);
        int iM32843L7 = parsableByteArray3.m32843L() - 1;
        int iM32843L8 = parsableByteArray3.m32843L();
        int iM32843L9 = parsableByteArray3.m32843L();
        if (parsableByteArray5 != null) {
            parsableByteArray5.m32852U(12);
            iM32843L = parsableByteArray5.m32843L();
        } else {
            iM32843L = 0;
        }
        if (parsableByteArray4 != null) {
            parsableByteArray4.m32852U(12);
            iM32843L2 = parsableByteArray4.m32843L();
            if (iM32843L2 > 0) {
                iM32843L3 = parsableByteArray4.m32843L() - 1;
            } else {
                parsableByteArray4 = null;
            }
            iMo37716a = stz2SampleSizeBox.mo37716a();
            String str2 = track.f44719f.f38947n;
            if (iMo37716a == -1 && ((MimeTypes.AUDIO_RAW.equals(str2) || MimeTypes.AUDIO_MLAW.equals(str2) || MimeTypes.AUDIO_ALAW.equals(str2)) && iM32843L7 == 0 && iM32843L == 0 && iM32843L2 == 0)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                int i39 = chunkIterator.f44580a;
                jArr10 = new long[i39];
                iArr10 = new int[i39];
                while (chunkIterator.m37711a()) {
                    int i40 = chunkIterator.f44581b;
                    jArr10[i40] = chunkIterator.f44583d;
                    iArr10[i40] = chunkIterator.f44582c;
                }
                FixedSampleSizeRechunker.Results resultsM37720a = FixedSampleSizeRechunker.m37720a(iMo37716a, jArr10, iArr10, iM32843L9);
                long[] jArr11 = resultsM37720a.f44612a;
                int[] iArr11 = resultsM37720a.f44613b;
                int i41 = resultsM37720a.f44614c;
                long[] jArr12 = resultsM37720a.f44615d;
                int[] iArr12 = resultsM37720a.f44616e;
                long j10 = resultsM37720a.f44617f;
                track2 = track;
                i15 = sampleCount;
                jArr = jArr11;
                iArr = iArr11;
                i16 = i41;
                iArr2 = iArr12;
                j5 = j10;
                jArr2 = jArr12;
            } else {
                jArrCopyOf = new long[sampleCount];
                iArrCopyOf = new int[sampleCount];
                jArrCopyOf2 = new long[sampleCount];
                iArrCopyOf2 = new int[sampleCount];
                iM32843L4 = iM32843L3;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                iM32867q = 0;
                iM32843L5 = 0;
                j3 = 0;
                j4 = 0;
                i6 = iM32843L;
                i7 = iM32843L9;
                i8 = iM32843L8;
                i9 = iM32843L7;
                i10 = iM32843L2;
                while (true) {
                    i11 = i9;
                    if (i3 < sampleCount) {
                        i12 = i8;
                        i13 = i5;
                        break;
                    }
                    j6 = j4;
                    i17 = i5;
                    zM37711a = true;
                    while (i17 == 0) {
                        zM37711a = chunkIterator.m37711a();
                        if (zM37711a) {
                            break;
                        }
                        int i42 = i8;
                        long j11 = chunkIterator.f44583d;
                        i17 = chunkIterator.f44582c;
                        j6 = j11;
                        i8 = i42;
                        i7 = i7;
                        sampleCount = sampleCount;
                    }
                    i18 = sampleCount;
                    i12 = i8;
                    i19 = i7;
                    if (!zM37711a) {
                        Log.m32767i("AtomParsers", "Unexpected end of chunk data");
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i3);
                        sampleCount = i3;
                        i13 = i17;
                        break;
                    }
                    if (parsableByteArray5 != null) {
                        while (iM32843L5 == 0 && i6 > 0) {
                            iM32843L5 = parsableByteArray5.m32843L();
                            iM32867q = parsableByteArray5.m32867q();
                            i6--;
                        }
                        iM32843L5--;
                    }
                    int i43 = iM32867q;
                    jArrCopyOf[i3] = j6;
                    nextSampleSize = stz2SampleSizeBox.readNextSampleSize();
                    iArrCopyOf[i3] = nextSampleSize;
                    if (nextSampleSize > i4) {
                        i4 = nextSampleSize;
                    }
                    jArrCopyOf2[i3] = j3 + ((long) i43);
                    if (parsableByteArray4 == null) {
                        i20 = 1;
                    } else {
                        i20 = 0;
                    }
                    iArrCopyOf2[i3] = i20;
                    if (i3 == iM32843L4) {
                        iArrCopyOf2[i3] = 1;
                        i10--;
                        if (i10 > 0) {
                            iM32843L4 = ((ParsableByteArray) Assertions.m32644e(parsableByteArray4)).m32843L() - 1;
                        }
                    }
                    int i44 = iM32843L4;
                    j3 += (long) i19;
                    iM32843L6 = i12 - 1;
                    if (iM32843L6 == 0 || i11 <= 0) {
                        iM32867q2 = i19;
                        i21 = i11;
                    } else {
                        iM32843L6 = parsableByteArray3.m32843L();
                        iM32867q2 = parsableByteArray3.m32867q();
                        i21 = i11 - 1;
                    }
                    int i45 = iM32843L6;
                    long j12 = j6 + ((long) iArrCopyOf[i3]);
                    int i46 = i17 - 1;
                    i3++;
                    j4 = j12;
                    iM32843L4 = i44;
                    i7 = iM32867q2;
                    i5 = i46;
                    sampleCount = i18;
                    iM32867q = i43;
                    i9 = i21;
                    i8 = i45;
                }
                long j13 = j3 + ((long) iM32867q);
                if (parsableByteArray5 != null) {
                    z4 = true;
                    break;
                }
                while (true) {
                    if (i6 > 0) {
                        z4 = true;
                        break;
                    }
                    if (parsableByteArray5.m32843L() != 0) {
                        z4 = false;
                        break;
                    }
                    parsableByteArray5.m32867q();
                    i6--;
                }
                if (i10 != 0 && i12 == 0 && i13 == 0 && i11 == 0) {
                    i14 = iM32843L5;
                    if (i14 == 0 && z4) {
                        track2 = track;
                    }
                    i15 = sampleCount;
                    jArr = jArrCopyOf;
                    iArr = iArrCopyOf;
                    i16 = i4;
                    j5 = j13;
                    jArr2 = jArrCopyOf2;
                    iArr2 = iArrCopyOf2;
                } else {
                    i14 = iM32843L5;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Inconsistent stbl box for track ");
                track2 = track;
                sb.append(track2.f44714a);
                sb.append(": remainingSynchronizationSamples ");
                sb.append(i10);
                sb.append(", remainingSamplesAtTimestampDelta ");
                sb.append(i12);
                sb.append(", remainingSamplesInChunk ");
                sb.append(i13);
                sb.append(", remainingTimestampDeltaChanges ");
                sb.append(i11);
                sb.append(", remainingSamplesAtTimestampOffset ");
                sb.append(i14);
                if (z4) {
                    str = "";
                } else {
                    str = ", ctts invalid";
                }
                sb.append(str);
                Log.m32767i("AtomParsers", sb.toString());
                i15 = sampleCount;
                jArr = jArrCopyOf;
                iArr = iArrCopyOf;
                i16 = i4;
                j5 = j13;
                jArr2 = jArrCopyOf2;
                iArr2 = iArrCopyOf2;
            }
            jM32960S0 = Util.m32960S0(j5, 1000000L, track2.f44716c);
            jArr3 = track2.f44721h;
            if (jArr3 == null) {
                Util.m32962T0(jArr2, 1000000L, track2.f44716c);
                return new TrackSampleTable(track, jArr, iArr, i16, jArr2, iArr2, jM32960S0);
            }
            if (jArr3.length != 1 && track2.f44715b == 1 && jArr2.length >= 2) {
                long j14 = ((long[]) Assertions.m32644e(track2.f44722i))[0];
                long jM32960S2 = j14 + Util.m32960S0(track2.f44721h[0], track2.f44716c, track2.f44717d);
                i22 = i15;
                if (m37686b(jArr2, j5, j14, jM32960S2)) {
                    long jM32960S3 = Util.m32960S0(j14 - jArr2[0], track2.f44719f.f38926B, track2.f44716c);
                    i23 = i16;
                    long jM32960S4 = Util.m32960S0(j5 - jM32960S2, track2.f44719f.f38926B, track2.f44716c);
                    if ((jM32960S3 != 0 || jM32960S4 != 0) && jM32960S3 <= 2147483647L && jM32960S4 <= 2147483647L) {
                        gaplessInfoHolder.f44052a = (int) jM32960S3;
                        gaplessInfoHolder.f44053b = (int) jM32960S4;
                        Util.m32962T0(jArr2, 1000000L, track2.f44716c);
                        return new TrackSampleTable(track, jArr, iArr, i23, jArr2, iArr2, Util.m32960S0(track2.f44721h[0], 1000000L, track2.f44717d));
                    }
                }
                jArr4 = track2.f44721h;
                if (jArr4.length != 1 && jArr4[0] == 0) {
                    long j15 = ((long[]) Assertions.m32644e(track2.f44722i))[0];
                    for (int i47 = 0; i47 < jArr2.length; i47++) {
                        jArr2[i47] = Util.m32960S0(jArr2[i47] - j15, 1000000L, track2.f44716c);
                    }
                    return new TrackSampleTable(track, jArr, iArr, i23, jArr2, iArr2, Util.m32960S0(j5 - j15, 1000000L, track2.f44716c));
                }
                if (track2.f44715b == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                iArr3 = new int[jArr4.length];
                iArr4 = new int[jArr4.length];
                jArr5 = (long[]) Assertions.m32644e(track2.f44722i);
                i24 = 0;
                z6 = false;
                i25 = 0;
                i26 = 0;
                while (true) {
                    jArr6 = track2.f44721h;
                    if (i24 >= jArr6.length) {
                        break;
                    }
                    long[] jArr13 = jArr;
                    int[] iArr13 = iArr;
                    j9 = jArr5[i24];
                    if (j9 != -1) {
                        i37 = i26;
                        boolean z10 = z6;
                        int i48 = i25;
                        long jM32960S5 = Util.m32960S0(jArr6[i24], track2.f44716c, track2.f44717d);
                        iArr3[i24] = Util.m32996h(jArr2, j9, true, true);
                        iArr4[i24] = Util.m32984d(jArr2, j9 + jM32960S5, z5, false);
                        while (true) {
                            i38 = iArr3[i24];
                            i36 = iArr4[i24];
                            if (i38 < i36 || (iArr2[i38] & 1) != 0) {
                                break;
                            }
                            iArr3[i24] = i38 + 1;
                        }
                        i25 = i48 + (i36 - i38);
                        if (i37 != i38) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z8 = z10 | z9;
                    } else {
                        z8 = z6;
                        i36 = i26;
                    }
                    i24++;
                    z6 = z8;
                    i26 = i36;
                    jArr = jArr13;
                    iArr = iArr13;
                }
                jArr7 = jArr;
                iArr5 = iArr;
                boolean z11 = z6;
                i27 = 0;
                z7 = z11 | (i25 != i22);
                if (z7) {
                    jArr8 = new long[i25];
                } else {
                    jArr8 = jArr7;
                }
                if (z7) {
                    iArr6 = new int[i25];
                } else {
                    iArr6 = iArr5;
                }
                if (z7) {
                    i28 = 0;
                } else {
                    i28 = i23;
                }
                if (z7) {
                    iArr7 = new int[i25];
                } else {
                    iArr7 = iArr2;
                }
                jArr9 = new long[i25];
                i29 = i28;
                iArr8 = iArr5;
                j7 = 0;
                i30 = 0;
                while (i27 < track2.f44721h.length) {
                    j8 = track2.f44722i[i27];
                    i31 = iArr3[i27];
                    int[] iArr14 = iArr3;
                    i32 = iArr4[i27];
                    int[] iArr15 = iArr4;
                    if (z7) {
                        int i49 = i32 - i31;
                        System.arraycopy(jArr7, i31, jArr8, i30, i49);
                        iArr9 = iArr8;
                        System.arraycopy(iArr9, i31, iArr6, i30, i49);
                        System.arraycopy(iArr2, i31, iArr7, i30, i49);
                    } else {
                        iArr9 = iArr8;
                    }
                    i33 = i29;
                    while (i31 < i32) {
                        i34 = i33;
                        int i50 = i32;
                        long jM32960S6 = Util.m32960S0(j7, 1000000L, track2.f44717d);
                        long[] jArr14 = jArr2;
                        int[] iArr16 = iArr2;
                        jM32960S1 = Util.m32960S0(jArr2[i31] - j8, 1000000L, track2.f44716c);
                        int[] iArr17 = iArr7;
                        long j16 = j7;
                        if (m37687c(track2.f44715b)) {
                            jM32960S1 = Math.max(0L, jM32960S1);
                        }
                        jArr9[i30] = jM32960S6 + jM32960S1;
                        if (z7) {
                            i35 = i34;
                            if (iArr6[i30] > i35) {
                                i33 = iArr9[i31];
                            }
                            i30++;
                            i31++;
                            i32 = i50;
                            jArr2 = jArr14;
                            iArr2 = iArr16;
                            j7 = j16;
                            iArr7 = iArr17;
                        } else {
                            i35 = i34;
                        }
                        i33 = i35;
                        i30++;
                        i31++;
                        i32 = i50;
                        jArr2 = jArr14;
                        iArr2 = iArr16;
                        j7 = j16;
                        iArr7 = iArr17;
                    }
                    long[] jArr15 = jArr2;
                    long j17 = j7 + track2.f44721h[i27];
                    i27++;
                    i29 = i33;
                    iArr8 = iArr9;
                    j7 = j17;
                    iArr3 = iArr14;
                    jArr2 = jArr15;
                    iArr2 = iArr2;
                    iArr4 = iArr15;
                    jArr7 = jArr7;
                    iArr7 = iArr7;
                }
                return new TrackSampleTable(track, jArr8, iArr6, i29, jArr9, iArr7, Util.m32960S0(j7, 1000000L, track2.f44717d));
            }
            i22 = i15;
            i23 = i16;
            jArr4 = track2.f44721h;
            if (jArr4.length != 1) {
            }
            if (track2.f44715b == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            iArr3 = new int[jArr4.length];
            iArr4 = new int[jArr4.length];
            jArr5 = (long[]) Assertions.m32644e(track2.f44722i);
            i24 = 0;
            z6 = false;
            i25 = 0;
            i26 = 0;
            while (true) {
                jArr6 = track2.f44721h;
                if (i24 >= jArr6.length) {
                    break;
                    break;
                }
                long[] jArr16 = jArr;
                int[] iArr18 = iArr;
                j9 = jArr5[i24];
                if (j9 != -1) {
                    i37 = i26;
                    boolean z12 = z6;
                    int i410 = i25;
                    long jM32960S7 = Util.m32960S0(jArr6[i24], track2.f44716c, track2.f44717d);
                    iArr3[i24] = Util.m32996h(jArr2, j9, true, true);
                    iArr4[i24] = Util.m32984d(jArr2, j9 + jM32960S7, z5, false);
                    while (true) {
                        i38 = iArr3[i24];
                        i36 = iArr4[i24];
                        if (i38 < i36) {
                            break;
                        }
                        break;
                        break;
                        iArr3[i24] = i38 + 1;
                    }
                    i25 = i410 + (i36 - i38);
                    if (i37 != i38) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z8 = z12 | z9;
                } else {
                    z8 = z6;
                    i36 = i26;
                }
                i24++;
                z6 = z8;
                i26 = i36;
                jArr = jArr16;
                iArr = iArr18;
            }
            jArr7 = jArr;
            iArr5 = iArr;
            boolean z13 = z6;
            i27 = 0;
            z7 = z13 | (i25 != i22);
            if (z7) {
                jArr8 = new long[i25];
            } else {
                jArr8 = jArr7;
            }
            if (z7) {
                iArr6 = new int[i25];
            } else {
                iArr6 = iArr5;
            }
            if (z7) {
                i28 = 0;
            } else {
                i28 = i23;
            }
            if (z7) {
                iArr7 = new int[i25];
            } else {
                iArr7 = iArr2;
            }
            jArr9 = new long[i25];
            i29 = i28;
            iArr8 = iArr5;
            j7 = 0;
            i30 = 0;
            while (i27 < track2.f44721h.length) {
                j8 = track2.f44722i[i27];
                i31 = iArr3[i27];
                int[] iArr19 = iArr3;
                i32 = iArr4[i27];
                int[] iArr110 = iArr4;
                if (z7) {
                    int i411 = i32 - i31;
                    System.arraycopy(jArr7, i31, jArr8, i30, i411);
                    iArr9 = iArr8;
                    System.arraycopy(iArr9, i31, iArr6, i30, i411);
                    System.arraycopy(iArr2, i31, iArr7, i30, i411);
                } else {
                    iArr9 = iArr8;
                }
                i33 = i29;
                while (i31 < i32) {
                    i34 = i33;
                    int i51 = i32;
                    long jM32960S8 = Util.m32960S0(j7, 1000000L, track2.f44717d);
                    long[] jArr17 = jArr2;
                    int[] iArr111 = iArr2;
                    jM32960S1 = Util.m32960S0(jArr2[i31] - j8, 1000000L, track2.f44716c);
                    int[] iArr112 = iArr7;
                    long j18 = j7;
                    if (m37687c(track2.f44715b)) {
                        jM32960S1 = Math.max(0L, jM32960S1);
                    }
                    jArr9[i30] = jM32960S8 + jM32960S1;
                    if (z7) {
                        i35 = i34;
                        if (iArr6[i30] > i35) {
                            i33 = iArr9[i31];
                        }
                        i30++;
                        i31++;
                        i32 = i51;
                        jArr2 = jArr17;
                        iArr2 = iArr111;
                        j7 = j18;
                        iArr7 = iArr112;
                    } else {
                        i35 = i34;
                    }
                    i33 = i35;
                    i30++;
                    i31++;
                    i32 = i51;
                    jArr2 = jArr17;
                    iArr2 = iArr111;
                    j7 = j18;
                    iArr7 = iArr112;
                }
                long[] jArr18 = jArr2;
                long j19 = j7 + track2.f44721h[i27];
                i27++;
                i29 = i33;
                iArr8 = iArr9;
                j7 = j19;
                iArr3 = iArr19;
                jArr2 = jArr18;
                iArr2 = iArr2;
                iArr4 = iArr110;
                jArr7 = jArr7;
                iArr7 = iArr7;
            }
            return new TrackSampleTable(track, jArr8, iArr6, i29, jArr9, iArr7, Util.m32960S0(j7, 1000000L, track2.f44717d));
        }
        iM32843L2 = 0;
        iM32843L3 = -1;
        iMo37716a = stz2SampleSizeBox.mo37716a();
        String str3 = track.f44719f.f38947n;
        if (iMo37716a == -1) {
            z3 = false;
        } else {
            z3 = false;
        }
        if (z3) {
            int i310 = chunkIterator.f44580a;
            jArr10 = new long[i310];
            iArr10 = new int[i310];
            while (chunkIterator.m37711a()) {
                int i412 = chunkIterator.f44581b;
                jArr10[i412] = chunkIterator.f44583d;
                iArr10[i412] = chunkIterator.f44582c;
            }
            FixedSampleSizeRechunker.Results resultsM37720a2 = FixedSampleSizeRechunker.m37720a(iMo37716a, jArr10, iArr10, iM32843L9);
            long[] jArr19 = resultsM37720a2.f44612a;
            int[] iArr113 = resultsM37720a2.f44613b;
            int i413 = resultsM37720a2.f44614c;
            long[] jArr110 = resultsM37720a2.f44615d;
            int[] iArr114 = resultsM37720a2.f44616e;
            long j110 = resultsM37720a2.f44617f;
            track2 = track;
            i15 = sampleCount;
            jArr = jArr19;
            iArr = iArr113;
            i16 = i413;
            iArr2 = iArr114;
            j5 = j110;
            jArr2 = jArr110;
        } else {
            jArrCopyOf = new long[sampleCount];
            iArrCopyOf = new int[sampleCount];
            jArrCopyOf2 = new long[sampleCount];
            iArrCopyOf2 = new int[sampleCount];
            iM32843L4 = iM32843L3;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            iM32867q = 0;
            iM32843L5 = 0;
            j3 = 0;
            j4 = 0;
            i6 = iM32843L;
            i7 = iM32843L9;
            i8 = iM32843L8;
            i9 = iM32843L7;
            i10 = iM32843L2;
            while (true) {
                i11 = i9;
                if (i3 < sampleCount) {
                    i12 = i8;
                    i13 = i5;
                    break;
                }
                j6 = j4;
                i17 = i5;
                zM37711a = true;
                while (i17 == 0) {
                    zM37711a = chunkIterator.m37711a();
                    if (zM37711a) {
                        break;
                        break;
                    }
                    int i414 = i8;
                    long j111 = chunkIterator.f44583d;
                    i17 = chunkIterator.f44582c;
                    j6 = j111;
                    i8 = i414;
                    i7 = i7;
                    sampleCount = sampleCount;
                }
                i18 = sampleCount;
                i12 = i8;
                i19 = i7;
                if (!zM37711a) {
                    Log.m32767i("AtomParsers", "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i3);
                    sampleCount = i3;
                    i13 = i17;
                    break;
                }
                if (parsableByteArray5 != null) {
                    while (iM32843L5 == 0) {
                        iM32843L5 = parsableByteArray5.m32843L();
                        iM32867q = parsableByteArray5.m32867q();
                        i6--;
                    }
                    iM32843L5--;
                }
                int i415 = iM32867q;
                jArrCopyOf[i3] = j6;
                nextSampleSize = stz2SampleSizeBox.readNextSampleSize();
                iArrCopyOf[i3] = nextSampleSize;
                if (nextSampleSize > i4) {
                    i4 = nextSampleSize;
                }
                jArrCopyOf2[i3] = j3 + ((long) i415);
                if (parsableByteArray4 == null) {
                    i20 = 1;
                } else {
                    i20 = 0;
                }
                iArrCopyOf2[i3] = i20;
                if (i3 == iM32843L4) {
                    iArrCopyOf2[i3] = 1;
                    i10--;
                    if (i10 > 0) {
                        iM32843L4 = ((ParsableByteArray) Assertions.m32644e(parsableByteArray4)).m32843L() - 1;
                    }
                }
                int i416 = iM32843L4;
                j3 += (long) i19;
                iM32843L6 = i12 - 1;
                if (iM32843L6 == 0) {
                    iM32867q2 = i19;
                    i21 = i11;
                } else {
                    iM32867q2 = i19;
                    i21 = i11;
                }
                int i417 = iM32843L6;
                long j112 = j6 + ((long) iArrCopyOf[i3]);
                int i418 = i17 - 1;
                i3++;
                j4 = j112;
                iM32843L4 = i416;
                i7 = iM32867q2;
                i5 = i418;
                sampleCount = i18;
                iM32867q = i415;
                i9 = i21;
                i8 = i417;
            }
            long j113 = j3 + ((long) iM32867q);
            if (parsableByteArray5 != null) {
                z4 = true;
                break;
            }
            while (true) {
                if (i6 > 0) {
                    z4 = true;
                    break;
                }
                if (parsableByteArray5.m32843L() != 0) {
                    z4 = false;
                    break;
                }
                parsableByteArray5.m32867q();
                i6--;
            }
            if (i10 != 0) {
                i14 = iM32843L5;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Inconsistent stbl box for track ");
                track2 = track;
                sb2.append(track2.f44714a);
                sb2.append(": remainingSynchronizationSamples ");
                sb2.append(i10);
                sb2.append(", remainingSamplesAtTimestampDelta ");
                sb2.append(i12);
                sb2.append(", remainingSamplesInChunk ");
                sb2.append(i13);
                sb2.append(", remainingTimestampDeltaChanges ");
                sb2.append(i11);
                sb2.append(", remainingSamplesAtTimestampOffset ");
                sb2.append(i14);
                if (z4) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                sb2.append(str);
                Log.m32767i("AtomParsers", sb2.toString());
            } else {
                i14 = iM32843L5;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Inconsistent stbl box for track ");
                track2 = track;
                sb3.append(track2.f44714a);
                sb3.append(": remainingSynchronizationSamples ");
                sb3.append(i10);
                sb3.append(", remainingSamplesAtTimestampDelta ");
                sb3.append(i12);
                sb3.append(", remainingSamplesInChunk ");
                sb3.append(i13);
                sb3.append(", remainingTimestampDeltaChanges ");
                sb3.append(i11);
                sb3.append(", remainingSamplesAtTimestampOffset ");
                sb3.append(i14);
                if (z4) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                sb3.append(str);
                Log.m32767i("AtomParsers", sb3.toString());
            }
            i15 = sampleCount;
            jArr = jArrCopyOf;
            iArr = iArrCopyOf;
            i16 = i4;
            j5 = j113;
            jArr2 = jArrCopyOf2;
            iArr2 = iArrCopyOf2;
        }
        jM32960S0 = Util.m32960S0(j5, 1000000L, track2.f44716c);
        jArr3 = track2.f44721h;
        if (jArr3 == null) {
            Util.m32962T0(jArr2, 1000000L, track2.f44716c);
            return new TrackSampleTable(track, jArr, iArr, i16, jArr2, iArr2, jM32960S0);
        }
        if (jArr3.length != 1) {
            i22 = i15;
            i23 = i16;
        } else {
            i22 = i15;
            i23 = i16;
        }
        jArr4 = track2.f44721h;
        if (jArr4.length != 1) {
        }
        if (track2.f44715b == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        iArr3 = new int[jArr4.length];
        iArr4 = new int[jArr4.length];
        jArr5 = (long[]) Assertions.m32644e(track2.f44722i);
        i24 = 0;
        z6 = false;
        i25 = 0;
        i26 = 0;
        while (true) {
            jArr6 = track2.f44721h;
            if (i24 >= jArr6.length) {
                break;
                break;
            }
            long[] jArr111 = jArr;
            int[] iArr115 = iArr;
            j9 = jArr5[i24];
            if (j9 != -1) {
                i37 = i26;
                boolean z14 = z6;
                int i419 = i25;
                long jM32960S9 = Util.m32960S0(jArr6[i24], track2.f44716c, track2.f44717d);
                iArr3[i24] = Util.m32996h(jArr2, j9, true, true);
                iArr4[i24] = Util.m32984d(jArr2, j9 + jM32960S9, z5, false);
                while (true) {
                    i38 = iArr3[i24];
                    i36 = iArr4[i24];
                    if (i38 < i36) {
                        break;
                        break;
                    }
                    break;
                    break;
                    iArr3[i24] = i38 + 1;
                }
                i25 = i419 + (i36 - i38);
                if (i37 != i38) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z8 = z14 | z9;
            } else {
                z8 = z6;
                i36 = i26;
            }
            i24++;
            z6 = z8;
            i26 = i36;
            jArr = jArr111;
            iArr = iArr115;
        }
        jArr7 = jArr;
        iArr5 = iArr;
        boolean z15 = z6;
        i27 = 0;
        z7 = z15 | (i25 != i22);
        if (z7) {
            jArr8 = new long[i25];
        } else {
            jArr8 = jArr7;
        }
        if (z7) {
            iArr6 = new int[i25];
        } else {
            iArr6 = iArr5;
        }
        if (z7) {
            i28 = 0;
        } else {
            i28 = i23;
        }
        if (z7) {
            iArr7 = new int[i25];
        } else {
            iArr7 = iArr2;
        }
        jArr9 = new long[i25];
        i29 = i28;
        iArr8 = iArr5;
        j7 = 0;
        i30 = 0;
        while (i27 < track2.f44721h.length) {
            j8 = track2.f44722i[i27];
            i31 = iArr3[i27];
            int[] iArr116 = iArr3;
            i32 = iArr4[i27];
            int[] iArr117 = iArr4;
            if (z7) {
                int i4110 = i32 - i31;
                System.arraycopy(jArr7, i31, jArr8, i30, i4110);
                iArr9 = iArr8;
                System.arraycopy(iArr9, i31, iArr6, i30, i4110);
                System.arraycopy(iArr2, i31, iArr7, i30, i4110);
            } else {
                iArr9 = iArr8;
            }
            i33 = i29;
            while (i31 < i32) {
                i34 = i33;
                int i52 = i32;
                long jM32960S10 = Util.m32960S0(j7, 1000000L, track2.f44717d);
                long[] jArr112 = jArr2;
                int[] iArr118 = iArr2;
                jM32960S1 = Util.m32960S0(jArr2[i31] - j8, 1000000L, track2.f44716c);
                int[] iArr119 = iArr7;
                long j114 = j7;
                if (m37687c(track2.f44715b)) {
                    jM32960S1 = Math.max(0L, jM32960S1);
                }
                jArr9[i30] = jM32960S10 + jM32960S1;
                if (z7) {
                    i35 = i34;
                    if (iArr6[i30] > i35) {
                        i33 = iArr9[i31];
                    }
                    i30++;
                    i31++;
                    i32 = i52;
                    jArr2 = jArr112;
                    iArr2 = iArr118;
                    j7 = j114;
                    iArr7 = iArr119;
                } else {
                    i35 = i34;
                }
                i33 = i35;
                i30++;
                i31++;
                i32 = i52;
                jArr2 = jArr112;
                iArr2 = iArr118;
                j7 = j114;
                iArr7 = iArr119;
            }
            long[] jArr113 = jArr2;
            long j115 = j7 + track2.f44721h[i27];
            i27++;
            i29 = i33;
            iArr8 = iArr9;
            j7 = j115;
            iArr3 = iArr116;
            jArr2 = jArr113;
            iArr2 = iArr2;
            iArr4 = iArr117;
            jArr7 = jArr7;
            iArr7 = iArr7;
        }
        return new TrackSampleTable(track, jArr8, iArr6, i29, jArr9, iArr7, Util.m32960S0(j7, 1000000L, track2.f44717d));
    }

    /* JADX INFO: renamed from: x */
    private static StsdData m37708x(ParsableByteArray parsableByteArray, int i3, int i4, String str, DrmInitData drmInitData, boolean z2) throws ParserException {
        int i5;
        parsableByteArray.m32852U(12);
        int iM32867q = parsableByteArray.m32867q();
        StsdData stsdData = new StsdData(iM32867q);
        for (int i6 = 0; i6 < iM32867q; i6++) {
            int iM32858f = parsableByteArray.m32858f();
            int iM32867q2 = parsableByteArray.m32867q();
            ExtractorUtil.m37255a(iM32867q2 > 0, "childAtomSize must be positive");
            int iM32867q3 = parsableByteArray.m32867q();
            if (iM32867q3 == 1635148593 || iM32867q3 == 1635148595 || iM32867q3 == 1701733238 || iM32867q3 == 1831958048 || iM32867q3 == 1836070006 || iM32867q3 == 1752589105 || iM32867q3 == 1751479857 || iM32867q3 == 1932670515 || iM32867q3 == 1211250227 || iM32867q3 == 1987063864 || iM32867q3 == 1987063865 || iM32867q3 == 1635135537 || iM32867q3 == 1685479798 || iM32867q3 == 1685479729 || iM32867q3 == 1685481573 || iM32867q3 == 1685481521) {
                i5 = iM32858f;
                m37683E(parsableByteArray, iM32867q3, i5, iM32867q2, i3, i4, drmInitData, stsdData, i6);
            } else if (iM32867q3 == 1836069985 || iM32867q3 == 1701733217 || iM32867q3 == 1633889587 || iM32867q3 == 1700998451 || iM32867q3 == 1633889588 || iM32867q3 == 1835823201 || iM32867q3 == 1685353315 || iM32867q3 == 1685353317 || iM32867q3 == 1685353320 || iM32867q3 == 1685353324 || iM32867q3 == 1685353336 || iM32867q3 == 1935764850 || iM32867q3 == 1935767394 || iM32867q3 == 1819304813 || iM32867q3 == 1936684916 || iM32867q3 == 1953984371 || iM32867q3 == 778924082 || iM32867q3 == 778924083 || iM32867q3 == 1835557169 || iM32867q3 == 1835560241 || iM32867q3 == 1634492771 || iM32867q3 == 1634492791 || iM32867q3 == 1970037111 || iM32867q3 == 1332770163 || iM32867q3 == 1716281667) {
                i5 = iM32858f;
                m37691g(parsableByteArray, iM32867q3, iM32858f, iM32867q2, i3, str, z2, drmInitData, stsdData, i6);
            } else {
                if (iM32867q3 == 1414810956 || iM32867q3 == 1954034535 || iM32867q3 == 2004251764 || iM32867q3 == 1937010800 || iM32867q3 == 1664495672) {
                    m37709y(parsableByteArray, iM32867q3, iM32858f, iM32867q2, i3, str, stsdData);
                } else if (iM32867q3 == 1835365492) {
                    m37700p(parsableByteArray, iM32867q3, iM32858f, i3, stsdData);
                } else if (iM32867q3 == 1667329389) {
                    stsdData.f44594b = new Format.Builder().m31896V(i3).m31909i0(MimeTypes.APPLICATION_CAMERA_MOTION).m31882H();
                }
                i5 = iM32858f;
            }
            parsableByteArray.m32852U(i5 + iM32867q2);
        }
        return stsdData;
    }

    /* JADX INFO: renamed from: y */
    private static void m37709y(ParsableByteArray parsableByteArray, int i3, int i4, int i5, int i6, String str, StsdData stsdData) {
        parsableByteArray.m32852U(i4 + 16);
        String str2 = MimeTypes.APPLICATION_TTML;
        ImmutableList immutableListM80194A = null;
        long j3 = Long.MAX_VALUE;
        if (i3 != 1414810956) {
            if (i3 == 1954034535) {
                int i7 = i5 - 16;
                byte[] bArr = new byte[i7];
                parsableByteArray.m32863l(bArr, 0, i7);
                immutableListM80194A = ImmutableList.m80194A(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i3 == 2004251764) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i3 == 1937010800) {
                j3 = 0;
            } else {
                if (i3 != 1664495672) {
                    throw new IllegalStateException();
                }
                stsdData.f44596d = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            }
        }
        stsdData.f44594b = new Format.Builder().m31896V(i6).m31909i0(str2).m31900Z(str).m31913m0(j3).m31898X(immutableListM80194A).m31882H();
    }

    /* JADX INFO: renamed from: z */
    private static TkhdData m37710z(ParsableByteArray parsableByteArray) {
        long j3;
        parsableByteArray.m32852U(8);
        int iM37674c = Atom.m37674c(parsableByteArray.m32867q());
        parsableByteArray.m32853V(iM37674c == 0 ? 8 : 16);
        int iM32867q = parsableByteArray.m32867q();
        parsableByteArray.m32853V(4);
        int iM32858f = parsableByteArray.m32858f();
        int i3 = iM37674c == 0 ? 4 : 8;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            j3 = C16907C.TIME_UNSET;
            if (i5 >= i3) {
                parsableByteArray.m32853V(i3);
                break;
            }
            if (parsableByteArray.m32857e()[iM32858f + i5] != -1) {
                long jM32841J = iM37674c == 0 ? parsableByteArray.m32841J() : parsableByteArray.m32844M();
                if (jM32841J == 0) {
                    break;
                }
                j3 = jM32841J;
                break;
            }
            i5++;
        }
        parsableByteArray.m32853V(16);
        int iM32867q2 = parsableByteArray.m32867q();
        int iM32867q3 = parsableByteArray.m32867q();
        parsableByteArray.m32853V(4);
        int iM32867q4 = parsableByteArray.m32867q();
        int iM32867q5 = parsableByteArray.m32867q();
        if (iM32867q2 == 0 && iM32867q3 == 65536 && iM32867q4 == -65536 && iM32867q5 == 0) {
            i4 = 90;
        } else if (iM32867q2 == 0 && iM32867q3 == -65536 && iM32867q4 == 65536 && iM32867q5 == 0) {
            i4 = 270;
        } else if (iM32867q2 == -65536 && iM32867q3 == 0 && iM32867q4 == 0 && iM32867q5 == -65536) {
            i4 = 180;
        }
        return new TkhdData(iM32867q, j3, i4);
    }
}
