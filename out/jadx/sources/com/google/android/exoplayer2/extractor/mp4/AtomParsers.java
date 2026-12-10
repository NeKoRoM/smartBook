package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.container.CreationTime;
import com.google.android.exoplayer2.container.Mp4LocationData;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.exoplayer2.video.DolbyVisionConfig;
import com.google.android.exoplayer2.video.HevcConfig;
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

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
final class AtomParsers {

    /* JADX INFO: renamed from: a */
    private static final byte[] f75667a = Util.m74034i0("OpusHead");

    /* JADX INFO: loaded from: classes7.dex */
    private static final class ChunkIterator {

        /* JADX INFO: renamed from: a */
        public final int f75668a;

        /* JADX INFO: renamed from: b */
        public int f75669b;

        /* JADX INFO: renamed from: c */
        public int f75670c;

        /* JADX INFO: renamed from: d */
        public long f75671d;

        /* JADX INFO: renamed from: e */
        private final boolean f75672e;

        /* JADX INFO: renamed from: f */
        private final ParsableByteArray f75673f;

        /* JADX INFO: renamed from: g */
        private final ParsableByteArray f75674g;

        /* JADX INFO: renamed from: h */
        private int f75675h;

        /* JADX INFO: renamed from: i */
        private int f75676i;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z2) throws ParserException {
            this.f75674g = parsableByteArray;
            this.f75673f = parsableByteArray2;
            this.f75672e = z2;
            parsableByteArray2.m73853U(12);
            this.f75668a = parsableByteArray2.m73844L();
            parsableByteArray.m73853U(12);
            this.f75676i = parsableByteArray.m73844L();
            ExtractorUtil.m69338a(parsableByteArray.m73868q() == 1, "first_chunk must be 1");
            this.f75669b = -1;
        }

        /* JADX INFO: renamed from: a */
        public boolean m69646a() {
            int i3 = this.f75669b + 1;
            this.f75669b = i3;
            if (i3 == this.f75668a) {
                return false;
            }
            this.f75671d = this.f75672e ? this.f75673f.m73845M() : this.f75673f.m73842J();
            if (this.f75669b == this.f75675h) {
                this.f75670c = this.f75674g.m73844L();
                this.f75674g.m73854V(4);
                int i4 = this.f75676i - 1;
                this.f75676i = i4;
                this.f75675h = i4 > 0 ? this.f75674g.m73844L() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class EsdsData {

        /* JADX INFO: renamed from: a */
        private final String f75677a;

        /* JADX INFO: renamed from: b */
        private final byte[] f75678b;

        /* JADX INFO: renamed from: c */
        private final long f75679c;

        /* JADX INFO: renamed from: d */
        private final long f75680d;

        public EsdsData(String str, byte[] bArr, long j3, long j4) {
            this.f75677a = str;
            this.f75678b = bArr;
            this.f75679c = j3;
            this.f75680d = j4;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class MvhdInfo {

        /* JADX INFO: renamed from: a */
        public final Metadata f75681a;

        /* JADX INFO: renamed from: b */
        public final long f75682b;

        public MvhdInfo(Metadata metadata, long j3) {
            this.f75681a = metadata;
            this.f75682b = j3;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private interface SampleSizeBox {
        /* JADX INFO: renamed from: a */
        int mo69651a();

        int getSampleCount();

        int readNextSampleSize();
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class StsdData {

        /* JADX INFO: renamed from: a */
        public final TrackEncryptionBox[] f75683a;

        /* JADX INFO: renamed from: b */
        public Format f75684b;

        /* JADX INFO: renamed from: c */
        public int f75685c;

        /* JADX INFO: renamed from: d */
        public int f75686d = 0;

        public StsdData(int i3) {
            this.f75683a = new TrackEncryptionBox[i3];
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class StszSampleSizeBox implements SampleSizeBox {

        /* JADX INFO: renamed from: a */
        private final int f75687a;

        /* JADX INFO: renamed from: b */
        private final int f75688b;

        /* JADX INFO: renamed from: c */
        private final ParsableByteArray f75689c;

        public StszSampleSizeBox(Atom.LeafAtom leafAtom, Format format) {
            ParsableByteArray parsableByteArray = leafAtom.f75666b;
            this.f75689c = parsableByteArray;
            parsableByteArray.m73853U(12);
            int iM73844L = parsableByteArray.m73844L();
            if (MimeTypes.AUDIO_RAW.equals(format.f73597n)) {
                int iM74010a0 = Util.m74010a0(format.f73578C, format.f73576A);
                if (iM73844L == 0 || iM73844L % iM74010a0 != 0) {
                    Log.m73742i("AtomParsers", "Audio sample size mismatch. stsd sample size: " + iM74010a0 + ", stsz sample size: " + iM73844L);
                    iM73844L = iM74010a0;
                }
            }
            this.f75687a = iM73844L == 0 ? -1 : iM73844L;
            this.f75688b = parsableByteArray.m73844L();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        /* JADX INFO: renamed from: a */
        public int mo69651a() {
            return this.f75687a;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.f75688b;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i3 = this.f75687a;
            return i3 == -1 ? this.f75689c.m73844L() : i3;
        }
    }

    static final class Stz2SampleSizeBox implements SampleSizeBox {

        /* JADX INFO: renamed from: a */
        private final ParsableByteArray f75690a;

        /* JADX INFO: renamed from: b */
        private final int f75691b;

        /* JADX INFO: renamed from: c */
        private final int f75692c;

        /* JADX INFO: renamed from: d */
        private int f75693d;

        /* JADX INFO: renamed from: e */
        private int f75694e;

        public Stz2SampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.f75666b;
            this.f75690a = parsableByteArray;
            parsableByteArray.m73853U(12);
            this.f75692c = parsableByteArray.m73844L() & 255;
            this.f75691b = parsableByteArray.m73844L();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        /* JADX INFO: renamed from: a */
        public int mo69651a() {
            return -1;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.f75691b;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i3 = this.f75692c;
            if (i3 == 8) {
                return this.f75690a.m73840H();
            }
            if (i3 == 16) {
                return this.f75690a.m73846N();
            }
            int i4 = this.f75693d;
            this.f75693d = i4 + 1;
            if (i4 % 2 != 0) {
                return this.f75694e & 15;
            }
            int iM73840H = this.f75690a.m73840H();
            this.f75694e = iM73840H;
            return (iM73840H & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class TkhdData {

        /* JADX INFO: renamed from: a */
        private final int f75695a;

        /* JADX INFO: renamed from: b */
        private final long f75696b;

        /* JADX INFO: renamed from: c */
        private final int f75697c;

        public TkhdData(int i3, long j3, int i4) {
            this.f75695a = i3;
            this.f75696b = j3;
            this.f75697c = i4;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class UdtaInfo {

        /* JADX INFO: renamed from: a */
        public final Metadata f75698a;

        /* JADX INFO: renamed from: b */
        public final Metadata f75699b;

        /* JADX INFO: renamed from: c */
        public final Metadata f75700c;

        public UdtaInfo(Metadata metadata, Metadata metadata2, Metadata metadata3) {
            this.f75698a = metadata;
            this.f75699b = metadata2;
            this.f75700c = metadata3;
        }
    }

    /* JADX INFO: renamed from: A */
    private static Track m69614A(Atom.ContainerAtom containerAtom, Atom.LeafAtom leafAtom, long j3, DrmInitData drmInitData, boolean z2, boolean z3) throws ParserException {
        long[] jArr;
        long[] jArr2;
        Atom.ContainerAtom containerAtomM69612f;
        Pair pairM69628i;
        Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom) Assertions.m73586e(containerAtom.m69612f(1835297121));
        int iM69624e = m69624e(m69631l(((Atom.LeafAtom) Assertions.m73586e(containerAtom2.m69613g(1751411826))).f75666b));
        if (iM69624e == -1) {
            return null;
        }
        TkhdData tkhdDataM69645z = m69645z(((Atom.LeafAtom) Assertions.m73586e(containerAtom.m69613g(1953196132))).f75666b);
        long jM73986O0 = C16907C.TIME_UNSET;
        long j4 = j3 == C16907C.TIME_UNSET ? tkhdDataM69645z.f75696b : j3;
        long j5 = m69636q(leafAtom.f75666b).f75682b;
        if (j4 != C16907C.TIME_UNSET) {
            jM73986O0 = Util.m73986O0(j4, 1000000L, j5);
        }
        long j6 = jM73986O0;
        Atom.ContainerAtom containerAtom3 = (Atom.ContainerAtom) Assertions.m73586e(((Atom.ContainerAtom) Assertions.m73586e(containerAtom2.m69612f(1835626086))).m69612f(1937007212));
        Pair pairM69633n = m69633n(((Atom.LeafAtom) Assertions.m73586e(containerAtom2.m69613g(1835296868))).f75666b);
        Atom.LeafAtom leafAtomM69613g = containerAtom3.m69613g(1937011556);
        if (leafAtomM69613g == null) {
            throw ParserException.m67974a("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        StsdData stsdDataM69643x = m69643x(leafAtomM69613g.f75666b, tkhdDataM69645z.f75695a, tkhdDataM69645z.f75697c, (String) pairM69633n.second, drmInitData, z3);
        if (z2 || (containerAtomM69612f = containerAtom.m69612f(1701082227)) == null || (pairM69628i = m69628i(containerAtomM69612f)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairM69628i.first;
            jArr2 = (long[]) pairM69628i.second;
            jArr = jArr3;
        }
        if (stsdDataM69643x.f75684b == null) {
            return null;
        }
        return new Track(tkhdDataM69645z.f75695a, iM69624e, ((Long) pairM69633n.first).longValue(), j5, j6, stsdDataM69643x.f75684b, stsdDataM69643x.f75686d, stsdDataM69643x.f75683a, stsdDataM69643x.f75685c, jArr, jArr2);
    }

    /* JADX INFO: renamed from: B */
    public static List m69615B(Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder, long j3, DrmInitData drmInitData, boolean z2, boolean z3, Function function) {
        Track track;
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < containerAtom.f75665d.size(); i3++) {
            Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom) containerAtom.f75665d.get(i3);
            if (containerAtom2.f75662a == 1953653099 && (track = (Track) function.apply(m69614A(containerAtom2, (Atom.LeafAtom) Assertions.m73586e(containerAtom.m69613g(1836476516)), j3, drmInitData, z2, z3))) != null) {
                arrayList.add(m69642w(track, (Atom.ContainerAtom) Assertions.m73586e(((Atom.ContainerAtom) Assertions.m73586e(((Atom.ContainerAtom) Assertions.m73586e(containerAtom2.m69612f(1835297121))).m69612f(1835626086))).m69612f(1937007212)), gaplessInfoHolder));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: C */
    public static UdtaInfo m69616C(Atom.LeafAtom leafAtom) {
        ParsableByteArray parsableByteArray = leafAtom.f75666b;
        parsableByteArray.m73853U(8);
        Metadata metadataM69617D = null;
        Metadata metadataM69641v = null;
        Metadata metadataM69619F = null;
        while (parsableByteArray.m73855a() >= 8) {
            int iM73859f = parsableByteArray.m73859f();
            int iM73868q = parsableByteArray.m73868q();
            int iM73868q2 = parsableByteArray.m73868q();
            if (iM73868q2 == 1835365473) {
                parsableByteArray.m73853U(iM73859f);
                metadataM69617D = m69617D(parsableByteArray, iM73859f + iM73868q);
            } else if (iM73868q2 == 1936553057) {
                parsableByteArray.m73853U(iM73859f);
                metadataM69641v = m69641v(parsableByteArray, iM73859f + iM73868q);
            } else if (iM73868q2 == -1451722374) {
                metadataM69619F = m69619F(parsableByteArray);
            }
            parsableByteArray.m73853U(iM73859f + iM73868q);
        }
        return new UdtaInfo(metadataM69617D, metadataM69641v, metadataM69619F);
    }

    /* JADX INFO: renamed from: D */
    private static Metadata m69617D(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.m73854V(8);
        m69625f(parsableByteArray);
        while (parsableByteArray.m73859f() < i3) {
            int iM73859f = parsableByteArray.m73859f();
            int iM73868q = parsableByteArray.m73868q();
            if (parsableByteArray.m73868q() == 1768715124) {
                parsableByteArray.m73853U(iM73859f);
                return m69632m(parsableByteArray, iM73859f + iM73868q);
            }
            parsableByteArray.m73853U(iM73859f + iM73868q);
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    private static void m69618E(ParsableByteArray parsableByteArray, int i3, int i4, int i5, int i6, int i7, DrmInitData drmInitData, StsdData stsdData, int i8) throws ParserException {
        String str;
        float f3;
        List list;
        int i9;
        int i10;
        String str2;
        int i11;
        int i12;
        int i13;
        String str3;
        int i14 = i4;
        int i15 = i5;
        DrmInitData drmInitDataM69178c = drmInitData;
        StsdData stsdData2 = stsdData;
        parsableByteArray.m73853U(i14 + 16);
        parsableByteArray.m73854V(16);
        int iM73846N = parsableByteArray.m73846N();
        int iM73846N2 = parsableByteArray.m73846N();
        parsableByteArray.m73854V(50);
        int iM73859f = parsableByteArray.m73859f();
        int iIntValue = i3;
        if (iIntValue == 1701733238) {
            Pair pairM69639t = m69639t(parsableByteArray, i14, i15);
            if (pairM69639t != null) {
                iIntValue = ((Integer) pairM69639t.first).intValue();
                drmInitDataM69178c = drmInitDataM69178c == null ? null : drmInitDataM69178c.m69178c(((TrackEncryptionBox) pairM69639t.second).f75818b);
                stsdData2.f75683a[i8] = (TrackEncryptionBox) pairM69639t.second;
            }
            parsableByteArray.m73853U(iM73859f);
        }
        String str4 = MimeTypes.VIDEO_H263;
        if (iIntValue == 1831958048) {
            str = MimeTypes.VIDEO_MPEG;
        } else {
            str = iIntValue == 1211250227 ? MimeTypes.VIDEO_H263 : null;
        }
        float fM69637r = 1.0f;
        String str5 = null;
        List listM80194A = null;
        byte[] bArrM69638s = null;
        int i16 = -1;
        int iM74096h = -1;
        int i17 = -1;
        int iM74097i = -1;
        ByteBuffer byteBufferM69620a = null;
        EsdsData esdsDataM69629j = null;
        boolean z2 = false;
        while (iM73859f - i14 < i15) {
            parsableByteArray.m73853U(iM73859f);
            int iM73859f2 = parsableByteArray.m73859f();
            int iM73868q = parsableByteArray.m73868q();
            if (iM73868q == 0 && parsableByteArray.m73859f() - i14 == i15) {
                break;
            }
            ExtractorUtil.m69338a(iM73868q > 0, "childAtomSize must be positive");
            int iM73868q2 = parsableByteArray.m73868q();
            if (iM73868q2 == 1635148611) {
                ExtractorUtil.m69338a(str == null, null);
                parsableByteArray.m73853U(iM73859f2 + 8);
                AvcConfig avcConfigM74090b = AvcConfig.m74090b(parsableByteArray);
                listM80194A = avcConfigM74090b.f80646a;
                stsdData2.f75685c = avcConfigM74090b.f80647b;
                if (!z2) {
                    fM69637r = avcConfigM74090b.f80653h;
                }
                str5 = avcConfigM74090b.f80654i;
                i11 = avcConfigM74090b.f80650e;
                i12 = avcConfigM74090b.f80651f;
                i13 = avcConfigM74090b.f80652g;
                str3 = "video/avc";
            } else {
                if (iM73868q2 == 1752589123) {
                    ExtractorUtil.m69338a(str == null, null);
                    parsableByteArray.m73853U(iM73859f2 + 8);
                    HevcConfig hevcConfigM74160a = HevcConfig.m74160a(parsableByteArray);
                    listM80194A = hevcConfigM74160a.f80723a;
                    stsdData2.f75685c = hevcConfigM74160a.f80724b;
                    if (!z2) {
                        fM69637r = hevcConfigM74160a.f80730h;
                    }
                    str5 = hevcConfigM74160a.f80731i;
                    i11 = hevcConfigM74160a.f80727e;
                    i12 = hevcConfigM74160a.f80728f;
                    i13 = hevcConfigM74160a.f80729g;
                    str3 = "video/hevc";
                } else {
                    if (iM73868q2 == 1685480259 || iM73868q2 == 1685485123) {
                        drmInitDataM69178c = drmInitDataM69178c;
                        iM73846N2 = iM73846N2;
                        iIntValue = iIntValue;
                        f3 = fM69637r;
                        list = listM80194A;
                        i9 = iM74096h;
                        i10 = iM74097i;
                        DolbyVisionConfig dolbyVisionConfigM74145a = DolbyVisionConfig.m74145a(parsableByteArray);
                        if (dolbyVisionConfigM74145a != null) {
                            str5 = dolbyVisionConfigM74145a.f80708c;
                            str = "video/dolby-vision";
                        }
                    } else {
                        if (iM73868q2 == 1987076931) {
                            ExtractorUtil.m69338a(str == null, null);
                            str2 = iIntValue == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                            parsableByteArray.m73853U(iM73859f2 + 12);
                            parsableByteArray.m73854V(2);
                            boolean z3 = (parsableByteArray.m73840H() & 1) != 0;
                            int iM73840H = parsableByteArray.m73840H();
                            int iM73840H2 = parsableByteArray.m73840H();
                            iM74096h = ColorInfo.m74096h(iM73840H);
                            i17 = z3 ? 1 : 2;
                            iM74097i = ColorInfo.m74097i(iM73840H2);
                        } else if (iM73868q2 == 1635135811) {
                            ExtractorUtil.m69338a(str == null, null);
                            str2 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                        } else if (iM73868q2 == 1668050025) {
                            if (byteBufferM69620a == null) {
                                byteBufferM69620a = m69620a();
                            }
                            ByteBuffer byteBuffer = byteBufferM69620a;
                            byteBuffer.position(21);
                            byteBuffer.putShort(parsableByteArray.m73836D());
                            byteBuffer.putShort(parsableByteArray.m73836D());
                            byteBufferM69620a = byteBuffer;
                        } else if (iM73868q2 == 1835295606) {
                            if (byteBufferM69620a == null) {
                                byteBufferM69620a = m69620a();
                            }
                            ByteBuffer byteBuffer2 = byteBufferM69620a;
                            short sM73836D = parsableByteArray.m73836D();
                            short sM73836D2 = parsableByteArray.m73836D();
                            short sM73836D3 = parsableByteArray.m73836D();
                            short sM73836D4 = parsableByteArray.m73836D();
                            short sM73836D5 = parsableByteArray.m73836D();
                            short sM73836D6 = parsableByteArray.m73836D();
                            List list2 = listM80194A;
                            short sM73836D7 = parsableByteArray.m73836D();
                            float f4 = fM69637r;
                            short sM73836D8 = parsableByteArray.m73836D();
                            long jM73842J = parsableByteArray.m73842J();
                            long jM73842J2 = parsableByteArray.m73842J();
                            byteBuffer2.position(1);
                            byteBuffer2.putShort(sM73836D5);
                            byteBuffer2.putShort(sM73836D6);
                            byteBuffer2.putShort(sM73836D);
                            byteBuffer2.putShort(sM73836D2);
                            byteBuffer2.putShort(sM73836D3);
                            byteBuffer2.putShort(sM73836D4);
                            byteBuffer2.putShort(sM73836D7);
                            byteBuffer2.putShort(sM73836D8);
                            byteBuffer2.putShort((short) (jM73842J / 10000));
                            byteBuffer2.putShort((short) (jM73842J2 / 10000));
                            byteBufferM69620a = byteBuffer2;
                            listM80194A = list2;
                            fM69637r = f4;
                        } else {
                            drmInitDataM69178c = drmInitDataM69178c;
                            iM73846N2 = iM73846N2;
                            iIntValue = iIntValue;
                            f3 = fM69637r;
                            list = listM80194A;
                            if (iM73868q2 == 1681012275) {
                                ExtractorUtil.m69338a(str == null, null);
                                str = str4;
                            } else if (iM73868q2 == 1702061171) {
                                ExtractorUtil.m69338a(str == null, null);
                                esdsDataM69629j = m69629j(parsableByteArray, iM73859f2);
                                String str6 = esdsDataM69629j.f75677a;
                                byte[] bArr = esdsDataM69629j.f75678b;
                                listM80194A = bArr != null ? ImmutableList.m80194A(bArr) : list;
                                str = str6;
                                fM69637r = f3;
                            } else if (iM73868q2 == 1885434736) {
                                fM69637r = m69637r(parsableByteArray, iM73859f2);
                                listM80194A = list;
                                z2 = true;
                            } else if (iM73868q2 == 1937126244) {
                                bArrM69638s = m69638s(parsableByteArray, iM73859f2, iM73868q);
                            } else if (iM73868q2 == 1936995172) {
                                int iM73840H3 = parsableByteArray.m73840H();
                                parsableByteArray.m73854V(3);
                                if (iM73840H3 == 0) {
                                    int iM73840H4 = parsableByteArray.m73840H();
                                    if (iM73840H4 == 0) {
                                        i16 = 0;
                                    } else if (iM73840H4 == 1) {
                                        i16 = 1;
                                    } else if (iM73840H4 == 2) {
                                        i16 = 2;
                                    } else if (iM73840H4 == 3) {
                                        i16 = 3;
                                    }
                                }
                            } else {
                                i9 = iM74096h;
                                if (iM73868q2 == 1668246642) {
                                    i10 = iM74097i;
                                    if (i9 == -1 && i10 == -1) {
                                        int iM73868q3 = parsableByteArray.m73868q();
                                        if (iM73868q3 == 1852009592 || iM73868q3 == 1852009571) {
                                            int iM73846N3 = parsableByteArray.m73846N();
                                            int iM73846N4 = parsableByteArray.m73846N();
                                            parsableByteArray.m73854V(2);
                                            boolean z4 = iM73868q == 19 && (parsableByteArray.m73840H() & 128) != 0;
                                            iM74096h = ColorInfo.m74096h(iM73846N3);
                                            i17 = z4 ? 1 : 2;
                                            iM74097i = ColorInfo.m74097i(iM73846N4);
                                        } else {
                                            Log.m73742i("AtomParsers", "Unsupported color type: " + Atom.m69607a(iM73868q3));
                                        }
                                    }
                                } else {
                                    i10 = iM74097i;
                                }
                            }
                            listM80194A = list;
                            fM69637r = f3;
                        }
                        str = str2;
                    }
                    iM74097i = i10;
                    iM74096h = i9;
                    listM80194A = list;
                    fM69637r = f3;
                }
                iM73859f += iM73868q;
                i14 = i4;
                i15 = i5;
                stsdData2 = stsdData;
                str4 = str4;
                iIntValue = iIntValue;
                drmInitDataM69178c = drmInitDataM69178c;
                iM73846N2 = iM73846N2;
            }
            iM74097i = i13;
            iM74096h = i11;
            i17 = i12;
            str = str3;
            iM73859f += iM73868q;
            i14 = i4;
            i15 = i5;
            stsdData2 = stsdData;
            str4 = str4;
            iIntValue = iIntValue;
            drmInitDataM69178c = drmInitDataM69178c;
            iM73846N2 = iM73846N2;
        }
        DrmInitData drmInitData2 = drmInitDataM69178c;
        int i18 = iM73846N2;
        float f5 = fM69637r;
        List list3 = listM80194A;
        int i19 = iM74096h;
        int i20 = iM74097i;
        if (str == null) {
            return;
        }
        Format.Builder builderM67616O = new Format.Builder().m67621T(i6).m67634g0(str).m67612K(str5).m67641n0(iM73846N).m67620S(i18).m67630c0(f5).m67633f0(i7).m67631d0(bArrM69638s).m67637j0(i16).m67623V(list3).m67616O(drmInitData2);
        int i21 = i17;
        if (i19 != -1 || i21 != -1 || i20 != -1 || byteBufferM69620a != null) {
            builderM67616O.m67613L(new ColorInfo(i19, i21, i20, byteBufferM69620a != null ? byteBufferM69620a.array() : null));
        }
        if (esdsDataM69629j != null) {
            builderM67616O.m67610I(Ints.m81719m(esdsDataM69629j.f75679c)).m67629b0(Ints.m81719m(esdsDataM69629j.f75680d));
        }
        stsdData.f75684b = builderM67616O.m67608G();
    }

    /* JADX INFO: renamed from: F */
    private static Metadata m69619F(ParsableByteArray parsableByteArray) {
        short sM73836D = parsableByteArray.m73836D();
        parsableByteArray.m73854V(2);
        String strM73837E = parsableByteArray.m73837E(sM73836D);
        int iMax = Math.max(strM73837E.lastIndexOf(43), strM73837E.lastIndexOf(45));
        try {
            return new Metadata(new Mp4LocationData(Float.parseFloat(strM73837E.substring(0, iMax)), Float.parseFloat(strM73837E.substring(iMax, strM73837E.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static ByteBuffer m69620a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m69621b(long[] jArr, long j3, long j4, long j5) {
        int length = jArr.length - 1;
        return jArr[0] <= j4 && j4 < jArr[Util.m74050q(4, 0, length)] && jArr[Util.m74050q(jArr.length - 4, 0, length)] < j5 && j5 <= j3;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m69622c(int i3) {
        return i3 != 1;
    }

    /* JADX INFO: renamed from: d */
    private static int m69623d(ParsableByteArray parsableByteArray, int i3, int i4, int i5) throws ParserException {
        int iM73859f = parsableByteArray.m73859f();
        ExtractorUtil.m69338a(iM73859f >= i4, null);
        while (iM73859f - i4 < i5) {
            parsableByteArray.m73853U(iM73859f);
            int iM73868q = parsableByteArray.m73868q();
            ExtractorUtil.m69338a(iM73868q > 0, "childAtomSize must be positive");
            if (parsableByteArray.m73868q() == i3) {
                return iM73859f;
            }
            iM73859f += iM73868q;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    private static int m69624e(int i3) {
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
    public static void m69625f(ParsableByteArray parsableByteArray) {
        int iM73859f = parsableByteArray.m73859f();
        parsableByteArray.m73854V(4);
        if (parsableByteArray.m73868q() != 1751411826) {
            iM73859f += 4;
        }
        parsableByteArray.m73853U(iM73859f);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0166  */
    /* JADX WARN: Code duplicated, block: B:102:0x016f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0171  */
    /* JADX WARN: Code duplicated, block: B:106:0x0180  */
    /* JADX WARN: Code duplicated, block: B:110:0x019c  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:150:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:154:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:156:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:158:0x0300  */
    /* JADX WARN: Code duplicated, block: B:174:0x0310 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0310 A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    private static void m69626g(ParsableByteArray parsableByteArray, int i3, int i4, int i5, int i6, String str, boolean z2, DrmInitData drmInitData, StsdData stsdData, int i7) throws ParserException {
        int iM73846N;
        int iM73841I;
        int iM73868q;
        int iM73844L;
        String str2;
        String str3;
        int i8;
        String str4;
        EsdsData esdsDataM69629j;
        String str5;
        List listM80194A;
        int iM73868q2;
        boolean z3;
        int iM73868q3;
        int iM69623d;
        byte[] bArr;
        int i9 = i4;
        int i10 = i5;
        DrmInitData drmInitDataM69178c = drmInitData;
        parsableByteArray.m73853U(i9 + 16);
        if (z2) {
            iM73846N = parsableByteArray.m73846N();
            parsableByteArray.m73854V(6);
        } else {
            parsableByteArray.m73854V(8);
            iM73846N = 0;
        }
        if (iM73846N == 0 || iM73846N == 1) {
            int iM73846N2 = parsableByteArray.m73846N();
            parsableByteArray.m73854V(6);
            iM73841I = parsableByteArray.m73841I();
            parsableByteArray.m73853U(parsableByteArray.m73859f() - 4);
            iM73868q = parsableByteArray.m73868q();
            if (iM73846N == 1) {
                parsableByteArray.m73854V(16);
            }
            iM73844L = iM73846N2;
        } else {
            if (iM73846N != 2) {
                return;
            }
            parsableByteArray.m73854V(16);
            iM73841I = (int) Math.round(parsableByteArray.m73866o());
            iM73844L = parsableByteArray.m73844L();
            parsableByteArray.m73854V(20);
            iM73868q = 0;
        }
        int iM73859f = parsableByteArray.m73859f();
        int iIntValue = i3;
        if (iIntValue == 1701733217) {
            Pair pairM69639t = m69639t(parsableByteArray, i9, i10);
            if (pairM69639t != null) {
                iIntValue = ((Integer) pairM69639t.first).intValue();
                drmInitDataM69178c = drmInitDataM69178c == null ? null : drmInitDataM69178c.m69178c(((TrackEncryptionBox) pairM69639t.second).f75818b);
                stsdData.f75683a[i7] = (TrackEncryptionBox) pairM69639t.second;
            }
            parsableByteArray.m73853U(iM73859f);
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
                str3 = MimeTypes.AUDIO_RAW;
                if (iIntValue == 1819304813 || iIntValue == 1936684916) {
                    i8 = 2;
                } else if (iIntValue == 1953984371) {
                    i8 = DriveFile.MODE_READ_ONLY;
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
                    i8 = -1;
                    str3 = null;
                }
                str4 = str3;
                esdsDataM69629j = null;
                str5 = null;
                listM80194A = null;
                while (iM73859f - i9 < i10) {
                    parsableByteArray.m73853U(iM73859f);
                    iM73868q2 = parsableByteArray.m73868q();
                    if (iM73868q2 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ExtractorUtil.m69338a(z3, "childAtomSize must be positive");
                    iM73868q3 = parsableByteArray.m73868q();
                    if (iM73868q3 == 1835557187) {
                        int i11 = iM73868q2 - 13;
                        byte[] bArr2 = new byte[i11];
                        parsableByteArray.m73853U(iM73859f + 13);
                        parsableByteArray.m73864l(bArr2, 0, i11);
                        listM80194A = ImmutableList.m80194A(bArr2);
                    } else {
                        if (iM73868q3 != 1702061171 || (z2 && iM73868q3 == 2002876005)) {
                            if (iM73868q3 == 1702061171) {
                                iM69623d = iM73859f;
                            } else {
                                iM69623d = m69623d(parsableByteArray, 1702061171, iM73859f, iM73868q2);
                            }
                            if (iM69623d != -1) {
                                esdsDataM69629j = m69629j(parsableByteArray, iM69623d);
                                str4 = esdsDataM69629j.f75677a;
                                bArr = esdsDataM69629j.f75678b;
                                if (bArr != null) {
                                    if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                        AacUtil.Config configM68647f = AacUtil.m68647f(bArr);
                                        iM73841I = configM68647f.f74579a;
                                        iM73844L = configM68647f.f74580b;
                                        str5 = configM68647f.f74581c;
                                    }
                                    listM80194A = ImmutableList.m80194A(bArr);
                                }
                            }
                        } else if (iM73868q3 == 1684103987) {
                            parsableByteArray.m73853U(iM73859f + 8);
                            stsdData.f75684b = Ac3Util.m68652d(parsableByteArray, Integer.toString(i6), str, drmInitDataM69178c);
                        } else if (iM73868q3 == 1684366131) {
                            parsableByteArray.m73853U(iM73859f + 8);
                            stsdData.f75684b = Ac3Util.m68656h(parsableByteArray, Integer.toString(i6), str, drmInitDataM69178c);
                        } else if (iM73868q3 == 1684103988) {
                            parsableByteArray.m73853U(iM73859f + 8);
                            stsdData.f75684b = Ac4Util.m68660b(parsableByteArray, Integer.toString(i6), str, drmInitDataM69178c);
                        } else if (iM73868q3 == 1684892784) {
                            if (iM73868q <= 0) {
                                throw ParserException.m67974a("Invalid sample rate for Dolby TrueHD MLP stream: " + iM73868q, null);
                            }
                            iM73841I = iM73868q;
                            iM73844L = 2;
                        } else if (iM73868q3 == 1684305011 || iM73868q3 == 1969517683) {
                            stsdData.f75684b = new Format.Builder().m67621T(i6).m67634g0(str4).m67611J(iM73844L).m67635h0(iM73841I).m67616O(drmInitDataM69178c).m67625X(str).m67608G();
                        } else if (iM73868q3 == 1682927731) {
                            int i12 = iM73868q2 - 8;
                            byte[] bArr3 = f75667a;
                            byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i12);
                            parsableByteArray.m73853U(iM73859f + 8);
                            parsableByteArray.m73864l(bArrCopyOf, bArr3.length, i12);
                            listM80194A = OpusUtil.m68951a(bArrCopyOf);
                        } else if (iM73868q3 == 1684425825) {
                            byte[] bArr4 = new byte[iM73868q2 - 8];
                            bArr4[0] = 102;
                            bArr4[1] = 76;
                            bArr4[2] = 97;
                            bArr4[3] = 67;
                            parsableByteArray.m73853U(iM73859f + 12);
                            parsableByteArray.m73864l(bArr4, 4, iM73868q2 - 12);
                            listM80194A = ImmutableList.m80194A(bArr4);
                        } else if (iM73868q3 == 1634492771) {
                            int i13 = iM73868q2 - 12;
                            byte[] bArr5 = new byte[i13];
                            parsableByteArray.m73853U(iM73859f + 12);
                            parsableByteArray.m73864l(bArr5, 0, i13);
                            Pair pairM73620h = CodecSpecificDataUtil.m73620h(bArr5);
                            int iIntValue2 = ((Integer) pairM73620h.first).intValue();
                            int iIntValue3 = ((Integer) pairM73620h.second).intValue();
                            listM80194A = ImmutableList.m80194A(bArr5);
                            iM73844L = iIntValue3;
                            iM73841I = iIntValue2;
                        }
                        iM73859f += iM73868q2;
                        i9 = i4;
                        i10 = i5;
                    }
                    iM73859f += iM73868q2;
                    i9 = i4;
                    i10 = i5;
                }
                if (stsdData.f75684b == null || str4 == null) {
                }
                Format.Builder builderM67625X = new Format.Builder().m67621T(i6).m67634g0(str4).m67612K(str5).m67611J(iM73844L).m67635h0(iM73841I).m67628a0(i8).m67623V(listM80194A).m67616O(drmInitDataM69178c).m67625X(str);
                if (esdsDataM69629j != null) {
                    builderM67625X.m67610I(Ints.m81719m(esdsDataM69629j.f75679c)).m67629b0(Ints.m81719m(esdsDataM69629j.f75680d));
                }
                stsdData.f75684b = builderM67625X.m67608G();
                return;
            }
            str2 = MimeTypes.AUDIO_AMR_WB;
        }
        str3 = str2;
        i8 = -1;
        str4 = str3;
        esdsDataM69629j = null;
        str5 = null;
        listM80194A = null;
        while (iM73859f - i9 < i10) {
            parsableByteArray.m73853U(iM73859f);
            iM73868q2 = parsableByteArray.m73868q();
            if (iM73868q2 > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ExtractorUtil.m69338a(z3, "childAtomSize must be positive");
            iM73868q3 = parsableByteArray.m73868q();
            if (iM73868q3 == 1835557187) {
                int i14 = iM73868q2 - 13;
                byte[] bArr6 = new byte[i14];
                parsableByteArray.m73853U(iM73859f + 13);
                parsableByteArray.m73864l(bArr6, 0, i14);
                listM80194A = ImmutableList.m80194A(bArr6);
            } else {
                if (iM73868q3 != 1702061171) {
                    if (iM73868q3 == 1702061171) {
                        iM69623d = iM73859f;
                    } else {
                        iM69623d = m69623d(parsableByteArray, 1702061171, iM73859f, iM73868q2);
                    }
                    if (iM69623d != -1) {
                        esdsDataM69629j = m69629j(parsableByteArray, iM69623d);
                        str4 = esdsDataM69629j.f75677a;
                        bArr = esdsDataM69629j.f75678b;
                        if (bArr != null) {
                            if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                AacUtil.Config configM68647f2 = AacUtil.m68647f(bArr);
                                iM73841I = configM68647f2.f74579a;
                                iM73844L = configM68647f2.f74580b;
                                str5 = configM68647f2.f74581c;
                            }
                            listM80194A = ImmutableList.m80194A(bArr);
                        }
                    }
                } else {
                    if (iM73868q3 == 1702061171) {
                        iM69623d = iM73859f;
                    } else {
                        iM69623d = m69623d(parsableByteArray, 1702061171, iM73859f, iM73868q2);
                    }
                    if (iM69623d != -1) {
                        esdsDataM69629j = m69629j(parsableByteArray, iM69623d);
                        str4 = esdsDataM69629j.f75677a;
                        bArr = esdsDataM69629j.f75678b;
                        if (bArr != null) {
                            if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                AacUtil.Config configM68647f3 = AacUtil.m68647f(bArr);
                                iM73841I = configM68647f3.f74579a;
                                iM73844L = configM68647f3.f74580b;
                                str5 = configM68647f3.f74581c;
                            }
                            listM80194A = ImmutableList.m80194A(bArr);
                        }
                    }
                }
                iM73859f += iM73868q2;
                i9 = i4;
                i10 = i5;
            }
            iM73859f += iM73868q2;
            i9 = i4;
            i10 = i5;
        }
        if (stsdData.f75684b == null) {
        }
    }

    /* JADX INFO: renamed from: h */
    static Pair m69627h(ParsableByteArray parsableByteArray, int i3, int i4) throws ParserException {
        int i5 = i3 + 8;
        String strM73837E = null;
        Integer numValueOf = null;
        int i6 = -1;
        int i7 = 0;
        while (i5 - i3 < i4) {
            parsableByteArray.m73853U(i5);
            int iM73868q = parsableByteArray.m73868q();
            int iM73868q2 = parsableByteArray.m73868q();
            if (iM73868q2 == 1718775137) {
                numValueOf = Integer.valueOf(parsableByteArray.m73868q());
            } else if (iM73868q2 == 1935894637) {
                parsableByteArray.m73854V(4);
                strM73837E = parsableByteArray.m73837E(4);
            } else if (iM73868q2 == 1935894633) {
                i6 = i5;
                i7 = iM73868q;
            }
            i5 += iM73868q;
        }
        if (!C16907C.CENC_TYPE_cenc.equals(strM73837E) && !C16907C.CENC_TYPE_cbc1.equals(strM73837E) && !C16907C.CENC_TYPE_cens.equals(strM73837E) && !C16907C.CENC_TYPE_cbcs.equals(strM73837E)) {
            return null;
        }
        ExtractorUtil.m69338a(numValueOf != null, "frma atom is mandatory");
        ExtractorUtil.m69338a(i6 != -1, "schi atom is mandatory");
        TrackEncryptionBox trackEncryptionBoxM69640u = m69640u(parsableByteArray, i6, i7, strM73837E);
        ExtractorUtil.m69338a(trackEncryptionBoxM69640u != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (TrackEncryptionBox) Util.m74036j(trackEncryptionBoxM69640u));
    }

    /* JADX INFO: renamed from: i */
    private static Pair m69628i(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomM69613g = containerAtom.m69613g(1701606260);
        if (leafAtomM69613g == null) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomM69613g.f75666b;
        parsableByteArray.m73853U(8);
        int iM69609c = Atom.m69609c(parsableByteArray.m73868q());
        int iM73844L = parsableByteArray.m73844L();
        long[] jArr = new long[iM73844L];
        long[] jArr2 = new long[iM73844L];
        for (int i3 = 0; i3 < iM73844L; i3++) {
            jArr[i3] = iM69609c == 1 ? parsableByteArray.m73845M() : parsableByteArray.m73842J();
            jArr2[i3] = iM69609c == 1 ? parsableByteArray.m73833A() : parsableByteArray.m73868q();
            if (parsableByteArray.m73836D() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            parsableByteArray.m73854V(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* JADX INFO: renamed from: j */
    private static EsdsData m69629j(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.m73853U(i3 + 12);
        parsableByteArray.m73854V(1);
        m69630k(parsableByteArray);
        parsableByteArray.m73854V(2);
        int iM73840H = parsableByteArray.m73840H();
        if ((iM73840H & 128) != 0) {
            parsableByteArray.m73854V(2);
        }
        if ((iM73840H & 64) != 0) {
            parsableByteArray.m73854V(parsableByteArray.m73840H());
        }
        if ((iM73840H & 32) != 0) {
            parsableByteArray.m73854V(2);
        }
        parsableByteArray.m73854V(1);
        m69630k(parsableByteArray);
        String strM73771h = com.google.android.exoplayer2.util.MimeTypes.m73771h(parsableByteArray.m73840H());
        if (MimeTypes.AUDIO_MPEG.equals(strM73771h) || MimeTypes.AUDIO_DTS.equals(strM73771h) || MimeTypes.AUDIO_DTS_HD.equals(strM73771h)) {
            return new EsdsData(strM73771h, null, -1L, -1L);
        }
        parsableByteArray.m73854V(4);
        long jM73842J = parsableByteArray.m73842J();
        long jM73842J2 = parsableByteArray.m73842J();
        parsableByteArray.m73854V(1);
        int iM69630k = m69630k(parsableByteArray);
        byte[] bArr = new byte[iM69630k];
        parsableByteArray.m73864l(bArr, 0, iM69630k);
        return new EsdsData(strM73771h, bArr, jM73842J2 > 0 ? jM73842J2 : -1L, jM73842J > 0 ? jM73842J : -1L);
    }

    /* JADX INFO: renamed from: k */
    private static int m69630k(ParsableByteArray parsableByteArray) {
        int iM73840H = parsableByteArray.m73840H();
        int i3 = iM73840H & 127;
        while ((iM73840H & 128) == 128) {
            iM73840H = parsableByteArray.m73840H();
            i3 = (i3 << 7) | (iM73840H & 127);
        }
        return i3;
    }

    /* JADX INFO: renamed from: l */
    private static int m69631l(ParsableByteArray parsableByteArray) {
        parsableByteArray.m73853U(16);
        return parsableByteArray.m73868q();
    }

    /* JADX INFO: renamed from: m */
    private static Metadata m69632m(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.m73854V(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.m73859f() < i3) {
            Metadata.Entry entryM69710c = MetadataUtil.m69710c(parsableByteArray);
            if (entryM69710c != null) {
                arrayList.add(entryM69710c);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* JADX INFO: renamed from: n */
    private static Pair m69633n(ParsableByteArray parsableByteArray) {
        parsableByteArray.m73853U(8);
        int iM69609c = Atom.m69609c(parsableByteArray.m73868q());
        parsableByteArray.m73854V(iM69609c == 0 ? 8 : 16);
        long jM73842J = parsableByteArray.m73842J();
        parsableByteArray.m73854V(iM69609c == 0 ? 4 : 8);
        int iM73846N = parsableByteArray.m73846N();
        return Pair.create(Long.valueOf(jM73842J), "" + ((char) (((iM73846N >> 10) & 31) + 96)) + ((char) (((iM73846N >> 5) & 31) + 96)) + ((char) ((iM73846N & 31) + 96)));
    }

    /* JADX INFO: renamed from: o */
    public static Metadata m69634o(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomM69613g = containerAtom.m69613g(1751411826);
        Atom.LeafAtom leafAtomM69613g2 = containerAtom.m69613g(1801812339);
        Atom.LeafAtom leafAtomM69613g3 = containerAtom.m69613g(1768715124);
        if (leafAtomM69613g == null || leafAtomM69613g2 == null || leafAtomM69613g3 == null || m69631l(leafAtomM69613g.f75666b) != 1835299937) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomM69613g2.f75666b;
        parsableByteArray.m73853U(12);
        int iM73868q = parsableByteArray.m73868q();
        String[] strArr = new String[iM73868q];
        for (int i3 = 0; i3 < iM73868q; i3++) {
            int iM73868q2 = parsableByteArray.m73868q();
            parsableByteArray.m73854V(4);
            strArr[i3] = parsableByteArray.m73837E(iM73868q2 - 8);
        }
        ParsableByteArray parsableByteArray2 = leafAtomM69613g3.f75666b;
        parsableByteArray2.m73853U(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray2.m73855a() > 8) {
            int iM73859f = parsableByteArray2.m73859f();
            int iM73868q3 = parsableByteArray2.m73868q();
            int iM73868q4 = parsableByteArray2.m73868q() - 1;
            if (iM73868q4 < 0 || iM73868q4 >= iM73868q) {
                Log.m73742i("AtomParsers", "Skipped metadata with unknown key index: " + iM73868q4);
            } else {
                MdtaMetadataEntry mdtaMetadataEntryM69713f = MetadataUtil.m69713f(parsableByteArray2, iM73859f + iM73868q3, strArr[iM73868q4]);
                if (mdtaMetadataEntryM69713f != null) {
                    arrayList.add(mdtaMetadataEntryM69713f);
                }
            }
            parsableByteArray2.m73853U(iM73859f + iM73868q3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* JADX INFO: renamed from: p */
    private static void m69635p(ParsableByteArray parsableByteArray, int i3, int i4, int i5, StsdData stsdData) {
        parsableByteArray.m73853U(i4 + 16);
        if (i3 == 1835365492) {
            parsableByteArray.m73834B();
            String strM73834B = parsableByteArray.m73834B();
            if (strM73834B != null) {
                stsdData.f75684b = new Format.Builder().m67621T(i5).m67634g0(strM73834B).m67608G();
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static MvhdInfo m69636q(ParsableByteArray parsableByteArray) {
        long jM73842J;
        parsableByteArray.m73853U(8);
        if (Atom.m69609c(parsableByteArray.m73868q()) == 0) {
            jM73842J = parsableByteArray.m73842J();
            parsableByteArray.m73854V(4);
        } else {
            long jM73833A = parsableByteArray.m73833A();
            parsableByteArray.m73854V(8);
            jM73842J = jM73833A;
        }
        return new MvhdInfo(new Metadata(new CreationTime((jM73842J - ((long) 2082844800)) * 1000)), parsableByteArray.m73842J());
    }

    /* JADX INFO: renamed from: r */
    private static float m69637r(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.m73853U(i3 + 8);
        return parsableByteArray.m73844L() / parsableByteArray.m73844L();
    }

    /* JADX INFO: renamed from: s */
    private static byte[] m69638s(ParsableByteArray parsableByteArray, int i3, int i4) {
        int i5 = i3 + 8;
        while (i5 - i3 < i4) {
            parsableByteArray.m73853U(i5);
            int iM73868q = parsableByteArray.m73868q();
            if (parsableByteArray.m73868q() == 1886547818) {
                return Arrays.copyOfRange(parsableByteArray.m73858e(), i5, iM73868q + i5);
            }
            i5 += iM73868q;
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    private static Pair m69639t(ParsableByteArray parsableByteArray, int i3, int i4) throws ParserException {
        Pair pairM69627h;
        int iM73859f = parsableByteArray.m73859f();
        while (iM73859f - i3 < i4) {
            parsableByteArray.m73853U(iM73859f);
            int iM73868q = parsableByteArray.m73868q();
            ExtractorUtil.m69338a(iM73868q > 0, "childAtomSize must be positive");
            if (parsableByteArray.m73868q() == 1936289382 && (pairM69627h = m69627h(parsableByteArray, iM73859f, iM73868q)) != null) {
                return pairM69627h;
            }
            iM73859f += iM73868q;
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    private static TrackEncryptionBox m69640u(ParsableByteArray parsableByteArray, int i3, int i4, String str) {
        int i5;
        int i6;
        int i7 = i3 + 8;
        while (true) {
            byte[] bArr = null;
            if (i7 - i3 >= i4) {
                return null;
            }
            parsableByteArray.m73853U(i7);
            int iM73868q = parsableByteArray.m73868q();
            if (parsableByteArray.m73868q() == 1952804451) {
                int iM69609c = Atom.m69609c(parsableByteArray.m73868q());
                parsableByteArray.m73854V(1);
                if (iM69609c == 0) {
                    parsableByteArray.m73854V(1);
                    i6 = 0;
                    i5 = 0;
                } else {
                    int iM73840H = parsableByteArray.m73840H();
                    i5 = iM73840H & 15;
                    i6 = (iM73840H & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                }
                boolean z2 = parsableByteArray.m73840H() == 1;
                int iM73840H2 = parsableByteArray.m73840H();
                byte[] bArr2 = new byte[16];
                parsableByteArray.m73864l(bArr2, 0, 16);
                if (z2 && iM73840H2 == 0) {
                    int iM73840H3 = parsableByteArray.m73840H();
                    bArr = new byte[iM73840H3];
                    parsableByteArray.m73864l(bArr, 0, iM73840H3);
                }
                return new TrackEncryptionBox(z2, str, iM73840H2, bArr2, i6, i5, bArr);
            }
            i7 += iM73868q;
        }
    }

    /* JADX INFO: renamed from: v */
    private static Metadata m69641v(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.m73854V(12);
        while (parsableByteArray.m73859f() < i3) {
            int iM73859f = parsableByteArray.m73859f();
            int iM73868q = parsableByteArray.m73868q();
            if (parsableByteArray.m73868q() == 1935766900) {
                if (iM73868q < 14) {
                    return null;
                }
                parsableByteArray.m73854V(5);
                int iM73840H = parsableByteArray.m73840H();
                if (iM73840H != 12 && iM73840H != 13) {
                    return null;
                }
                float f3 = iM73840H == 12 ? 240.0f : 120.0f;
                parsableByteArray.m73854V(1);
                return new Metadata(new SmtaMetadataEntry(f3, parsableByteArray.m73840H()));
            }
            parsableByteArray.m73853U(iM73859f + iM73868q);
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
    private static TrackSampleTable m69642w(Track track, Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        SampleSizeBox stz2SampleSizeBox;
        boolean z2;
        int iM73844L;
        int iM73844L2;
        int iM73844L3;
        int iMo69651a;
        boolean z3;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long[] jArrCopyOf2;
        int[] iArrCopyOf2;
        int iM73844L4;
        int i3;
        int i4;
        int i5;
        int iM73868q;
        int iM73844L5;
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
        boolean zM69646a;
        int i18;
        int i19;
        int nextSampleSize;
        int i20;
        int iM73844L6;
        int iM73868q2;
        int i21;
        long jM73986O0;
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
        long jM73986O1;
        int i35;
        long j9;
        boolean z8;
        int i36;
        int i37;
        int i38;
        boolean z9;
        long[] jArr10;
        int[] iArr10;
        Atom.LeafAtom leafAtomM69613g = containerAtom.m69613g(1937011578);
        if (leafAtomM69613g != null) {
            stz2SampleSizeBox = new StszSampleSizeBox(leafAtomM69613g, track.f75811f);
        } else {
            Atom.LeafAtom leafAtomM69613g2 = containerAtom.m69613g(1937013298);
            if (leafAtomM69613g2 == null) {
                throw ParserException.m67974a("Track has no sample table size information", null);
            }
            stz2SampleSizeBox = new Stz2SampleSizeBox(leafAtomM69613g2);
        }
        int sampleCount = stz2SampleSizeBox.getSampleCount();
        if (sampleCount == 0) {
            return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        Atom.LeafAtom leafAtomM69613g3 = containerAtom.m69613g(1937007471);
        if (leafAtomM69613g3 == null) {
            leafAtomM69613g3 = (Atom.LeafAtom) Assertions.m73586e(containerAtom.m69613g(1668232756));
            z2 = true;
        } else {
            z2 = false;
        }
        ParsableByteArray parsableByteArray = leafAtomM69613g3.f75666b;
        ParsableByteArray parsableByteArray2 = ((Atom.LeafAtom) Assertions.m73586e(containerAtom.m69613g(1937011555))).f75666b;
        ParsableByteArray parsableByteArray3 = ((Atom.LeafAtom) Assertions.m73586e(containerAtom.m69613g(1937011827))).f75666b;
        Atom.LeafAtom leafAtomM69613g4 = containerAtom.m69613g(1937011571);
        ParsableByteArray parsableByteArray4 = leafAtomM69613g4 != null ? leafAtomM69613g4.f75666b : null;
        Atom.LeafAtom leafAtomM69613g5 = containerAtom.m69613g(1668576371);
        ParsableByteArray parsableByteArray5 = leafAtomM69613g5 != null ? leafAtomM69613g5.f75666b : null;
        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray2, parsableByteArray, z2);
        parsableByteArray3.m73853U(12);
        int iM73844L7 = parsableByteArray3.m73844L() - 1;
        int iM73844L8 = parsableByteArray3.m73844L();
        int iM73844L9 = parsableByteArray3.m73844L();
        if (parsableByteArray5 != null) {
            parsableByteArray5.m73853U(12);
            iM73844L = parsableByteArray5.m73844L();
        } else {
            iM73844L = 0;
        }
        if (parsableByteArray4 != null) {
            parsableByteArray4.m73853U(12);
            iM73844L2 = parsableByteArray4.m73844L();
            if (iM73844L2 > 0) {
                iM73844L3 = parsableByteArray4.m73844L() - 1;
            } else {
                parsableByteArray4 = null;
            }
            iMo69651a = stz2SampleSizeBox.mo69651a();
            String str2 = track.f75811f.f73597n;
            if (iMo69651a == -1 && ((MimeTypes.AUDIO_RAW.equals(str2) || MimeTypes.AUDIO_MLAW.equals(str2) || MimeTypes.AUDIO_ALAW.equals(str2)) && iM73844L7 == 0 && iM73844L == 0 && iM73844L2 == 0)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                int i39 = chunkIterator.f75668a;
                jArr10 = new long[i39];
                iArr10 = new int[i39];
                while (chunkIterator.m69646a()) {
                    int i40 = chunkIterator.f75669b;
                    jArr10[i40] = chunkIterator.f75671d;
                    iArr10[i40] = chunkIterator.f75670c;
                }
                FixedSampleSizeRechunker.Results resultsM69655a = FixedSampleSizeRechunker.m69655a(iMo69651a, jArr10, iArr10, iM73844L9);
                long[] jArr11 = resultsM69655a.f75705a;
                int[] iArr11 = resultsM69655a.f75706b;
                int i41 = resultsM69655a.f75707c;
                long[] jArr12 = resultsM69655a.f75708d;
                int[] iArr12 = resultsM69655a.f75709e;
                long j10 = resultsM69655a.f75710f;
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
                iM73844L4 = iM73844L3;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                iM73868q = 0;
                iM73844L5 = 0;
                j3 = 0;
                j4 = 0;
                i6 = iM73844L;
                i7 = iM73844L9;
                i8 = iM73844L8;
                i9 = iM73844L7;
                i10 = iM73844L2;
                while (true) {
                    i11 = i9;
                    if (i3 < sampleCount) {
                        i12 = i8;
                        i13 = i5;
                        break;
                    }
                    j6 = j4;
                    i17 = i5;
                    zM69646a = true;
                    while (i17 == 0) {
                        zM69646a = chunkIterator.m69646a();
                        if (zM69646a) {
                            break;
                        }
                        int i42 = i8;
                        long j11 = chunkIterator.f75671d;
                        i17 = chunkIterator.f75670c;
                        j6 = j11;
                        i8 = i42;
                        i7 = i7;
                        sampleCount = sampleCount;
                    }
                    i18 = sampleCount;
                    i12 = i8;
                    i19 = i7;
                    if (!zM69646a) {
                        Log.m73742i("AtomParsers", "Unexpected end of chunk data");
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i3);
                        sampleCount = i3;
                        i13 = i17;
                        break;
                    }
                    if (parsableByteArray5 != null) {
                        while (iM73844L5 == 0 && i6 > 0) {
                            iM73844L5 = parsableByteArray5.m73844L();
                            iM73868q = parsableByteArray5.m73868q();
                            i6--;
                        }
                        iM73844L5--;
                    }
                    int i43 = iM73868q;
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
                    if (i3 == iM73844L4) {
                        iArrCopyOf2[i3] = 1;
                        i10--;
                        if (i10 > 0) {
                            iM73844L4 = ((ParsableByteArray) Assertions.m73586e(parsableByteArray4)).m73844L() - 1;
                        }
                    }
                    int i44 = iM73844L4;
                    j3 += (long) i19;
                    iM73844L6 = i12 - 1;
                    if (iM73844L6 == 0 || i11 <= 0) {
                        iM73868q2 = i19;
                        i21 = i11;
                    } else {
                        iM73844L6 = parsableByteArray3.m73844L();
                        iM73868q2 = parsableByteArray3.m73868q();
                        i21 = i11 - 1;
                    }
                    int i45 = iM73844L6;
                    long j12 = j6 + ((long) iArrCopyOf[i3]);
                    int i46 = i17 - 1;
                    i3++;
                    j4 = j12;
                    iM73844L4 = i44;
                    i7 = iM73868q2;
                    i5 = i46;
                    sampleCount = i18;
                    iM73868q = i43;
                    i9 = i21;
                    i8 = i45;
                }
                long j13 = j3 + ((long) iM73868q);
                if (parsableByteArray5 != null) {
                    z4 = true;
                    break;
                }
                while (true) {
                    if (i6 > 0) {
                        z4 = true;
                        break;
                    }
                    if (parsableByteArray5.m73844L() != 0) {
                        z4 = false;
                        break;
                    }
                    parsableByteArray5.m73868q();
                    i6--;
                }
                if (i10 != 0 && i12 == 0 && i13 == 0 && i11 == 0) {
                    i14 = iM73844L5;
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
                    i14 = iM73844L5;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Inconsistent stbl box for track ");
                track2 = track;
                sb.append(track2.f75806a);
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
                Log.m73742i("AtomParsers", sb.toString());
                i15 = sampleCount;
                jArr = jArrCopyOf;
                iArr = iArrCopyOf;
                i16 = i4;
                j5 = j13;
                jArr2 = jArrCopyOf2;
                iArr2 = iArrCopyOf2;
            }
            jM73986O0 = Util.m73986O0(j5, 1000000L, track2.f75808c);
            jArr3 = track2.f75813h;
            if (jArr3 == null) {
                Util.m73990Q0(jArr2, 1000000L, track2.f75808c);
                return new TrackSampleTable(track, jArr, iArr, i16, jArr2, iArr2, jM73986O0);
            }
            if (jArr3.length != 1 && track2.f75807b == 1 && jArr2.length >= 2) {
                long j14 = ((long[]) Assertions.m73586e(track2.f75814i))[0];
                long jM73986O2 = j14 + Util.m73986O0(track2.f75813h[0], track2.f75808c, track2.f75809d);
                i22 = i15;
                if (m69621b(jArr2, j5, j14, jM73986O2)) {
                    long jM73986O3 = Util.m73986O0(j14 - jArr2[0], track2.f75811f.f73577B, track2.f75808c);
                    i23 = i16;
                    long jM73986O4 = Util.m73986O0(j5 - jM73986O2, track2.f75811f.f73577B, track2.f75808c);
                    if ((jM73986O3 != 0 || jM73986O4 != 0) && jM73986O3 <= 2147483647L && jM73986O4 <= 2147483647L) {
                        gaplessInfoHolder.f75308a = (int) jM73986O3;
                        gaplessInfoHolder.f75309b = (int) jM73986O4;
                        Util.m73990Q0(jArr2, 1000000L, track2.f75808c);
                        return new TrackSampleTable(track, jArr, iArr, i23, jArr2, iArr2, Util.m73986O0(track2.f75813h[0], 1000000L, track2.f75809d));
                    }
                }
                jArr4 = track2.f75813h;
                if (jArr4.length != 1 && jArr4[0] == 0) {
                    long j15 = ((long[]) Assertions.m73586e(track2.f75814i))[0];
                    for (int i47 = 0; i47 < jArr2.length; i47++) {
                        jArr2[i47] = Util.m73986O0(jArr2[i47] - j15, 1000000L, track2.f75808c);
                    }
                    return new TrackSampleTable(track, jArr, iArr, i23, jArr2, iArr2, Util.m73986O0(j5 - j15, 1000000L, track2.f75808c));
                }
                if (track2.f75807b == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                iArr3 = new int[jArr4.length];
                iArr4 = new int[jArr4.length];
                jArr5 = (long[]) Assertions.m73586e(track2.f75814i);
                i24 = 0;
                z6 = false;
                i25 = 0;
                i26 = 0;
                while (true) {
                    jArr6 = track2.f75813h;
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
                        long jM73986O5 = Util.m73986O0(jArr6[i24], track2.f75808c, track2.f75809d);
                        iArr3[i24] = Util.m74033i(jArr2, j9, true, true);
                        iArr4[i24] = Util.m74021e(jArr2, j9 + jM73986O5, z5, false);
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
                while (i27 < track2.f75813h.length) {
                    j8 = track2.f75814i[i27];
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
                        long jM73986O6 = Util.m73986O0(j7, 1000000L, track2.f75809d);
                        long[] jArr14 = jArr2;
                        int[] iArr16 = iArr2;
                        jM73986O1 = Util.m73986O0(jArr2[i31] - j8, 1000000L, track2.f75808c);
                        int[] iArr17 = iArr7;
                        long j16 = j7;
                        if (m69622c(track2.f75807b)) {
                            jM73986O1 = Math.max(0L, jM73986O1);
                        }
                        jArr9[i30] = jM73986O6 + jM73986O1;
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
                    long j17 = j7 + track2.f75813h[i27];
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
                return new TrackSampleTable(track, jArr8, iArr6, i29, jArr9, iArr7, Util.m73986O0(j7, 1000000L, track2.f75809d));
            }
            i22 = i15;
            i23 = i16;
            jArr4 = track2.f75813h;
            if (jArr4.length != 1) {
            }
            if (track2.f75807b == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            iArr3 = new int[jArr4.length];
            iArr4 = new int[jArr4.length];
            jArr5 = (long[]) Assertions.m73586e(track2.f75814i);
            i24 = 0;
            z6 = false;
            i25 = 0;
            i26 = 0;
            while (true) {
                jArr6 = track2.f75813h;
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
                    long jM73986O7 = Util.m73986O0(jArr6[i24], track2.f75808c, track2.f75809d);
                    iArr3[i24] = Util.m74033i(jArr2, j9, true, true);
                    iArr4[i24] = Util.m74021e(jArr2, j9 + jM73986O7, z5, false);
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
            while (i27 < track2.f75813h.length) {
                j8 = track2.f75814i[i27];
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
                    long jM73986O8 = Util.m73986O0(j7, 1000000L, track2.f75809d);
                    long[] jArr17 = jArr2;
                    int[] iArr111 = iArr2;
                    jM73986O1 = Util.m73986O0(jArr2[i31] - j8, 1000000L, track2.f75808c);
                    int[] iArr112 = iArr7;
                    long j18 = j7;
                    if (m69622c(track2.f75807b)) {
                        jM73986O1 = Math.max(0L, jM73986O1);
                    }
                    jArr9[i30] = jM73986O8 + jM73986O1;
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
                long j19 = j7 + track2.f75813h[i27];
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
            return new TrackSampleTable(track, jArr8, iArr6, i29, jArr9, iArr7, Util.m73986O0(j7, 1000000L, track2.f75809d));
        }
        iM73844L2 = 0;
        iM73844L3 = -1;
        iMo69651a = stz2SampleSizeBox.mo69651a();
        String str3 = track.f75811f.f73597n;
        if (iMo69651a == -1) {
            z3 = false;
        } else {
            z3 = false;
        }
        if (z3) {
            int i310 = chunkIterator.f75668a;
            jArr10 = new long[i310];
            iArr10 = new int[i310];
            while (chunkIterator.m69646a()) {
                int i412 = chunkIterator.f75669b;
                jArr10[i412] = chunkIterator.f75671d;
                iArr10[i412] = chunkIterator.f75670c;
            }
            FixedSampleSizeRechunker.Results resultsM69655a2 = FixedSampleSizeRechunker.m69655a(iMo69651a, jArr10, iArr10, iM73844L9);
            long[] jArr19 = resultsM69655a2.f75705a;
            int[] iArr113 = resultsM69655a2.f75706b;
            int i413 = resultsM69655a2.f75707c;
            long[] jArr110 = resultsM69655a2.f75708d;
            int[] iArr114 = resultsM69655a2.f75709e;
            long j110 = resultsM69655a2.f75710f;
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
            iM73844L4 = iM73844L3;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            iM73868q = 0;
            iM73844L5 = 0;
            j3 = 0;
            j4 = 0;
            i6 = iM73844L;
            i7 = iM73844L9;
            i8 = iM73844L8;
            i9 = iM73844L7;
            i10 = iM73844L2;
            while (true) {
                i11 = i9;
                if (i3 < sampleCount) {
                    i12 = i8;
                    i13 = i5;
                    break;
                }
                j6 = j4;
                i17 = i5;
                zM69646a = true;
                while (i17 == 0) {
                    zM69646a = chunkIterator.m69646a();
                    if (zM69646a) {
                        break;
                        break;
                    }
                    int i414 = i8;
                    long j111 = chunkIterator.f75671d;
                    i17 = chunkIterator.f75670c;
                    j6 = j111;
                    i8 = i414;
                    i7 = i7;
                    sampleCount = sampleCount;
                }
                i18 = sampleCount;
                i12 = i8;
                i19 = i7;
                if (!zM69646a) {
                    Log.m73742i("AtomParsers", "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i3);
                    sampleCount = i3;
                    i13 = i17;
                    break;
                }
                if (parsableByteArray5 != null) {
                    while (iM73844L5 == 0) {
                        iM73844L5 = parsableByteArray5.m73844L();
                        iM73868q = parsableByteArray5.m73868q();
                        i6--;
                    }
                    iM73844L5--;
                }
                int i415 = iM73868q;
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
                if (i3 == iM73844L4) {
                    iArrCopyOf2[i3] = 1;
                    i10--;
                    if (i10 > 0) {
                        iM73844L4 = ((ParsableByteArray) Assertions.m73586e(parsableByteArray4)).m73844L() - 1;
                    }
                }
                int i416 = iM73844L4;
                j3 += (long) i19;
                iM73844L6 = i12 - 1;
                if (iM73844L6 == 0) {
                    iM73868q2 = i19;
                    i21 = i11;
                } else {
                    iM73868q2 = i19;
                    i21 = i11;
                }
                int i417 = iM73844L6;
                long j112 = j6 + ((long) iArrCopyOf[i3]);
                int i418 = i17 - 1;
                i3++;
                j4 = j112;
                iM73844L4 = i416;
                i7 = iM73868q2;
                i5 = i418;
                sampleCount = i18;
                iM73868q = i415;
                i9 = i21;
                i8 = i417;
            }
            long j113 = j3 + ((long) iM73868q);
            if (parsableByteArray5 != null) {
                z4 = true;
                break;
            }
            while (true) {
                if (i6 > 0) {
                    z4 = true;
                    break;
                }
                if (parsableByteArray5.m73844L() != 0) {
                    z4 = false;
                    break;
                }
                parsableByteArray5.m73868q();
                i6--;
            }
            if (i10 != 0) {
                i14 = iM73844L5;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Inconsistent stbl box for track ");
                track2 = track;
                sb2.append(track2.f75806a);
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
                Log.m73742i("AtomParsers", sb2.toString());
            } else {
                i14 = iM73844L5;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Inconsistent stbl box for track ");
                track2 = track;
                sb3.append(track2.f75806a);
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
                Log.m73742i("AtomParsers", sb3.toString());
            }
            i15 = sampleCount;
            jArr = jArrCopyOf;
            iArr = iArrCopyOf;
            i16 = i4;
            j5 = j113;
            jArr2 = jArrCopyOf2;
            iArr2 = iArrCopyOf2;
        }
        jM73986O0 = Util.m73986O0(j5, 1000000L, track2.f75808c);
        jArr3 = track2.f75813h;
        if (jArr3 == null) {
            Util.m73990Q0(jArr2, 1000000L, track2.f75808c);
            return new TrackSampleTable(track, jArr, iArr, i16, jArr2, iArr2, jM73986O0);
        }
        if (jArr3.length != 1) {
            i22 = i15;
            i23 = i16;
        } else {
            i22 = i15;
            i23 = i16;
        }
        jArr4 = track2.f75813h;
        if (jArr4.length != 1) {
        }
        if (track2.f75807b == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        iArr3 = new int[jArr4.length];
        iArr4 = new int[jArr4.length];
        jArr5 = (long[]) Assertions.m73586e(track2.f75814i);
        i24 = 0;
        z6 = false;
        i25 = 0;
        i26 = 0;
        while (true) {
            jArr6 = track2.f75813h;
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
                long jM73986O9 = Util.m73986O0(jArr6[i24], track2.f75808c, track2.f75809d);
                iArr3[i24] = Util.m74033i(jArr2, j9, true, true);
                iArr4[i24] = Util.m74021e(jArr2, j9 + jM73986O9, z5, false);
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
        while (i27 < track2.f75813h.length) {
            j8 = track2.f75814i[i27];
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
                long jM73986O10 = Util.m73986O0(j7, 1000000L, track2.f75809d);
                long[] jArr112 = jArr2;
                int[] iArr118 = iArr2;
                jM73986O1 = Util.m73986O0(jArr2[i31] - j8, 1000000L, track2.f75808c);
                int[] iArr119 = iArr7;
                long j114 = j7;
                if (m69622c(track2.f75807b)) {
                    jM73986O1 = Math.max(0L, jM73986O1);
                }
                jArr9[i30] = jM73986O10 + jM73986O1;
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
            long j115 = j7 + track2.f75813h[i27];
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
        return new TrackSampleTable(track, jArr8, iArr6, i29, jArr9, iArr7, Util.m73986O0(j7, 1000000L, track2.f75809d));
    }

    /* JADX INFO: renamed from: x */
    private static StsdData m69643x(ParsableByteArray parsableByteArray, int i3, int i4, String str, DrmInitData drmInitData, boolean z2) throws ParserException {
        int i5;
        parsableByteArray.m73853U(12);
        int iM73868q = parsableByteArray.m73868q();
        StsdData stsdData = new StsdData(iM73868q);
        for (int i6 = 0; i6 < iM73868q; i6++) {
            int iM73859f = parsableByteArray.m73859f();
            int iM73868q2 = parsableByteArray.m73868q();
            ExtractorUtil.m69338a(iM73868q2 > 0, "childAtomSize must be positive");
            int iM73868q3 = parsableByteArray.m73868q();
            if (iM73868q3 == 1635148593 || iM73868q3 == 1635148595 || iM73868q3 == 1701733238 || iM73868q3 == 1831958048 || iM73868q3 == 1836070006 || iM73868q3 == 1752589105 || iM73868q3 == 1751479857 || iM73868q3 == 1932670515 || iM73868q3 == 1211250227 || iM73868q3 == 1987063864 || iM73868q3 == 1987063865 || iM73868q3 == 1635135537 || iM73868q3 == 1685479798 || iM73868q3 == 1685479729 || iM73868q3 == 1685481573 || iM73868q3 == 1685481521) {
                i5 = iM73859f;
                m69618E(parsableByteArray, iM73868q3, i5, iM73868q2, i3, i4, drmInitData, stsdData, i6);
            } else if (iM73868q3 == 1836069985 || iM73868q3 == 1701733217 || iM73868q3 == 1633889587 || iM73868q3 == 1700998451 || iM73868q3 == 1633889588 || iM73868q3 == 1835823201 || iM73868q3 == 1685353315 || iM73868q3 == 1685353317 || iM73868q3 == 1685353320 || iM73868q3 == 1685353324 || iM73868q3 == 1685353336 || iM73868q3 == 1935764850 || iM73868q3 == 1935767394 || iM73868q3 == 1819304813 || iM73868q3 == 1936684916 || iM73868q3 == 1953984371 || iM73868q3 == 778924082 || iM73868q3 == 778924083 || iM73868q3 == 1835557169 || iM73868q3 == 1835560241 || iM73868q3 == 1634492771 || iM73868q3 == 1634492791 || iM73868q3 == 1970037111 || iM73868q3 == 1332770163 || iM73868q3 == 1716281667) {
                i5 = iM73859f;
                m69626g(parsableByteArray, iM73868q3, iM73859f, iM73868q2, i3, str, z2, drmInitData, stsdData, i6);
            } else {
                if (iM73868q3 == 1414810956 || iM73868q3 == 1954034535 || iM73868q3 == 2004251764 || iM73868q3 == 1937010800 || iM73868q3 == 1664495672) {
                    m69644y(parsableByteArray, iM73868q3, iM73859f, iM73868q2, i3, str, stsdData);
                } else if (iM73868q3 == 1835365492) {
                    m69635p(parsableByteArray, iM73868q3, iM73859f, i3, stsdData);
                } else if (iM73868q3 == 1667329389) {
                    stsdData.f75684b = new Format.Builder().m67621T(i3).m67634g0(MimeTypes.APPLICATION_CAMERA_MOTION).m67608G();
                }
                i5 = iM73859f;
            }
            parsableByteArray.m73853U(i5 + iM73868q2);
        }
        return stsdData;
    }

    /* JADX INFO: renamed from: y */
    private static void m69644y(ParsableByteArray parsableByteArray, int i3, int i4, int i5, int i6, String str, StsdData stsdData) {
        parsableByteArray.m73853U(i4 + 16);
        String str2 = MimeTypes.APPLICATION_TTML;
        ImmutableList immutableListM80194A = null;
        long j3 = Long.MAX_VALUE;
        if (i3 != 1414810956) {
            if (i3 == 1954034535) {
                int i7 = i5 - 16;
                byte[] bArr = new byte[i7];
                parsableByteArray.m73864l(bArr, 0, i7);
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
                stsdData.f75686d = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            }
        }
        stsdData.f75684b = new Format.Builder().m67621T(i6).m67634g0(str2).m67625X(str).m67638k0(j3).m67623V(immutableListM80194A).m67608G();
    }

    /* JADX INFO: renamed from: z */
    private static TkhdData m69645z(ParsableByteArray parsableByteArray) {
        long j3;
        parsableByteArray.m73853U(8);
        int iM69609c = Atom.m69609c(parsableByteArray.m73868q());
        parsableByteArray.m73854V(iM69609c == 0 ? 8 : 16);
        int iM73868q = parsableByteArray.m73868q();
        parsableByteArray.m73854V(4);
        int iM73859f = parsableByteArray.m73859f();
        int i3 = iM69609c == 0 ? 4 : 8;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            j3 = C16907C.TIME_UNSET;
            if (i5 >= i3) {
                parsableByteArray.m73854V(i3);
                break;
            }
            if (parsableByteArray.m73858e()[iM73859f + i5] != -1) {
                long jM73842J = iM69609c == 0 ? parsableByteArray.m73842J() : parsableByteArray.m73845M();
                if (jM73842J == 0) {
                    break;
                }
                j3 = jM73842J;
                break;
            }
            i5++;
        }
        parsableByteArray.m73854V(16);
        int iM73868q2 = parsableByteArray.m73868q();
        int iM73868q3 = parsableByteArray.m73868q();
        parsableByteArray.m73854V(4);
        int iM73868q4 = parsableByteArray.m73868q();
        int iM73868q5 = parsableByteArray.m73868q();
        if (iM73868q2 == 0 && iM73868q3 == 65536 && iM73868q4 == -65536 && iM73868q5 == 0) {
            i4 = 90;
        } else if (iM73868q2 == 0 && iM73868q3 == -65536 && iM73868q4 == 65536 && iM73868q5 == 0) {
            i4 = 270;
        } else if (iM73868q2 == -65536 && iM73868q3 == 0 && iM73868q4 == 0 && iM73868q5 == -65536) {
            i4 = 180;
        }
        return new TkhdData(iM73868q, j3, i4);
    }
}
