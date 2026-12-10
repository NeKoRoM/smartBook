package androidx.media3.extractor.mkv;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.C2433C;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.LongArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.AbstractC3082f;
import androidx.media3.extractor.AvcConfig;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.DolbyVisionConfig;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.HevcConfig;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.TrueHdSampleRechunker;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.DriveFile;
import com.google.api.Service;
import com.google.common.collect.ImmutableList;
import com.google.protobuf.DescriptorProtos;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import okio.Segment;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public class MatroskaExtractor implements Extractor {

    /* JADX INFO: renamed from: c0 */
    public static final ExtractorsFactory f44415c0 = new ExtractorsFactory() { // from class: androidx.media3.extractor.mkv.a
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo36365a(Uri uri, Map map) {
            return AbstractC3082f.m37407a(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return MatroskaExtractor.m37589A();
        }
    };

    /* JADX INFO: renamed from: d0 */
    private static final byte[] f44416d0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: e0 */
    private static final byte[] f44417e0 = Util.m33018o0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: f0 */
    private static final byte[] f44418f0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: g0 */
    private static final byte[] f44419g0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    /* JADX INFO: renamed from: h0 */
    private static final UUID f44420h0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: i0 */
    private static final Map f44421i0;

    /* JADX INFO: renamed from: A */
    private long f44422A;

    /* JADX INFO: renamed from: B */
    private long f44423B;

    /* JADX INFO: renamed from: C */
    private LongArray f44424C;

    /* JADX INFO: renamed from: D */
    private LongArray f44425D;

    /* JADX INFO: renamed from: E */
    private boolean f44426E;

    /* JADX INFO: renamed from: F */
    private boolean f44427F;

    /* JADX INFO: renamed from: G */
    private int f44428G;

    /* JADX INFO: renamed from: H */
    private long f44429H;

    /* JADX INFO: renamed from: I */
    private long f44430I;

    /* JADX INFO: renamed from: J */
    private int f44431J;

    /* JADX INFO: renamed from: K */
    private int f44432K;

    /* JADX INFO: renamed from: L */
    private int[] f44433L;

    /* JADX INFO: renamed from: M */
    private int f44434M;

    /* JADX INFO: renamed from: N */
    private int f44435N;

    /* JADX INFO: renamed from: O */
    private int f44436O;

    /* JADX INFO: renamed from: P */
    private int f44437P;

    /* JADX INFO: renamed from: Q */
    private boolean f44438Q;

    /* JADX INFO: renamed from: R */
    private long f44439R;

    /* JADX INFO: renamed from: S */
    private int f44440S;

    /* JADX INFO: renamed from: T */
    private int f44441T;

    /* JADX INFO: renamed from: U */
    private int f44442U;

    /* JADX INFO: renamed from: V */
    private boolean f44443V;

    /* JADX INFO: renamed from: W */
    private boolean f44444W;

    /* JADX INFO: renamed from: X */
    private boolean f44445X;

    /* JADX INFO: renamed from: Y */
    private int f44446Y;

    /* JADX INFO: renamed from: Z */
    private byte f44447Z;

    /* JADX INFO: renamed from: a */
    private final EbmlReader f44448a;

    /* JADX INFO: renamed from: a0 */
    private boolean f44449a0;

    /* JADX INFO: renamed from: b */
    private final VarintReader f44450b;

    /* JADX INFO: renamed from: b0 */
    private ExtractorOutput f44451b0;

    /* JADX INFO: renamed from: c */
    private final SparseArray f44452c;

    /* JADX INFO: renamed from: d */
    private final boolean f44453d;

    /* JADX INFO: renamed from: e */
    private final ParsableByteArray f44454e;

    /* JADX INFO: renamed from: f */
    private final ParsableByteArray f44455f;

    /* JADX INFO: renamed from: g */
    private final ParsableByteArray f44456g;

    /* JADX INFO: renamed from: h */
    private final ParsableByteArray f44457h;

    /* JADX INFO: renamed from: i */
    private final ParsableByteArray f44458i;

    /* JADX INFO: renamed from: j */
    private final ParsableByteArray f44459j;

    /* JADX INFO: renamed from: k */
    private final ParsableByteArray f44460k;

    /* JADX INFO: renamed from: l */
    private final ParsableByteArray f44461l;

    /* JADX INFO: renamed from: m */
    private final ParsableByteArray f44462m;

    /* JADX INFO: renamed from: n */
    private final ParsableByteArray f44463n;

    /* JADX INFO: renamed from: o */
    private ByteBuffer f44464o;

    /* JADX INFO: renamed from: p */
    private long f44465p;

    /* JADX INFO: renamed from: q */
    private long f44466q;

    /* JADX INFO: renamed from: r */
    private long f44467r;

    /* JADX INFO: renamed from: s */
    private long f44468s;

    /* JADX INFO: renamed from: t */
    private long f44469t;

    /* JADX INFO: renamed from: u */
    private Track f44470u;

    /* JADX INFO: renamed from: v */
    private boolean f44471v;

    /* JADX INFO: renamed from: w */
    private int f44472w;

    /* JADX INFO: renamed from: x */
    private long f44473x;

    /* JADX INFO: renamed from: y */
    private boolean f44474y;

    /* JADX INFO: renamed from: z */
    private long f44475z;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: loaded from: classes2.dex */
    private final class InnerEbmlProcessor implements EbmlProcessor {
        private InnerEbmlProcessor() {
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        /* JADX INFO: renamed from: a */
        public void mo37588a(int i3, int i4, ExtractorInput extractorInput) throws ParserException {
            MatroskaExtractor.this.m37614l(i3, i4, extractorInput);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public void endMasterElement(int i3) throws ParserException {
            MatroskaExtractor.this.m37615o(i3);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public void floatElement(int i3, double d3) {
            MatroskaExtractor.this.m37616r(i3, d3);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public int getElementType(int i3) {
            return MatroskaExtractor.this.m37618u(i3);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public void integerElement(int i3, long j3) throws ParserException {
            MatroskaExtractor.this.m37621x(i3, j3);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public boolean isLevel1Element(int i3) {
            return MatroskaExtractor.this.m37622z(i3);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public void startMasterElement(int i3, long j3, long j4) throws ParserException {
            MatroskaExtractor.this.m37612G(i3, j3, j4);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public void stringElement(int i3, String str) throws ParserException {
            MatroskaExtractor.this.m37613H(i3, str);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    protected static final class Track {

        /* JADX INFO: renamed from: O */
        public byte[] f44491O;

        /* JADX INFO: renamed from: U */
        public TrueHdSampleRechunker f44497U;

        /* JADX INFO: renamed from: V */
        public boolean f44498V;

        /* JADX INFO: renamed from: Y */
        public TrackOutput f44501Y;

        /* JADX INFO: renamed from: Z */
        public int f44502Z;

        /* JADX INFO: renamed from: a */
        public String f44503a;

        /* JADX INFO: renamed from: b */
        public String f44504b;

        /* JADX INFO: renamed from: c */
        public int f44505c;

        /* JADX INFO: renamed from: d */
        public int f44506d;

        /* JADX INFO: renamed from: e */
        public int f44507e;

        /* JADX INFO: renamed from: f */
        public int f44508f;

        /* JADX INFO: renamed from: g */
        private int f44509g;

        /* JADX INFO: renamed from: h */
        public boolean f44510h;

        /* JADX INFO: renamed from: i */
        public byte[] f44511i;

        /* JADX INFO: renamed from: j */
        public TrackOutput.CryptoData f44512j;

        /* JADX INFO: renamed from: k */
        public byte[] f44513k;

        /* JADX INFO: renamed from: l */
        public DrmInitData f44514l;

        /* JADX INFO: renamed from: m */
        public int f44515m = -1;

        /* JADX INFO: renamed from: n */
        public int f44516n = -1;

        /* JADX INFO: renamed from: o */
        public int f44517o = -1;

        /* JADX INFO: renamed from: p */
        public int f44518p = -1;

        /* JADX INFO: renamed from: q */
        public int f44519q = -1;

        /* JADX INFO: renamed from: r */
        public int f44520r = 0;

        /* JADX INFO: renamed from: s */
        public int f44521s = -1;

        /* JADX INFO: renamed from: t */
        public float f44522t = 0.0f;

        /* JADX INFO: renamed from: u */
        public float f44523u = 0.0f;

        /* JADX INFO: renamed from: v */
        public float f44524v = 0.0f;

        /* JADX INFO: renamed from: w */
        public byte[] f44525w = null;

        /* JADX INFO: renamed from: x */
        public int f44526x = -1;

        /* JADX INFO: renamed from: y */
        public boolean f44527y = false;

        /* JADX INFO: renamed from: z */
        public int f44528z = -1;

        /* JADX INFO: renamed from: A */
        public int f44477A = -1;

        /* JADX INFO: renamed from: B */
        public int f44478B = -1;

        /* JADX INFO: renamed from: C */
        public int f44479C = 1000;

        /* JADX INFO: renamed from: D */
        public int f44480D = 200;

        /* JADX INFO: renamed from: E */
        public float f44481E = -1.0f;

        /* JADX INFO: renamed from: F */
        public float f44482F = -1.0f;

        /* JADX INFO: renamed from: G */
        public float f44483G = -1.0f;

        /* JADX INFO: renamed from: H */
        public float f44484H = -1.0f;

        /* JADX INFO: renamed from: I */
        public float f44485I = -1.0f;

        /* JADX INFO: renamed from: J */
        public float f44486J = -1.0f;

        /* JADX INFO: renamed from: K */
        public float f44487K = -1.0f;

        /* JADX INFO: renamed from: L */
        public float f44488L = -1.0f;

        /* JADX INFO: renamed from: M */
        public float f44489M = -1.0f;

        /* JADX INFO: renamed from: N */
        public float f44490N = -1.0f;

        /* JADX INFO: renamed from: P */
        public int f44492P = 1;

        /* JADX INFO: renamed from: Q */
        public int f44493Q = -1;

        /* JADX INFO: renamed from: R */
        public int f44494R = 8000;

        /* JADX INFO: renamed from: S */
        public long f44495S = 0;

        /* JADX INFO: renamed from: T */
        public long f44496T = 0;

        /* JADX INFO: renamed from: W */
        public boolean f44499W = true;

        /* JADX INFO: renamed from: X */
        private String f44500X = "eng";

        protected Track() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public void m37628f() {
            Assertions.m32644e(this.f44501Y);
        }

        /* JADX INFO: renamed from: g */
        private byte[] m37629g(String str) throws ParserException {
            byte[] bArr = this.f44513k;
            if (bArr != null) {
                return bArr;
            }
            throw ParserException.m32133a("Missing CodecPrivate for codec " + str, null);
        }

        /* JADX INFO: renamed from: h */
        private byte[] m37630h() {
            if (this.f44481E == -1.0f || this.f44482F == -1.0f || this.f44483G == -1.0f || this.f44484H == -1.0f || this.f44485I == -1.0f || this.f44486J == -1.0f || this.f44487K == -1.0f || this.f44488L == -1.0f || this.f44489M == -1.0f || this.f44490N == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.f44481E * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f44482F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f44483G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f44484H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f44485I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f44486J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f44487K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f44488L * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.f44489M + 0.5f));
            byteBufferOrder.putShort((short) (this.f44490N + 0.5f));
            byteBufferOrder.putShort((short) this.f44479C);
            byteBufferOrder.putShort((short) this.f44480D);
            return bArr;
        }

        /* JADX INFO: renamed from: k */
        private static Pair m37631k(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                parsableByteArray.m32853V(16);
                long jM32874x = parsableByteArray.m32874x();
                if (jM32874x == 1482049860) {
                    return new Pair("video/divx", null);
                }
                if (jM32874x == 859189832) {
                    return new Pair(MimeTypes.VIDEO_H263, null);
                }
                if (jM32874x != 826496599) {
                    Log.m32767i("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair(MimeTypes.VIDEO_UNKNOWN, null);
                }
                byte[] bArrM32857e = parsableByteArray.m32857e();
                for (int iM32858f = parsableByteArray.m32858f() + 20; iM32858f < bArrM32857e.length - 4; iM32858f++) {
                    if (bArrM32857e[iM32858f] == 0 && bArrM32857e[iM32858f + 1] == 0 && bArrM32857e[iM32858f + 2] == 1 && bArrM32857e[iM32858f + 3] == 15) {
                        return new Pair(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArrM32857e, iM32858f, bArrM32857e.length)));
                    }
                }
                throw ParserException.m32133a("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.m32133a("Error parsing FourCC private data", null);
            }
        }

        /* JADX INFO: renamed from: l */
        private static boolean m37632l(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                int iM32876z = parsableByteArray.m32876z();
                if (iM32876z == 1) {
                    return true;
                }
                if (iM32876z != 65534) {
                    return false;
                }
                parsableByteArray.m32852U(24);
                return parsableByteArray.m32832A() == MatroskaExtractor.f44420h0.getMostSignificantBits() && parsableByteArray.m32832A() == MatroskaExtractor.f44420h0.getLeastSignificantBits();
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.m32133a("Error parsing MS/ACM codec private", null);
            }
        }

        /* JADX INFO: renamed from: m */
        private static List m37633m(byte[] bArr) throws ParserException {
            int i3;
            int i4;
            try {
                if (bArr[0] != 2) {
                    throw ParserException.m32133a("Error parsing vorbis codec private", null);
                }
                int i5 = 1;
                int i6 = 0;
                while (true) {
                    i3 = bArr[i5];
                    if ((i3 & 255) != 255) {
                        break;
                    }
                    i6 += 255;
                    i5++;
                }
                int i7 = i5 + 1;
                int i8 = i6 + (i3 & 255);
                int i9 = 0;
                while (true) {
                    i4 = bArr[i7];
                    if ((i4 & 255) != 255) {
                        break;
                    }
                    i9 += 255;
                    i7++;
                }
                int i10 = i7 + 1;
                int i11 = i9 + (i4 & 255);
                if (bArr[i10] != 1) {
                    throw ParserException.m32133a("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i8];
                System.arraycopy(bArr, i10, bArr2, 0, i8);
                int i12 = i10 + i8;
                if (bArr[i12] != 3) {
                    throw ParserException.m32133a("Error parsing vorbis codec private", null);
                }
                int i13 = i12 + i11;
                if (bArr[i13] != 5) {
                    throw ParserException.m32133a("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i13];
                System.arraycopy(bArr, i13, bArr3, 0, bArr.length - i13);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.m32133a("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public boolean m37634o(boolean z2) {
            if ("A_OPUS".equals(this.f44504b)) {
                return z2;
            }
            return this.f44508f > 0;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:211:0x0446  */
        /* JADX WARN: Code duplicated, block: B:216:0x045f  */
        /* JADX WARN: Code duplicated, block: B:217:0x0461  */
        /* JADX WARN: Code duplicated, block: B:220:0x046e  */
        /* JADX WARN: Code duplicated, block: B:221:0x0480  */
        /* JADX WARN: Code duplicated, block: B:223:0x0486  */
        /* JADX WARN: Code duplicated, block: B:225:0x048a  */
        /* JADX WARN: Code duplicated, block: B:227:0x048f  */
        /* JADX WARN: Code duplicated, block: B:230:0x0497  */
        /* JADX WARN: Code duplicated, block: B:232:0x049c  */
        /* JADX WARN: Code duplicated, block: B:235:0x04a1  */
        /* JADX WARN: Code duplicated, block: B:238:0x04b1  */
        /* JADX WARN: Code duplicated, block: B:241:0x04b7  */
        /* JADX WARN: Code duplicated, block: B:244:0x04ea  */
        /* JADX WARN: Code duplicated, block: B:249:0x050a  */
        /* JADX WARN: Code duplicated, block: B:268:0x0556  */
        /* JADX WARN: Code duplicated, block: B:270:0x057c  */
        /* JADX WARN: Code duplicated, block: B:272:0x0582  */
        /* JADX WARN: Code duplicated, block: B:288:0x05ad  */
        /* JADX WARN: Code duplicated, block: B:4:0x0028  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: i */
        public void m37635i(ExtractorOutput extractorOutput, int i3) throws ParserException {
            byte b3;
            int i4;
            List listSingletonList;
            String str;
            int i5;
            int i6;
            List list;
            String str2;
            String str3;
            int i7;
            Format.Builder builder;
            int i8;
            int iIntValue;
            int i9;
            float f3;
            int i10;
            int i11;
            int i12;
            DolbyVisionConfig dolbyVisionConfigM37247a;
            String str4 = this.f44504b;
            str4.hashCode();
            String str5 = MimeTypes.AUDIO_RAW;
            switch (str4.hashCode()) {
                case -2095576542:
                    if (!str4.equals("V_MPEG4/ISO/AP")) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case -2095575984:
                    if (!str4.equals("V_MPEG4/ISO/SP")) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                case -1985379776:
                    if (!str4.equals("A_MS/ACM")) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case -1784763192:
                    if (!str4.equals("A_TRUEHD")) {
                        b3 = -1;
                    } else {
                        b3 = 3;
                    }
                    break;
                case -1730367663:
                    if (!str4.equals("A_VORBIS")) {
                        b3 = -1;
                    } else {
                        b3 = 4;
                    }
                    break;
                case -1482641358:
                    if (!str4.equals("A_MPEG/L2")) {
                        b3 = -1;
                    } else {
                        b3 = 5;
                    }
                    break;
                case -1482641357:
                    if (!str4.equals("A_MPEG/L3")) {
                        b3 = -1;
                    } else {
                        b3 = 6;
                    }
                    break;
                case -1373388978:
                    if (!str4.equals("V_MS/VFW/FOURCC")) {
                        b3 = -1;
                    } else {
                        b3 = 7;
                    }
                    break;
                case -933872740:
                    if (!str4.equals("S_DVBSUB")) {
                        b3 = -1;
                    } else {
                        b3 = 8;
                    }
                    break;
                case -538363189:
                    if (!str4.equals("V_MPEG4/ISO/ASP")) {
                        b3 = -1;
                    } else {
                        b3 = 9;
                    }
                    break;
                case -538363109:
                    if (!str4.equals("V_MPEG4/ISO/AVC")) {
                        b3 = -1;
                    } else {
                        b3 = 10;
                    }
                    break;
                case -425012669:
                    if (!str4.equals("S_VOBSUB")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52493VT;
                    }
                    break;
                case -356037306:
                    if (!str4.equals("A_DTS/LOSSLESS")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52482FF;
                    }
                    break;
                case 62923557:
                    if (!str4.equals("A_AAC")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52480CR;
                    }
                    break;
                case 62923603:
                    if (!str4.equals("A_AC3")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52490SO;
                    }
                    break;
                case 62927045:
                    if (!str4.equals("A_DTS")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52489SI;
                    }
                    break;
                case 82318131:
                    if (!str4.equals("V_AV1")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.DLE;
                    }
                    break;
                case 82338133:
                    if (!str4.equals("V_VP8")) {
                        b3 = -1;
                    } else {
                        b3 = 17;
                    }
                    break;
                case 82338134:
                    if (!str4.equals("V_VP9")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.DC2;
                    }
                    break;
                case 99146302:
                    if (!str4.equals("S_HDMV/PGS")) {
                        b3 = -1;
                    } else {
                        b3 = 19;
                    }
                    break;
                case 444813526:
                    if (!str4.equals("V_THEORA")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.DC4;
                    }
                    break;
                case 542569478:
                    if (!str4.equals("A_DTS/EXPRESS")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.NAK;
                    }
                    break;
                case 635596514:
                    if (!str4.equals("A_PCM/FLOAT/IEEE")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.SYN;
                    }
                    break;
                case 725948237:
                    if (!str4.equals("A_PCM/INT/BIG")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.ETB;
                    }
                    break;
                case 725957860:
                    if (!str4.equals("A_PCM/INT/LIT")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.CAN;
                    }
                    break;
                case 738597099:
                    if (!str4.equals("S_TEXT/ASS")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52481EM;
                    }
                    break;
                case 855502857:
                    if (!str4.equals("V_MPEGH/ISO/HEVC")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.SUB;
                    }
                    break;
                case 1045209816:
                    if (!str4.equals("S_TEXT/WEBVTT")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.ESC;
                    }
                    break;
                case 1422270023:
                    if (!str4.equals("S_TEXT/UTF8")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52483FS;
                    }
                    break;
                case 1809237540:
                    if (!str4.equals("V_MPEG2")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52484GS;
                    }
                    break;
                case 1950749482:
                    if (!str4.equals("A_EAC3")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52488RS;
                    }
                    break;
                case 1950789798:
                    if (!str4.equals("A_FLAC")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52492US;
                    }
                    break;
                case 1951062397:
                    if (!str4.equals("A_OPUS")) {
                        b3 = -1;
                    } else {
                        b3 = 32;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                case 1:
                case 9:
                    i4 = 0;
                    byte[] bArr = this.f44513k;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str5 = MimeTypes.VIDEO_MP4V;
                    str = null;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null && (dolbyVisionConfigM37247a = DolbyVisionConfig.m37247a(new ParsableByteArray(this.f44491O))) != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z2 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i13 = i7 | (z2 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    } else if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                        if (this.f44520r == 0) {
                            i11 = this.f44518p;
                            iIntValue = -1;
                            if (i11 == -1) {
                                i11 = this.f44515m;
                            }
                            this.f44518p = i11;
                            i12 = this.f44519q;
                            if (i12 == -1) {
                                i12 = this.f44516n;
                            }
                            this.f44519q = i12;
                        } else {
                            iIntValue = -1;
                        }
                        i9 = this.f44518p;
                        if (i9 != iIntValue || (i10 = this.f44519q) == iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = (this.f44516n * i9) / (this.f44515m * i10);
                        }
                        ColorInfo colorInfoM31797a = this.f44527y ? new ColorInfo.Builder().m31800d(this.f44528z).m31799c(this.f44478B).m31801e(this.f44477A).m31802f(m37630h()).m31803g(this.f44517o).m31798b(this.f44517o).m31797a() : null;
                        if (this.f44503a != null && MatroskaExtractor.f44421i0.containsKey(this.f44503a)) {
                            iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                        }
                        if (this.f44521s == 0 || Float.compare(this.f44522t, 0.0f) != 0 || Float.compare(this.f44523u, 0.0f) != 0) {
                            i4 = iIntValue;
                        } else if (Float.compare(this.f44524v, 0.0f) != 0) {
                            if (Float.compare(this.f44524v, 90.0f) == 0) {
                                i4 = 90;
                            } else if (Float.compare(this.f44524v, -180.0f) == 0 || Float.compare(this.f44524v, 180.0f) == 0) {
                                i4 = 180;
                            } else if (Float.compare(this.f44524v, -90.0f) == 0) {
                                i4 = 270;
                            } else {
                                i4 = iIntValue;
                            }
                        }
                        builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                        i8 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3) && !MimeTypes.TEXT_SSA.equals(str3) && !MimeTypes.TEXT_VTT.equals(str3) && !MimeTypes.APPLICATION_VOBSUB.equals(str3) && !MimeTypes.APPLICATION_PGS.equals(str3) && !MimeTypes.APPLICATION_DVBSUBS.equals(str3)) {
                            throw ParserException.m32133a("Unexpected MIME type.", null);
                        }
                        i8 = 3;
                    }
                    if (this.f44503a != null && !MatroskaExtractor.f44421i0.containsKey(this.f44503a)) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i13).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack;
                    trackOutputTrack.mo35223d(formatM31882H);
                    return;
                case 2:
                    i4 = 0;
                    if (m37632l(new ParsableByteArray(m37629g(this.f44504b)))) {
                        int iM32985d0 = Util.m32985d0(this.f44493Q);
                        if (iM32985d0 != 0) {
                            i5 = iM32985d0;
                            listSingletonList = null;
                            str = null;
                            i6 = -1;
                            if (this.f44491O != null) {
                                str = dolbyVisionConfigM37247a.f44024c;
                                str5 = "video/dolby-vision";
                            }
                            str3 = str5;
                            boolean z3 = this.f44499W;
                            if (this.f44498V) {
                                i7 = 2;
                            } else {
                                i7 = 0;
                            }
                            int i14 = i7 | (z3 ? 1 : 0);
                            builder = new Format.Builder();
                            if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                                if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                                    if (this.f44520r == 0) {
                                        i11 = this.f44518p;
                                        iIntValue = -1;
                                        if (i11 == -1) {
                                            i11 = this.f44515m;
                                        }
                                        this.f44518p = i11;
                                        i12 = this.f44519q;
                                        if (i12 == -1) {
                                            i12 = this.f44516n;
                                        }
                                        this.f44519q = i12;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    i9 = this.f44518p;
                                    if (i9 != iIntValue) {
                                        f3 = -1.0f;
                                    } else {
                                        f3 = -1.0f;
                                    }
                                    if (this.f44527y) {
                                    }
                                    if (this.f44503a != null) {
                                        iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                                    }
                                    if (this.f44521s == 0) {
                                        i4 = iIntValue;
                                    } else {
                                        i4 = iIntValue;
                                    }
                                    builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                                    i8 = 2;
                                } else {
                                    if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                                    }
                                    i8 = 3;
                                }
                                break;
                            } else {
                                builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                                i8 = 1;
                            }
                            if (this.f44503a != null) {
                                builder.m31899Y(this.f44503a);
                            }
                            Format formatM31882H2 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i14).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                            TrackOutput trackOutputTrack2 = extractorOutput.track(this.f44505c, i8);
                            this.f44501Y = trackOutputTrack2;
                            trackOutputTrack2.mo35223d(formatM31882H2);
                            return;
                        }
                        Log.m32767i("MatroskaExtractor", "Unsupported PCM bit depth: " + this.f44493Q + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                    } else {
                        Log.m32767i("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                    }
                    listSingletonList = null;
                    str = null;
                    str5 = MimeTypes.AUDIO_UNKNOWN;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z4 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i15 = i7 | (z4 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H3 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i15).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack3 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack3;
                    trackOutputTrack3.mo35223d(formatM31882H3);
                    return;
                case 3:
                    i4 = 0;
                    this.f44497U = new TrueHdSampleRechunker();
                    str5 = MimeTypes.AUDIO_TRUEHD;
                    listSingletonList = null;
                    str = null;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z5 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i16 = i7 | (z5 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H4 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i16).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack4 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack4;
                    trackOutputTrack4.mo35223d(formatM31882H4);
                    return;
                case 4:
                    i4 = 0;
                    listSingletonList = m37633m(m37629g(this.f44504b));
                    str5 = MimeTypes.AUDIO_VORBIS;
                    i6 = Segment.SIZE;
                    str = null;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z6 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i17 = i7 | (z6 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H5 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i17).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack5 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack5;
                    trackOutputTrack5.mo35223d(formatM31882H5);
                    return;
                case 5:
                    i4 = 0;
                    str5 = MimeTypes.AUDIO_MPEG_L2;
                    listSingletonList = null;
                    str = null;
                    i6 = 4096;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z7 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i18 = i7 | (z7 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H6 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i18).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack6 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack6;
                    trackOutputTrack6.mo35223d(formatM31882H6);
                    return;
                case 6:
                    i4 = 0;
                    str5 = MimeTypes.AUDIO_MPEG;
                    listSingletonList = null;
                    str = null;
                    i6 = 4096;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z8 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i19 = i7 | (z8 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H7 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i19).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack7 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack7;
                    trackOutputTrack7.mo35223d(formatM31882H7);
                    return;
                case 7:
                    i4 = 0;
                    Pair pairM37631k = m37631k(new ParsableByteArray(m37629g(this.f44504b)));
                    str5 = (String) pairM37631k.first;
                    listSingletonList = (List) pairM37631k.second;
                    str = null;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z9 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i110 = i7 | (z9 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H8 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i110).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack8 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack8;
                    trackOutputTrack8.mo35223d(formatM31882H8);
                    return;
                case 8:
                    byte[] bArr2 = new byte[4];
                    i4 = 0;
                    System.arraycopy(m37629g(this.f44504b), 0, bArr2, 0, 4);
                    listSingletonList = ImmutableList.m80194A(bArr2);
                    str5 = MimeTypes.APPLICATION_DVBSUBS;
                    str = null;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z10 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i111 = i7 | (z10 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H9 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i111).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack9 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack9;
                    trackOutputTrack9.mo35223d(formatM31882H9);
                    return;
                case 10:
                    AvcConfig avcConfigM37182b = AvcConfig.m37182b(new ParsableByteArray(m37629g(this.f44504b)));
                    list = avcConfigM37182b.f43946a;
                    this.f44502Z = avcConfigM37182b.f43947b;
                    str2 = avcConfigM37182b.f43956k;
                    str5 = "video/avc";
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    List list2 = list;
                    str = str2;
                    listSingletonList = list2;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i112 = i7 | (z11 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H10 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i112).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack10 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack10;
                    trackOutputTrack10.mo35223d(formatM31882H10);
                    return;
                case 11:
                    listSingletonList = ImmutableList.m80194A(m37629g(this.f44504b));
                    str5 = MimeTypes.APPLICATION_VOBSUB;
                    str = null;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z12 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i113 = i7 | (z12 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H11 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i113).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack11 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack11;
                    trackOutputTrack11.mo35223d(formatM31882H11);
                    return;
                case 12:
                    str5 = MimeTypes.AUDIO_DTS_HD;
                    listSingletonList = null;
                    str = null;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z13 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i114 = i7 | (z13 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H12 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i114).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack12 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack12;
                    trackOutputTrack12.mo35223d(formatM31882H12);
                    return;
                case 13:
                    listSingletonList = Collections.singletonList(m37629g(this.f44504b));
                    AacUtil.Config configM37163e = AacUtil.m37163e(this.f44513k);
                    this.f44494R = configM37163e.f43924a;
                    this.f44492P = configM37163e.f43925b;
                    str = configM37163e.f43926c;
                    str5 = MimeTypes.AUDIO_AAC;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z14 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i115 = i7 | (z14 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H13 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i115).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack13 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack13;
                    trackOutputTrack13.mo35223d(formatM31882H13);
                    return;
                case 14:
                    str5 = MimeTypes.AUDIO_AC3;
                    listSingletonList = null;
                    str = null;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z15 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i116 = i7 | (z15 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H14 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i116).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack14 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack14;
                    trackOutputTrack14.mo35223d(formatM31882H14);
                    return;
                case 15:
                case 21:
                    str5 = MimeTypes.AUDIO_DTS;
                    listSingletonList = null;
                    str = null;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z16 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i117 = i7 | (z16 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H15 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i117).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack15 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack15;
                    trackOutputTrack15.mo35223d(formatM31882H15);
                    return;
                case 16:
                    str5 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                    listSingletonList = null;
                    str = null;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z17 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i118 = i7 | (z17 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H16 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i118).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack16 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack16;
                    trackOutputTrack16.mo35223d(formatM31882H16);
                    return;
                case 17:
                    str5 = MimeTypes.VIDEO_VP8;
                    listSingletonList = null;
                    str = null;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z18 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i119 = i7 | (z18 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H17 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i119).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack17 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack17;
                    trackOutputTrack17.mo35223d(formatM31882H17);
                    return;
                case 18:
                    str5 = MimeTypes.VIDEO_VP9;
                    listSingletonList = null;
                    str = null;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z19 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1110 = i7 | (z19 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H18 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i1110).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack18 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack18;
                    trackOutputTrack18.mo35223d(formatM31882H18);
                    return;
                case 19:
                    str5 = MimeTypes.APPLICATION_PGS;
                    listSingletonList = null;
                    str = null;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z110 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1111 = i7 | (z110 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H19 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i1111).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack19 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack19;
                    trackOutputTrack19.mo35223d(formatM31882H19);
                    return;
                case 20:
                    str5 = MimeTypes.VIDEO_UNKNOWN;
                    listSingletonList = null;
                    str = null;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z111 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1112 = i7 | (z111 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H110 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i1112).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack110 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack110;
                    trackOutputTrack110.mo35223d(formatM31882H110);
                    return;
                case 22:
                    if (this.f44493Q == 32) {
                        listSingletonList = null;
                        str = null;
                        i4 = 0;
                        i6 = -1;
                        i5 = 4;
                    } else {
                        Log.m32767i("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + this.f44493Q + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        listSingletonList = null;
                        str = null;
                        str5 = MimeTypes.AUDIO_UNKNOWN;
                        i4 = 0;
                        i6 = -1;
                        i5 = -1;
                    }
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z112 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1113 = i7 | (z112 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H111 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i1113).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack111 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack111;
                    trackOutputTrack111.mo35223d(formatM31882H111);
                    return;
                case 23:
                    int i20 = this.f44493Q;
                    if (i20 == 8) {
                        listSingletonList = null;
                        str = null;
                        i4 = 0;
                        i6 = -1;
                        i5 = 3;
                    } else {
                        if (i20 == 16) {
                            i5 = DriveFile.MODE_READ_ONLY;
                        } else if (i20 == 24) {
                            i5 = 1342177280;
                        } else if (i20 == 32) {
                            i5 = 1610612736;
                        } else {
                            Log.m32767i("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + this.f44493Q + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                            listSingletonList = null;
                            str = null;
                            str5 = MimeTypes.AUDIO_UNKNOWN;
                            i4 = 0;
                            i6 = -1;
                            i5 = -1;
                        }
                        listSingletonList = null;
                        str = null;
                        i4 = 0;
                        i6 = -1;
                    }
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z113 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1114 = i7 | (z113 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H112 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i1114).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack112 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack112;
                    trackOutputTrack112.mo35223d(formatM31882H112);
                    return;
                case 24:
                    int iM32985d1 = Util.m32985d0(this.f44493Q);
                    if (iM32985d1 != 0) {
                        i5 = iM32985d1;
                        listSingletonList = null;
                        str = null;
                        i4 = 0;
                        i6 = -1;
                        if (this.f44491O != null) {
                            str = dolbyVisionConfigM37247a.f44024c;
                            str5 = "video/dolby-vision";
                        }
                        str3 = str5;
                        boolean z114 = this.f44499W;
                        if (this.f44498V) {
                            i7 = 2;
                        } else {
                            i7 = 0;
                        }
                        int i1115 = i7 | (z114 ? 1 : 0);
                        builder = new Format.Builder();
                        if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                            if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                                if (this.f44520r == 0) {
                                    i11 = this.f44518p;
                                    iIntValue = -1;
                                    if (i11 == -1) {
                                        i11 = this.f44515m;
                                    }
                                    this.f44518p = i11;
                                    i12 = this.f44519q;
                                    if (i12 == -1) {
                                        i12 = this.f44516n;
                                    }
                                    this.f44519q = i12;
                                } else {
                                    iIntValue = -1;
                                }
                                i9 = this.f44518p;
                                if (i9 != iIntValue) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (this.f44527y) {
                                }
                                if (this.f44503a != null) {
                                    iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                                }
                                if (this.f44521s == 0) {
                                    i4 = iIntValue;
                                } else {
                                    i4 = iIntValue;
                                }
                                builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                                i8 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                                }
                                i8 = 3;
                            }
                            break;
                        } else {
                            builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                            i8 = 1;
                        }
                        if (this.f44503a != null) {
                            builder.m31899Y(this.f44503a);
                        }
                        Format formatM31882H113 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i1115).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                        TrackOutput trackOutputTrack113 = extractorOutput.track(this.f44505c, i8);
                        this.f44501Y = trackOutputTrack113;
                        trackOutputTrack113.mo35223d(formatM31882H113);
                        return;
                    }
                    Log.m32767i("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.f44493Q + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                    listSingletonList = null;
                    str = null;
                    str5 = MimeTypes.AUDIO_UNKNOWN;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z115 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1116 = i7 | (z115 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H114 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i1116).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack114 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack114;
                    trackOutputTrack114.mo35223d(formatM31882H114);
                    return;
                case 25:
                    listSingletonList = ImmutableList.m80195B(MatroskaExtractor.f44417e0, m37629g(this.f44504b));
                    str = null;
                    str5 = MimeTypes.TEXT_SSA;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z116 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1117 = i7 | (z116 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H115 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i1117).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack115 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack115;
                    trackOutputTrack115.mo35223d(formatM31882H115);
                    return;
                case 26:
                    HevcConfig hevcConfigM37295a = HevcConfig.m37295a(new ParsableByteArray(m37629g(this.f44504b)));
                    list = hevcConfigM37295a.f44054a;
                    this.f44502Z = hevcConfigM37295a.f44055b;
                    str2 = hevcConfigM37295a.f44064k;
                    str5 = "video/hevc";
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    List list3 = list;
                    str = str2;
                    listSingletonList = list3;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z117 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1118 = i7 | (z117 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H116 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i1118).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack116 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack116;
                    trackOutputTrack116.mo35223d(formatM31882H116);
                    return;
                case 27:
                    listSingletonList = null;
                    str = null;
                    str5 = MimeTypes.TEXT_VTT;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z118 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1119 = i7 | (z118 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H117 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i1119).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack117 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack117;
                    trackOutputTrack117.mo35223d(formatM31882H117);
                    return;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    listSingletonList = null;
                    str = null;
                    str5 = MimeTypes.APPLICATION_SUBRIP;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z119 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i11110 = i7 | (z119 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H118 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i11110).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack118 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack118;
                    trackOutputTrack118.mo35223d(formatM31882H118);
                    return;
                case 29:
                    str5 = MimeTypes.VIDEO_MPEG2;
                    listSingletonList = null;
                    str = null;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1110 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i11111 = i7 | (z1110 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H119 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i11111).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack119 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack119;
                    trackOutputTrack119.mo35223d(formatM31882H119);
                    return;
                case 30:
                    str5 = MimeTypes.AUDIO_E_AC3;
                    listSingletonList = null;
                    str = null;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1111 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i11112 = i7 | (z1111 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H1110 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i11112).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack1110 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack1110;
                    trackOutputTrack1110.mo35223d(formatM31882H1110);
                    return;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    listSingletonList = Collections.singletonList(m37629g(this.f44504b));
                    str5 = MimeTypes.AUDIO_FLAC;
                    str = null;
                    i4 = 0;
                    i6 = -1;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1112 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i11113 = i7 | (z1112 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H1111 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i11113).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack1111 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack1111;
                    trackOutputTrack1111.mo35223d(formatM31882H1111);
                    return;
                case 32:
                    listSingletonList = new ArrayList(3);
                    listSingletonList.add(m37629g(this.f44504b));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.f44495S).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.f44496T).array());
                    str5 = MimeTypes.AUDIO_OPUS;
                    i6 = 5760;
                    str = null;
                    i4 = 0;
                    i5 = -1;
                    if (this.f44491O != null) {
                        str = dolbyVisionConfigM37247a.f44024c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1113 = this.f44499W;
                    if (this.f44498V) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i11114 = i7 | (z1113 ? 1 : 0);
                    builder = new Format.Builder();
                    if (!androidx.media3.common.MimeTypes.m32127o(str3)) {
                        if (androidx.media3.common.MimeTypes.m32130r(str3)) {
                            if (this.f44520r == 0) {
                                i11 = this.f44518p;
                                iIntValue = -1;
                                if (i11 == -1) {
                                    i11 = this.f44515m;
                                }
                                this.f44518p = i11;
                                i12 = this.f44519q;
                                if (i12 == -1) {
                                    i12 = this.f44516n;
                                }
                                this.f44519q = i12;
                            } else {
                                iIntValue = -1;
                            }
                            i9 = this.f44518p;
                            if (i9 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f44527y) {
                            }
                            if (this.f44503a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f44421i0.get(this.f44503a)).intValue();
                            }
                            if (this.f44521s == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            builder.m31916p0(this.f44515m).m31895U(this.f44516n).m31905e0(f3).m31908h0(i4).m31906f0(this.f44525w).m31912l0(this.f44526x).m31887M(colorInfoM31797a);
                            i8 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i8 = 3;
                        }
                        break;
                    } else {
                        builder.m31885K(this.f44492P).m31910j0(this.f44494R).m31903c0(i5);
                        i8 = 1;
                    }
                    if (this.f44503a != null) {
                        builder.m31899Y(this.f44503a);
                    }
                    Format formatM31882H1112 = builder.m31896V(i3).m31909i0(str3).m31901a0(i6).m31900Z(this.f44500X).m31911k0(i11114).m31898X(listSingletonList).m31886L(str).m31891Q(this.f44514l).m31882H();
                    TrackOutput trackOutputTrack1112 = extractorOutput.track(this.f44505c, i8);
                    this.f44501Y = trackOutputTrack1112;
                    trackOutputTrack1112.mo35223d(formatM31882H1112);
                    return;
                default:
                    throw ParserException.m32133a("Unrecognized codec identifier.", null);
            }
        }

        /* JADX INFO: renamed from: j */
        public void m37636j() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.f44497U;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.m37324a(this.f44501Y, this.f44512j);
            }
        }

        /* JADX INFO: renamed from: n */
        public void m37637n() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.f44497U;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.m37325b();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f44421i0 = Collections.unmodifiableMap(map);
    }

    public MatroskaExtractor() {
        this(0);
    }

    public MatroskaExtractor(int i3) {
        this(new DefaultEbmlReader(), i3);
    }

    MatroskaExtractor(EbmlReader ebmlReader, int i3) {
        this.f44466q = -1L;
        this.f44467r = C16907C.TIME_UNSET;
        this.f44468s = C16907C.TIME_UNSET;
        this.f44469t = C16907C.TIME_UNSET;
        this.f44475z = -1L;
        this.f44422A = -1L;
        this.f44423B = C16907C.TIME_UNSET;
        this.f44448a = ebmlReader;
        ebmlReader.mo37585b(new InnerEbmlProcessor());
        this.f44453d = (i3 & 1) == 0;
        this.f44450b = new VarintReader();
        this.f44452c = new SparseArray();
        this.f44456g = new ParsableByteArray(4);
        this.f44457h = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.f44458i = new ParsableByteArray(4);
        this.f44454e = new ParsableByteArray(NalUnitUtil.f39981a);
        this.f44455f = new ParsableByteArray(4);
        this.f44459j = new ParsableByteArray();
        this.f44460k = new ParsableByteArray();
        this.f44461l = new ParsableByteArray(8);
        this.f44462m = new ParsableByteArray();
        this.f44463n = new ParsableByteArray();
        this.f44433L = new int[1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static /* synthetic */ Extractor[] m37589A() {
        return new Extractor[]{new MatroskaExtractor()};
    }

    /* JADX INFO: renamed from: B */
    private boolean m37590B(PositionHolder positionHolder, long j3) {
        if (this.f44474y) {
            this.f44422A = j3;
            positionHolder.f44084a = this.f44475z;
            this.f44474y = false;
            return true;
        }
        if (this.f44471v) {
            long j4 = this.f44422A;
            if (j4 != -1) {
                positionHolder.f44084a = j4;
                this.f44422A = -1L;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    private void m37591C(ExtractorInput extractorInput, int i3) {
        if (this.f44456g.m32859g() >= i3) {
            return;
        }
        if (this.f44456g.m32855b() < i3) {
            ParsableByteArray parsableByteArray = this.f44456g;
            parsableByteArray.m32856c(Math.max(parsableByteArray.m32855b() * 2, i3));
        }
        extractorInput.readFully(this.f44456g.m32857e(), this.f44456g.m32859g(), i3 - this.f44456g.m32859g());
        this.f44456g.m32851T(i3);
    }

    /* JADX INFO: renamed from: D */
    private void m37592D() {
        this.f44440S = 0;
        this.f44441T = 0;
        this.f44442U = 0;
        this.f44443V = false;
        this.f44444W = false;
        this.f44445X = false;
        this.f44446Y = 0;
        this.f44447Z = (byte) 0;
        this.f44449a0 = false;
        this.f44459j.m32848Q(0);
    }

    /* JADX INFO: renamed from: E */
    private long m37593E(long j3) throws ParserException {
        long j4 = this.f44467r;
        if (j4 != C16907C.TIME_UNSET) {
            return Util.m32960S0(j3, j4, 1000L);
        }
        throw ParserException.m32133a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    /* JADX INFO: renamed from: F */
    private static void m37594F(String str, long j3, byte[] bArr) {
        byte[] bArrM37610s;
        int i3;
        str.hashCode();
        switch (str) {
            case "S_TEXT/ASS":
                bArrM37610s = m37610s(j3, "%01d:%02d:%02d:%02d", 10000L);
                i3 = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrM37610s = m37610s(j3, "%02d:%02d:%02d.%03d", 1000L);
                i3 = 25;
                break;
            case "S_TEXT/UTF8":
                bArrM37610s = m37610s(j3, "%02d:%02d:%02d,%03d", 1000L);
                i3 = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrM37610s, 0, bArr, i3, bArrM37610s.length);
    }

    /* JADX INFO: renamed from: I */
    private int m37595I(ExtractorInput extractorInput, Track track, int i3, boolean z2) throws ParserException {
        int i4;
        if ("S_TEXT/UTF8".equals(track.f44504b)) {
            m37596J(extractorInput, f44416d0, i3);
            return m37609q();
        }
        if ("S_TEXT/ASS".equals(track.f44504b)) {
            m37596J(extractorInput, f44418f0, i3);
            return m37609q();
        }
        if ("S_TEXT/WEBVTT".equals(track.f44504b)) {
            m37596J(extractorInput, f44419g0, i3);
            return m37609q();
        }
        TrackOutput trackOutput = track.f44501Y;
        if (!this.f44443V) {
            if (track.f44510h) {
                this.f44436O &= -1073741825;
                if (!this.f44444W) {
                    extractorInput.readFully(this.f44456g.m32857e(), 0, 1);
                    this.f44440S++;
                    if ((this.f44456g.m32857e()[0] & 128) == 128) {
                        throw ParserException.m32133a("Extension bit is set in signal byte", null);
                    }
                    this.f44447Z = this.f44456g.m32857e()[0];
                    this.f44444W = true;
                }
                byte b3 = this.f44447Z;
                if ((b3 & 1) == 1) {
                    boolean z3 = (b3 & 2) == 2;
                    this.f44436O |= 1073741824;
                    if (!this.f44449a0) {
                        extractorInput.readFully(this.f44461l.m32857e(), 0, 8);
                        this.f44440S += 8;
                        this.f44449a0 = true;
                        this.f44456g.m32857e()[0] = (byte) ((z3 ? 128 : 0) | 8);
                        this.f44456g.m32852U(0);
                        trackOutput.mo35220a(this.f44456g, 1, 1);
                        this.f44441T++;
                        this.f44461l.m32852U(0);
                        trackOutput.mo35220a(this.f44461l, 8, 1);
                        this.f44441T += 8;
                    }
                    if (z3) {
                        if (!this.f44445X) {
                            extractorInput.readFully(this.f44456g.m32857e(), 0, 1);
                            this.f44440S++;
                            this.f44456g.m32852U(0);
                            this.f44446Y = this.f44456g.m32839H();
                            this.f44445X = true;
                        }
                        int i5 = this.f44446Y * 4;
                        this.f44456g.m32848Q(i5);
                        extractorInput.readFully(this.f44456g.m32857e(), 0, i5);
                        this.f44440S += i5;
                        short s2 = (short) ((this.f44446Y / 2) + 1);
                        int i6 = (s2 * 6) + 2;
                        ByteBuffer byteBuffer = this.f44464o;
                        if (byteBuffer == null || byteBuffer.capacity() < i6) {
                            this.f44464o = ByteBuffer.allocate(i6);
                        }
                        this.f44464o.position(0);
                        this.f44464o.putShort(s2);
                        int i7 = 0;
                        int i8 = 0;
                        while (true) {
                            i4 = this.f44446Y;
                            if (i7 >= i4) {
                                break;
                            }
                            int iM32843L = this.f44456g.m32843L();
                            if (i7 % 2 == 0) {
                                this.f44464o.putShort((short) (iM32843L - i8));
                            } else {
                                this.f44464o.putInt(iM32843L - i8);
                            }
                            i7++;
                            i8 = iM32843L;
                        }
                        int i9 = (i3 - this.f44440S) - i8;
                        if (i4 % 2 == 1) {
                            this.f44464o.putInt(i9);
                        } else {
                            this.f44464o.putShort((short) i9);
                            this.f44464o.putInt(0);
                        }
                        this.f44462m.m32850S(this.f44464o.array(), i6);
                        trackOutput.mo35220a(this.f44462m, i6, 1);
                        this.f44441T += i6;
                    }
                }
            } else {
                byte[] bArr = track.f44511i;
                if (bArr != null) {
                    this.f44459j.m32850S(bArr, bArr.length);
                }
            }
            if (track.m37634o(z2)) {
                this.f44436O |= DriveFile.MODE_READ_ONLY;
                this.f44463n.m32848Q(0);
                int iM32859g = (this.f44459j.m32859g() + i3) - this.f44440S;
                this.f44456g.m32848Q(4);
                this.f44456g.m32857e()[0] = (byte) ((iM32859g >> 24) & 255);
                this.f44456g.m32857e()[1] = (byte) ((iM32859g >> 16) & 255);
                this.f44456g.m32857e()[2] = (byte) ((iM32859g >> 8) & 255);
                this.f44456g.m32857e()[3] = (byte) (iM32859g & 255);
                trackOutput.mo35220a(this.f44456g, 4, 2);
                this.f44441T += 4;
            }
            this.f44443V = true;
        }
        int iM32859g2 = i3 + this.f44459j.m32859g();
        if (!"V_MPEG4/ISO/AVC".equals(track.f44504b) && !"V_MPEGH/ISO/HEVC".equals(track.f44504b)) {
            if (track.f44497U != null) {
                Assertions.m32646g(this.f44459j.m32859g() == 0);
                track.f44497U.m37327d(extractorInput);
            }
            while (true) {
                int i10 = this.f44440S;
                if (i10 >= iM32859g2) {
                    break;
                }
                int iM37597K = m37597K(extractorInput, trackOutput, iM32859g2 - i10);
                this.f44440S += iM37597K;
                this.f44441T += iM37597K;
            }
        } else {
            byte[] bArrM32857e = this.f44455f.m32857e();
            bArrM32857e[0] = 0;
            bArrM32857e[1] = 0;
            bArrM32857e[2] = 0;
            int i11 = track.f44502Z;
            int i12 = 4 - i11;
            while (this.f44440S < iM32859g2) {
                int i13 = this.f44442U;
                if (i13 == 0) {
                    m37598L(extractorInput, bArrM32857e, i12, i11);
                    this.f44440S += i11;
                    this.f44455f.m32852U(0);
                    this.f44442U = this.f44455f.m32843L();
                    this.f44454e.m32852U(0);
                    trackOutput.mo35221b(this.f44454e, 4);
                    this.f44441T += 4;
                } else {
                    int iM37597K2 = m37597K(extractorInput, trackOutput, i13);
                    this.f44440S += iM37597K2;
                    this.f44441T += iM37597K2;
                    this.f44442U -= iM37597K2;
                }
            }
        }
        if ("A_VORBIS".equals(track.f44504b)) {
            this.f44457h.m32852U(0);
            trackOutput.mo35221b(this.f44457h, 4);
            this.f44441T += 4;
        }
        return m37609q();
    }

    /* JADX INFO: renamed from: J */
    private void m37596J(ExtractorInput extractorInput, byte[] bArr, int i3) {
        int length = bArr.length + i3;
        if (this.f44460k.m32855b() < length) {
            this.f44460k.m32849R(Arrays.copyOf(bArr, length + i3));
        } else {
            System.arraycopy(bArr, 0, this.f44460k.m32857e(), 0, bArr.length);
        }
        extractorInput.readFully(this.f44460k.m32857e(), bArr.length, i3);
        this.f44460k.m32852U(0);
        this.f44460k.m32851T(length);
    }

    /* JADX INFO: renamed from: K */
    private int m37597K(ExtractorInput extractorInput, TrackOutput trackOutput, int i3) {
        int iM32854a = this.f44459j.m32854a();
        if (iM32854a <= 0) {
            return trackOutput.mo35224e(extractorInput, i3, false);
        }
        int iMin = Math.min(i3, iM32854a);
        trackOutput.mo35221b(this.f44459j, iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: L */
    private void m37598L(ExtractorInput extractorInput, byte[] bArr, int i3, int i4) {
        int iMin = Math.min(i4, this.f44459j.m32854a());
        extractorInput.readFully(bArr, i3 + iMin, i4 - iMin);
        if (iMin > 0) {
            this.f44459j.m32863l(bArr, i3, iMin);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m37603i(int i3) throws ParserException {
        if (this.f44424C == null || this.f44425D == null) {
            throw ParserException.m32133a("Element " + i3 + " must be in a Cues", null);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m37604j(int i3) throws ParserException {
        if (this.f44470u != null) {
            return;
        }
        throw ParserException.m32133a("Element " + i3 + " must be in a TrackEntry", null);
    }

    /* JADX INFO: renamed from: k */
    private void m37605k() {
        Assertions.m32648i(this.f44451b0);
    }

    /* JADX INFO: renamed from: m */
    private SeekMap m37606m(LongArray longArray, LongArray longArray2) {
        int i3;
        if (this.f44466q == -1 || this.f44469t == C16907C.TIME_UNSET || longArray == null || longArray.m32775c() == 0 || longArray2 == null || longArray2.m32775c() != longArray.m32775c()) {
            return new SeekMap.Unseekable(this.f44469t);
        }
        int iM32775c = longArray.m32775c();
        int[] iArrCopyOf = new int[iM32775c];
        long[] jArrCopyOf = new long[iM32775c];
        long[] jArrCopyOf2 = new long[iM32775c];
        long[] jArrCopyOf3 = new long[iM32775c];
        int i4 = 0;
        for (int i5 = 0; i5 < iM32775c; i5++) {
            jArrCopyOf3[i5] = longArray.m32774b(i5);
            jArrCopyOf[i5] = this.f44466q + longArray2.m32774b(i5);
        }
        while (true) {
            i3 = iM32775c - 1;
            if (i4 >= i3) {
                break;
            }
            int i6 = i4 + 1;
            iArrCopyOf[i4] = (int) (jArrCopyOf[i6] - jArrCopyOf[i4]);
            jArrCopyOf2[i4] = jArrCopyOf3[i6] - jArrCopyOf3[i4];
            i4 = i6;
        }
        iArrCopyOf[i3] = (int) ((this.f44466q + this.f44465p) - jArrCopyOf[i3]);
        long j3 = this.f44469t - jArrCopyOf3[i3];
        jArrCopyOf2[i3] = j3;
        if (j3 <= 0) {
            Log.m32767i("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j3);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i3);
        }
        return new ChunkIndex(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    /* JADX INFO: renamed from: n */
    private void m37607n(Track track, long j3, int i3, int i4, int i5) {
        TrueHdSampleRechunker trueHdSampleRechunker = track.f44497U;
        if (trueHdSampleRechunker != null) {
            trueHdSampleRechunker.m37326c(track.f44501Y, j3, i3, i4, i5, track.f44512j);
        } else {
            if ("S_TEXT/UTF8".equals(track.f44504b) || "S_TEXT/ASS".equals(track.f44504b) || "S_TEXT/WEBVTT".equals(track.f44504b)) {
                if (this.f44432K > 1) {
                    Log.m32767i("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j4 = this.f44430I;
                    if (j4 == C16907C.TIME_UNSET) {
                        Log.m32767i("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        m37594F(track.f44504b, j4, this.f44460k.m32857e());
                        for (int iM32858f = this.f44460k.m32858f(); iM32858f < this.f44460k.m32859g(); iM32858f++) {
                            if (this.f44460k.m32857e()[iM32858f] == 0) {
                                this.f44460k.m32851T(iM32858f);
                                break;
                            }
                        }
                        TrackOutput trackOutput = track.f44501Y;
                        ParsableByteArray parsableByteArray = this.f44460k;
                        trackOutput.mo35221b(parsableByteArray, parsableByteArray.m32859g());
                        i4 += this.f44460k.m32859g();
                    }
                }
            }
            if ((268435456 & i3) != 0) {
                if (this.f44432K > 1) {
                    this.f44463n.m32848Q(0);
                } else {
                    int iM32859g = this.f44463n.m32859g();
                    track.f44501Y.mo35220a(this.f44463n, iM32859g, 2);
                    i4 += iM32859g;
                }
            }
            track.f44501Y.mo35225f(j3, i3, i4, i5, track.f44512j);
        }
        this.f44427F = true;
    }

    /* JADX INFO: renamed from: p */
    private static int[] m37608p(int[] iArr, int i3) {
        if (iArr == null) {
            return new int[i3];
        }
        return iArr.length >= i3 ? iArr : new int[Math.max(iArr.length * 2, i3)];
    }

    /* JADX INFO: renamed from: q */
    private int m37609q() {
        int i3 = this.f44441T;
        m37592D();
        return i3;
    }

    /* JADX INFO: renamed from: s */
    private static byte[] m37610s(long j3, String str, long j4) {
        Assertions.m32640a(j3 != C16907C.TIME_UNSET);
        int i3 = (int) (j3 / 3600000000L);
        long j5 = j3 - (((long) i3) * 3600000000L);
        int i4 = (int) (j5 / 60000000);
        long j6 = j5 - (((long) i4) * 60000000);
        int i5 = (int) (j6 / 1000000);
        return Util.m33018o0(String.format(Locale.US, str, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf((int) ((j6 - (((long) i5) * 1000000)) / j4))));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: y */
    private static boolean m37611y(String str) {
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case -2095576542:
                if (str.equals("V_MPEG4/ISO/AP")) {
                    b3 = 0;
                }
                break;
            case -2095575984:
                if (str.equals("V_MPEG4/ISO/SP")) {
                    b3 = 1;
                }
                break;
            case -1985379776:
                if (str.equals("A_MS/ACM")) {
                    b3 = 2;
                }
                break;
            case -1784763192:
                if (str.equals("A_TRUEHD")) {
                    b3 = 3;
                }
                break;
            case -1730367663:
                if (str.equals("A_VORBIS")) {
                    b3 = 4;
                }
                break;
            case -1482641358:
                if (str.equals("A_MPEG/L2")) {
                    b3 = 5;
                }
                break;
            case -1482641357:
                if (str.equals("A_MPEG/L3")) {
                    b3 = 6;
                }
                break;
            case -1373388978:
                if (str.equals("V_MS/VFW/FOURCC")) {
                    b3 = 7;
                }
                break;
            case -933872740:
                if (str.equals("S_DVBSUB")) {
                    b3 = 8;
                }
                break;
            case -538363189:
                if (str.equals("V_MPEG4/ISO/ASP")) {
                    b3 = 9;
                }
                break;
            case -538363109:
                if (str.equals("V_MPEG4/ISO/AVC")) {
                    b3 = 10;
                }
                break;
            case -425012669:
                if (str.equals("S_VOBSUB")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case -356037306:
                if (str.equals("A_DTS/LOSSLESS")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 62923557:
                if (str.equals("A_AAC")) {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 62923603:
                if (str.equals("A_AC3")) {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 62927045:
                if (str.equals("A_DTS")) {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 82318131:
                if (str.equals("V_AV1")) {
                    b3 = Ascii.DLE;
                }
                break;
            case 82338133:
                if (str.equals("V_VP8")) {
                    b3 = 17;
                }
                break;
            case 82338134:
                if (str.equals("V_VP9")) {
                    b3 = Ascii.DC2;
                }
                break;
            case 99146302:
                if (str.equals("S_HDMV/PGS")) {
                    b3 = 19;
                }
                break;
            case 444813526:
                if (str.equals("V_THEORA")) {
                    b3 = Ascii.DC4;
                }
                break;
            case 542569478:
                if (str.equals("A_DTS/EXPRESS")) {
                    b3 = Ascii.NAK;
                }
                break;
            case 635596514:
                if (str.equals("A_PCM/FLOAT/IEEE")) {
                    b3 = Ascii.SYN;
                }
                break;
            case 725948237:
                if (str.equals("A_PCM/INT/BIG")) {
                    b3 = Ascii.ETB;
                }
                break;
            case 725957860:
                if (str.equals("A_PCM/INT/LIT")) {
                    b3 = Ascii.CAN;
                }
                break;
            case 738597099:
                if (str.equals("S_TEXT/ASS")) {
                    b3 = Ascii.f52481EM;
                }
                break;
            case 855502857:
                if (str.equals("V_MPEGH/ISO/HEVC")) {
                    b3 = Ascii.SUB;
                }
                break;
            case 1045209816:
                if (str.equals("S_TEXT/WEBVTT")) {
                    b3 = Ascii.ESC;
                }
                break;
            case 1422270023:
                if (str.equals("S_TEXT/UTF8")) {
                    b3 = Ascii.f52483FS;
                }
                break;
            case 1809237540:
                if (str.equals("V_MPEG2")) {
                    b3 = Ascii.f52484GS;
                }
                break;
            case 1950749482:
                if (str.equals("A_EAC3")) {
                    b3 = Ascii.f52488RS;
                }
                break;
            case 1950789798:
                if (str.equals("A_FLAC")) {
                    b3 = Ascii.f52492US;
                }
                break;
            case 1951062397:
                if (str.equals("A_OPUS")) {
                    b3 = 32;
                }
                break;
        }
        switch (b3) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: G */
    protected void m37612G(int i3, long j3, long j4) throws ParserException {
        m37605k();
        if (i3 == 160) {
            this.f44438Q = false;
            this.f44439R = 0L;
            return;
        }
        if (i3 == 174) {
            this.f44470u = new Track();
            return;
        }
        if (i3 == 187) {
            this.f44426E = false;
            return;
        }
        if (i3 == 19899) {
            this.f44472w = -1;
            this.f44473x = -1L;
            return;
        }
        if (i3 == 20533) {
            m37617t(i3).f44510h = true;
            return;
        }
        if (i3 == 21968) {
            m37617t(i3).f44527y = true;
            return;
        }
        if (i3 == 408125543) {
            long j5 = this.f44466q;
            if (j5 != -1 && j5 != j3) {
                throw ParserException.m32133a("Multiple Segment elements not supported", null);
            }
            this.f44466q = j3;
            this.f44465p = j4;
            return;
        }
        if (i3 == 475249515) {
            this.f44424C = new LongArray();
            this.f44425D = new LongArray();
        } else if (i3 == 524531317 && !this.f44471v) {
            if (this.f44453d && this.f44475z != -1) {
                this.f44474y = true;
            } else {
                this.f44451b0.mo35208c(new SeekMap.Unseekable(this.f44469t));
                this.f44471v = true;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    protected void m37613H(int i3, String str) throws ParserException {
        if (i3 == 134) {
            m37617t(i3).f44504b = str;
            return;
        }
        if (i3 != 17026) {
            if (i3 == 21358) {
                m37617t(i3).f44503a = str;
                return;
            } else {
                if (i3 != 2274716) {
                    return;
                }
                m37617t(i3).f44500X = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw ParserException.m32133a("DocType " + str + " not supported", null);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public final int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) {
        this.f44427F = false;
        boolean zMo37584a = true;
        while (zMo37584a && !this.f44427F) {
            zMo37584a = this.f44448a.mo37584a(extractorInput);
            if (zMo37584a && m37590B(positionHolder, extractorInput.getPosition())) {
                return 1;
            }
        }
        if (zMo37584a) {
            return 0;
        }
        for (int i3 = 0; i3 < this.f44452c.size(); i3++) {
            Track track = (Track) this.f44452c.valueAt(i3);
            track.m37628f();
            track.m37636j();
        }
        return -1;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public final boolean mo35244d(ExtractorInput extractorInput) {
        return new Sniffer().m37639b(extractorInput);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public final void mo35245e(ExtractorOutput extractorOutput) {
        this.f44451b0 = extractorOutput;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x0282  */
    /* JADX INFO: renamed from: l */
    protected void m37614l(int i3, int i4, ExtractorInput extractorInput) throws ParserException {
        Track track;
        Track track2;
        Track track3;
        long j3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = 0;
        int i10 = 1;
        if (i3 != 161 && i3 != 163) {
            if (i3 == 165) {
                if (this.f44428G != 2) {
                    return;
                }
                m37620w((Track) this.f44452c.get(this.f44434M), this.f44437P, extractorInput, i4);
                return;
            }
            if (i3 == 16877) {
                m37619v(m37617t(i3), extractorInput, i4);
                return;
            }
            if (i3 == 16981) {
                m37604j(i3);
                byte[] bArr = new byte[i4];
                this.f44470u.f44511i = bArr;
                extractorInput.readFully(bArr, 0, i4);
                return;
            }
            if (i3 == 18402) {
                byte[] bArr2 = new byte[i4];
                extractorInput.readFully(bArr2, 0, i4);
                m37617t(i3).f44512j = new TrackOutput.CryptoData(1, bArr2, 0, 0);
                return;
            }
            if (i3 == 21419) {
                Arrays.fill(this.f44458i.m32857e(), (byte) 0);
                extractorInput.readFully(this.f44458i.m32857e(), 4 - i4, i4);
                this.f44458i.m32852U(0);
                this.f44472w = (int) this.f44458i.m32841J();
                return;
            }
            if (i3 == 25506) {
                m37604j(i3);
                byte[] bArr3 = new byte[i4];
                this.f44470u.f44513k = bArr3;
                extractorInput.readFully(bArr3, 0, i4);
                return;
            }
            if (i3 != 30322) {
                throw ParserException.m32133a("Unexpected id: " + i3, null);
            }
            m37604j(i3);
            byte[] bArr4 = new byte[i4];
            this.f44470u.f44525w = bArr4;
            extractorInput.readFully(bArr4, 0, i4);
            return;
        }
        if (this.f44428G == 0) {
            this.f44434M = (int) this.f44450b.m37643d(extractorInput, false, true, 8);
            this.f44435N = this.f44450b.m37642b();
            this.f44430I = C16907C.TIME_UNSET;
            this.f44428G = 1;
            this.f44456g.m32848Q(0);
        }
        Track track4 = (Track) this.f44452c.get(this.f44434M);
        if (track4 == null) {
            extractorInput.skipFully(i4 - this.f44435N);
            this.f44428G = 0;
            return;
        }
        track4.m37628f();
        if (this.f44428G == 1) {
            m37591C(extractorInput, 3);
            int i11 = (this.f44456g.m32857e()[2] & 6) >> 1;
            byte b3 = 255;
            if (i11 == 0) {
                this.f44432K = 1;
                int[] iArrM37608p = m37608p(this.f44433L, 1);
                this.f44433L = iArrM37608p;
                iArrM37608p[0] = (i4 - this.f44435N) - 3;
            } else {
                int i12 = 4;
                m37591C(extractorInput, 4);
                int i13 = (this.f44456g.m32857e()[3] & 255) + 1;
                this.f44432K = i13;
                int[] iArrM37608p2 = m37608p(this.f44433L, i13);
                this.f44433L = iArrM37608p2;
                if (i11 == 2) {
                    int i14 = (i4 - this.f44435N) - 4;
                    int i15 = this.f44432K;
                    Arrays.fill(iArrM37608p2, 0, i15, i14 / i15);
                } else {
                    if (i11 == 1) {
                        int i16 = 0;
                        int i17 = 0;
                        while (true) {
                            i5 = this.f44432K;
                            if (i16 >= i5 - 1) {
                                break;
                            }
                            this.f44433L[i16] = 0;
                            while (true) {
                                i6 = i12 + 1;
                                m37591C(extractorInput, i6);
                                int i18 = this.f44456g.m32857e()[i12] & 255;
                                int[] iArr = this.f44433L;
                                i7 = iArr[i16] + i18;
                                iArr[i16] = i7;
                                if (i18 != 255) {
                                    break;
                                } else {
                                    i12 = i6;
                                }
                            }
                            i17 += i7;
                            i16++;
                            i12 = i6;
                        }
                        this.f44433L[i5 - 1] = ((i4 - this.f44435N) - i12) - i17;
                    } else {
                        if (i11 != 3) {
                            throw ParserException.m32133a("Unexpected lacing value: " + i11, null);
                        }
                        int i19 = 0;
                        int i20 = 0;
                        while (true) {
                            int i21 = this.f44432K;
                            if (i19 >= i21 - 1) {
                                track2 = track4;
                                this.f44433L[i21 - 1] = ((i4 - this.f44435N) - i12) - i20;
                                break;
                            }
                            this.f44433L[i19] = i9;
                            int i22 = i12 + 1;
                            m37591C(extractorInput, i22);
                            if (this.f44456g.m32857e()[i12] == 0) {
                                throw ParserException.m32133a("No valid varint length mask found", null);
                            }
                            int i23 = 0;
                            while (true) {
                                if (i23 >= 8) {
                                    track3 = track4;
                                    j3 = 0;
                                    break;
                                }
                                int i24 = i10 << (7 - i23);
                                if ((this.f44456g.m32857e()[i12] & i24) != 0) {
                                    i22 += i23;
                                    m37591C(extractorInput, i22);
                                    track3 = track4;
                                    j3 = (~i24) & this.f44456g.m32857e()[i12] & b3;
                                    int i25 = i12 + 1;
                                    while (i25 < i22) {
                                        j3 = (j3 << 8) | ((long) (this.f44456g.m32857e()[i25] & b3));
                                        i25++;
                                        b3 = 255;
                                    }
                                    if (i19 <= 0) {
                                        break;
                                    }
                                    j3 -= (1 << ((i23 * 7) + 6)) - 1;
                                    break;
                                }
                                i23++;
                                i10 = 1;
                                b3 = 255;
                            }
                            i12 = i22;
                            if (j3 < -2147483648L || j3 > 2147483647L) {
                                throw ParserException.m32133a("EBML lacing sample size out of range.", null);
                            }
                            int i26 = (int) j3;
                            int[] iArr2 = this.f44433L;
                            if (i19 != 0) {
                                i26 += iArr2[i19 - 1];
                            }
                            iArr2[i19] = i26;
                            i20 += i26;
                            i19++;
                            track4 = track3;
                            i9 = 0;
                            i10 = 1;
                            b3 = 255;
                        }
                    }
                    this.f44429H = this.f44423B + m37593E((this.f44456g.m32857e()[0] << 8) | (this.f44456g.m32857e()[1] & 255));
                    track = track2;
                    if (track.f44506d != 2 || (i3 == 163 && (this.f44456g.m32857e()[2] & 128) == 128)) {
                        i8 = 1;
                    } else {
                        i8 = 0;
                    }
                    this.f44436O = i8;
                    this.f44428G = 2;
                    this.f44431J = 0;
                }
            }
            track2 = track4;
            this.f44429H = this.f44423B + m37593E((this.f44456g.m32857e()[0] << 8) | (this.f44456g.m32857e()[1] & 255));
            track = track2;
            if (track.f44506d != 2) {
                i8 = 1;
            } else {
                i8 = 1;
            }
            this.f44436O = i8;
            this.f44428G = 2;
            this.f44431J = 0;
        } else {
            track = track4;
        }
        if (i3 == 163) {
            while (true) {
                int i27 = this.f44431J;
                if (i27 >= this.f44432K) {
                    this.f44428G = 0;
                    return;
                }
                m37607n(track, ((long) ((this.f44431J * track.f44507e) / 1000)) + this.f44429H, this.f44436O, m37595I(extractorInput, track, this.f44433L[i27], false), 0);
                this.f44431J++;
            }
        } else {
            while (true) {
                int i28 = this.f44431J;
                if (i28 >= this.f44432K) {
                    return;
                }
                int[] iArr3 = this.f44433L;
                iArr3[i28] = m37595I(extractorInput, track, iArr3[i28], true);
                this.f44431J++;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    protected void m37615o(int i3) throws ParserException {
        m37605k();
        if (i3 == 160) {
            if (this.f44428G != 2) {
                return;
            }
            Track track = (Track) this.f44452c.get(this.f44434M);
            track.m37628f();
            if (this.f44439R > 0 && "A_OPUS".equals(track.f44504b)) {
                this.f44463n.m32849R(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f44439R).array());
            }
            int i4 = 0;
            for (int i5 = 0; i5 < this.f44432K; i5++) {
                i4 += this.f44433L[i5];
            }
            int i6 = 0;
            while (i6 < this.f44432K) {
                long j3 = this.f44429H + ((long) ((track.f44507e * i6) / 1000));
                int i7 = this.f44436O;
                if (i6 == 0 && !this.f44438Q) {
                    i7 |= 1;
                }
                int i8 = this.f44433L[i6];
                int i9 = i4 - i8;
                m37607n(track, j3, i7, i8, i9);
                i6++;
                i4 = i9;
            }
            this.f44428G = 0;
            return;
        }
        if (i3 == 174) {
            Track track2 = (Track) Assertions.m32648i(this.f44470u);
            String str = track2.f44504b;
            if (str == null) {
                throw ParserException.m32133a("CodecId is missing in TrackEntry element", null);
            }
            if (m37611y(str)) {
                track2.m37635i(this.f44451b0, track2.f44505c);
                this.f44452c.put(track2.f44505c, track2);
            }
            this.f44470u = null;
            return;
        }
        if (i3 == 19899) {
            int i10 = this.f44472w;
            if (i10 != -1) {
                long j4 = this.f44473x;
                if (j4 != -1) {
                    if (i10 == 475249515) {
                        this.f44475z = j4;
                        return;
                    }
                    return;
                }
            }
            throw ParserException.m32133a("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i3 == 25152) {
            m37604j(i3);
            Track track3 = this.f44470u;
            if (track3.f44510h) {
                if (track3.f44512j == null) {
                    throw ParserException.m32133a("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                track3.f44514l = new DrmInitData(new DrmInitData.SchemeData(C2433C.f38837a, "video/webm", this.f44470u.f44512j.f44102b));
                return;
            }
            return;
        }
        if (i3 == 28032) {
            m37604j(i3);
            Track track4 = this.f44470u;
            if (track4.f44510h && track4.f44511i != null) {
                throw ParserException.m32133a("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i3 == 357149030) {
            if (this.f44467r == C16907C.TIME_UNSET) {
                this.f44467r = 1000000L;
            }
            long j5 = this.f44468s;
            if (j5 != C16907C.TIME_UNSET) {
                this.f44469t = m37593E(j5);
                return;
            }
            return;
        }
        if (i3 == 374648427) {
            if (this.f44452c.size() == 0) {
                throw ParserException.m32133a("No valid tracks were found", null);
            }
            this.f44451b0.endTracks();
        } else {
            if (i3 != 475249515) {
                return;
            }
            if (!this.f44471v) {
                this.f44451b0.mo35208c(m37606m(this.f44424C, this.f44425D));
                this.f44471v = true;
            }
            this.f44424C = null;
            this.f44425D = null;
        }
    }

    /* JADX INFO: renamed from: r */
    protected void m37616r(int i3, double d3) {
        if (i3 == 181) {
            m37617t(i3).f44494R = (int) d3;
        }
        if (i3 == 17545) {
            this.f44468s = (long) d3;
            return;
        }
        switch (i3) {
            case 21969:
                m37617t(i3).f44481E = (float) d3;
                break;
            case 21970:
                m37617t(i3).f44482F = (float) d3;
                break;
            case 21971:
                m37617t(i3).f44483G = (float) d3;
                break;
            case 21972:
                m37617t(i3).f44484H = (float) d3;
                break;
            case 21973:
                m37617t(i3).f44485I = (float) d3;
                break;
            case 21974:
                m37617t(i3).f44486J = (float) d3;
                break;
            case 21975:
                m37617t(i3).f44487K = (float) d3;
                break;
            case 21976:
                m37617t(i3).f44488L = (float) d3;
                break;
            case 21977:
                m37617t(i3).f44489M = (float) d3;
                break;
            case 21978:
                m37617t(i3).f44490N = (float) d3;
                break;
            default:
                switch (i3) {
                    case 30323:
                        m37617t(i3).f44522t = (float) d3;
                        break;
                    case 30324:
                        m37617t(i3).f44523u = (float) d3;
                        break;
                    case 30325:
                        m37617t(i3).f44524v = (float) d3;
                        break;
                }
                break;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f44423B = C16907C.TIME_UNSET;
        this.f44428G = 0;
        this.f44448a.reset();
        this.f44450b.m37644e();
        m37592D();
        for (int i3 = 0; i3 < this.f44452c.size(); i3++) {
            ((Track) this.f44452c.valueAt(i3)).m37637n();
        }
    }

    /* JADX INFO: renamed from: t */
    protected Track m37617t(int i3) throws ParserException {
        m37604j(i3);
        return this.f44470u;
    }

    /* JADX INFO: renamed from: u */
    protected int m37618u(int i3) {
        switch (i3) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 238:
            case 241:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21938:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30114:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 165:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: v */
    protected void m37619v(Track track, ExtractorInput extractorInput, int i3) {
        if (track.f44509g != 1685485123 && track.f44509g != 1685480259) {
            extractorInput.skipFully(i3);
            return;
        }
        byte[] bArr = new byte[i3];
        track.f44491O = bArr;
        extractorInput.readFully(bArr, 0, i3);
    }

    /* JADX INFO: renamed from: w */
    protected void m37620w(Track track, int i3, ExtractorInput extractorInput, int i4) {
        if (i3 != 4 || !"V_VP9".equals(track.f44504b)) {
            extractorInput.skipFully(i4);
        } else {
            this.f44463n.m32848Q(i4);
            extractorInput.readFully(this.f44463n.m32857e(), 0, i4);
        }
    }

    /* JADX INFO: renamed from: x */
    protected void m37621x(int i3, long j3) throws ParserException {
        if (i3 == 20529) {
            if (j3 == 0) {
                return;
            }
            throw ParserException.m32133a("ContentEncodingOrder " + j3 + " not supported", null);
        }
        if (i3 == 20530) {
            if (j3 == 1) {
                return;
            }
            throw ParserException.m32133a("ContentEncodingScope " + j3 + " not supported", null);
        }
        switch (i3) {
            case 131:
                m37617t(i3).f44506d = (int) j3;
                return;
            case 136:
                m37617t(i3).f44499W = j3 == 1;
                return;
            case 155:
                this.f44430I = m37593E(j3);
                return;
            case 159:
                m37617t(i3).f44492P = (int) j3;
                return;
            case 176:
                m37617t(i3).f44515m = (int) j3;
                return;
            case 179:
                m37603i(i3);
                this.f44424C.m32773a(m37593E(j3));
                return;
            case 186:
                m37617t(i3).f44516n = (int) j3;
                return;
            case 215:
                m37617t(i3).f44505c = (int) j3;
                return;
            case 231:
                this.f44423B = m37593E(j3);
                return;
            case 238:
                this.f44437P = (int) j3;
                return;
            case 241:
                if (this.f44426E) {
                    return;
                }
                m37603i(i3);
                this.f44425D.m32773a(j3);
                this.f44426E = true;
                return;
            case 251:
                this.f44438Q = true;
                return;
            case 16871:
                m37617t(i3).f44509g = (int) j3;
                return;
            case 16980:
                if (j3 == 3) {
                    return;
                }
                throw ParserException.m32133a("ContentCompAlgo " + j3 + " not supported", null);
            case 17029:
                if (j3 < 1 || j3 > 2) {
                    throw ParserException.m32133a("DocTypeReadVersion " + j3 + " not supported", null);
                }
                return;
            case 17143:
                if (j3 == 1) {
                    return;
                }
                throw ParserException.m32133a("EBMLReadVersion " + j3 + " not supported", null);
            case 18401:
                if (j3 == 5) {
                    return;
                }
                throw ParserException.m32133a("ContentEncAlgo " + j3 + " not supported", null);
            case 18408:
                if (j3 == 1) {
                    return;
                }
                throw ParserException.m32133a("AESSettingsCipherMode " + j3 + " not supported", null);
            case 21420:
                this.f44473x = j3 + this.f44466q;
                return;
            case 21432:
                int i4 = (int) j3;
                m37604j(i3);
                if (i4 == 0) {
                    this.f44470u.f44526x = 0;
                    return;
                }
                if (i4 == 1) {
                    this.f44470u.f44526x = 2;
                    return;
                } else if (i4 == 3) {
                    this.f44470u.f44526x = 1;
                    return;
                } else {
                    if (i4 != 15) {
                        return;
                    }
                    this.f44470u.f44526x = 3;
                    return;
                }
            case 21680:
                m37617t(i3).f44518p = (int) j3;
                return;
            case 21682:
                m37617t(i3).f44520r = (int) j3;
                return;
            case 21690:
                m37617t(i3).f44519q = (int) j3;
                return;
            case 21930:
                m37617t(i3).f44498V = j3 == 1;
                return;
            case 21938:
                m37604j(i3);
                Track track = this.f44470u;
                track.f44527y = true;
                track.f44517o = (int) j3;
                return;
            case 21998:
                m37617t(i3).f44508f = (int) j3;
                return;
            case 22186:
                m37617t(i3).f44495S = j3;
                return;
            case 22203:
                m37617t(i3).f44496T = j3;
                return;
            case 25188:
                m37617t(i3).f44493Q = (int) j3;
                return;
            case 30114:
                this.f44439R = j3;
                return;
            case 30321:
                m37604j(i3);
                int i5 = (int) j3;
                if (i5 == 0) {
                    this.f44470u.f44521s = 0;
                    return;
                }
                if (i5 == 1) {
                    this.f44470u.f44521s = 1;
                    return;
                } else if (i5 == 2) {
                    this.f44470u.f44521s = 2;
                    return;
                } else {
                    if (i5 != 3) {
                        return;
                    }
                    this.f44470u.f44521s = 3;
                    return;
                }
            case 2352003:
                m37617t(i3).f44507e = (int) j3;
                return;
            case 2807729:
                this.f44467r = j3;
                return;
            default:
                switch (i3) {
                    case 21945:
                        m37604j(i3);
                        int i6 = (int) j3;
                        if (i6 == 1) {
                            this.f44470u.f44478B = 2;
                            return;
                        } else {
                            if (i6 != 2) {
                                return;
                            }
                            this.f44470u.f44478B = 1;
                            return;
                        }
                    case 21946:
                        m37604j(i3);
                        int iM31789l = ColorInfo.m31789l((int) j3);
                        if (iM31789l != -1) {
                            this.f44470u.f44477A = iM31789l;
                            return;
                        }
                        return;
                    case 21947:
                        m37604j(i3);
                        this.f44470u.f44527y = true;
                        int iM31788k = ColorInfo.m31788k((int) j3);
                        if (iM31788k != -1) {
                            this.f44470u.f44528z = iM31788k;
                            return;
                        }
                        return;
                    case 21948:
                        m37617t(i3).f44479C = (int) j3;
                        return;
                    case 21949:
                        m37617t(i3).f44480D = (int) j3;
                        return;
                    default:
                        return;
                }
        }
    }

    /* JADX INFO: renamed from: z */
    protected boolean m37622z(int i3) {
        return i3 == 357149030 || i3 == 524531317 || i3 == 475249515 || i3 == 374648427;
    }
}
