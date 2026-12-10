package com.google.android.exoplayer2.extractor.mkv;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.C9702C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC9870e;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.TrueHdSampleRechunker;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.exoplayer2.video.DolbyVisionConfig;
import com.google.android.exoplayer2.video.HevcConfig;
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
@Deprecated
public class MatroskaExtractor implements Extractor {

    /* JADX INFO: renamed from: c0 */
    public static final ExtractorsFactory f75504c0 = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.mkv.a
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
            return AbstractC9870e.m69457a(this, uri, map);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return MatroskaExtractor.m69546z();
        }
    };

    /* JADX INFO: renamed from: d0 */
    private static final byte[] f75505d0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: e0 */
    private static final byte[] f75506e0 = Util.m74034i0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: f0 */
    private static final byte[] f75507f0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: g0 */
    private static final byte[] f75508g0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    /* JADX INFO: renamed from: h0 */
    private static final UUID f75509h0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: i0 */
    private static final Map f75510i0;

    /* JADX INFO: renamed from: A */
    private long f75511A;

    /* JADX INFO: renamed from: B */
    private long f75512B;

    /* JADX INFO: renamed from: C */
    private LongArray f75513C;

    /* JADX INFO: renamed from: D */
    private LongArray f75514D;

    /* JADX INFO: renamed from: E */
    private boolean f75515E;

    /* JADX INFO: renamed from: F */
    private boolean f75516F;

    /* JADX INFO: renamed from: G */
    private int f75517G;

    /* JADX INFO: renamed from: H */
    private long f75518H;

    /* JADX INFO: renamed from: I */
    private long f75519I;

    /* JADX INFO: renamed from: J */
    private int f75520J;

    /* JADX INFO: renamed from: K */
    private int f75521K;

    /* JADX INFO: renamed from: L */
    private int[] f75522L;

    /* JADX INFO: renamed from: M */
    private int f75523M;

    /* JADX INFO: renamed from: N */
    private int f75524N;

    /* JADX INFO: renamed from: O */
    private int f75525O;

    /* JADX INFO: renamed from: P */
    private int f75526P;

    /* JADX INFO: renamed from: Q */
    private boolean f75527Q;

    /* JADX INFO: renamed from: R */
    private long f75528R;

    /* JADX INFO: renamed from: S */
    private int f75529S;

    /* JADX INFO: renamed from: T */
    private int f75530T;

    /* JADX INFO: renamed from: U */
    private int f75531U;

    /* JADX INFO: renamed from: V */
    private boolean f75532V;

    /* JADX INFO: renamed from: W */
    private boolean f75533W;

    /* JADX INFO: renamed from: X */
    private boolean f75534X;

    /* JADX INFO: renamed from: Y */
    private int f75535Y;

    /* JADX INFO: renamed from: Z */
    private byte f75536Z;

    /* JADX INFO: renamed from: a */
    private final EbmlReader f75537a;

    /* JADX INFO: renamed from: a0 */
    private boolean f75538a0;

    /* JADX INFO: renamed from: b */
    private final VarintReader f75539b;

    /* JADX INFO: renamed from: b0 */
    private ExtractorOutput f75540b0;

    /* JADX INFO: renamed from: c */
    private final SparseArray f75541c;

    /* JADX INFO: renamed from: d */
    private final boolean f75542d;

    /* JADX INFO: renamed from: e */
    private final ParsableByteArray f75543e;

    /* JADX INFO: renamed from: f */
    private final ParsableByteArray f75544f;

    /* JADX INFO: renamed from: g */
    private final ParsableByteArray f75545g;

    /* JADX INFO: renamed from: h */
    private final ParsableByteArray f75546h;

    /* JADX INFO: renamed from: i */
    private final ParsableByteArray f75547i;

    /* JADX INFO: renamed from: j */
    private final ParsableByteArray f75548j;

    /* JADX INFO: renamed from: k */
    private final ParsableByteArray f75549k;

    /* JADX INFO: renamed from: l */
    private final ParsableByteArray f75550l;

    /* JADX INFO: renamed from: m */
    private final ParsableByteArray f75551m;

    /* JADX INFO: renamed from: n */
    private final ParsableByteArray f75552n;

    /* JADX INFO: renamed from: o */
    private ByteBuffer f75553o;

    /* JADX INFO: renamed from: p */
    private long f75554p;

    /* JADX INFO: renamed from: q */
    private long f75555q;

    /* JADX INFO: renamed from: r */
    private long f75556r;

    /* JADX INFO: renamed from: s */
    private long f75557s;

    /* JADX INFO: renamed from: t */
    private long f75558t;

    /* JADX INFO: renamed from: u */
    private Track f75559u;

    /* JADX INFO: renamed from: v */
    private boolean f75560v;

    /* JADX INFO: renamed from: w */
    private int f75561w;

    /* JADX INFO: renamed from: x */
    private long f75562x;

    /* JADX INFO: renamed from: y */
    private boolean f75563y;

    /* JADX INFO: renamed from: z */
    private long f75564z;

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

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        /* JADX INFO: renamed from: a */
        public void mo69523a(int i3, int i4, ExtractorInput extractorInput) throws ParserException {
            MatroskaExtractor.this.m69549k(i3, i4, extractorInput);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void endMasterElement(int i3) throws ParserException {
            MatroskaExtractor.this.m69550n(i3);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void floatElement(int i3, double d3) {
            MatroskaExtractor.this.m69551q(i3, d3);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public int getElementType(int i3) {
            return MatroskaExtractor.this.m69553t(i3);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void integerElement(int i3, long j3) throws ParserException {
            MatroskaExtractor.this.m69556w(i3, j3);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public boolean isLevel1Element(int i3) {
            return MatroskaExtractor.this.m69557y(i3);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void startMasterElement(int i3, long j3, long j4) throws ParserException {
            MatroskaExtractor.this.m69547F(i3, j3, j4);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void stringElement(int i3, String str) throws ParserException {
            MatroskaExtractor.this.m69548G(i3, str);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    protected static final class Track {

        /* JADX INFO: renamed from: N */
        public byte[] f75579N;

        /* JADX INFO: renamed from: T */
        public TrueHdSampleRechunker f75585T;

        /* JADX INFO: renamed from: U */
        public boolean f75586U;

        /* JADX INFO: renamed from: X */
        public TrackOutput f75589X;

        /* JADX INFO: renamed from: Y */
        public int f75590Y;

        /* JADX INFO: renamed from: a */
        public String f75591a;

        /* JADX INFO: renamed from: b */
        public String f75592b;

        /* JADX INFO: renamed from: c */
        public int f75593c;

        /* JADX INFO: renamed from: d */
        public int f75594d;

        /* JADX INFO: renamed from: e */
        public int f75595e;

        /* JADX INFO: renamed from: f */
        public int f75596f;

        /* JADX INFO: renamed from: g */
        private int f75597g;

        /* JADX INFO: renamed from: h */
        public boolean f75598h;

        /* JADX INFO: renamed from: i */
        public byte[] f75599i;

        /* JADX INFO: renamed from: j */
        public TrackOutput.CryptoData f75600j;

        /* JADX INFO: renamed from: k */
        public byte[] f75601k;

        /* JADX INFO: renamed from: l */
        public DrmInitData f75602l;

        /* JADX INFO: renamed from: m */
        public int f75603m = -1;

        /* JADX INFO: renamed from: n */
        public int f75604n = -1;

        /* JADX INFO: renamed from: o */
        public int f75605o = -1;

        /* JADX INFO: renamed from: p */
        public int f75606p = -1;

        /* JADX INFO: renamed from: q */
        public int f75607q = 0;

        /* JADX INFO: renamed from: r */
        public int f75608r = -1;

        /* JADX INFO: renamed from: s */
        public float f75609s = 0.0f;

        /* JADX INFO: renamed from: t */
        public float f75610t = 0.0f;

        /* JADX INFO: renamed from: u */
        public float f75611u = 0.0f;

        /* JADX INFO: renamed from: v */
        public byte[] f75612v = null;

        /* JADX INFO: renamed from: w */
        public int f75613w = -1;

        /* JADX INFO: renamed from: x */
        public boolean f75614x = false;

        /* JADX INFO: renamed from: y */
        public int f75615y = -1;

        /* JADX INFO: renamed from: z */
        public int f75616z = -1;

        /* JADX INFO: renamed from: A */
        public int f75566A = -1;

        /* JADX INFO: renamed from: B */
        public int f75567B = 1000;

        /* JADX INFO: renamed from: C */
        public int f75568C = 200;

        /* JADX INFO: renamed from: D */
        public float f75569D = -1.0f;

        /* JADX INFO: renamed from: E */
        public float f75570E = -1.0f;

        /* JADX INFO: renamed from: F */
        public float f75571F = -1.0f;

        /* JADX INFO: renamed from: G */
        public float f75572G = -1.0f;

        /* JADX INFO: renamed from: H */
        public float f75573H = -1.0f;

        /* JADX INFO: renamed from: I */
        public float f75574I = -1.0f;

        /* JADX INFO: renamed from: J */
        public float f75575J = -1.0f;

        /* JADX INFO: renamed from: K */
        public float f75576K = -1.0f;

        /* JADX INFO: renamed from: L */
        public float f75577L = -1.0f;

        /* JADX INFO: renamed from: M */
        public float f75578M = -1.0f;

        /* JADX INFO: renamed from: O */
        public int f75580O = 1;

        /* JADX INFO: renamed from: P */
        public int f75581P = -1;

        /* JADX INFO: renamed from: Q */
        public int f75582Q = 8000;

        /* JADX INFO: renamed from: R */
        public long f75583R = 0;

        /* JADX INFO: renamed from: S */
        public long f75584S = 0;

        /* JADX INFO: renamed from: V */
        public boolean f75587V = true;

        /* JADX INFO: renamed from: W */
        private String f75588W = "eng";

        protected Track() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public void m69563f() {
            Assertions.m73586e(this.f75589X);
        }

        /* JADX INFO: renamed from: g */
        private byte[] m69564g(String str) throws ParserException {
            byte[] bArr = this.f75601k;
            if (bArr != null) {
                return bArr;
            }
            throw ParserException.m67974a("Missing CodecPrivate for codec " + str, null);
        }

        /* JADX INFO: renamed from: h */
        private byte[] m69565h() {
            if (this.f75569D == -1.0f || this.f75570E == -1.0f || this.f75571F == -1.0f || this.f75572G == -1.0f || this.f75573H == -1.0f || this.f75574I == -1.0f || this.f75575J == -1.0f || this.f75576K == -1.0f || this.f75577L == -1.0f || this.f75578M == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.f75569D * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f75570E * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f75571F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f75572G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f75573H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f75574I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f75575J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f75576K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.f75577L + 0.5f));
            byteBufferOrder.putShort((short) (this.f75578M + 0.5f));
            byteBufferOrder.putShort((short) this.f75567B);
            byteBufferOrder.putShort((short) this.f75568C);
            return bArr;
        }

        /* JADX INFO: renamed from: k */
        private static Pair m69566k(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                parsableByteArray.m73854V(16);
                long jM73875x = parsableByteArray.m73875x();
                if (jM73875x == 1482049860) {
                    return new Pair("video/divx", null);
                }
                if (jM73875x == 859189832) {
                    return new Pair(MimeTypes.VIDEO_H263, null);
                }
                if (jM73875x != 826496599) {
                    Log.m73742i("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair(MimeTypes.VIDEO_UNKNOWN, null);
                }
                byte[] bArrM73858e = parsableByteArray.m73858e();
                for (int iM73859f = parsableByteArray.m73859f() + 20; iM73859f < bArrM73858e.length - 4; iM73859f++) {
                    if (bArrM73858e[iM73859f] == 0 && bArrM73858e[iM73859f + 1] == 0 && bArrM73858e[iM73859f + 2] == 1 && bArrM73858e[iM73859f + 3] == 15) {
                        return new Pair(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArrM73858e, iM73859f, bArrM73858e.length)));
                    }
                }
                throw ParserException.m67974a("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.m67974a("Error parsing FourCC private data", null);
            }
        }

        /* JADX INFO: renamed from: l */
        private static boolean m69567l(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                int iM73877z = parsableByteArray.m73877z();
                if (iM73877z == 1) {
                    return true;
                }
                if (iM73877z != 65534) {
                    return false;
                }
                parsableByteArray.m73853U(24);
                return parsableByteArray.m73833A() == MatroskaExtractor.f75509h0.getMostSignificantBits() && parsableByteArray.m73833A() == MatroskaExtractor.f75509h0.getLeastSignificantBits();
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.m67974a("Error parsing MS/ACM codec private", null);
            }
        }

        /* JADX INFO: renamed from: m */
        private static List m69568m(byte[] bArr) throws ParserException {
            int i3;
            int i4;
            try {
                if (bArr[0] != 2) {
                    throw ParserException.m67974a("Error parsing vorbis codec private", null);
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
                    throw ParserException.m67974a("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i8];
                System.arraycopy(bArr, i10, bArr2, 0, i8);
                int i12 = i10 + i8;
                if (bArr[i12] != 3) {
                    throw ParserException.m67974a("Error parsing vorbis codec private", null);
                }
                int i13 = i12 + i11;
                if (bArr[i13] != 5) {
                    throw ParserException.m67974a("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i13];
                System.arraycopy(bArr, i13, bArr3, 0, bArr.length - i13);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.m67974a("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public boolean m69569o(boolean z2) {
            if ("A_OPUS".equals(this.f75592b)) {
                return z2;
            }
            return this.f75596f > 0;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:205:0x042f  */
        /* JADX WARN: Code duplicated, block: B:210:0x0448  */
        /* JADX WARN: Code duplicated, block: B:211:0x044a  */
        /* JADX WARN: Code duplicated, block: B:214:0x0457  */
        /* JADX WARN: Code duplicated, block: B:215:0x0469  */
        /* JADX WARN: Code duplicated, block: B:217:0x046f  */
        /* JADX WARN: Code duplicated, block: B:219:0x0473  */
        /* JADX WARN: Code duplicated, block: B:221:0x0478  */
        /* JADX WARN: Code duplicated, block: B:224:0x0480  */
        /* JADX WARN: Code duplicated, block: B:226:0x0485  */
        /* JADX WARN: Code duplicated, block: B:229:0x048a  */
        /* JADX WARN: Code duplicated, block: B:232:0x049a  */
        /* JADX WARN: Code duplicated, block: B:235:0x04a0  */
        /* JADX WARN: Code duplicated, block: B:238:0x04b3  */
        /* JADX WARN: Code duplicated, block: B:243:0x04d3  */
        /* JADX WARN: Code duplicated, block: B:249:0x04ec  */
        /* JADX WARN: Code duplicated, block: B:250:0x04ee  */
        /* JADX WARN: Code duplicated, block: B:252:0x04f8  */
        /* JADX WARN: Code duplicated, block: B:253:0x04fb  */
        /* JADX WARN: Code duplicated, block: B:255:0x0505  */
        /* JADX WARN: Code duplicated, block: B:261:0x051d  */
        /* JADX WARN: Code duplicated, block: B:263:0x0544  */
        /* JADX WARN: Code duplicated, block: B:265:0x054a  */
        /* JADX WARN: Code duplicated, block: B:281:0x0575  */
        /* JADX WARN: Code duplicated, block: B:4:0x0028  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: i */
        public void m69570i(ExtractorOutput extractorOutput, int i3) throws ParserException {
            byte b3;
            List listSingletonList;
            int i4;
            String str;
            int i5;
            List list;
            String str2;
            String str3;
            int i6;
            Format.Builder builder;
            int i7;
            int iIntValue;
            int i8;
            float f3;
            int i9;
            int i10;
            int i11;
            DolbyVisionConfig dolbyVisionConfigM74145a;
            String str4 = this.f75592b;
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
                    byte[] bArr = this.f75601k;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str5 = MimeTypes.VIDEO_MP4V;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null && (dolbyVisionConfigM74145a = DolbyVisionConfig.m74145a(new ParsableByteArray(this.f75579N))) != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z2 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i12 = i6 | (z2 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    } else if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                        if (this.f75607q == 0) {
                            i10 = this.f75605o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f75603m;
                            }
                            this.f75605o = i10;
                            i11 = this.f75606p;
                            if (i11 == -1) {
                                i11 = this.f75604n;
                            }
                            this.f75606p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f75605o;
                        if (i8 != iIntValue || (i9 = this.f75606p) == iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = (this.f75604n * i8) / (this.f75603m * i9);
                        }
                        ColorInfo colorInfo = this.f75614x ? new ColorInfo(this.f75615y, this.f75566A, this.f75616z, m69565h()) : null;
                        if (this.f75591a != null && MatroskaExtractor.f75510i0.containsKey(this.f75591a)) {
                            iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                        }
                        if (this.f75608r == 0 && Float.compare(this.f75609s, 0.0f) == 0 && Float.compare(this.f75610t, 0.0f) == 0) {
                            if (Float.compare(this.f75611u, 0.0f) == 0) {
                                iIntValue = 0;
                            } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                iIntValue = 90;
                            } else if (Float.compare(this.f75610t, -180.0f) != 0 || Float.compare(this.f75610t, 180.0f) == 0) {
                                iIntValue = 180;
                            } else if (Float.compare(this.f75610t, -90.0f) == 0) {
                                iIntValue = 270;
                            }
                        }
                        builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                        i7 = 2;
                    } else {
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str3) && !MimeTypes.TEXT_SSA.equals(str3) && !MimeTypes.TEXT_VTT.equals(str3) && !MimeTypes.APPLICATION_VOBSUB.equals(str3) && !MimeTypes.APPLICATION_PGS.equals(str3) && !MimeTypes.APPLICATION_DVBSUBS.equals(str3)) {
                            throw ParserException.m67974a("Unexpected MIME type.", null);
                        }
                        i7 = 3;
                    }
                    if (this.f75591a != null && !MatroskaExtractor.f75510i0.containsKey(this.f75591a)) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i12).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack;
                    trackOutputTrack.mo69332d(formatM67608G);
                    return;
                case 2:
                    if (m69567l(new ParsableByteArray(m69564g(this.f75592b)))) {
                        int iM74005Y = Util.m74005Y(this.f75581P);
                        if (iM74005Y == 0) {
                            Log.m73742i("MatroskaExtractor", "Unsupported PCM bit depth: " + this.f75581P + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        } else {
                            i4 = iM74005Y;
                            listSingletonList = null;
                            str = null;
                        }
                        i5 = -1;
                        if (this.f75579N != null) {
                            str = dolbyVisionConfigM74145a.f80708c;
                            str5 = "video/dolby-vision";
                        }
                        str3 = str5;
                        boolean z3 = this.f75587V;
                        if (this.f75586U) {
                            i6 = 2;
                        } else {
                            i6 = 0;
                        }
                        int i13 = i6 | (z3 ? 1 : 0);
                        builder = new Format.Builder();
                        if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                            if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                                if (this.f75607q == 0) {
                                    i10 = this.f75605o;
                                    iIntValue = -1;
                                    if (i10 == -1) {
                                        i10 = this.f75603m;
                                    }
                                    this.f75605o = i10;
                                    i11 = this.f75606p;
                                    if (i11 == -1) {
                                        i11 = this.f75604n;
                                    }
                                    this.f75606p = i11;
                                } else {
                                    iIntValue = -1;
                                }
                                i8 = this.f75605o;
                                if (i8 != iIntValue) {
                                    f3 = -1.0f;
                                } else {
                                    f3 = -1.0f;
                                }
                                if (this.f75614x) {
                                }
                                if (this.f75591a != null) {
                                    iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                                }
                                if (this.f75608r == 0) {
                                    if (Float.compare(this.f75611u, 0.0f) == 0) {
                                        iIntValue = 0;
                                    } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                        iIntValue = 90;
                                    } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                        iIntValue = 180;
                                    } else {
                                        iIntValue = 180;
                                    }
                                }
                                builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                                i7 = 2;
                            } else {
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                                }
                                i7 = 3;
                            }
                            break;
                        } else {
                            builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                            i7 = 1;
                        }
                        if (this.f75591a != null) {
                            builder.m67624W(this.f75591a);
                        }
                        Format formatM67608G2 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i13).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                        TrackOutput trackOutputTrack2 = extractorOutput.track(this.f75593c, i7);
                        this.f75589X = trackOutputTrack2;
                        trackOutputTrack2.mo69332d(formatM67608G2);
                        return;
                    }
                    Log.m73742i("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                    str5 = MimeTypes.AUDIO_UNKNOWN;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z4 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i14 = i6 | (z4 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G3 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i14).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack3 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack3;
                    trackOutputTrack3.mo69332d(formatM67608G3);
                    return;
                case 3:
                    this.f75585T = new TrueHdSampleRechunker();
                    str5 = MimeTypes.AUDIO_TRUEHD;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z5 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i15 = i6 | (z5 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G4 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i15).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack4 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack4;
                    trackOutputTrack4.mo69332d(formatM67608G4);
                    return;
                case 4:
                    listSingletonList = m69568m(m69564g(this.f75592b));
                    str5 = MimeTypes.AUDIO_VORBIS;
                    i5 = Segment.SIZE;
                    str = null;
                    i4 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z6 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i16 = i6 | (z6 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G5 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i16).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack5 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack5;
                    trackOutputTrack5.mo69332d(formatM67608G5);
                    return;
                case 5:
                    str5 = MimeTypes.AUDIO_MPEG_L2;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = 4096;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z7 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i17 = i6 | (z7 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G6 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i17).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack6 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack6;
                    trackOutputTrack6.mo69332d(formatM67608G6);
                    return;
                case 6:
                    str5 = MimeTypes.AUDIO_MPEG;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = 4096;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z8 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i18 = i6 | (z8 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G7 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i18).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack7 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack7;
                    trackOutputTrack7.mo69332d(formatM67608G7);
                    return;
                case 7:
                    Pair pairM69566k = m69566k(new ParsableByteArray(m69564g(this.f75592b)));
                    str5 = (String) pairM69566k.first;
                    listSingletonList = (List) pairM69566k.second;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z9 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i19 = i6 | (z9 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G8 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i19).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack8 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack8;
                    trackOutputTrack8.mo69332d(formatM67608G8);
                    return;
                case 8:
                    byte[] bArr2 = new byte[4];
                    System.arraycopy(m69564g(this.f75592b), 0, bArr2, 0, 4);
                    listSingletonList = ImmutableList.m80194A(bArr2);
                    str5 = MimeTypes.APPLICATION_DVBSUBS;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z10 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i110 = i6 | (z10 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G9 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i110).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack9 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack9;
                    trackOutputTrack9.mo69332d(formatM67608G9);
                    return;
                case 10:
                    AvcConfig avcConfigM74090b = AvcConfig.m74090b(new ParsableByteArray(m69564g(this.f75592b)));
                    list = avcConfigM74090b.f80646a;
                    this.f75590Y = avcConfigM74090b.f80647b;
                    str2 = avcConfigM74090b.f80654i;
                    str5 = "video/avc";
                    i4 = -1;
                    i5 = -1;
                    List list2 = list;
                    str = str2;
                    listSingletonList = list2;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i111 = i6 | (z11 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G10 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i111).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack10 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack10;
                    trackOutputTrack10.mo69332d(formatM67608G10);
                    return;
                case 11:
                    listSingletonList = ImmutableList.m80194A(m69564g(this.f75592b));
                    str5 = MimeTypes.APPLICATION_VOBSUB;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z12 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i112 = i6 | (z12 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G11 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i112).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack11 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack11;
                    trackOutputTrack11.mo69332d(formatM67608G11);
                    return;
                case 12:
                    str5 = MimeTypes.AUDIO_DTS_HD;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z13 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i113 = i6 | (z13 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G12 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i113).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack12 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack12;
                    trackOutputTrack12.mo69332d(formatM67608G12);
                    return;
                case 13:
                    listSingletonList = Collections.singletonList(m69564g(this.f75592b));
                    AacUtil.Config configM68647f = AacUtil.m68647f(this.f75601k);
                    this.f75582Q = configM68647f.f74579a;
                    this.f75580O = configM68647f.f74580b;
                    str = configM68647f.f74581c;
                    str5 = MimeTypes.AUDIO_AAC;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z14 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i114 = i6 | (z14 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G13 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i114).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack13 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack13;
                    trackOutputTrack13.mo69332d(formatM67608G13);
                    return;
                case 14:
                    str5 = MimeTypes.AUDIO_AC3;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z15 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i115 = i6 | (z15 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G14 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i115).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack14 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack14;
                    trackOutputTrack14.mo69332d(formatM67608G14);
                    return;
                case 15:
                case 21:
                    str5 = MimeTypes.AUDIO_DTS;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z16 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i116 = i6 | (z16 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G15 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i116).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack15 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack15;
                    trackOutputTrack15.mo69332d(formatM67608G15);
                    return;
                case 16:
                    str5 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z17 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i117 = i6 | (z17 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G16 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i117).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack16 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack16;
                    trackOutputTrack16.mo69332d(formatM67608G16);
                    return;
                case 17:
                    str5 = MimeTypes.VIDEO_VP8;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z18 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i118 = i6 | (z18 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G17 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i118).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack17 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack17;
                    trackOutputTrack17.mo69332d(formatM67608G17);
                    return;
                case 18:
                    str5 = MimeTypes.VIDEO_VP9;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z19 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i119 = i6 | (z19 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G18 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i119).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack18 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack18;
                    trackOutputTrack18.mo69332d(formatM67608G18);
                    return;
                case 19:
                    str5 = MimeTypes.APPLICATION_PGS;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z110 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1110 = i6 | (z110 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G19 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i1110).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack19 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack19;
                    trackOutputTrack19.mo69332d(formatM67608G19);
                    return;
                case 20:
                    str5 = MimeTypes.VIDEO_UNKNOWN;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z111 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1111 = i6 | (z111 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G110 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i1111).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack110 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack110;
                    trackOutputTrack110.mo69332d(formatM67608G110);
                    return;
                case 22:
                    if (this.f75581P == 32) {
                        listSingletonList = null;
                        str = null;
                        i4 = 4;
                    } else {
                        Log.m73742i("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + this.f75581P + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        str5 = MimeTypes.AUDIO_UNKNOWN;
                        listSingletonList = null;
                        str = null;
                        i4 = -1;
                    }
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z112 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1112 = i6 | (z112 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G111 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i1112).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack111 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack111;
                    trackOutputTrack111.mo69332d(formatM67608G111);
                    return;
                case 23:
                    int i20 = this.f75581P;
                    if (i20 == 8) {
                        listSingletonList = null;
                        str = null;
                        i4 = 3;
                    } else if (i20 == 16) {
                        listSingletonList = null;
                        str = null;
                        i4 = DriveFile.MODE_READ_ONLY;
                    } else {
                        Log.m73742i("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + this.f75581P + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        str5 = MimeTypes.AUDIO_UNKNOWN;
                        listSingletonList = null;
                        str = null;
                        i4 = -1;
                    }
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z113 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1113 = i6 | (z113 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G112 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i1113).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack112 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack112;
                    trackOutputTrack112.mo69332d(formatM67608G112);
                    return;
                case 24:
                    int iM74005Y2 = Util.m74005Y(this.f75581P);
                    if (iM74005Y2 == 0) {
                        Log.m73742i("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.f75581P + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        str5 = MimeTypes.AUDIO_UNKNOWN;
                        listSingletonList = null;
                        str = null;
                        i4 = -1;
                    } else {
                        i4 = iM74005Y2;
                        listSingletonList = null;
                        str = null;
                    }
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z114 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1114 = i6 | (z114 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G113 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i1114).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack113 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack113;
                    trackOutputTrack113.mo69332d(formatM67608G113);
                    return;
                case 25:
                    listSingletonList = ImmutableList.m80195B(MatroskaExtractor.f75506e0, m69564g(this.f75592b));
                    str5 = MimeTypes.TEXT_SSA;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z115 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1115 = i6 | (z115 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G114 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i1115).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack114 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack114;
                    trackOutputTrack114.mo69332d(formatM67608G114);
                    return;
                case 26:
                    HevcConfig hevcConfigM74160a = HevcConfig.m74160a(new ParsableByteArray(m69564g(this.f75592b)));
                    list = hevcConfigM74160a.f80723a;
                    this.f75590Y = hevcConfigM74160a.f80724b;
                    str2 = hevcConfigM74160a.f80731i;
                    str5 = "video/hevc";
                    i4 = -1;
                    i5 = -1;
                    List list3 = list;
                    str = str2;
                    listSingletonList = list3;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z116 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1116 = i6 | (z116 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G115 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i1116).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack115 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack115;
                    trackOutputTrack115.mo69332d(formatM67608G115);
                    return;
                case 27:
                    str5 = MimeTypes.TEXT_VTT;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z117 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1117 = i6 | (z117 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G116 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i1117).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack116 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack116;
                    trackOutputTrack116.mo69332d(formatM67608G116);
                    return;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    str5 = MimeTypes.APPLICATION_SUBRIP;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z118 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1118 = i6 | (z118 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G117 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i1118).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack117 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack117;
                    trackOutputTrack117.mo69332d(formatM67608G117);
                    return;
                case 29:
                    str5 = MimeTypes.VIDEO_MPEG2;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z119 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i1119 = i6 | (z119 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G118 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i1119).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack118 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack118;
                    trackOutputTrack118.mo69332d(formatM67608G118);
                    return;
                case 30:
                    str5 = MimeTypes.AUDIO_E_AC3;
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1110 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i11110 = i6 | (z1110 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G119 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i11110).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack119 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack119;
                    trackOutputTrack119.mo69332d(formatM67608G119);
                    return;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    listSingletonList = Collections.singletonList(m69564g(this.f75592b));
                    str5 = MimeTypes.AUDIO_FLAC;
                    str = null;
                    i4 = -1;
                    i5 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1111 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i11111 = i6 | (z1111 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G1110 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i11111).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack1110 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack1110;
                    trackOutputTrack1110.mo69332d(formatM67608G1110);
                    return;
                case 32:
                    listSingletonList = new ArrayList(3);
                    listSingletonList.add(m69564g(this.f75592b));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.f75583R).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.f75584S).array());
                    str5 = MimeTypes.AUDIO_OPUS;
                    i5 = 5760;
                    str = null;
                    i4 = -1;
                    if (this.f75579N != null) {
                        str = dolbyVisionConfigM74145a.f80708c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1112 = this.f75587V;
                    if (this.f75586U) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i11112 = i6 | (z1112 ? 1 : 0);
                    builder = new Format.Builder();
                    if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str3)) {
                        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str3)) {
                            if (this.f75607q == 0) {
                                i10 = this.f75605o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f75603m;
                                }
                                this.f75605o = i10;
                                i11 = this.f75606p;
                                if (i11 == -1) {
                                    i11 = this.f75604n;
                                }
                                this.f75606p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f75605o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f75614x) {
                            }
                            if (this.f75591a != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f75510i0.get(this.f75591a)).intValue();
                            }
                            if (this.f75608r == 0) {
                                if (Float.compare(this.f75611u, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f75610t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f75610t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m67641n0(this.f75603m).m67620S(this.f75604n).m67630c0(f3).m67633f0(iIntValue).m67631d0(this.f75612v).m67637j0(this.f75613w).m67613L(colorInfo);
                            i7 = 2;
                        } else {
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str3)) {
                            }
                            i7 = 3;
                        }
                        break;
                    } else {
                        builder.m67611J(this.f75580O).m67635h0(this.f75582Q).m67628a0(i4);
                        i7 = 1;
                    }
                    if (this.f75591a != null) {
                        builder.m67624W(this.f75591a);
                    }
                    Format formatM67608G1111 = builder.m67621T(i3).m67634g0(str3).m67626Y(i5).m67625X(this.f75588W).m67636i0(i11112).m67623V(listSingletonList).m67612K(str).m67616O(this.f75602l).m67608G();
                    TrackOutput trackOutputTrack1111 = extractorOutput.track(this.f75593c, i7);
                    this.f75589X = trackOutputTrack1111;
                    trackOutputTrack1111.mo69332d(formatM67608G1111);
                    return;
                default:
                    throw ParserException.m67974a("Unrecognized codec identifier.", null);
            }
        }

        /* JADX INFO: renamed from: j */
        public void m69571j() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.f75585T;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.m69379a(this.f75589X, this.f75600j);
            }
        }

        /* JADX INFO: renamed from: n */
        public void m69572n() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.f75585T;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.m69380b();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f75510i0 = Collections.unmodifiableMap(map);
    }

    public MatroskaExtractor() {
        this(0);
    }

    public MatroskaExtractor(int i3) {
        this(new DefaultEbmlReader(), i3);
    }

    MatroskaExtractor(EbmlReader ebmlReader, int i3) {
        this.f75555q = -1L;
        this.f75556r = C16907C.TIME_UNSET;
        this.f75557s = C16907C.TIME_UNSET;
        this.f75558t = C16907C.TIME_UNSET;
        this.f75564z = -1L;
        this.f75511A = -1L;
        this.f75512B = C16907C.TIME_UNSET;
        this.f75537a = ebmlReader;
        ebmlReader.mo69520b(new InnerEbmlProcessor());
        this.f75542d = (i3 & 1) == 0;
        this.f75539b = new VarintReader();
        this.f75541c = new SparseArray();
        this.f75545g = new ParsableByteArray(4);
        this.f75546h = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.f75547i = new ParsableByteArray(4);
        this.f75543e = new ParsableByteArray(NalUnitUtil.f80517a);
        this.f75544f = new ParsableByteArray(4);
        this.f75548j = new ParsableByteArray();
        this.f75549k = new ParsableByteArray();
        this.f75550l = new ParsableByteArray(8);
        this.f75551m = new ParsableByteArray();
        this.f75552n = new ParsableByteArray();
        this.f75522L = new int[1];
    }

    /* JADX INFO: renamed from: A */
    private boolean m69524A(PositionHolder positionHolder, long j3) {
        if (this.f75563y) {
            this.f75511A = j3;
            positionHolder.f75315a = this.f75564z;
            this.f75563y = false;
            return true;
        }
        if (this.f75560v) {
            long j4 = this.f75511A;
            if (j4 != -1) {
                positionHolder.f75315a = j4;
                this.f75511A = -1L;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    private void m69525B(ExtractorInput extractorInput, int i3) {
        if (this.f75545g.m73860g() >= i3) {
            return;
        }
        if (this.f75545g.m73856b() < i3) {
            ParsableByteArray parsableByteArray = this.f75545g;
            parsableByteArray.m73857c(Math.max(parsableByteArray.m73856b() * 2, i3));
        }
        extractorInput.readFully(this.f75545g.m73858e(), this.f75545g.m73860g(), i3 - this.f75545g.m73860g());
        this.f75545g.m73852T(i3);
    }

    /* JADX INFO: renamed from: C */
    private void m69526C() {
        this.f75529S = 0;
        this.f75530T = 0;
        this.f75531U = 0;
        this.f75532V = false;
        this.f75533W = false;
        this.f75534X = false;
        this.f75535Y = 0;
        this.f75536Z = (byte) 0;
        this.f75538a0 = false;
        this.f75548j.m73849Q(0);
    }

    /* JADX INFO: renamed from: D */
    private long m69527D(long j3) throws ParserException {
        long j4 = this.f75556r;
        if (j4 != C16907C.TIME_UNSET) {
            return Util.m73986O0(j3, j4, 1000L);
        }
        throw ParserException.m67974a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    /* JADX INFO: renamed from: E */
    private static void m69528E(String str, long j3, byte[] bArr) {
        byte[] bArrM69544r;
        int i3;
        str.hashCode();
        switch (str) {
            case "S_TEXT/ASS":
                bArrM69544r = m69544r(j3, "%01d:%02d:%02d:%02d", 10000L);
                i3 = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrM69544r = m69544r(j3, "%02d:%02d:%02d.%03d", 1000L);
                i3 = 25;
                break;
            case "S_TEXT/UTF8":
                bArrM69544r = m69544r(j3, "%02d:%02d:%02d,%03d", 1000L);
                i3 = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrM69544r, 0, bArr, i3, bArrM69544r.length);
    }

    /* JADX INFO: renamed from: H */
    private int m69529H(ExtractorInput extractorInput, Track track, int i3, boolean z2) throws ParserException {
        int i4;
        if ("S_TEXT/UTF8".equals(track.f75592b)) {
            m69530I(extractorInput, f75505d0, i3);
            return m69543p();
        }
        if ("S_TEXT/ASS".equals(track.f75592b)) {
            m69530I(extractorInput, f75507f0, i3);
            return m69543p();
        }
        if ("S_TEXT/WEBVTT".equals(track.f75592b)) {
            m69530I(extractorInput, f75508g0, i3);
            return m69543p();
        }
        TrackOutput trackOutput = track.f75589X;
        if (!this.f75532V) {
            if (track.f75598h) {
                this.f75525O &= -1073741825;
                if (!this.f75533W) {
                    extractorInput.readFully(this.f75545g.m73858e(), 0, 1);
                    this.f75529S++;
                    if ((this.f75545g.m73858e()[0] & 128) == 128) {
                        throw ParserException.m67974a("Extension bit is set in signal byte", null);
                    }
                    this.f75536Z = this.f75545g.m73858e()[0];
                    this.f75533W = true;
                }
                byte b3 = this.f75536Z;
                if ((b3 & 1) == 1) {
                    boolean z3 = (b3 & 2) == 2;
                    this.f75525O |= 1073741824;
                    if (!this.f75538a0) {
                        extractorInput.readFully(this.f75550l.m73858e(), 0, 8);
                        this.f75529S += 8;
                        this.f75538a0 = true;
                        this.f75545g.m73858e()[0] = (byte) ((z3 ? 128 : 0) | 8);
                        this.f75545g.m73853U(0);
                        trackOutput.mo69334f(this.f75545g, 1, 1);
                        this.f75530T++;
                        this.f75550l.m73853U(0);
                        trackOutput.mo69334f(this.f75550l, 8, 1);
                        this.f75530T += 8;
                    }
                    if (z3) {
                        if (!this.f75534X) {
                            extractorInput.readFully(this.f75545g.m73858e(), 0, 1);
                            this.f75529S++;
                            this.f75545g.m73853U(0);
                            this.f75535Y = this.f75545g.m73840H();
                            this.f75534X = true;
                        }
                        int i5 = this.f75535Y * 4;
                        this.f75545g.m73849Q(i5);
                        extractorInput.readFully(this.f75545g.m73858e(), 0, i5);
                        this.f75529S += i5;
                        short s2 = (short) ((this.f75535Y / 2) + 1);
                        int i6 = (s2 * 6) + 2;
                        ByteBuffer byteBuffer = this.f75553o;
                        if (byteBuffer == null || byteBuffer.capacity() < i6) {
                            this.f75553o = ByteBuffer.allocate(i6);
                        }
                        this.f75553o.position(0);
                        this.f75553o.putShort(s2);
                        int i7 = 0;
                        int i8 = 0;
                        while (true) {
                            i4 = this.f75535Y;
                            if (i7 >= i4) {
                                break;
                            }
                            int iM73844L = this.f75545g.m73844L();
                            if (i7 % 2 == 0) {
                                this.f75553o.putShort((short) (iM73844L - i8));
                            } else {
                                this.f75553o.putInt(iM73844L - i8);
                            }
                            i7++;
                            i8 = iM73844L;
                        }
                        int i9 = (i3 - this.f75529S) - i8;
                        if (i4 % 2 == 1) {
                            this.f75553o.putInt(i9);
                        } else {
                            this.f75553o.putShort((short) i9);
                            this.f75553o.putInt(0);
                        }
                        this.f75551m.m73851S(this.f75553o.array(), i6);
                        trackOutput.mo69334f(this.f75551m, i6, 1);
                        this.f75530T += i6;
                    }
                }
            } else {
                byte[] bArr = track.f75599i;
                if (bArr != null) {
                    this.f75548j.m73851S(bArr, bArr.length);
                }
            }
            if (track.m69569o(z2)) {
                this.f75525O |= DriveFile.MODE_READ_ONLY;
                this.f75552n.m73849Q(0);
                int iM73860g = (this.f75548j.m73860g() + i3) - this.f75529S;
                this.f75545g.m73849Q(4);
                this.f75545g.m73858e()[0] = (byte) ((iM73860g >> 24) & 255);
                this.f75545g.m73858e()[1] = (byte) ((iM73860g >> 16) & 255);
                this.f75545g.m73858e()[2] = (byte) ((iM73860g >> 8) & 255);
                this.f75545g.m73858e()[3] = (byte) (iM73860g & 255);
                trackOutput.mo69334f(this.f75545g, 4, 2);
                this.f75530T += 4;
            }
            this.f75532V = true;
        }
        int iM73860g2 = i3 + this.f75548j.m73860g();
        if (!"V_MPEG4/ISO/AVC".equals(track.f75592b) && !"V_MPEGH/ISO/HEVC".equals(track.f75592b)) {
            if (track.f75585T != null) {
                Assertions.m73588g(this.f75548j.m73860g() == 0);
                track.f75585T.m69382d(extractorInput);
            }
            while (true) {
                int i10 = this.f75529S;
                if (i10 >= iM73860g2) {
                    break;
                }
                int iM69531J = m69531J(extractorInput, trackOutput, iM73860g2 - i10);
                this.f75529S += iM69531J;
                this.f75530T += iM69531J;
            }
        } else {
            byte[] bArrM73858e = this.f75544f.m73858e();
            bArrM73858e[0] = 0;
            bArrM73858e[1] = 0;
            bArrM73858e[2] = 0;
            int i11 = track.f75590Y;
            int i12 = 4 - i11;
            while (this.f75529S < iM73860g2) {
                int i13 = this.f75531U;
                if (i13 == 0) {
                    m69532K(extractorInput, bArrM73858e, i12, i11);
                    this.f75529S += i11;
                    this.f75544f.m73853U(0);
                    this.f75531U = this.f75544f.m73844L();
                    this.f75543e.m73853U(0);
                    trackOutput.mo69331c(this.f75543e, 4);
                    this.f75530T += 4;
                } else {
                    int iM69531J2 = m69531J(extractorInput, trackOutput, i13);
                    this.f75529S += iM69531J2;
                    this.f75530T += iM69531J2;
                    this.f75531U -= iM69531J2;
                }
            }
        }
        if ("A_VORBIS".equals(track.f75592b)) {
            this.f75546h.m73853U(0);
            trackOutput.mo69331c(this.f75546h, 4);
            this.f75530T += 4;
        }
        return m69543p();
    }

    /* JADX INFO: renamed from: I */
    private void m69530I(ExtractorInput extractorInput, byte[] bArr, int i3) {
        int length = bArr.length + i3;
        if (this.f75549k.m73856b() < length) {
            this.f75549k.m73850R(Arrays.copyOf(bArr, length + i3));
        } else {
            System.arraycopy(bArr, 0, this.f75549k.m73858e(), 0, bArr.length);
        }
        extractorInput.readFully(this.f75549k.m73858e(), bArr.length, i3);
        this.f75549k.m73853U(0);
        this.f75549k.m73852T(length);
    }

    /* JADX INFO: renamed from: J */
    private int m69531J(ExtractorInput extractorInput, TrackOutput trackOutput, int i3) {
        int iM73855a = this.f75548j.m73855a();
        if (iM73855a <= 0) {
            return trackOutput.mo69330b(extractorInput, i3, false);
        }
        int iMin = Math.min(i3, iM73855a);
        trackOutput.mo69331c(this.f75548j, iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: K */
    private void m69532K(ExtractorInput extractorInput, byte[] bArr, int i3, int i4) {
        int iMin = Math.min(i4, this.f75548j.m73855a());
        extractorInput.readFully(bArr, i3 + iMin, i4 - iMin);
        if (iMin > 0) {
            this.f75548j.m73864l(bArr, i3, iMin);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m69537h(int i3) throws ParserException {
        if (this.f75513C == null || this.f75514D == null) {
            throw ParserException.m67974a("Element " + i3 + " must be in a Cues", null);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m69538i(int i3) throws ParserException {
        if (this.f75559u != null) {
            return;
        }
        throw ParserException.m67974a("Element " + i3 + " must be in a TrackEntry", null);
    }

    /* JADX INFO: renamed from: j */
    private void m69539j() {
        Assertions.m73590i(this.f75540b0);
    }

    /* JADX INFO: renamed from: l */
    private SeekMap m69540l(LongArray longArray, LongArray longArray2) {
        int i3;
        if (this.f75555q == -1 || this.f75558t == C16907C.TIME_UNSET || longArray == null || longArray.m73750c() == 0 || longArray2 == null || longArray2.m73750c() != longArray.m73750c()) {
            return new SeekMap.Unseekable(this.f75558t);
        }
        int iM73750c = longArray.m73750c();
        int[] iArrCopyOf = new int[iM73750c];
        long[] jArrCopyOf = new long[iM73750c];
        long[] jArrCopyOf2 = new long[iM73750c];
        long[] jArrCopyOf3 = new long[iM73750c];
        int i4 = 0;
        for (int i5 = 0; i5 < iM73750c; i5++) {
            jArrCopyOf3[i5] = longArray.m73749b(i5);
            jArrCopyOf[i5] = this.f75555q + longArray2.m73749b(i5);
        }
        while (true) {
            i3 = iM73750c - 1;
            if (i4 >= i3) {
                break;
            }
            int i6 = i4 + 1;
            iArrCopyOf[i4] = (int) (jArrCopyOf[i6] - jArrCopyOf[i4]);
            jArrCopyOf2[i4] = jArrCopyOf3[i6] - jArrCopyOf3[i4];
            i4 = i6;
        }
        iArrCopyOf[i3] = (int) ((this.f75555q + this.f75554p) - jArrCopyOf[i3]);
        long j3 = this.f75558t - jArrCopyOf3[i3];
        jArrCopyOf2[i3] = j3;
        if (j3 <= 0) {
            Log.m73742i("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j3);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i3);
        }
        return new ChunkIndex(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    /* JADX INFO: renamed from: m */
    private void m69541m(Track track, long j3, int i3, int i4, int i5) {
        TrueHdSampleRechunker trueHdSampleRechunker = track.f75585T;
        if (trueHdSampleRechunker != null) {
            trueHdSampleRechunker.m69381c(track.f75589X, j3, i3, i4, i5, track.f75600j);
        } else {
            if ("S_TEXT/UTF8".equals(track.f75592b) || "S_TEXT/ASS".equals(track.f75592b) || "S_TEXT/WEBVTT".equals(track.f75592b)) {
                if (this.f75521K > 1) {
                    Log.m73742i("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j4 = this.f75519I;
                    if (j4 == C16907C.TIME_UNSET) {
                        Log.m73742i("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        m69528E(track.f75592b, j4, this.f75549k.m73858e());
                        for (int iM73859f = this.f75549k.m73859f(); iM73859f < this.f75549k.m73860g(); iM73859f++) {
                            if (this.f75549k.m73858e()[iM73859f] == 0) {
                                this.f75549k.m73852T(iM73859f);
                                break;
                            }
                        }
                        TrackOutput trackOutput = track.f75589X;
                        ParsableByteArray parsableByteArray = this.f75549k;
                        trackOutput.mo69331c(parsableByteArray, parsableByteArray.m73860g());
                        i4 += this.f75549k.m73860g();
                    }
                }
            }
            if ((268435456 & i3) != 0) {
                if (this.f75521K > 1) {
                    this.f75552n.m73849Q(0);
                } else {
                    int iM73860g = this.f75552n.m73860g();
                    track.f75589X.mo69334f(this.f75552n, iM73860g, 2);
                    i4 += iM73860g;
                }
            }
            track.f75589X.mo69333e(j3, i3, i4, i5, track.f75600j);
        }
        this.f75516F = true;
    }

    /* JADX INFO: renamed from: o */
    private static int[] m69542o(int[] iArr, int i3) {
        if (iArr == null) {
            return new int[i3];
        }
        return iArr.length >= i3 ? iArr : new int[Math.max(iArr.length * 2, i3)];
    }

    /* JADX INFO: renamed from: p */
    private int m69543p() {
        int i3 = this.f75530T;
        m69526C();
        return i3;
    }

    /* JADX INFO: renamed from: r */
    private static byte[] m69544r(long j3, String str, long j4) {
        Assertions.m73582a(j3 != C16907C.TIME_UNSET);
        int i3 = (int) (j3 / 3600000000L);
        long j5 = j3 - (((long) i3) * 3600000000L);
        int i4 = (int) (j5 / 60000000);
        long j6 = j5 - (((long) i4) * 60000000);
        int i5 = (int) (j6 / 1000000);
        return Util.m74034i0(String.format(Locale.US, str, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf((int) ((j6 - (((long) i5) * 1000000)) / j4))));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: x */
    private static boolean m69545x(String str) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static /* synthetic */ Extractor[] m69546z() {
        return new Extractor[]{new MatroskaExtractor()};
    }

    /* JADX INFO: renamed from: F */
    protected void m69547F(int i3, long j3, long j4) throws ParserException {
        m69539j();
        if (i3 == 160) {
            this.f75527Q = false;
            this.f75528R = 0L;
            return;
        }
        if (i3 == 174) {
            this.f75559u = new Track();
            return;
        }
        if (i3 == 187) {
            this.f75515E = false;
            return;
        }
        if (i3 == 19899) {
            this.f75561w = -1;
            this.f75562x = -1L;
            return;
        }
        if (i3 == 20533) {
            m69552s(i3).f75598h = true;
            return;
        }
        if (i3 == 21968) {
            m69552s(i3).f75614x = true;
            return;
        }
        if (i3 == 408125543) {
            long j5 = this.f75555q;
            if (j5 != -1 && j5 != j3) {
                throw ParserException.m67974a("Multiple Segment elements not supported", null);
            }
            this.f75555q = j3;
            this.f75554p = j4;
            return;
        }
        if (i3 == 475249515) {
            this.f75513C = new LongArray();
            this.f75514D = new LongArray();
        } else if (i3 == 524531317 && !this.f75560v) {
            if (this.f75542d && this.f75564z != -1) {
                this.f75563y = true;
            } else {
                this.f75540b0.mo69328e(new SeekMap.Unseekable(this.f75558t));
                this.f75560v = true;
            }
        }
    }

    /* JADX INFO: renamed from: G */
    protected void m69548G(int i3, String str) throws ParserException {
        if (i3 == 134) {
            m69552s(i3).f75592b = str;
            return;
        }
        if (i3 != 17026) {
            if (i3 == 21358) {
                m69552s(i3).f75591a = str;
                return;
            } else {
                if (i3 != 2274716) {
                    return;
                }
                m69552s(i3).f75588W = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw ParserException.m67974a("DocType " + str + " not supported", null);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public final void mo69335c(ExtractorOutput extractorOutput) {
        this.f75540b0 = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public final boolean mo69336d(ExtractorInput extractorInput) {
        return new Sniffer().m69574b(extractorInput);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public final int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) {
        this.f75516F = false;
        boolean zMo69519a = true;
        while (zMo69519a && !this.f75516F) {
            zMo69519a = this.f75537a.mo69519a(extractorInput);
            if (zMo69519a && m69524A(positionHolder, extractorInput.getPosition())) {
                return 1;
            }
        }
        if (zMo69519a) {
            return 0;
        }
        for (int i3 = 0; i3 < this.f75541c.size(); i3++) {
            Track track = (Track) this.f75541c.valueAt(i3);
            track.m69563f();
            track.m69571j();
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x0282  */
    /* JADX INFO: renamed from: k */
    protected void m69549k(int i3, int i4, ExtractorInput extractorInput) throws ParserException {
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
                if (this.f75517G != 2) {
                    return;
                }
                m69555v((Track) this.f75541c.get(this.f75523M), this.f75526P, extractorInput, i4);
                return;
            }
            if (i3 == 16877) {
                m69554u(m69552s(i3), extractorInput, i4);
                return;
            }
            if (i3 == 16981) {
                m69538i(i3);
                byte[] bArr = new byte[i4];
                this.f75559u.f75599i = bArr;
                extractorInput.readFully(bArr, 0, i4);
                return;
            }
            if (i3 == 18402) {
                byte[] bArr2 = new byte[i4];
                extractorInput.readFully(bArr2, 0, i4);
                m69552s(i3).f75600j = new TrackOutput.CryptoData(1, bArr2, 0, 0);
                return;
            }
            if (i3 == 21419) {
                Arrays.fill(this.f75547i.m73858e(), (byte) 0);
                extractorInput.readFully(this.f75547i.m73858e(), 4 - i4, i4);
                this.f75547i.m73853U(0);
                this.f75561w = (int) this.f75547i.m73842J();
                return;
            }
            if (i3 == 25506) {
                m69538i(i3);
                byte[] bArr3 = new byte[i4];
                this.f75559u.f75601k = bArr3;
                extractorInput.readFully(bArr3, 0, i4);
                return;
            }
            if (i3 != 30322) {
                throw ParserException.m67974a("Unexpected id: " + i3, null);
            }
            m69538i(i3);
            byte[] bArr4 = new byte[i4];
            this.f75559u.f75612v = bArr4;
            extractorInput.readFully(bArr4, 0, i4);
            return;
        }
        if (this.f75517G == 0) {
            this.f75523M = (int) this.f75539b.m69578d(extractorInput, false, true, 8);
            this.f75524N = this.f75539b.m69577b();
            this.f75519I = C16907C.TIME_UNSET;
            this.f75517G = 1;
            this.f75545g.m73849Q(0);
        }
        Track track4 = (Track) this.f75541c.get(this.f75523M);
        if (track4 == null) {
            extractorInput.skipFully(i4 - this.f75524N);
            this.f75517G = 0;
            return;
        }
        track4.m69563f();
        if (this.f75517G == 1) {
            m69525B(extractorInput, 3);
            int i11 = (this.f75545g.m73858e()[2] & 6) >> 1;
            byte b3 = 255;
            if (i11 == 0) {
                this.f75521K = 1;
                int[] iArrM69542o = m69542o(this.f75522L, 1);
                this.f75522L = iArrM69542o;
                iArrM69542o[0] = (i4 - this.f75524N) - 3;
            } else {
                int i12 = 4;
                m69525B(extractorInput, 4);
                int i13 = (this.f75545g.m73858e()[3] & 255) + 1;
                this.f75521K = i13;
                int[] iArrM69542o2 = m69542o(this.f75522L, i13);
                this.f75522L = iArrM69542o2;
                if (i11 == 2) {
                    int i14 = (i4 - this.f75524N) - 4;
                    int i15 = this.f75521K;
                    Arrays.fill(iArrM69542o2, 0, i15, i14 / i15);
                } else {
                    if (i11 == 1) {
                        int i16 = 0;
                        int i17 = 0;
                        while (true) {
                            i5 = this.f75521K;
                            if (i16 >= i5 - 1) {
                                break;
                            }
                            this.f75522L[i16] = 0;
                            while (true) {
                                i6 = i12 + 1;
                                m69525B(extractorInput, i6);
                                int i18 = this.f75545g.m73858e()[i12] & 255;
                                int[] iArr = this.f75522L;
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
                        this.f75522L[i5 - 1] = ((i4 - this.f75524N) - i12) - i17;
                    } else {
                        if (i11 != 3) {
                            throw ParserException.m67974a("Unexpected lacing value: " + i11, null);
                        }
                        int i19 = 0;
                        int i20 = 0;
                        while (true) {
                            int i21 = this.f75521K;
                            if (i19 >= i21 - 1) {
                                track2 = track4;
                                this.f75522L[i21 - 1] = ((i4 - this.f75524N) - i12) - i20;
                                break;
                            }
                            this.f75522L[i19] = i9;
                            int i22 = i12 + 1;
                            m69525B(extractorInput, i22);
                            if (this.f75545g.m73858e()[i12] == 0) {
                                throw ParserException.m67974a("No valid varint length mask found", null);
                            }
                            int i23 = 0;
                            while (true) {
                                if (i23 >= 8) {
                                    track3 = track4;
                                    j3 = 0;
                                    break;
                                }
                                int i24 = i10 << (7 - i23);
                                if ((this.f75545g.m73858e()[i12] & i24) != 0) {
                                    i22 += i23;
                                    m69525B(extractorInput, i22);
                                    track3 = track4;
                                    j3 = (~i24) & this.f75545g.m73858e()[i12] & b3;
                                    int i25 = i12 + 1;
                                    while (i25 < i22) {
                                        j3 = (j3 << 8) | ((long) (this.f75545g.m73858e()[i25] & b3));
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
                                throw ParserException.m67974a("EBML lacing sample size out of range.", null);
                            }
                            int i26 = (int) j3;
                            int[] iArr2 = this.f75522L;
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
                    this.f75518H = this.f75512B + m69527D((this.f75545g.m73858e()[0] << 8) | (this.f75545g.m73858e()[1] & 255));
                    track = track2;
                    if (track.f75594d != 2 || (i3 == 163 && (this.f75545g.m73858e()[2] & 128) == 128)) {
                        i8 = 1;
                    } else {
                        i8 = 0;
                    }
                    this.f75525O = i8;
                    this.f75517G = 2;
                    this.f75520J = 0;
                }
            }
            track2 = track4;
            this.f75518H = this.f75512B + m69527D((this.f75545g.m73858e()[0] << 8) | (this.f75545g.m73858e()[1] & 255));
            track = track2;
            if (track.f75594d != 2) {
                i8 = 1;
            } else {
                i8 = 1;
            }
            this.f75525O = i8;
            this.f75517G = 2;
            this.f75520J = 0;
        } else {
            track = track4;
        }
        if (i3 == 163) {
            while (true) {
                int i27 = this.f75520J;
                if (i27 >= this.f75521K) {
                    this.f75517G = 0;
                    return;
                }
                m69541m(track, ((long) ((this.f75520J * track.f75595e) / 1000)) + this.f75518H, this.f75525O, m69529H(extractorInput, track, this.f75522L[i27], false), 0);
                this.f75520J++;
            }
        } else {
            while (true) {
                int i28 = this.f75520J;
                if (i28 >= this.f75521K) {
                    return;
                }
                int[] iArr3 = this.f75522L;
                iArr3[i28] = m69529H(extractorInput, track, iArr3[i28], true);
                this.f75520J++;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    protected void m69550n(int i3) throws ParserException {
        m69539j();
        if (i3 == 160) {
            if (this.f75517G != 2) {
                return;
            }
            Track track = (Track) this.f75541c.get(this.f75523M);
            track.m69563f();
            if (this.f75528R > 0 && "A_OPUS".equals(track.f75592b)) {
                this.f75552n.m73850R(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f75528R).array());
            }
            int i4 = 0;
            for (int i5 = 0; i5 < this.f75521K; i5++) {
                i4 += this.f75522L[i5];
            }
            int i6 = 0;
            while (i6 < this.f75521K) {
                long j3 = this.f75518H + ((long) ((track.f75595e * i6) / 1000));
                int i7 = this.f75525O;
                if (i6 == 0 && !this.f75527Q) {
                    i7 |= 1;
                }
                int i8 = this.f75522L[i6];
                int i9 = i4 - i8;
                m69541m(track, j3, i7, i8, i9);
                i6++;
                i4 = i9;
            }
            this.f75517G = 0;
            return;
        }
        if (i3 == 174) {
            Track track2 = (Track) Assertions.m73590i(this.f75559u);
            String str = track2.f75592b;
            if (str == null) {
                throw ParserException.m67974a("CodecId is missing in TrackEntry element", null);
            }
            if (m69545x(str)) {
                track2.m69570i(this.f75540b0, track2.f75593c);
                this.f75541c.put(track2.f75593c, track2);
            }
            this.f75559u = null;
            return;
        }
        if (i3 == 19899) {
            int i10 = this.f75561w;
            if (i10 != -1) {
                long j4 = this.f75562x;
                if (j4 != -1) {
                    if (i10 == 475249515) {
                        this.f75564z = j4;
                        return;
                    }
                    return;
                }
            }
            throw ParserException.m67974a("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i3 == 25152) {
            m69538i(i3);
            Track track3 = this.f75559u;
            if (track3.f75598h) {
                if (track3.f75600j == null) {
                    throw ParserException.m67974a("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                track3.f75602l = new DrmInitData(new DrmInitData.SchemeData(C9702C.f73342a, "video/webm", this.f75559u.f75600j.f75324b));
                return;
            }
            return;
        }
        if (i3 == 28032) {
            m69538i(i3);
            Track track4 = this.f75559u;
            if (track4.f75598h && track4.f75599i != null) {
                throw ParserException.m67974a("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i3 == 357149030) {
            if (this.f75556r == C16907C.TIME_UNSET) {
                this.f75556r = 1000000L;
            }
            long j5 = this.f75557s;
            if (j5 != C16907C.TIME_UNSET) {
                this.f75558t = m69527D(j5);
                return;
            }
            return;
        }
        if (i3 == 374648427) {
            if (this.f75541c.size() == 0) {
                throw ParserException.m67974a("No valid tracks were found", null);
            }
            this.f75540b0.endTracks();
        } else {
            if (i3 != 475249515) {
                return;
            }
            if (!this.f75560v) {
                this.f75540b0.mo69328e(m69540l(this.f75513C, this.f75514D));
                this.f75560v = true;
            }
            this.f75513C = null;
            this.f75514D = null;
        }
    }

    /* JADX INFO: renamed from: q */
    protected void m69551q(int i3, double d3) {
        if (i3 == 181) {
            m69552s(i3).f75582Q = (int) d3;
        }
        if (i3 == 17545) {
            this.f75557s = (long) d3;
            return;
        }
        switch (i3) {
            case 21969:
                m69552s(i3).f75569D = (float) d3;
                break;
            case 21970:
                m69552s(i3).f75570E = (float) d3;
                break;
            case 21971:
                m69552s(i3).f75571F = (float) d3;
                break;
            case 21972:
                m69552s(i3).f75572G = (float) d3;
                break;
            case 21973:
                m69552s(i3).f75573H = (float) d3;
                break;
            case 21974:
                m69552s(i3).f75574I = (float) d3;
                break;
            case 21975:
                m69552s(i3).f75575J = (float) d3;
                break;
            case 21976:
                m69552s(i3).f75576K = (float) d3;
                break;
            case 21977:
                m69552s(i3).f75577L = (float) d3;
                break;
            case 21978:
                m69552s(i3).f75578M = (float) d3;
                break;
            default:
                switch (i3) {
                    case 30323:
                        m69552s(i3).f75609s = (float) d3;
                        break;
                    case 30324:
                        m69552s(i3).f75610t = (float) d3;
                        break;
                    case 30325:
                        m69552s(i3).f75611u = (float) d3;
                        break;
                }
                break;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final void release() {
    }

    /* JADX INFO: renamed from: s */
    protected Track m69552s(int i3) throws ParserException {
        m69538i(i3);
        return this.f75559u;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f75512B = C16907C.TIME_UNSET;
        this.f75517G = 0;
        this.f75537a.reset();
        this.f75539b.m69579e();
        m69526C();
        for (int i3 = 0; i3 < this.f75541c.size(); i3++) {
            ((Track) this.f75541c.valueAt(i3)).m69572n();
        }
    }

    /* JADX INFO: renamed from: t */
    protected int m69553t(int i3) {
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

    /* JADX INFO: renamed from: u */
    protected void m69554u(Track track, ExtractorInput extractorInput, int i3) {
        if (track.f75597g != 1685485123 && track.f75597g != 1685480259) {
            extractorInput.skipFully(i3);
            return;
        }
        byte[] bArr = new byte[i3];
        track.f75579N = bArr;
        extractorInput.readFully(bArr, 0, i3);
    }

    /* JADX INFO: renamed from: v */
    protected void m69555v(Track track, int i3, ExtractorInput extractorInput, int i4) {
        if (i3 != 4 || !"V_VP9".equals(track.f75592b)) {
            extractorInput.skipFully(i4);
        } else {
            this.f75552n.m73849Q(i4);
            extractorInput.readFully(this.f75552n.m73858e(), 0, i4);
        }
    }

    /* JADX INFO: renamed from: w */
    protected void m69556w(int i3, long j3) throws ParserException {
        if (i3 == 20529) {
            if (j3 == 0) {
                return;
            }
            throw ParserException.m67974a("ContentEncodingOrder " + j3 + " not supported", null);
        }
        if (i3 == 20530) {
            if (j3 == 1) {
                return;
            }
            throw ParserException.m67974a("ContentEncodingScope " + j3 + " not supported", null);
        }
        switch (i3) {
            case 131:
                m69552s(i3).f75594d = (int) j3;
                return;
            case 136:
                m69552s(i3).f75587V = j3 == 1;
                return;
            case 155:
                this.f75519I = m69527D(j3);
                return;
            case 159:
                m69552s(i3).f75580O = (int) j3;
                return;
            case 176:
                m69552s(i3).f75603m = (int) j3;
                return;
            case 179:
                m69537h(i3);
                this.f75513C.m73748a(m69527D(j3));
                return;
            case 186:
                m69552s(i3).f75604n = (int) j3;
                return;
            case 215:
                m69552s(i3).f75593c = (int) j3;
                return;
            case 231:
                this.f75512B = m69527D(j3);
                return;
            case 238:
                this.f75526P = (int) j3;
                return;
            case 241:
                if (this.f75515E) {
                    return;
                }
                m69537h(i3);
                this.f75514D.m73748a(j3);
                this.f75515E = true;
                return;
            case 251:
                this.f75527Q = true;
                return;
            case 16871:
                m69552s(i3).f75597g = (int) j3;
                return;
            case 16980:
                if (j3 == 3) {
                    return;
                }
                throw ParserException.m67974a("ContentCompAlgo " + j3 + " not supported", null);
            case 17029:
                if (j3 < 1 || j3 > 2) {
                    throw ParserException.m67974a("DocTypeReadVersion " + j3 + " not supported", null);
                }
                return;
            case 17143:
                if (j3 == 1) {
                    return;
                }
                throw ParserException.m67974a("EBMLReadVersion " + j3 + " not supported", null);
            case 18401:
                if (j3 == 5) {
                    return;
                }
                throw ParserException.m67974a("ContentEncAlgo " + j3 + " not supported", null);
            case 18408:
                if (j3 == 1) {
                    return;
                }
                throw ParserException.m67974a("AESSettingsCipherMode " + j3 + " not supported", null);
            case 21420:
                this.f75562x = j3 + this.f75555q;
                return;
            case 21432:
                int i4 = (int) j3;
                m69538i(i3);
                if (i4 == 0) {
                    this.f75559u.f75613w = 0;
                    return;
                }
                if (i4 == 1) {
                    this.f75559u.f75613w = 2;
                    return;
                } else if (i4 == 3) {
                    this.f75559u.f75613w = 1;
                    return;
                } else {
                    if (i4 != 15) {
                        return;
                    }
                    this.f75559u.f75613w = 3;
                    return;
                }
            case 21680:
                m69552s(i3).f75605o = (int) j3;
                return;
            case 21682:
                m69552s(i3).f75607q = (int) j3;
                return;
            case 21690:
                m69552s(i3).f75606p = (int) j3;
                return;
            case 21930:
                m69552s(i3).f75586U = j3 == 1;
                return;
            case 21998:
                m69552s(i3).f75596f = (int) j3;
                return;
            case 22186:
                m69552s(i3).f75583R = j3;
                return;
            case 22203:
                m69552s(i3).f75584S = j3;
                return;
            case 25188:
                m69552s(i3).f75581P = (int) j3;
                return;
            case 30114:
                this.f75528R = j3;
                return;
            case 30321:
                m69538i(i3);
                int i5 = (int) j3;
                if (i5 == 0) {
                    this.f75559u.f75608r = 0;
                    return;
                }
                if (i5 == 1) {
                    this.f75559u.f75608r = 1;
                    return;
                } else if (i5 == 2) {
                    this.f75559u.f75608r = 2;
                    return;
                } else {
                    if (i5 != 3) {
                        return;
                    }
                    this.f75559u.f75608r = 3;
                    return;
                }
            case 2352003:
                m69552s(i3).f75595e = (int) j3;
                return;
            case 2807729:
                this.f75556r = j3;
                return;
            default:
                switch (i3) {
                    case 21945:
                        m69538i(i3);
                        int i6 = (int) j3;
                        if (i6 == 1) {
                            this.f75559u.f75566A = 2;
                            return;
                        } else {
                            if (i6 != 2) {
                                return;
                            }
                            this.f75559u.f75566A = 1;
                            return;
                        }
                    case 21946:
                        m69538i(i3);
                        int iM74097i = ColorInfo.m74097i((int) j3);
                        if (iM74097i != -1) {
                            this.f75559u.f75616z = iM74097i;
                            return;
                        }
                        return;
                    case 21947:
                        m69538i(i3);
                        this.f75559u.f75614x = true;
                        int iM74096h = ColorInfo.m74096h((int) j3);
                        if (iM74096h != -1) {
                            this.f75559u.f75615y = iM74096h;
                            return;
                        }
                        return;
                    case 21948:
                        m69552s(i3).f75567B = (int) j3;
                        return;
                    case 21949:
                        m69552s(i3).f75568C = (int) j3;
                        return;
                    default:
                        return;
                }
        }
    }

    /* JADX INFO: renamed from: y */
    protected boolean m69557y(int i3) {
        return i3 == 357149030 || i3 == 524531317 || i3 == 475249515 || i3 == 374648427;
    }
}
