package com.applovin.impl;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.DriveFile;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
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

/* JADX INFO: renamed from: com.applovin.impl.xc */
/* JADX INFO: loaded from: classes.dex */
public class C5275xc implements InterfaceC4501j8 {

    /* JADX INFO: renamed from: b0 */
    public static final InterfaceC4750n8 f60304b0 = new InterfaceC4750n8() { // from class: com.applovin.impl.j90
        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public final InterfaceC4501j8[] mo46398a() {
            return C5275xc.m53801g();
        }

        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC4501j8[] mo46399a(Uri uri, Map map) {
            return e00.m47411a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: c0 */
    private static final byte[] f60305c0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: d0 */
    private static final byte[] f60306d0 = AbstractC5288xp.m53982c("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: e0 */
    private static final byte[] f60307e0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: f0 */
    private static final UUID f60308f0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: g0 */
    private static final Map f60309g0;

    /* JADX INFO: renamed from: A */
    private long f60310A;

    /* JADX INFO: renamed from: B */
    private long f60311B;

    /* JADX INFO: renamed from: C */
    private C4871qc f60312C;

    /* JADX INFO: renamed from: D */
    private C4871qc f60313D;

    /* JADX INFO: renamed from: E */
    private boolean f60314E;

    /* JADX INFO: renamed from: F */
    private boolean f60315F;

    /* JADX INFO: renamed from: G */
    private int f60316G;

    /* JADX INFO: renamed from: H */
    private long f60317H;

    /* JADX INFO: renamed from: I */
    private long f60318I;

    /* JADX INFO: renamed from: J */
    private int f60319J;

    /* JADX INFO: renamed from: K */
    private int f60320K;

    /* JADX INFO: renamed from: L */
    private int[] f60321L;

    /* JADX INFO: renamed from: M */
    private int f60322M;

    /* JADX INFO: renamed from: N */
    private int f60323N;

    /* JADX INFO: renamed from: O */
    private int f60324O;

    /* JADX INFO: renamed from: P */
    private int f60325P;

    /* JADX INFO: renamed from: Q */
    private boolean f60326Q;

    /* JADX INFO: renamed from: R */
    private int f60327R;

    /* JADX INFO: renamed from: S */
    private int f60328S;

    /* JADX INFO: renamed from: T */
    private int f60329T;

    /* JADX INFO: renamed from: U */
    private boolean f60330U;

    /* JADX INFO: renamed from: V */
    private boolean f60331V;

    /* JADX INFO: renamed from: W */
    private boolean f60332W;

    /* JADX INFO: renamed from: X */
    private int f60333X;

    /* JADX INFO: renamed from: Y */
    private byte f60334Y;

    /* JADX INFO: renamed from: Z */
    private boolean f60335Z;

    /* JADX INFO: renamed from: a */
    private final InterfaceC4786o7 f60336a;

    /* JADX INFO: renamed from: a0 */
    private InterfaceC4575l8 f60337a0;

    /* JADX INFO: renamed from: b */
    private final C5362zp f60338b;

    /* JADX INFO: renamed from: c */
    private final SparseArray f60339c;

    /* JADX INFO: renamed from: d */
    private final boolean f60340d;

    /* JADX INFO: renamed from: e */
    private final C4177ah f60341e;

    /* JADX INFO: renamed from: f */
    private final C4177ah f60342f;

    /* JADX INFO: renamed from: g */
    private final C4177ah f60343g;

    /* JADX INFO: renamed from: h */
    private final C4177ah f60344h;

    /* JADX INFO: renamed from: i */
    private final C4177ah f60345i;

    /* JADX INFO: renamed from: j */
    private final C4177ah f60346j;

    /* JADX INFO: renamed from: k */
    private final C4177ah f60347k;

    /* JADX INFO: renamed from: l */
    private final C4177ah f60348l;

    /* JADX INFO: renamed from: m */
    private final C4177ah f60349m;

    /* JADX INFO: renamed from: n */
    private final C4177ah f60350n;

    /* JADX INFO: renamed from: o */
    private ByteBuffer f60351o;

    /* JADX INFO: renamed from: p */
    private long f60352p;

    /* JADX INFO: renamed from: q */
    private long f60353q;

    /* JADX INFO: renamed from: r */
    private long f60354r;

    /* JADX INFO: renamed from: s */
    private long f60355s;

    /* JADX INFO: renamed from: t */
    private long f60356t;

    /* JADX INFO: renamed from: u */
    private c f60357u;

    /* JADX INFO: renamed from: v */
    private boolean f60358v;

    /* JADX INFO: renamed from: w */
    private int f60359w;

    /* JADX INFO: renamed from: x */
    private long f60360x;

    /* JADX INFO: renamed from: y */
    private boolean f60361y;

    /* JADX INFO: renamed from: z */
    private long f60362z;

    /* JADX INFO: renamed from: com.applovin.impl.xc$b */
    /* JADX INFO: loaded from: classes12.dex */
    private final class b implements InterfaceC4749n7 {
        private b() {
        }

        @Override // com.applovin.impl.InterfaceC4749n7
        /* JADX INFO: renamed from: a */
        public void mo50212a(int i3) throws C4250ch {
            C5275xc.this.m53811c(i3);
        }

        @Override // com.applovin.impl.InterfaceC4749n7
        /* JADX INFO: renamed from: a */
        public void mo50213a(int i3, double d3) {
            C5275xc.this.m53804a(i3, d3);
        }

        @Override // com.applovin.impl.InterfaceC4749n7
        /* JADX INFO: renamed from: a */
        public void mo50214a(int i3, int i4, InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
            C5275xc.this.m53805a(i3, i4, interfaceC4538k8);
        }

        @Override // com.applovin.impl.InterfaceC4749n7
        /* JADX INFO: renamed from: a */
        public void mo50215a(int i3, long j3) throws C4250ch {
            C5275xc.this.m53806a(i3, j3);
        }

        @Override // com.applovin.impl.InterfaceC4749n7
        /* JADX INFO: renamed from: a */
        public void mo50216a(int i3, long j3, long j4) throws C4250ch {
            C5275xc.this.m53807a(i3, j3, j4);
        }

        @Override // com.applovin.impl.InterfaceC4749n7
        /* JADX INFO: renamed from: a */
        public void mo50217a(int i3, String str) throws C4250ch {
            C5275xc.this.m53808a(i3, str);
        }

        @Override // com.applovin.impl.InterfaceC4749n7
        /* JADX INFO: renamed from: b */
        public int mo50218b(int i3) {
            return C5275xc.this.m53812e(i3);
        }

        @Override // com.applovin.impl.InterfaceC4749n7
        /* JADX INFO: renamed from: c */
        public boolean mo50219c(int i3) {
            return C5275xc.this.m53813f(i3);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.xc$c */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class c {

        /* JADX INFO: renamed from: A */
        public int f60364A;

        /* JADX INFO: renamed from: B */
        public int f60365B;

        /* JADX INFO: renamed from: C */
        public int f60366C;

        /* JADX INFO: renamed from: D */
        public float f60367D;

        /* JADX INFO: renamed from: E */
        public float f60368E;

        /* JADX INFO: renamed from: F */
        public float f60369F;

        /* JADX INFO: renamed from: G */
        public float f60370G;

        /* JADX INFO: renamed from: H */
        public float f60371H;

        /* JADX INFO: renamed from: I */
        public float f60372I;

        /* JADX INFO: renamed from: J */
        public float f60373J;

        /* JADX INFO: renamed from: K */
        public float f60374K;

        /* JADX INFO: renamed from: L */
        public float f60375L;

        /* JADX INFO: renamed from: M */
        public float f60376M;

        /* JADX INFO: renamed from: N */
        public byte[] f60377N;

        /* JADX INFO: renamed from: O */
        public int f60378O;

        /* JADX INFO: renamed from: P */
        public int f60379P;

        /* JADX INFO: renamed from: Q */
        public int f60380Q;

        /* JADX INFO: renamed from: R */
        public long f60381R;

        /* JADX INFO: renamed from: S */
        public long f60382S;

        /* JADX INFO: renamed from: T */
        public d f60383T;

        /* JADX INFO: renamed from: U */
        public boolean f60384U;

        /* JADX INFO: renamed from: V */
        public boolean f60385V;

        /* JADX INFO: renamed from: W */
        private String f60386W;

        /* JADX INFO: renamed from: X */
        public InterfaceC4883qo f60387X;

        /* JADX INFO: renamed from: Y */
        public int f60388Y;

        /* JADX INFO: renamed from: a */
        public String f60389a;

        /* JADX INFO: renamed from: b */
        public String f60390b;

        /* JADX INFO: renamed from: c */
        public int f60391c;

        /* JADX INFO: renamed from: d */
        public int f60392d;

        /* JADX INFO: renamed from: e */
        public int f60393e;

        /* JADX INFO: renamed from: f */
        public int f60394f;

        /* JADX INFO: renamed from: g */
        private int f60395g;

        /* JADX INFO: renamed from: h */
        public boolean f60396h;

        /* JADX INFO: renamed from: i */
        public byte[] f60397i;

        /* JADX INFO: renamed from: j */
        public InterfaceC4883qo.a f60398j;

        /* JADX INFO: renamed from: k */
        public byte[] f60399k;

        /* JADX INFO: renamed from: l */
        public C5269x6 f60400l;

        /* JADX INFO: renamed from: m */
        public int f60401m;

        /* JADX INFO: renamed from: n */
        public int f60402n;

        /* JADX INFO: renamed from: o */
        public int f60403o;

        /* JADX INFO: renamed from: p */
        public int f60404p;

        /* JADX INFO: renamed from: q */
        public int f60405q;

        /* JADX INFO: renamed from: r */
        public int f60406r;

        /* JADX INFO: renamed from: s */
        public float f60407s;

        /* JADX INFO: renamed from: t */
        public float f60408t;

        /* JADX INFO: renamed from: u */
        public float f60409u;

        /* JADX INFO: renamed from: v */
        public byte[] f60410v;

        /* JADX INFO: renamed from: w */
        public int f60411w;

        /* JADX INFO: renamed from: x */
        public boolean f60412x;

        /* JADX INFO: renamed from: y */
        public int f60413y;

        /* JADX INFO: renamed from: z */
        public int f60414z;

        private c() {
            this.f60401m = -1;
            this.f60402n = -1;
            this.f60403o = -1;
            this.f60404p = -1;
            this.f60405q = 0;
            this.f60406r = -1;
            this.f60407s = 0.0f;
            this.f60408t = 0.0f;
            this.f60409u = 0.0f;
            this.f60410v = null;
            this.f60411w = -1;
            this.f60412x = false;
            this.f60413y = -1;
            this.f60414z = -1;
            this.f60364A = -1;
            this.f60365B = 1000;
            this.f60366C = 200;
            this.f60367D = -1.0f;
            this.f60368E = -1.0f;
            this.f60369F = -1.0f;
            this.f60370G = -1.0f;
            this.f60371H = -1.0f;
            this.f60372I = -1.0f;
            this.f60373J = -1.0f;
            this.f60374K = -1.0f;
            this.f60375L = -1.0f;
            this.f60376M = -1.0f;
            this.f60378O = 1;
            this.f60379P = -1;
            this.f60380Q = 8000;
            this.f60381R = 0L;
            this.f60382S = 0L;
            this.f60385V = true;
            this.f60386W = "eng";
        }

        /* JADX INFO: renamed from: a */
        private static Pair m53815a(C4177ah c4177ah) throws C4250ch {
            try {
                c4177ah.m46095g(16);
                long jM46104p = c4177ah.m46104p();
                if (jM46104p == 1482049860) {
                    return new Pair("video/divx", null);
                }
                if (jM46104p == 859189832) {
                    return new Pair(MimeTypes.VIDEO_H263, null);
                }
                if (jM46104p != 826496599) {
                    AbstractC4791oc.m50452d("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair(MimeTypes.VIDEO_UNKNOWN, null);
                }
                byte[] bArrM46087c = c4177ah.m46087c();
                for (int iM46088d = c4177ah.m46088d() + 20; iM46088d < bArrM46087c.length - 4; iM46088d++) {
                    if (bArrM46087c[iM46088d] == 0 && bArrM46087c[iM46088d + 1] == 0 && bArrM46087c[iM46088d + 2] == 1 && bArrM46087c[iM46088d + 3] == 15) {
                        return new Pair(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArrM46087c, iM46088d, bArrM46087c.length)));
                    }
                }
                throw C4250ch.m46849a("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw C4250ch.m46849a("Error parsing FourCC private data", null);
            }
        }

        /* JADX INFO: renamed from: a */
        private static List m53817a(byte[] bArr) throws C4250ch {
            int i3;
            int i4;
            try {
                if (bArr[0] != 2) {
                    throw C4250ch.m46849a("Error parsing vorbis codec private", null);
                }
                int i5 = 1;
                int i6 = 0;
                while (true) {
                    i3 = bArr[i5] & 255;
                    if (i3 != 255) {
                        break;
                    }
                    i6 += 255;
                    i5++;
                }
                int i7 = i5 + 1;
                int i8 = i6 + i3;
                int i9 = 0;
                while (true) {
                    i4 = bArr[i7] & 255;
                    if (i4 != 255) {
                        break;
                    }
                    i9 += 255;
                    i7++;
                }
                int i10 = i7 + 1;
                int i11 = i9 + i4;
                if (bArr[i10] != 1) {
                    throw C4250ch.m46849a("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i8];
                System.arraycopy(bArr, i10, bArr2, 0, i8);
                int i12 = i10 + i8;
                if (bArr[i12] != 3) {
                    throw C4250ch.m46849a("Error parsing vorbis codec private", null);
                }
                int i13 = i12 + i11;
                if (bArr[i13] != 5) {
                    throw C4250ch.m46849a("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i13];
                System.arraycopy(bArr, i13, bArr3, 0, bArr.length - i13);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw C4250ch.m46849a("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m53818a() {
            AbstractC4198b1.m46363a(this.f60387X);
        }

        /* JADX INFO: renamed from: a */
        private byte[] m53820a(String str) throws C4250ch {
            byte[] bArr = this.f60399k;
            if (bArr != null) {
                return bArr;
            }
            throw C4250ch.m46849a("Missing CodecPrivate for codec " + str, null);
        }

        /* JADX INFO: renamed from: b */
        private static boolean m53822b(C4177ah c4177ah) throws C4250ch {
            try {
                int iM46106r = c4177ah.m46106r();
                if (iM46106r == 1) {
                    return true;
                }
                if (iM46106r != 65534) {
                    return false;
                }
                c4177ah.m46093f(24);
                return c4177ah.m46107s() == C5275xc.f60308f0.getMostSignificantBits() && c4177ah.m46107s() == C5275xc.f60308f0.getLeastSignificantBits();
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw C4250ch.m46849a("Error parsing MS/ACM codec private", null);
            }
        }

        /* JADX INFO: renamed from: b */
        private byte[] m53823b() {
            if (this.f60367D == -1.0f || this.f60368E == -1.0f || this.f60369F == -1.0f || this.f60370G == -1.0f || this.f60371H == -1.0f || this.f60372I == -1.0f || this.f60373J == -1.0f || this.f60374K == -1.0f || this.f60375L == -1.0f || this.f60376M == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.f60367D * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f60368E * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f60369F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f60370G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f60371H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f60372I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f60373J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f60374K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.f60375L + 0.5f));
            byteBufferOrder.putShort((short) (this.f60376M + 0.5f));
            byteBufferOrder.putShort((short) this.f60365B);
            byteBufferOrder.putShort((short) this.f60366C);
            return bArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:153:0x0294 A[PHI: r11
          0x0294: PHI (r11v12 int) = (r11v0 int), (r11v10 int), (r11v13 int) binds: [B:161:0x02c5, B:158:0x02a1, B:150:0x0273] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:200:0x0418  */
        /* JADX WARN: Code duplicated, block: B:205:0x042d  */
        /* JADX WARN: Code duplicated, block: B:206:0x042f  */
        /* JADX WARN: Code duplicated, block: B:209:0x043c  */
        /* JADX WARN: Code duplicated, block: B:210:0x044e  */
        /* JADX WARN: Code duplicated, block: B:212:0x0454  */
        /* JADX WARN: Code duplicated, block: B:214:0x0458  */
        /* JADX WARN: Code duplicated, block: B:216:0x045d  */
        /* JADX WARN: Code duplicated, block: B:219:0x0465  */
        /* JADX WARN: Code duplicated, block: B:221:0x046a  */
        /* JADX WARN: Code duplicated, block: B:224:0x046f  */
        /* JADX WARN: Code duplicated, block: B:227:0x047f  */
        /* JADX WARN: Code duplicated, block: B:230:0x0485  */
        /* JADX WARN: Code duplicated, block: B:233:0x0499  */
        /* JADX WARN: Code duplicated, block: B:238:0x04b9  */
        /* JADX WARN: Code duplicated, block: B:257:0x0505  */
        /* JADX WARN: Code duplicated, block: B:259:0x052b  */
        /* JADX WARN: Code duplicated, block: B:261:0x0531  */
        /* JADX WARN: Code duplicated, block: B:274:0x0555  */
        /* JADX WARN: Code duplicated, block: B:4:0x0027  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: a */
        public void m53824a(InterfaceC4575l8 interfaceC4575l8, int i3) throws C4250ch {
            byte b3;
            int i4;
            List listSingletonList;
            String str;
            String str2;
            String str3;
            int i5;
            List list;
            String str4;
            String str5;
            String str6;
            int i6;
            byte[] bArr;
            int i7;
            C4318e9.b bVar;
            int iIntValue;
            int i8;
            float f3;
            int i9;
            int i10;
            int i11;
            C5232w6 c5232w6M53372a;
            String str7 = this.f60390b;
            str7.hashCode();
            int iM53983d = 4;
            int i12 = 3;
            String str8 = MimeTypes.AUDIO_RAW;
            switch (str7.hashCode()) {
                case -2095576542:
                    if (!str7.equals("V_MPEG4/ISO/AP")) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case -2095575984:
                    if (!str7.equals("V_MPEG4/ISO/SP")) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                case -1985379776:
                    if (!str7.equals("A_MS/ACM")) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case -1784763192:
                    if (!str7.equals("A_TRUEHD")) {
                        b3 = -1;
                    } else {
                        b3 = 3;
                    }
                    break;
                case -1730367663:
                    if (!str7.equals("A_VORBIS")) {
                        b3 = -1;
                    } else {
                        b3 = 4;
                    }
                    break;
                case -1482641358:
                    if (!str7.equals("A_MPEG/L2")) {
                        b3 = -1;
                    } else {
                        b3 = 5;
                    }
                    break;
                case -1482641357:
                    if (!str7.equals("A_MPEG/L3")) {
                        b3 = -1;
                    } else {
                        b3 = 6;
                    }
                    break;
                case -1373388978:
                    if (!str7.equals("V_MS/VFW/FOURCC")) {
                        b3 = -1;
                    } else {
                        b3 = 7;
                    }
                    break;
                case -933872740:
                    if (!str7.equals("S_DVBSUB")) {
                        b3 = -1;
                    } else {
                        b3 = 8;
                    }
                    break;
                case -538363189:
                    if (!str7.equals("V_MPEG4/ISO/ASP")) {
                        b3 = -1;
                    } else {
                        b3 = 9;
                    }
                    break;
                case -538363109:
                    if (!str7.equals("V_MPEG4/ISO/AVC")) {
                        b3 = -1;
                    } else {
                        b3 = 10;
                    }
                    break;
                case -425012669:
                    if (!str7.equals("S_VOBSUB")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52493VT;
                    }
                    break;
                case -356037306:
                    if (!str7.equals("A_DTS/LOSSLESS")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52482FF;
                    }
                    break;
                case 62923557:
                    if (!str7.equals("A_AAC")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52480CR;
                    }
                    break;
                case 62923603:
                    if (!str7.equals("A_AC3")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52490SO;
                    }
                    break;
                case 62927045:
                    if (!str7.equals("A_DTS")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52489SI;
                    }
                    break;
                case 82318131:
                    if (!str7.equals("V_AV1")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.DLE;
                    }
                    break;
                case 82338133:
                    if (!str7.equals("V_VP8")) {
                        b3 = -1;
                    } else {
                        b3 = 17;
                    }
                    break;
                case 82338134:
                    if (!str7.equals("V_VP9")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.DC2;
                    }
                    break;
                case 99146302:
                    if (!str7.equals("S_HDMV/PGS")) {
                        b3 = -1;
                    } else {
                        b3 = 19;
                    }
                    break;
                case 444813526:
                    if (!str7.equals("V_THEORA")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.DC4;
                    }
                    break;
                case 542569478:
                    if (!str7.equals("A_DTS/EXPRESS")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.NAK;
                    }
                    break;
                case 635596514:
                    if (!str7.equals("A_PCM/FLOAT/IEEE")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.SYN;
                    }
                    break;
                case 725948237:
                    if (!str7.equals("A_PCM/INT/BIG")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.ETB;
                    }
                    break;
                case 725957860:
                    if (!str7.equals("A_PCM/INT/LIT")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.CAN;
                    }
                    break;
                case 738597099:
                    if (!str7.equals("S_TEXT/ASS")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52481EM;
                    }
                    break;
                case 855502857:
                    if (!str7.equals("V_MPEGH/ISO/HEVC")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.SUB;
                    }
                    break;
                case 1422270023:
                    if (!str7.equals("S_TEXT/UTF8")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.ESC;
                    }
                    break;
                case 1809237540:
                    if (!str7.equals("V_MPEG2")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52483FS;
                    }
                    break;
                case 1950749482:
                    if (!str7.equals("A_EAC3")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52484GS;
                    }
                    break;
                case 1950789798:
                    if (!str7.equals("A_FLAC")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52488RS;
                    }
                    break;
                case 1951062397:
                    if (!str7.equals("A_OPUS")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52492US;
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
                    byte[] bArr2 = this.f60399k;
                    listSingletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                    str = MimeTypes.VIDEO_MP4V;
                    iM53983d = -1;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str9 = str5;
                    str3 = str6;
                    str2 = str9;
                    bArr = this.f60377N;
                    if (bArr != null && (c5232w6M53372a = C5232w6.m53372a(new C4177ah(bArr))) != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z2 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i13 = (z2 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue || (i9 = this.f60404p) == iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = (this.f60402n * i8) / (this.f60401m * i9);
                        }
                        C4899r3 c4899r3 = this.f60412x ? new C4899r3(this.f60413y, this.f60364A, this.f60414z, m53823b()) : null;
                        if (this.f60389a != null && C5275xc.f60309g0.containsKey(this.f60389a)) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0 || Float.compare(this.f60407s, 0.0f) != 0 || Float.compare(this.f60408t, 0.0f) != 0) {
                            i4 = iIntValue;
                        } else if (Float.compare(this.f60409u, 0.0f) != 0) {
                            if (Float.compare(this.f60408t, 90.0f) == 0) {
                                i4 = 90;
                            } else if (Float.compare(this.f60408t, -180.0f) == 0 || Float.compare(this.f60408t, 180.0f) == 0) {
                                i4 = 180;
                            } else if (Float.compare(this.f60408t, -90.0f) == 0) {
                                i4 = 270;
                            } else {
                                i4 = iIntValue;
                            }
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2) && !MimeTypes.TEXT_SSA.equals(str2) && !MimeTypes.APPLICATION_VOBSUB.equals(str2) && !MimeTypes.APPLICATION_PGS.equals(str2) && !MimeTypes.APPLICATION_DVBSUBS.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null && !C5275xc.f60309g0.containsKey(this.f60389a)) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i13).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a;
                    interfaceC4883qoMo46151a.mo46621a(c4318e9M47549a);
                    return;
                case 2:
                    i4 = 0;
                    if (m53822b(new C4177ah(m53820a(this.f60390b)))) {
                        int iM53983d2 = AbstractC5288xp.m53983d(this.f60379P);
                        if (iM53983d2 == 0) {
                            AbstractC4791oc.m50452d("MatroskaExtractor", "Unsupported PCM bit depth: " + this.f60379P + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        } else {
                            iM53983d = iM53983d2;
                        }
                        listSingletonList = null;
                        str = str8;
                        str5 = str;
                        str6 = null;
                        i6 = iM53983d;
                        i5 = -1;
                        String str10 = str5;
                        str3 = str6;
                        str2 = str10;
                        bArr = this.f60377N;
                        if (bArr != null) {
                            str3 = c5232w6M53372a.f60016c;
                            str2 = "video/dolby-vision";
                        }
                        boolean z3 = this.f60385V;
                        if (this.f60384U) {
                            i7 = 2;
                        } else {
                            i7 = 0;
                        }
                        int i14 = (z3 ? 1 : 0) | i7;
                        bVar = new C4318e9.b();
                        if (AbstractC4435hf.m48541g(str2)) {
                            bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                            i12 = 1;
                        } else if (AbstractC4435hf.m48543i(str2)) {
                            if (this.f60405q == 0) {
                                i10 = this.f60403o;
                                iIntValue = -1;
                                if (i10 == -1) {
                                    i10 = this.f60401m;
                                }
                                this.f60403o = i10;
                                i11 = this.f60404p;
                                if (i11 == -1) {
                                    i11 = this.f60402n;
                                }
                                this.f60404p = i11;
                            } else {
                                iIntValue = -1;
                            }
                            i8 = this.f60403o;
                            if (i8 != iIntValue) {
                                f3 = -1.0f;
                            } else {
                                f3 = -1.0f;
                            }
                            if (this.f60412x) {
                            }
                            if (this.f60389a != null) {
                                iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                            }
                            if (this.f60406r == 0) {
                                i4 = iIntValue;
                            } else {
                                i4 = iIntValue;
                            }
                            bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                            i12 = 2;
                        } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                            throw C4250ch.m46849a("Unexpected MIME type.", null);
                        }
                        if (this.f60389a != null) {
                            bVar.m47556d(this.f60389a);
                        }
                        C4318e9 c4318e9M47549a2 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i14).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                        InterfaceC4883qo interfaceC4883qoMo46151a2 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                        this.f60387X = interfaceC4883qoMo46151a2;
                        interfaceC4883qoMo46151a2.mo46621a(c4318e9M47549a2);
                        return;
                    }
                    AbstractC4791oc.m50452d("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                    str8 = MimeTypes.AUDIO_UNKNOWN;
                    iM53983d = -1;
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str11 = str5;
                    str3 = str6;
                    str2 = str11;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z4 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i15 = (z4 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a3 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i15).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a3 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a3;
                    interfaceC4883qoMo46151a3.mo46621a(c4318e9M47549a3);
                    return;
                case 3:
                    i4 = 0;
                    this.f60383T = new d();
                    str8 = MimeTypes.AUDIO_TRUEHD;
                    iM53983d = -1;
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str12 = str5;
                    str3 = str6;
                    str2 = str12;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z5 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i16 = (z5 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a4 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i16).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a4 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a4;
                    interfaceC4883qoMo46151a4.mo46621a(c4318e9M47549a4);
                    return;
                case 4:
                    i4 = 0;
                    listSingletonList = m53817a(m53820a(this.f60390b));
                    str2 = MimeTypes.AUDIO_VORBIS;
                    str3 = null;
                    i5 = Segment.SIZE;
                    i6 = -1;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z6 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i17 = (z6 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a5 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i17).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a5 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a5;
                    interfaceC4883qoMo46151a5.mo46621a(c4318e9M47549a5);
                    return;
                case 5:
                    i4 = 0;
                    str2 = MimeTypes.AUDIO_MPEG_L2;
                    listSingletonList = null;
                    str3 = null;
                    i5 = 4096;
                    i6 = -1;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z7 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i18 = (z7 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a6 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i18).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a6 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a6;
                    interfaceC4883qoMo46151a6.mo46621a(c4318e9M47549a6);
                    return;
                case 6:
                    i4 = 0;
                    str2 = MimeTypes.AUDIO_MPEG;
                    listSingletonList = null;
                    str3 = null;
                    i5 = 4096;
                    i6 = -1;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z8 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i19 = (z8 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a7 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i19).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a7 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a7;
                    interfaceC4883qoMo46151a7.mo46621a(c4318e9M47549a7);
                    return;
                case 7:
                    i4 = 0;
                    Pair pairM53815a = m53815a(new C4177ah(m53820a(this.f60390b)));
                    str = (String) pairM53815a.first;
                    listSingletonList = (List) pairM53815a.second;
                    iM53983d = -1;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str13 = str5;
                    str3 = str6;
                    str2 = str13;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z9 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i110 = (z9 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a8 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i110).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a8 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a8;
                    interfaceC4883qoMo46151a8.mo46621a(c4318e9M47549a8);
                    return;
                case 8:
                    byte[] bArr3 = new byte[4];
                    i4 = 0;
                    System.arraycopy(m53820a(this.f60390b), 0, bArr3, 0, 4);
                    listSingletonList = AbstractC4283db.m47260a(bArr3);
                    str = MimeTypes.APPLICATION_DVBSUBS;
                    iM53983d = -1;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str14 = str5;
                    str3 = str6;
                    str2 = str14;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z10 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i111 = (z10 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a9 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i111).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a9 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a9;
                    interfaceC4883qoMo46151a9.mo46621a(c4318e9M47549a9);
                    return;
                case 10:
                    C5227w1 c5227w1M53297b = C5227w1.m53297b(new C4177ah(m53820a(this.f60390b)));
                    list = c5227w1M53297b.f59936a;
                    this.f60388Y = c5227w1M53297b.f59937b;
                    str4 = c5227w1M53297b.f59941f;
                    str5 = "video/avc";
                    i4 = 0;
                    iM53983d = -1;
                    List list2 = list;
                    str6 = str4;
                    listSingletonList = list2;
                    i6 = iM53983d;
                    i5 = -1;
                    String str15 = str5;
                    str3 = str6;
                    str2 = str15;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z11 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i112 = (z11 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a10 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i112).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a10 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a10;
                    interfaceC4883qoMo46151a10.mo46621a(c4318e9M47549a10);
                    return;
                case 11:
                    listSingletonList = AbstractC4283db.m47260a(m53820a(this.f60390b));
                    str = MimeTypes.APPLICATION_VOBSUB;
                    i4 = 0;
                    iM53983d = -1;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str16 = str5;
                    str3 = str6;
                    str2 = str16;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z12 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i113 = (z12 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a11 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i113).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a11 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a11;
                    interfaceC4883qoMo46151a11.mo46621a(c4318e9M47549a11);
                    return;
                case 12:
                    str8 = MimeTypes.AUDIO_DTS_HD;
                    i4 = 0;
                    iM53983d = -1;
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str17 = str5;
                    str3 = str6;
                    str2 = str17;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z13 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i114 = (z13 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a12 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i114).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a12 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a12;
                    interfaceC4883qoMo46151a12.mo46621a(c4318e9M47549a12);
                    return;
                case 13:
                    listSingletonList = Collections.singletonList(m53820a(this.f60390b));
                    AbstractC4118a.b bVarM45718a = AbstractC4118a.m45718a(this.f60399k);
                    this.f60380Q = bVarM45718a.f52793a;
                    this.f60378O = bVarM45718a.f52794b;
                    str6 = bVarM45718a.f52795c;
                    str5 = MimeTypes.AUDIO_AAC;
                    i4 = 0;
                    iM53983d = -1;
                    i6 = iM53983d;
                    i5 = -1;
                    String str18 = str5;
                    str3 = str6;
                    str2 = str18;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z14 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i115 = (z14 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a13 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i115).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a13 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a13;
                    interfaceC4883qoMo46151a13.mo46621a(c4318e9M47549a13);
                    return;
                case 14:
                    str8 = MimeTypes.AUDIO_AC3;
                    i4 = 0;
                    iM53983d = -1;
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str19 = str5;
                    str3 = str6;
                    str2 = str19;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z15 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i116 = (z15 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a14 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i116).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a14 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a14;
                    interfaceC4883qoMo46151a14.mo46621a(c4318e9M47549a14);
                    return;
                case 15:
                case 21:
                    str8 = MimeTypes.AUDIO_DTS;
                    i4 = 0;
                    iM53983d = -1;
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str110 = str5;
                    str3 = str6;
                    str2 = str110;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z16 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i117 = (z16 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a15 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i117).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a15 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a15;
                    interfaceC4883qoMo46151a15.mo46621a(c4318e9M47549a15);
                    return;
                case 16:
                    str8 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                    i4 = 0;
                    iM53983d = -1;
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str111 = str5;
                    str3 = str6;
                    str2 = str111;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z17 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i118 = (z17 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a16 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i118).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a16 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a16;
                    interfaceC4883qoMo46151a16.mo46621a(c4318e9M47549a16);
                    return;
                case 17:
                    str8 = MimeTypes.VIDEO_VP8;
                    i4 = 0;
                    iM53983d = -1;
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str112 = str5;
                    str3 = str6;
                    str2 = str112;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z18 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i119 = (z18 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a17 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i119).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a17 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a17;
                    interfaceC4883qoMo46151a17.mo46621a(c4318e9M47549a17);
                    return;
                case 18:
                    str8 = MimeTypes.VIDEO_VP9;
                    i4 = 0;
                    iM53983d = -1;
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str113 = str5;
                    str3 = str6;
                    str2 = str113;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z19 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1110 = (z19 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a18 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i1110).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a18 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a18;
                    interfaceC4883qoMo46151a18.mo46621a(c4318e9M47549a18);
                    return;
                case 19:
                    str8 = MimeTypes.APPLICATION_PGS;
                    i4 = 0;
                    iM53983d = -1;
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str114 = str5;
                    str3 = str6;
                    str2 = str114;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z110 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1111 = (z110 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a19 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i1111).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a19 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a19;
                    interfaceC4883qoMo46151a19.mo46621a(c4318e9M47549a19);
                    return;
                case 20:
                    str8 = MimeTypes.VIDEO_UNKNOWN;
                    i4 = 0;
                    iM53983d = -1;
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str115 = str5;
                    str3 = str6;
                    str2 = str115;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z111 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1112 = (z111 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a110 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i1112).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a110 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a110;
                    interfaceC4883qoMo46151a110.mo46621a(c4318e9M47549a110);
                    return;
                case 22:
                    if (this.f60379P == 32) {
                        i4 = 0;
                    } else {
                        AbstractC4791oc.m50452d("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + this.f60379P + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        str8 = MimeTypes.AUDIO_UNKNOWN;
                        i4 = 0;
                        iM53983d = -1;
                    }
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str116 = str5;
                    str3 = str6;
                    str2 = str116;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z112 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1113 = (z112 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a111 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i1113).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a111 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a111;
                    interfaceC4883qoMo46151a111.mo46621a(c4318e9M47549a111);
                    return;
                case 23:
                    int i20 = this.f60379P;
                    if (i20 == 8) {
                        i4 = 0;
                        iM53983d = 3;
                    } else if (i20 == 16) {
                        iM53983d = DriveFile.MODE_READ_ONLY;
                        i4 = 0;
                    } else {
                        AbstractC4791oc.m50452d("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + this.f60379P + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        str8 = MimeTypes.AUDIO_UNKNOWN;
                        i4 = 0;
                        iM53983d = -1;
                    }
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str117 = str5;
                    str3 = str6;
                    str2 = str117;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z113 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1114 = (z113 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a112 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i1114).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a112 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a112;
                    interfaceC4883qoMo46151a112.mo46621a(c4318e9M47549a112);
                    return;
                case 24:
                    iM53983d = AbstractC5288xp.m53983d(this.f60379P);
                    if (iM53983d == 0) {
                        AbstractC4791oc.m50452d("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.f60379P + ". Setting mimeType to " + MimeTypes.AUDIO_UNKNOWN);
                        str8 = MimeTypes.AUDIO_UNKNOWN;
                        i4 = 0;
                        iM53983d = -1;
                    } else {
                        i4 = 0;
                    }
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str118 = str5;
                    str3 = str6;
                    str2 = str118;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z114 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1115 = (z114 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a113 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i1115).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a113 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a113;
                    interfaceC4883qoMo46151a113.mo46621a(c4318e9M47549a113);
                    return;
                case 25:
                    listSingletonList = AbstractC4283db.m47261a(C5275xc.f60306d0, m53820a(this.f60390b));
                    str = MimeTypes.TEXT_SSA;
                    i4 = 0;
                    iM53983d = -1;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str119 = str5;
                    str3 = str6;
                    str2 = str119;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z115 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1116 = (z115 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a114 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i1116).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a114 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a114;
                    interfaceC4883qoMo46151a114.mo46621a(c4318e9M47549a114);
                    return;
                case 26:
                    C4752na c4752naM50223a = C4752na.m50223a(new C4177ah(m53820a(this.f60390b)));
                    list = c4752naM50223a.f56883a;
                    this.f60388Y = c4752naM50223a.f56884b;
                    str4 = c4752naM50223a.f56885c;
                    str5 = "video/hevc";
                    i4 = 0;
                    iM53983d = -1;
                    List list3 = list;
                    str6 = str4;
                    listSingletonList = list3;
                    i6 = iM53983d;
                    i5 = -1;
                    String str1110 = str5;
                    str3 = str6;
                    str2 = str1110;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z116 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1117 = (z116 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a115 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i1117).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a115 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a115;
                    interfaceC4883qoMo46151a115.mo46621a(c4318e9M47549a115);
                    return;
                case 27:
                    str8 = MimeTypes.APPLICATION_SUBRIP;
                    i4 = 0;
                    iM53983d = -1;
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str1111 = str5;
                    str3 = str6;
                    str2 = str1111;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z117 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1118 = (z117 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a116 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i1118).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a116 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a116;
                    interfaceC4883qoMo46151a116.mo46621a(c4318e9M47549a116);
                    return;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    str8 = MimeTypes.VIDEO_MPEG2;
                    i4 = 0;
                    iM53983d = -1;
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str1112 = str5;
                    str3 = str6;
                    str2 = str1112;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z118 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i1119 = (z118 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a117 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i1119).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a117 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a117;
                    interfaceC4883qoMo46151a117.mo46621a(c4318e9M47549a117);
                    return;
                case 29:
                    str8 = MimeTypes.AUDIO_E_AC3;
                    i4 = 0;
                    iM53983d = -1;
                    listSingletonList = null;
                    str = str8;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str1113 = str5;
                    str3 = str6;
                    str2 = str1113;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z119 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i11110 = (z119 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a118 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i11110).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a118 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a118;
                    interfaceC4883qoMo46151a118.mo46621a(c4318e9M47549a118);
                    return;
                case 30:
                    listSingletonList = Collections.singletonList(m53820a(this.f60390b));
                    str = MimeTypes.AUDIO_FLAC;
                    i4 = 0;
                    iM53983d = -1;
                    str5 = str;
                    str6 = null;
                    i6 = iM53983d;
                    i5 = -1;
                    String str1114 = str5;
                    str3 = str6;
                    str2 = str1114;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z1110 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i11111 = (z1110 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a119 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i11111).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a119 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a119;
                    interfaceC4883qoMo46151a119.mo46621a(c4318e9M47549a119);
                    return;
                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                    listSingletonList = new ArrayList(3);
                    listSingletonList.add(m53820a(this.f60390b));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.f60381R).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.f60382S).array());
                    str2 = MimeTypes.AUDIO_OPUS;
                    str3 = null;
                    i4 = 0;
                    i5 = 5760;
                    i6 = -1;
                    bArr = this.f60377N;
                    if (bArr != null) {
                        str3 = c5232w6M53372a.f60016c;
                        str2 = "video/dolby-vision";
                    }
                    boolean z1111 = this.f60385V;
                    if (this.f60384U) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    int i11112 = (z1111 ? 1 : 0) | i7;
                    bVar = new C4318e9.b();
                    if (AbstractC4435hf.m48541g(str2)) {
                        bVar.m47553c(this.f60378O).m47568n(this.f60380Q).m47564j(i6);
                        i12 = 1;
                    } else if (AbstractC4435hf.m48543i(str2)) {
                        if (this.f60405q == 0) {
                            i10 = this.f60403o;
                            iIntValue = -1;
                            if (i10 == -1) {
                                i10 = this.f60401m;
                            }
                            this.f60403o = i10;
                            i11 = this.f60404p;
                            if (i11 == -1) {
                                i11 = this.f60402n;
                            }
                            this.f60404p = i11;
                        } else {
                            iIntValue = -1;
                        }
                        i8 = this.f60403o;
                        if (i8 != iIntValue) {
                            f3 = -1.0f;
                        } else {
                            f3 = -1.0f;
                        }
                        if (this.f60412x) {
                        }
                        if (this.f60389a != null) {
                            iIntValue = ((Integer) C5275xc.f60309g0.get(this.f60389a)).intValue();
                        }
                        if (this.f60406r == 0) {
                            i4 = iIntValue;
                        } else {
                            i4 = iIntValue;
                        }
                        bVar.m47571q(this.f60401m).m47561g(this.f60402n).m47550b(f3).m47567m(i4).m47548a(this.f60410v).m47570p(this.f60411w).m47544a(c4899r3);
                        i12 = 2;
                    } else if (!MimeTypes.APPLICATION_SUBRIP.equals(str2)) {
                        throw C4250ch.m46849a("Unexpected MIME type.", null);
                    }
                    if (this.f60389a != null) {
                        bVar.m47556d(this.f60389a);
                    }
                    C4318e9 c4318e9M47549a1110 = bVar.m47562h(i3).m47560f(str2).m47563i(i5).m47558e(this.f60386W).m47569o(i11112).m47547a(listSingletonList).m47546a(str3).m47545a(this.f60400l).m47549a();
                    InterfaceC4883qo interfaceC4883qoMo46151a1110 = interfaceC4575l8.mo46151a(this.f60391c, i12);
                    this.f60387X = interfaceC4883qoMo46151a1110;
                    interfaceC4883qoMo46151a1110.mo46621a(c4318e9M47549a1110);
                    return;
                default:
                    throw C4250ch.m46849a("Unrecognized codec identifier.", null);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m53825c() {
            d dVar = this.f60383T;
            if (dVar != null) {
                dVar.m53829a(this);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m53826d() {
            d dVar = this.f60383T;
            if (dVar != null) {
                dVar.m53827a();
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.xc$d */
    private static final class d {

        /* JADX INFO: renamed from: a */
        private final byte[] f60415a = new byte[10];

        /* JADX INFO: renamed from: b */
        private boolean f60416b;

        /* JADX INFO: renamed from: c */
        private int f60417c;

        /* JADX INFO: renamed from: d */
        private long f60418d;

        /* JADX INFO: renamed from: e */
        private int f60419e;

        /* JADX INFO: renamed from: f */
        private int f60420f;

        /* JADX INFO: renamed from: g */
        private int f60421g;

        /* JADX INFO: renamed from: a */
        public void m53827a() {
            this.f60416b = false;
            this.f60417c = 0;
        }

        /* JADX INFO: renamed from: a */
        public void m53828a(InterfaceC4538k8 interfaceC4538k8) {
            if (this.f60416b) {
                return;
            }
            interfaceC4538k8.mo45811c(this.f60415a, 0, 10);
            interfaceC4538k8.mo45807b();
            if (AbstractC4529k.m49152b(this.f60415a) == 0) {
                return;
            }
            this.f60416b = true;
        }

        /* JADX INFO: renamed from: a */
        public void m53829a(c cVar) {
            if (this.f60417c > 0) {
                cVar.f60387X.mo46617a(this.f60418d, this.f60419e, this.f60420f, this.f60421g, cVar.f60398j);
                this.f60417c = 0;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m53830a(c cVar, long j3, int i3, int i4, int i5) {
            if (this.f60416b) {
                int i6 = this.f60417c;
                int i7 = i6 + 1;
                this.f60417c = i7;
                if (i6 == 0) {
                    this.f60418d = j3;
                    this.f60419e = i3;
                    this.f60420f = 0;
                }
                this.f60420f += i4;
                this.f60421g = i5;
                if (i7 >= 16) {
                    m53829a(cVar);
                }
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f60309g0 = Collections.unmodifiableMap(map);
    }

    public C5275xc() {
        this(0);
    }

    public C5275xc(int i3) {
        this(new C5342z5(), i3);
    }

    C5275xc(InterfaceC4786o7 interfaceC4786o7, int i3) {
        this.f60353q = -1L;
        this.f60354r = C16907C.TIME_UNSET;
        this.f60355s = C16907C.TIME_UNSET;
        this.f60356t = C16907C.TIME_UNSET;
        this.f60362z = -1L;
        this.f60310A = -1L;
        this.f60311B = C16907C.TIME_UNSET;
        this.f60336a = interfaceC4786o7;
        interfaceC4786o7.mo50377a(new b());
        this.f60340d = (i3 & 1) == 0;
        this.f60338b = new C5362zp();
        this.f60339c = new SparseArray();
        this.f60343g = new C4177ah(4);
        this.f60344h = new C4177ah(ByteBuffer.allocate(4).putInt(-1).array());
        this.f60345i = new C4177ah(4);
        this.f60341e = new C4177ah(AbstractC5315yf.f60657a);
        this.f60342f = new C4177ah(4);
        this.f60346j = new C4177ah();
        this.f60347k = new C4177ah();
        this.f60348l = new C4177ah(8);
        this.f60349m = new C4177ah();
        this.f60350n = new C4177ah();
        this.f60321L = new int[1];
    }

    /* JADX INFO: renamed from: a */
    private int m53780a(InterfaceC4538k8 interfaceC4538k8, InterfaceC4883qo interfaceC4883qo, int i3) {
        int iM46076a = this.f60346j.m46076a();
        if (iM46076a <= 0) {
            return interfaceC4883qo.mo46614a((InterfaceC4351f5) interfaceC4538k8, i3, false);
        }
        int iMin = Math.min(i3, iM46076a);
        interfaceC4883qo.mo46618a(this.f60346j, iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: a */
    private int m53781a(InterfaceC4538k8 interfaceC4538k8, c cVar, int i3) throws C4250ch {
        int i4;
        if ("S_TEXT/UTF8".equals(cVar.f60390b)) {
            m53786a(interfaceC4538k8, f60305c0, i3);
            return m53800f();
        }
        if ("S_TEXT/ASS".equals(cVar.f60390b)) {
            m53786a(interfaceC4538k8, f60307e0, i3);
            return m53800f();
        }
        InterfaceC4883qo interfaceC4883qo = cVar.f60387X;
        if (!this.f60330U) {
            if (cVar.f60396h) {
                this.f60324O &= -1073741825;
                if (!this.f60331V) {
                    interfaceC4538k8.mo45813d(this.f60343g.m46087c(), 0, 1);
                    this.f60327R++;
                    if ((this.f60343g.m46087c()[0] & 128) == 128) {
                        throw C4250ch.m46849a("Extension bit is set in signal byte", null);
                    }
                    this.f60334Y = this.f60343g.m46087c()[0];
                    this.f60331V = true;
                }
                byte b3 = this.f60334Y;
                if ((b3 & 1) == 1) {
                    boolean z2 = (b3 & 2) == 2;
                    this.f60324O |= 1073741824;
                    if (!this.f60335Z) {
                        interfaceC4538k8.mo45813d(this.f60348l.m46087c(), 0, 8);
                        this.f60327R += 8;
                        this.f60335Z = true;
                        this.f60343g.m46087c()[0] = (byte) ((z2 ? 128 : 0) | 8);
                        this.f60343g.m46093f(0);
                        interfaceC4883qo.mo46619a(this.f60343g, 1, 1);
                        this.f60328S++;
                        this.f60348l.m46093f(0);
                        interfaceC4883qo.mo46619a(this.f60348l, 8, 1);
                        this.f60328S += 8;
                    }
                    if (z2) {
                        if (!this.f60332W) {
                            interfaceC4538k8.mo45813d(this.f60343g.m46087c(), 0, 1);
                            this.f60327R++;
                            this.f60343g.m46093f(0);
                            this.f60333X = this.f60343g.m46111w();
                            this.f60332W = true;
                        }
                        int i5 = this.f60333X * 4;
                        this.f60343g.m46089d(i5);
                        interfaceC4538k8.mo45813d(this.f60343g.m46087c(), 0, i5);
                        this.f60327R += i5;
                        short s2 = (short) ((this.f60333X / 2) + 1);
                        int i6 = (s2 * 6) + 2;
                        ByteBuffer byteBuffer = this.f60351o;
                        if (byteBuffer == null || byteBuffer.capacity() < i6) {
                            this.f60351o = ByteBuffer.allocate(i6);
                        }
                        this.f60351o.position(0);
                        this.f60351o.putShort(s2);
                        int i7 = 0;
                        int i8 = 0;
                        while (true) {
                            i4 = this.f60333X;
                            if (i7 >= i4) {
                                break;
                            }
                            int iM46072A = this.f60343g.m46072A();
                            if (i7 % 2 == 0) {
                                this.f60351o.putShort((short) (iM46072A - i8));
                            } else {
                                this.f60351o.putInt(iM46072A - i8);
                            }
                            i7++;
                            i8 = iM46072A;
                        }
                        int i9 = (i3 - this.f60327R) - i8;
                        if (i4 % 2 == 1) {
                            this.f60351o.putInt(i9);
                        } else {
                            this.f60351o.putShort((short) i9);
                            this.f60351o.putInt(0);
                        }
                        this.f60349m.m46082a(this.f60351o.array(), i6);
                        interfaceC4883qo.mo46619a(this.f60349m, i6, 1);
                        this.f60328S += i6;
                    }
                }
            } else {
                byte[] bArr = cVar.f60397i;
                if (bArr != null) {
                    this.f60346j.m46082a(bArr, bArr.length);
                }
            }
            if (cVar.f60394f > 0) {
                this.f60324O |= DriveFile.MODE_READ_ONLY;
                this.f60350n.m46089d(0);
                this.f60343g.m46089d(4);
                this.f60343g.m46087c()[0] = (byte) ((i3 >> 24) & 255);
                this.f60343g.m46087c()[1] = (byte) ((i3 >> 16) & 255);
                this.f60343g.m46087c()[2] = (byte) ((i3 >> 8) & 255);
                this.f60343g.m46087c()[3] = (byte) (i3 & 255);
                interfaceC4883qo.mo46619a(this.f60343g, 4, 2);
                this.f60328S += 4;
            }
            this.f60330U = true;
        }
        int iM46090e = i3 + this.f60346j.m46090e();
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f60390b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f60390b)) {
            if (cVar.f60383T != null) {
                AbstractC4198b1.m46369b(this.f60346j.m46090e() == 0);
                cVar.f60383T.m53828a(interfaceC4538k8);
            }
            while (true) {
                int i10 = this.f60327R;
                if (i10 >= iM46090e) {
                    break;
                }
                int iM53780a = m53780a(interfaceC4538k8, interfaceC4883qo, iM46090e - i10);
                this.f60327R += iM53780a;
                this.f60328S += iM53780a;
            }
        } else {
            byte[] bArrM46087c = this.f60342f.m46087c();
            bArrM46087c[0] = 0;
            bArrM46087c[1] = 0;
            bArrM46087c[2] = 0;
            int i11 = cVar.f60388Y;
            int i12 = 4 - i11;
            while (this.f60327R < iM46090e) {
                int i13 = this.f60329T;
                if (i13 == 0) {
                    m53787a(interfaceC4538k8, bArrM46087c, i12, i11);
                    this.f60327R += i11;
                    this.f60342f.m46093f(0);
                    this.f60329T = this.f60342f.m46072A();
                    this.f60341e.m46093f(0);
                    interfaceC4883qo.mo46618a(this.f60341e, 4);
                    this.f60328S += 4;
                } else {
                    int iM53780a2 = m53780a(interfaceC4538k8, interfaceC4883qo, i13);
                    this.f60327R += iM53780a2;
                    this.f60328S += iM53780a2;
                    this.f60329T -= iM53780a2;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f60390b)) {
            this.f60344h.m46093f(0);
            interfaceC4883qo.mo46618a(this.f60344h, 4);
            this.f60328S += 4;
        }
        return m53800f();
    }

    /* JADX INFO: renamed from: a */
    private long m53782a(long j3) throws C4250ch {
        long j4 = this.f60354r;
        if (j4 != C16907C.TIME_UNSET) {
            return AbstractC5288xp.m53977c(j3, j4, 1000L);
        }
        throw C4250ch.m46849a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC4476ij m53783a(C4871qc c4871qc, C4871qc c4871qc2) {
        int i3;
        if (this.f60353q == -1 || this.f60356t == C16907C.TIME_UNSET || c4871qc == null || c4871qc.m50833a() == 0 || c4871qc2 == null || c4871qc2.m50833a() != c4871qc.m50833a()) {
            return new InterfaceC4476ij.b(this.f60356t);
        }
        int iM50833a = c4871qc.m50833a();
        int[] iArrCopyOf = new int[iM50833a];
        long[] jArrCopyOf = new long[iM50833a];
        long[] jArrCopyOf2 = new long[iM50833a];
        long[] jArrCopyOf3 = new long[iM50833a];
        int i4 = 0;
        for (int i5 = 0; i5 < iM50833a; i5++) {
            jArrCopyOf3[i5] = c4871qc.m50834a(i5);
            jArrCopyOf[i5] = this.f60353q + c4871qc2.m50834a(i5);
        }
        while (true) {
            i3 = iM50833a - 1;
            if (i4 >= i3) {
                break;
            }
            int i6 = i4 + 1;
            iArrCopyOf[i4] = (int) (jArrCopyOf[i6] - jArrCopyOf[i4]);
            jArrCopyOf2[i4] = jArrCopyOf3[i6] - jArrCopyOf3[i4];
            i4 = i6;
        }
        iArrCopyOf[i3] = (int) ((this.f60353q + this.f60352p) - jArrCopyOf[i3]);
        long j3 = this.f60356t - jArrCopyOf3[i3];
        jArrCopyOf2[i3] = j3;
        if (j3 <= 0) {
            AbstractC4791oc.m50452d("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j3);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i3);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i3);
        }
        return new C4386g3(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    /* JADX INFO: renamed from: a */
    private void m53784a(int i3) throws C4250ch {
        if (this.f60312C == null || this.f60313D == null) {
            throw C4250ch.m46849a("Element " + i3 + " must be in a Cues", null);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53785a(InterfaceC4538k8 interfaceC4538k8, int i3) {
        if (this.f60343g.m46090e() >= i3) {
            return;
        }
        if (this.f60343g.m46084b() < i3) {
            C4177ah c4177ah = this.f60343g;
            c4177ah.m46079a(Math.max(c4177ah.m46084b() * 2, i3));
        }
        interfaceC4538k8.mo45813d(this.f60343g.m46087c(), this.f60343g.m46090e(), i3 - this.f60343g.m46090e());
        this.f60343g.m46091e(i3);
    }

    /* JADX INFO: renamed from: a */
    private void m53786a(InterfaceC4538k8 interfaceC4538k8, byte[] bArr, int i3) {
        int length = bArr.length + i3;
        if (this.f60347k.m46084b() < length) {
            this.f60347k.m46081a(Arrays.copyOf(bArr, length + i3));
        } else {
            System.arraycopy(bArr, 0, this.f60347k.m46087c(), 0, bArr.length);
        }
        interfaceC4538k8.mo45813d(this.f60347k.m46087c(), bArr.length, i3);
        this.f60347k.m46093f(0);
        this.f60347k.m46091e(length);
    }

    /* JADX INFO: renamed from: a */
    private void m53787a(InterfaceC4538k8 interfaceC4538k8, byte[] bArr, int i3, int i4) {
        int iMin = Math.min(i4, this.f60346j.m46076a());
        interfaceC4538k8.mo45813d(bArr, i3 + iMin, i4 - iMin);
        if (iMin > 0) {
            this.f60346j.m46083a(bArr, i3, iMin);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53788a(c cVar, long j3, int i3, int i4, int i5) {
        d dVar = cVar.f60383T;
        if (dVar != null) {
            dVar.m53830a(cVar, j3, i3, i4, i5);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f60390b) || "S_TEXT/ASS".equals(cVar.f60390b)) {
                if (this.f60320K > 1) {
                    AbstractC4791oc.m50452d("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j4 = this.f60318I;
                    if (j4 == C16907C.TIME_UNSET) {
                        AbstractC4791oc.m50452d("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        m53789a(cVar.f60390b, j4, this.f60347k.m46087c());
                        for (int iM46088d = this.f60347k.m46088d(); iM46088d < this.f60347k.m46090e(); iM46088d++) {
                            if (this.f60347k.m46087c()[iM46088d] == 0) {
                                this.f60347k.m46091e(iM46088d);
                                break;
                            }
                        }
                        InterfaceC4883qo interfaceC4883qo = cVar.f60387X;
                        C4177ah c4177ah = this.f60347k;
                        interfaceC4883qo.mo46618a(c4177ah, c4177ah.m46090e());
                        i4 += this.f60347k.m46090e();
                    }
                }
            }
            if ((268435456 & i3) != 0) {
                if (this.f60320K > 1) {
                    i3 &= -268435457;
                } else {
                    int iM46090e = this.f60350n.m46090e();
                    cVar.f60387X.mo46619a(this.f60350n, iM46090e, 2);
                    i4 += iM46090e;
                }
            }
            cVar.f60387X.mo46617a(j3, i3, i4, i5, cVar.f60398j);
        }
        this.f60315F = true;
    }

    /* JADX INFO: renamed from: a */
    private static void m53789a(String str, long j3, byte[] bArr) {
        byte[] bArrM53792a;
        int i3;
        str.hashCode();
        if (str.equals("S_TEXT/ASS")) {
            bArrM53792a = m53792a(j3, "%01d:%02d:%02d:%02d", 10000L);
            i3 = 21;
        } else {
            if (!str.equals("S_TEXT/UTF8")) {
                throw new IllegalArgumentException();
            }
            bArrM53792a = m53792a(j3, "%02d:%02d:%02d,%03d", 1000L);
            i3 = 19;
        }
        System.arraycopy(bArrM53792a, 0, bArr, i3, bArrM53792a.length);
    }

    /* JADX INFO: renamed from: a */
    private boolean m53790a(C5132th c5132th, long j3) {
        if (this.f60361y) {
            this.f60310A = j3;
            c5132th.f59257a = this.f60362z;
            this.f60361y = false;
            return true;
        }
        if (this.f60358v) {
            long j4 = this.f60310A;
            if (j4 != -1) {
                c5132th.f59257a = j4;
                this.f60310A = -1L;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    private static boolean m53791a(String str) {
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
            case 1422270023:
                if (str.equals("S_TEXT/UTF8")) {
                    b3 = Ascii.ESC;
                }
                break;
            case 1809237540:
                if (str.equals("V_MPEG2")) {
                    b3 = Ascii.f52483FS;
                }
                break;
            case 1950749482:
                if (str.equals("A_EAC3")) {
                    b3 = Ascii.f52484GS;
                }
                break;
            case 1950789798:
                if (str.equals("A_FLAC")) {
                    b3 = Ascii.f52488RS;
                }
                break;
            case 1951062397:
                if (str.equals("A_OPUS")) {
                    b3 = Ascii.f52492US;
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
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m53792a(long j3, String str, long j4) {
        AbstractC4198b1.m46366a(j3 != C16907C.TIME_UNSET);
        int i3 = (int) (j3 / 3600000000L);
        long j5 = j3 - (((long) (i3 * 3600)) * 1000000);
        int i4 = (int) (j5 / 60000000);
        long j6 = j5 - (((long) (i4 * 60)) * 1000000);
        int i5 = (int) (j6 / 1000000);
        return AbstractC5288xp.m53982c(String.format(Locale.US, str, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf((int) ((j6 - (((long) i5) * 1000000)) / j4))));
    }

    /* JADX INFO: renamed from: a */
    private static int[] m53793a(int[] iArr, int i3) {
        if (iArr == null) {
            return new int[i3];
        }
        return iArr.length >= i3 ? iArr : new int[Math.max(iArr.length * 2, i3)];
    }

    /* JADX INFO: renamed from: b */
    private void m53794b(int i3) throws C4250ch {
        if (this.f60357u != null) {
            return;
        }
        throw C4250ch.m46849a("Element " + i3 + " must be in a TrackEntry", null);
    }

    /* JADX INFO: renamed from: d */
    private c m53797d(int i3) throws C4250ch {
        m53794b(i3);
        return this.f60357u;
    }

    /* JADX INFO: renamed from: e */
    private void m53799e() {
        AbstractC4198b1.m46368b(this.f60337a0);
    }

    /* JADX INFO: renamed from: f */
    private int m53800f() {
        int i3 = this.f60328S;
        m53802h();
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ InterfaceC4501j8[] m53801g() {
        return new InterfaceC4501j8[]{new C5275xc()};
    }

    /* JADX INFO: renamed from: h */
    private void m53802h() {
        this.f60327R = 0;
        this.f60328S = 0;
        this.f60329T = 0;
        this.f60330U = false;
        this.f60331V = false;
        this.f60332W = false;
        this.f60333X = 0;
        this.f60334Y = (byte) 0;
        this.f60335Z = false;
        this.f60346j.m46089d(0);
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public final int mo47009a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        this.f60315F = false;
        boolean zMo50378a = true;
        while (zMo50378a && !this.f60315F) {
            zMo50378a = this.f60336a.mo50378a(interfaceC4538k8);
            if (zMo50378a && m53790a(c5132th, interfaceC4538k8.mo45814f())) {
                return 1;
            }
        }
        if (zMo50378a) {
            return 0;
        }
        for (int i3 = 0; i3 < this.f60339c.size(); i3++) {
            c cVar = (c) this.f60339c.valueAt(i3);
            cVar.m53818a();
            cVar.m53825c();
        }
        return -1;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public final void mo47010a() {
    }

    /* JADX INFO: renamed from: a */
    protected void m53804a(int i3, double d3) {
        if (i3 == 181) {
            m53797d(i3).f60380Q = (int) d3;
        }
        if (i3 == 17545) {
            this.f60355s = (long) d3;
            return;
        }
        switch (i3) {
            case 21969:
                m53797d(i3).f60367D = (float) d3;
                break;
            case 21970:
                m53797d(i3).f60368E = (float) d3;
                break;
            case 21971:
                m53797d(i3).f60369F = (float) d3;
                break;
            case 21972:
                m53797d(i3).f60370G = (float) d3;
                break;
            case 21973:
                m53797d(i3).f60371H = (float) d3;
                break;
            case 21974:
                m53797d(i3).f60372I = (float) d3;
                break;
            case 21975:
                m53797d(i3).f60373J = (float) d3;
                break;
            case 21976:
                m53797d(i3).f60374K = (float) d3;
                break;
            case 21977:
                m53797d(i3).f60375L = (float) d3;
                break;
            case 21978:
                m53797d(i3).f60376M = (float) d3;
                break;
            default:
                switch (i3) {
                    case 30323:
                        m53797d(i3).f60407s = (float) d3;
                        break;
                    case 30324:
                        m53797d(i3).f60408t = (float) d3;
                        break;
                    case 30325:
                        m53797d(i3).f60409u = (float) d3;
                        break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:99:0x027a  */
    /* JADX INFO: renamed from: a */
    protected void m53805a(int i3, int i4, InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        c cVar;
        c cVar2;
        c cVar3;
        long j3;
        int i5;
        int i6;
        int i7;
        int i8;
        Throwable th = null;
        int i9 = 1;
        int i10 = 0;
        if (i3 != 161 && i3 != 163) {
            if (i3 == 165) {
                if (this.f60316G != 2) {
                    return;
                }
                m53809a((c) this.f60339c.get(this.f60322M), this.f60325P, interfaceC4538k8, i4);
                return;
            }
            if (i3 == 16877) {
                m53810a(m53797d(i3), interfaceC4538k8, i4);
                return;
            }
            if (i3 == 16981) {
                m53794b(i3);
                byte[] bArr = new byte[i4];
                this.f60357u.f60397i = bArr;
                interfaceC4538k8.mo45813d(bArr, 0, i4);
                return;
            }
            if (i3 == 18402) {
                byte[] bArr2 = new byte[i4];
                interfaceC4538k8.mo45813d(bArr2, 0, i4);
                m53797d(i3).f60398j = new InterfaceC4883qo.a(1, bArr2, 0, 0);
                return;
            }
            if (i3 == 21419) {
                Arrays.fill(this.f60345i.m46087c(), (byte) 0);
                interfaceC4538k8.mo45813d(this.f60345i.m46087c(), 4 - i4, i4);
                this.f60345i.m46093f(0);
                this.f60359w = (int) this.f60345i.m46113y();
                return;
            }
            if (i3 == 25506) {
                m53794b(i3);
                byte[] bArr3 = new byte[i4];
                this.f60357u.f60399k = bArr3;
                interfaceC4538k8.mo45813d(bArr3, 0, i4);
                return;
            }
            if (i3 != 30322) {
                throw C4250ch.m46849a("Unexpected id: " + i3, null);
            }
            m53794b(i3);
            byte[] bArr4 = new byte[i4];
            this.f60357u.f60410v = bArr4;
            interfaceC4538k8.mo45813d(bArr4, 0, i4);
            return;
        }
        if (this.f60316G == 0) {
            this.f60322M = (int) this.f60338b.m54531a(interfaceC4538k8, false, true, 8);
            this.f60323N = this.f60338b.m54530a();
            this.f60318I = C16907C.TIME_UNSET;
            this.f60316G = 1;
            this.f60343g.m46089d(0);
        }
        c cVar4 = (c) this.f60339c.get(this.f60322M);
        if (cVar4 == null) {
            interfaceC4538k8.mo45802a(i4 - this.f60323N);
            this.f60316G = 0;
            return;
        }
        cVar4.m53818a();
        if (this.f60316G == 1) {
            m53785a(interfaceC4538k8, 3);
            int i11 = (this.f60343g.m46087c()[2] & 6) >> 1;
            if (i11 == 0) {
                this.f60320K = 1;
                int[] iArrM53793a = m53793a(this.f60321L, 1);
                this.f60321L = iArrM53793a;
                iArrM53793a[0] = (i4 - this.f60323N) - 3;
            } else {
                int i12 = 4;
                m53785a(interfaceC4538k8, 4);
                int i13 = (this.f60343g.m46087c()[3] & 255) + 1;
                this.f60320K = i13;
                int[] iArrM53793a2 = m53793a(this.f60321L, i13);
                this.f60321L = iArrM53793a2;
                if (i11 == 2) {
                    int i14 = (i4 - this.f60323N) - 4;
                    int i15 = this.f60320K;
                    Arrays.fill(iArrM53793a2, 0, i15, i14 / i15);
                } else {
                    if (i11 == 1) {
                        int i16 = 0;
                        int i17 = 0;
                        while (true) {
                            i5 = this.f60320K - 1;
                            if (i16 >= i5) {
                                break;
                            }
                            this.f60321L[i16] = 0;
                            while (true) {
                                i6 = i12 + 1;
                                m53785a(interfaceC4538k8, i6);
                                int i18 = this.f60343g.m46087c()[i12] & 255;
                                int[] iArr = this.f60321L;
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
                        this.f60321L[i5] = ((i4 - this.f60323N) - i12) - i17;
                    } else {
                        if (i11 != 3) {
                            throw C4250ch.m46849a("Unexpected lacing value: " + i11, null);
                        }
                        int i19 = 0;
                        int i20 = 0;
                        while (true) {
                            int i21 = this.f60320K - i9;
                            if (i19 >= i21) {
                                cVar2 = cVar4;
                                this.f60321L[i21] = ((i4 - this.f60323N) - i12) - i20;
                                break;
                            }
                            this.f60321L[i19] = i10;
                            int i22 = i12 + 1;
                            m53785a(interfaceC4538k8, i22);
                            if (this.f60343g.m46087c()[i12] == 0) {
                                throw C4250ch.m46849a("No valid varint length mask found", th);
                            }
                            int i23 = 0;
                            while (true) {
                                if (i23 < 8) {
                                    int i24 = i9 << (7 - i23);
                                    if ((this.f60343g.m46087c()[i12] & i24) != 0) {
                                        int i25 = i22 + i23;
                                        m53785a(interfaceC4538k8, i25);
                                        j3 = (~i24) & this.f60343g.m46087c()[i12] & 255;
                                        while (i22 < i25) {
                                            j3 = (j3 << 8) | ((long) (this.f60343g.m46087c()[i22] & 255));
                                            i22++;
                                            cVar4 = cVar4;
                                        }
                                        cVar3 = cVar4;
                                        if (i19 > 0) {
                                            j3 -= (1 << ((i23 * 7) + 6)) - 1;
                                            i12 = i25;
                                            break;
                                        }
                                        i22 = i25;
                                    } else {
                                        i23++;
                                        i9 = 1;
                                    }
                                } else {
                                    cVar3 = cVar4;
                                    j3 = 0;
                                }
                                i12 = i22;
                                break;
                            }
                            if (j3 < -2147483648L || j3 > 2147483647L) {
                                throw C4250ch.m46849a("EBML lacing sample size out of range.", null);
                            }
                            int i26 = (int) j3;
                            int[] iArr2 = this.f60321L;
                            if (i19 != 0) {
                                i26 += iArr2[i19 - 1];
                            }
                            iArr2[i19] = i26;
                            i20 += i26;
                            i19++;
                            cVar4 = cVar3;
                            th = null;
                            i9 = 1;
                            i10 = 0;
                        }
                    }
                    this.f60317H = this.f60311B + m53782a((this.f60343g.m46087c()[0] << 8) | (this.f60343g.m46087c()[1] & 255));
                    cVar = cVar2;
                    if (cVar.f60392d != 2 || (i3 == 163 && (this.f60343g.m46087c()[2] & 128) == 128)) {
                        i8 = 1;
                    } else {
                        i8 = 0;
                    }
                    this.f60324O = i8;
                    this.f60316G = 2;
                    this.f60319J = 0;
                }
            }
            cVar2 = cVar4;
            this.f60317H = this.f60311B + m53782a((this.f60343g.m46087c()[0] << 8) | (this.f60343g.m46087c()[1] & 255));
            cVar = cVar2;
            if (cVar.f60392d != 2) {
                i8 = 1;
            } else {
                i8 = 1;
            }
            this.f60324O = i8;
            this.f60316G = 2;
            this.f60319J = 0;
        } else {
            cVar = cVar4;
        }
        if (i3 == 163) {
            while (true) {
                int i27 = this.f60319J;
                if (i27 >= this.f60320K) {
                    this.f60316G = 0;
                    return;
                }
                m53788a(cVar, ((long) ((this.f60319J * cVar.f60393e) / 1000)) + this.f60317H, this.f60324O, m53781a(interfaceC4538k8, cVar, this.f60321L[i27]), 0);
                this.f60319J++;
            }
        } else {
            while (true) {
                int i28 = this.f60319J;
                if (i28 >= this.f60320K) {
                    return;
                }
                int[] iArr3 = this.f60321L;
                iArr3[i28] = m53781a(interfaceC4538k8, cVar, iArr3[i28]);
                this.f60319J++;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m53806a(int i3, long j3) throws C4250ch {
        if (i3 == 20529) {
            if (j3 == 0) {
                return;
            }
            throw C4250ch.m46849a("ContentEncodingOrder " + j3 + " not supported", null);
        }
        if (i3 == 20530) {
            if (j3 == 1) {
                return;
            }
            throw C4250ch.m46849a("ContentEncodingScope " + j3 + " not supported", null);
        }
        switch (i3) {
            case 131:
                m53797d(i3).f60392d = (int) j3;
                return;
            case 136:
                m53797d(i3).f60385V = j3 == 1;
                return;
            case 155:
                this.f60318I = m53782a(j3);
                return;
            case 159:
                m53797d(i3).f60378O = (int) j3;
                return;
            case 176:
                m53797d(i3).f60401m = (int) j3;
                return;
            case 179:
                m53784a(i3);
                this.f60312C.m50835a(m53782a(j3));
                return;
            case 186:
                m53797d(i3).f60402n = (int) j3;
                return;
            case 215:
                m53797d(i3).f60391c = (int) j3;
                return;
            case 231:
                this.f60311B = m53782a(j3);
                return;
            case 238:
                this.f60325P = (int) j3;
                return;
            case 241:
                if (this.f60314E) {
                    return;
                }
                m53784a(i3);
                this.f60313D.m50835a(j3);
                this.f60314E = true;
                return;
            case 251:
                this.f60326Q = true;
                return;
            case 16871:
                m53797d(i3).f60395g = (int) j3;
                return;
            case 16980:
                if (j3 == 3) {
                    return;
                }
                throw C4250ch.m46849a("ContentCompAlgo " + j3 + " not supported", null);
            case 17029:
                if (j3 < 1 || j3 > 2) {
                    throw C4250ch.m46849a("DocTypeReadVersion " + j3 + " not supported", null);
                }
                return;
            case 17143:
                if (j3 == 1) {
                    return;
                }
                throw C4250ch.m46849a("EBMLReadVersion " + j3 + " not supported", null);
            case 18401:
                if (j3 == 5) {
                    return;
                }
                throw C4250ch.m46849a("ContentEncAlgo " + j3 + " not supported", null);
            case 18408:
                if (j3 == 1) {
                    return;
                }
                throw C4250ch.m46849a("AESSettingsCipherMode " + j3 + " not supported", null);
            case 21420:
                this.f60360x = j3 + this.f60353q;
                return;
            case 21432:
                int i4 = (int) j3;
                m53794b(i3);
                if (i4 == 0) {
                    this.f60357u.f60411w = 0;
                    return;
                }
                if (i4 == 1) {
                    this.f60357u.f60411w = 2;
                    return;
                } else if (i4 == 3) {
                    this.f60357u.f60411w = 1;
                    return;
                } else {
                    if (i4 != 15) {
                        return;
                    }
                    this.f60357u.f60411w = 3;
                    return;
                }
            case 21680:
                m53797d(i3).f60403o = (int) j3;
                return;
            case 21682:
                m53797d(i3).f60405q = (int) j3;
                return;
            case 21690:
                m53797d(i3).f60404p = (int) j3;
                return;
            case 21930:
                m53797d(i3).f60384U = j3 == 1;
                return;
            case 21998:
                m53797d(i3).f60394f = (int) j3;
                return;
            case 22186:
                m53797d(i3).f60381R = j3;
                return;
            case 22203:
                m53797d(i3).f60382S = j3;
                return;
            case 25188:
                m53797d(i3).f60379P = (int) j3;
                return;
            case 30321:
                m53794b(i3);
                int i5 = (int) j3;
                if (i5 == 0) {
                    this.f60357u.f60406r = 0;
                    return;
                }
                if (i5 == 1) {
                    this.f60357u.f60406r = 1;
                    return;
                } else if (i5 == 2) {
                    this.f60357u.f60406r = 2;
                    return;
                } else {
                    if (i5 != 3) {
                        return;
                    }
                    this.f60357u.f60406r = 3;
                    return;
                }
            case 2352003:
                m53797d(i3).f60393e = (int) j3;
                return;
            case 2807729:
                this.f60354r = j3;
                return;
            default:
                switch (i3) {
                    case 21945:
                        m53794b(i3);
                        int i6 = (int) j3;
                        if (i6 == 1) {
                            this.f60357u.f60364A = 2;
                            return;
                        } else {
                            if (i6 != 2) {
                                return;
                            }
                            this.f60357u.f60364A = 1;
                            return;
                        }
                    case 21946:
                        m53794b(i3);
                        int iM51101b = C4899r3.m51101b((int) j3);
                        if (iM51101b != -1) {
                            this.f60357u.f60414z = iM51101b;
                            return;
                        }
                        return;
                    case 21947:
                        m53794b(i3);
                        this.f60357u.f60412x = true;
                        int iM51099a = C4899r3.m51099a((int) j3);
                        if (iM51099a != -1) {
                            this.f60357u.f60413y = iM51099a;
                            return;
                        }
                        return;
                    case 21948:
                        m53797d(i3).f60365B = (int) j3;
                        return;
                    case 21949:
                        m53797d(i3).f60366C = (int) j3;
                        return;
                    default:
                        return;
                }
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m53807a(int i3, long j3, long j4) throws C4250ch {
        m53799e();
        if (i3 == 160) {
            this.f60326Q = false;
            return;
        }
        if (i3 == 174) {
            this.f60357u = new c();
            return;
        }
        if (i3 == 187) {
            this.f60314E = false;
            return;
        }
        if (i3 == 19899) {
            this.f60359w = -1;
            this.f60360x = -1L;
            return;
        }
        if (i3 == 20533) {
            m53797d(i3).f60396h = true;
            return;
        }
        if (i3 == 21968) {
            m53797d(i3).f60412x = true;
            return;
        }
        if (i3 == 408125543) {
            long j5 = this.f60353q;
            if (j5 != -1 && j5 != j3) {
                throw C4250ch.m46849a("Multiple Segment elements not supported", null);
            }
            this.f60353q = j3;
            this.f60352p = j4;
            return;
        }
        if (i3 == 475249515) {
            this.f60312C = new C4871qc();
            this.f60313D = new C4871qc();
        } else if (i3 == 524531317 && !this.f60358v) {
            if (this.f60340d && this.f60362z != -1) {
                this.f60361y = true;
            } else {
                this.f60337a0.mo46156a(new InterfaceC4476ij.b(this.f60356t));
                this.f60358v = true;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m53808a(int i3, String str) throws C4250ch {
        if (i3 == 134) {
            m53797d(i3).f60390b = str;
            return;
        }
        if (i3 != 17026) {
            if (i3 == 21358) {
                m53797d(i3).f60389a = str;
                return;
            } else {
                if (i3 != 2274716) {
                    return;
                }
                m53797d(i3).f60386W = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw C4250ch.m46849a("DocType " + str + " not supported", null);
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47011a(long j3, long j4) {
        this.f60311B = C16907C.TIME_UNSET;
        this.f60316G = 0;
        this.f60336a.reset();
        this.f60338b.m54532b();
        m53802h();
        for (int i3 = 0; i3 < this.f60339c.size(); i3++) {
            ((c) this.f60339c.valueAt(i3)).m53826d();
        }
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public final void mo47012a(InterfaceC4575l8 interfaceC4575l8) {
        this.f60337a0 = interfaceC4575l8;
    }

    /* JADX INFO: renamed from: a */
    protected void m53809a(c cVar, int i3, InterfaceC4538k8 interfaceC4538k8, int i4) {
        if (i3 != 4 || !"V_VP9".equals(cVar.f60390b)) {
            interfaceC4538k8.mo45802a(i4);
        } else {
            this.f60350n.m46089d(i4);
            interfaceC4538k8.mo45813d(this.f60350n.m46087c(), 0, i4);
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m53810a(c cVar, InterfaceC4538k8 interfaceC4538k8, int i3) {
        if (cVar.f60395g != 1685485123 && cVar.f60395g != 1685480259) {
            interfaceC4538k8.mo45802a(i3);
            return;
        }
        byte[] bArr = new byte[i3];
        cVar.f60377N = bArr;
        interfaceC4538k8.mo45813d(bArr, 0, i3);
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public final boolean mo47013a(InterfaceC4538k8 interfaceC4538k8) {
        return new C4725mk().m50148b(interfaceC4538k8);
    }

    /* JADX INFO: renamed from: c */
    protected void m53811c(int i3) throws C4250ch {
        m53799e();
        if (i3 == 160) {
            if (this.f60316G != 2) {
                return;
            }
            int i4 = 0;
            for (int i5 = 0; i5 < this.f60320K; i5++) {
                i4 += this.f60321L[i5];
            }
            c cVar = (c) this.f60339c.get(this.f60322M);
            cVar.m53818a();
            for (int i6 = 0; i6 < this.f60320K; i6++) {
                long j3 = ((long) ((cVar.f60393e * i6) / 1000)) + this.f60317H;
                int i7 = this.f60324O;
                if (i6 == 0 && !this.f60326Q) {
                    i7 |= 1;
                }
                int i8 = this.f60321L[i6];
                i4 -= i8;
                m53788a(cVar, j3, i7, i8, i4);
            }
            this.f60316G = 0;
            return;
        }
        if (i3 == 174) {
            c cVar2 = (c) AbstractC4198b1.m46368b(this.f60357u);
            String str = cVar2.f60390b;
            if (str == null) {
                throw C4250ch.m46849a("CodecId is missing in TrackEntry element", null);
            }
            if (m53791a(str)) {
                cVar2.m53824a(this.f60337a0, cVar2.f60391c);
                this.f60339c.put(cVar2.f60391c, cVar2);
            }
            this.f60357u = null;
            return;
        }
        if (i3 == 19899) {
            int i9 = this.f60359w;
            if (i9 != -1) {
                long j4 = this.f60360x;
                if (j4 != -1) {
                    if (i9 == 475249515) {
                        this.f60362z = j4;
                        return;
                    }
                    return;
                }
            }
            throw C4250ch.m46849a("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i3 == 25152) {
            m53794b(i3);
            c cVar3 = this.f60357u;
            if (cVar3.f60396h) {
                if (cVar3.f60398j == null) {
                    throw C4250ch.m46849a("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                cVar3.f60400l = new C5269x6(new C5269x6.b(AbstractC5117t2.f59159a, "video/webm", this.f60357u.f60398j.f57593b));
                return;
            }
            return;
        }
        if (i3 == 28032) {
            m53794b(i3);
            c cVar4 = this.f60357u;
            if (cVar4.f60396h && cVar4.f60397i != null) {
                throw C4250ch.m46849a("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i3 == 357149030) {
            if (this.f60354r == C16907C.TIME_UNSET) {
                this.f60354r = 1000000L;
            }
            long j5 = this.f60355s;
            if (j5 != C16907C.TIME_UNSET) {
                this.f60356t = m53782a(j5);
                return;
            }
            return;
        }
        if (i3 == 374648427) {
            if (this.f60339c.size() == 0) {
                throw C4250ch.m46849a("No valid tracks were found", null);
            }
            this.f60337a0.mo46164c();
        } else {
            if (i3 != 475249515) {
                return;
            }
            if (!this.f60358v) {
                this.f60337a0.mo46156a(m53783a(this.f60312C, this.f60313D));
                this.f60358v = true;
            }
            this.f60312C = null;
            this.f60313D = null;
        }
    }

    /* JADX INFO: renamed from: e */
    protected int m53812e(int i3) {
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

    /* JADX INFO: renamed from: f */
    protected boolean m53813f(int i3) {
        return i3 == 357149030 || i3 == 524531317 || i3 == 475249515 || i3 == 374648427;
    }
}
