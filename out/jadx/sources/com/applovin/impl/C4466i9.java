package com.applovin.impl;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.common.base.Function;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.applovin.impl.i9 */
/* JADX INFO: loaded from: classes6.dex */
public class C4466i9 implements InterfaceC4501j8 {

    /* JADX INFO: renamed from: I */
    public static final InterfaceC4750n8 f55133I = new InterfaceC4750n8() { // from class: com.applovin.impl.gy
        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public final InterfaceC4501j8[] mo46398a() {
            return C4466i9.m48737d();
        }

        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC4501j8[] mo46399a(Uri uri, Map map) {
            return e00.m47411a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: J */
    private static final byte[] f55134J = {-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};

    /* JADX INFO: renamed from: K */
    private static final C4318e9 f55135K = new C4318e9.b().m47560f(MimeTypes.APPLICATION_EMSG).m47549a();

    /* JADX INFO: renamed from: A */
    private int f55136A;

    /* JADX INFO: renamed from: B */
    private int f55137B;

    /* JADX INFO: renamed from: C */
    private int f55138C;

    /* JADX INFO: renamed from: D */
    private boolean f55139D;

    /* JADX INFO: renamed from: E */
    private InterfaceC4575l8 f55140E;

    /* JADX INFO: renamed from: F */
    private InterfaceC4883qo[] f55141F;

    /* JADX INFO: renamed from: G */
    private InterfaceC4883qo[] f55142G;

    /* JADX INFO: renamed from: H */
    private boolean f55143H;

    /* JADX INFO: renamed from: a */
    private final int f55144a;

    /* JADX INFO: renamed from: b */
    private final C4591lo f55145b;

    /* JADX INFO: renamed from: c */
    private final List f55146c;

    /* JADX INFO: renamed from: d */
    private final SparseArray f55147d;

    /* JADX INFO: renamed from: e */
    private final C4177ah f55148e;

    /* JADX INFO: renamed from: f */
    private final C4177ah f55149f;

    /* JADX INFO: renamed from: g */
    private final C4177ah f55150g;

    /* JADX INFO: renamed from: h */
    private final byte[] f55151h;

    /* JADX INFO: renamed from: i */
    private final C4177ah f55152i;

    /* JADX INFO: renamed from: j */
    private final C4444ho f55153j;

    /* JADX INFO: renamed from: k */
    private final C5270x7 f55154k;

    /* JADX INFO: renamed from: l */
    private final C4177ah f55155l;

    /* JADX INFO: renamed from: m */
    private final ArrayDeque f55156m;

    /* JADX INFO: renamed from: n */
    private final ArrayDeque f55157n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC4883qo f55158o;

    /* JADX INFO: renamed from: p */
    private int f55159p;

    /* JADX INFO: renamed from: q */
    private int f55160q;

    /* JADX INFO: renamed from: r */
    private long f55161r;

    /* JADX INFO: renamed from: s */
    private int f55162s;

    /* JADX INFO: renamed from: t */
    private C4177ah f55163t;

    /* JADX INFO: renamed from: u */
    private long f55164u;

    /* JADX INFO: renamed from: v */
    private int f55165v;

    /* JADX INFO: renamed from: w */
    private long f55166w;

    /* JADX INFO: renamed from: x */
    private long f55167x;

    /* JADX INFO: renamed from: y */
    private long f55168y;

    /* JADX INFO: renamed from: z */
    private b f55169z;

    /* JADX INFO: renamed from: com.applovin.impl.i9$a */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final long f55170a;

        /* JADX INFO: renamed from: b */
        public final int f55171b;

        public a(long j3, int i3) {
            this.f55170a = j3;
            this.f55171b = i3;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.i9$b */
    private static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC4883qo f55172a;

        /* JADX INFO: renamed from: d */
        public C4920ro f55175d;

        /* JADX INFO: renamed from: e */
        public C4536k6 f55176e;

        /* JADX INFO: renamed from: f */
        public int f55177f;

        /* JADX INFO: renamed from: g */
        public int f55178g;

        /* JADX INFO: renamed from: h */
        public int f55179h;

        /* JADX INFO: renamed from: i */
        public int f55180i;

        /* JADX INFO: renamed from: l */
        private boolean f55183l;

        /* JADX INFO: renamed from: b */
        public final C4766no f55173b = new C4766no();

        /* JADX INFO: renamed from: c */
        public final C4177ah f55174c = new C4177ah();

        /* JADX INFO: renamed from: j */
        private final C4177ah f55181j = new C4177ah(1);

        /* JADX INFO: renamed from: k */
        private final C4177ah f55182k = new C4177ah();

        public b(InterfaceC4883qo interfaceC4883qo, C4920ro c4920ro, C4536k6 c4536k6) {
            this.f55172a = interfaceC4883qo;
            this.f55175d = c4920ro;
            this.f55176e = c4536k6;
            m48746a(c4920ro, c4536k6);
        }

        /* JADX INFO: renamed from: a */
        public int m48743a() {
            int i3;
            if (this.f55183l) {
                i3 = this.f55173b.f57001l[this.f55177f] ? 1 : 0;
            } else {
                i3 = this.f55175d.f57869g[this.f55177f];
            }
            return m48751e() != null ? i3 | 1073741824 : i3;
        }

        /* JADX INFO: renamed from: a */
        public int m48744a(int i3, int i4) {
            C4177ah c4177ah;
            C4729mo c4729moM48751e = m48751e();
            if (c4729moM48751e == null) {
                return 0;
            }
            int length = c4729moM48751e.f56808d;
            if (length != 0) {
                c4177ah = this.f55173b.f57005p;
            } else {
                byte[] bArr = (byte[]) AbstractC5288xp.m53932a((Object) c4729moM48751e.f56809e);
                this.f55182k.m46082a(bArr, bArr.length);
                C4177ah c4177ah2 = this.f55182k;
                length = bArr.length;
                c4177ah = c4177ah2;
            }
            boolean zM50317c = this.f55173b.m50317c(this.f55177f);
            boolean z2 = zM50317c || i4 != 0;
            this.f55181j.m46087c()[0] = (byte) ((z2 ? 128 : 0) | length);
            this.f55181j.m46093f(0);
            this.f55172a.mo46619a(this.f55181j, 1, 1);
            this.f55172a.mo46619a(c4177ah, length, 1);
            if (!z2) {
                return length + 1;
            }
            if (!zM50317c) {
                this.f55174c.m46089d(8);
                byte[] bArrM46087c = this.f55174c.m46087c();
                bArrM46087c[0] = 0;
                bArrM46087c[1] = 1;
                bArrM46087c[2] = (byte) ((i4 >> 8) & 255);
                bArrM46087c[3] = (byte) (i4 & 255);
                bArrM46087c[4] = (byte) ((i3 >> 24) & 255);
                bArrM46087c[5] = (byte) ((i3 >> 16) & 255);
                bArrM46087c[6] = (byte) ((i3 >> 8) & 255);
                bArrM46087c[7] = (byte) (i3 & 255);
                this.f55172a.mo46619a(this.f55174c, 8, 1);
                return length + 9;
            }
            C4177ah c4177ah3 = this.f55173b.f57005p;
            int iM46074C = c4177ah3.m46074C();
            c4177ah3.m46095g(-2);
            int i5 = (iM46074C * 6) + 2;
            if (i4 != 0) {
                this.f55174c.m46089d(i5);
                byte[] bArrM46087c2 = this.f55174c.m46087c();
                c4177ah3.m46083a(bArrM46087c2, 0, i5);
                int i6 = (((bArrM46087c2[2] & 255) << 8) | (bArrM46087c2[3] & 255)) + i4;
                bArrM46087c2[2] = (byte) ((i6 >> 8) & 255);
                bArrM46087c2[3] = (byte) (i6 & 255);
                c4177ah3 = this.f55174c;
            }
            this.f55172a.mo46619a(c4177ah3, i5, 1);
            return length + 1 + i5;
        }

        /* JADX INFO: renamed from: a */
        public void m48745a(long j3) {
            int i3 = this.f55177f;
            while (true) {
                C4766no c4766no = this.f55173b;
                if (i3 >= c4766no.f56995f || c4766no.m50311a(i3) >= j3) {
                    return;
                }
                if (this.f55173b.f57001l[i3]) {
                    this.f55180i = i3;
                }
                i3++;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m48746a(C4920ro c4920ro, C4536k6 c4536k6) {
            this.f55175d = c4920ro;
            this.f55176e = c4536k6;
            this.f55172a.mo46621a(c4920ro.f57863a.f56131f);
            m48753g();
        }

        /* JADX INFO: renamed from: a */
        public void m48747a(C5269x6 c5269x6) {
            C4729mo c4729moM49599a = this.f55175d.f57863a.m49599a(((C4536k6) AbstractC5288xp.m53932a(this.f55173b.f56990a)).f55722a);
            this.f55172a.mo46621a(this.f55175d.f57863a.f56131f.m47506a().m47545a(c5269x6.m53755a(c4729moM49599a != null ? c4729moM49599a.f56806b : null)).m47549a());
        }

        /* JADX INFO: renamed from: b */
        public long m48748b() {
            return !this.f55183l ? this.f55175d.f57865c[this.f55177f] : this.f55173b.f56996g[this.f55179h];
        }

        /* JADX INFO: renamed from: c */
        public long m48749c() {
            return !this.f55183l ? this.f55175d.f57868f[this.f55177f] : this.f55173b.m50311a(this.f55177f);
        }

        /* JADX INFO: renamed from: d */
        public int m48750d() {
            return !this.f55183l ? this.f55175d.f57866d[this.f55177f] : this.f55173b.f56998i[this.f55177f];
        }

        /* JADX INFO: renamed from: e */
        public C4729mo m48751e() {
            if (!this.f55183l) {
                return null;
            }
            int i3 = ((C4536k6) AbstractC5288xp.m53932a(this.f55173b.f56990a)).f55722a;
            C4729mo c4729moM49599a = this.f55173b.f57004o;
            if (c4729moM49599a == null) {
                c4729moM49599a = this.f55175d.f57863a.m49599a(i3);
            }
            if (c4729moM49599a == null || !c4729moM49599a.f56805a) {
                return null;
            }
            return c4729moM49599a;
        }

        /* JADX INFO: renamed from: f */
        public boolean m48752f() {
            this.f55177f++;
            if (!this.f55183l) {
                return false;
            }
            int i3 = this.f55178g + 1;
            this.f55178g = i3;
            int[] iArr = this.f55173b.f56997h;
            int i4 = this.f55179h;
            if (i3 != iArr[i4]) {
                return true;
            }
            this.f55179h = i4 + 1;
            this.f55178g = 0;
            return false;
        }

        /* JADX INFO: renamed from: g */
        public void m48753g() {
            this.f55173b.m50312a();
            this.f55177f = 0;
            this.f55179h = 0;
            this.f55178g = 0;
            this.f55180i = 0;
            this.f55183l = false;
        }

        /* JADX INFO: renamed from: h */
        public void m48754h() {
            C4729mo c4729moM48751e = m48751e();
            if (c4729moM48751e == null) {
                return;
            }
            C4177ah c4177ah = this.f55173b.f57005p;
            int i3 = c4729moM48751e.f56808d;
            if (i3 != 0) {
                c4177ah.m46095g(i3);
            }
            if (this.f55173b.m50317c(this.f55177f)) {
                c4177ah.m46095g(c4177ah.m46074C() * 6);
            }
        }
    }

    public C4466i9() {
        this(0);
    }

    public C4466i9(int i3) {
        this(i3, null);
    }

    public C4466i9(int i3, C4444ho c4444ho) {
        this(i3, c4444ho, null, Collections.emptyList());
    }

    public C4466i9(int i3, C4444ho c4444ho, C4591lo c4591lo, List list) {
        this(i3, c4444ho, c4591lo, list, null);
    }

    public C4466i9(int i3, C4444ho c4444ho, C4591lo c4591lo, List list, InterfaceC4883qo interfaceC4883qo) {
        this.f55144a = i3;
        this.f55153j = c4444ho;
        this.f55145b = c4591lo;
        this.f55146c = Collections.unmodifiableList(list);
        this.f55158o = interfaceC4883qo;
        this.f55154k = new C5270x7();
        this.f55155l = new C4177ah(16);
        this.f55148e = new C4177ah(AbstractC5315yf.f60657a);
        this.f55149f = new C4177ah(5);
        this.f55150g = new C4177ah();
        byte[] bArr = new byte[16];
        this.f55151h = bArr;
        this.f55152i = new C4177ah(bArr);
        this.f55156m = new ArrayDeque();
        this.f55157n = new ArrayDeque();
        this.f55147d = new SparseArray();
        this.f55167x = C16907C.TIME_UNSET;
        this.f55166w = C16907C.TIME_UNSET;
        this.f55168y = C16907C.TIME_UNSET;
        this.f55140E = InterfaceC4575l8.f56045e;
        this.f55141F = new InterfaceC4883qo[0];
        this.f55142G = new InterfaceC4883qo[0];
    }

    /* JADX INFO: renamed from: a */
    private static int m48704a(int i3) throws C4250ch {
        if (i3 >= 0) {
            return i3;
        }
        throw C4250ch.m46849a("Unexpected negative value: " + i3, null);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0110  */
    /* JADX WARN: Code duplicated, block: B:64:0x012d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0142  */
    /* JADX INFO: renamed from: a */
    private static int m48705a(b bVar, int i3, int i4, C4177ah c4177ah, int i5) throws C4250ch {
        long j3;
        long jM53977c;
        int[] iArr;
        int[] iArr2;
        long[] jArr;
        boolean[] zArr;
        boolean z2;
        int i6;
        long j4;
        long j5;
        long j6;
        int i7;
        int iM46098j;
        int iM46098j2;
        int iM46098j3;
        long jM53977c2;
        boolean z3;
        b bVar2 = bVar;
        c4177ah.m46093f(8);
        int iM48891b = AbstractC4494j1.m48891b(c4177ah.m46098j());
        C4591lo c4591lo = bVar2.f55175d.f57863a;
        C4766no c4766no = bVar2.f55173b;
        C4536k6 c4536k6 = (C4536k6) AbstractC5288xp.m53932a(c4766no.f56990a);
        c4766no.f56997h[i3] = c4177ah.m46072A();
        long[] jArr2 = c4766no.f56996g;
        long j7 = c4766no.f56992c;
        jArr2[i3] = j7;
        if ((iM48891b & 1) != 0) {
            jArr2[i3] = j7 + ((long) c4177ah.m46098j());
        }
        boolean z4 = (iM48891b & 4) != 0;
        int iM46098j4 = c4536k6.f55725d;
        if (z4) {
            iM46098j4 = c4177ah.m46098j();
        }
        boolean z5 = (iM48891b & 256) != 0;
        boolean z6 = (iM48891b & 512) != 0;
        boolean z7 = (iM48891b & 1024) != 0;
        boolean z8 = (iM48891b & C13781a.f101803n) != 0;
        long[] jArr3 = c4591lo.f56133h;
        if (jArr3 != null && jArr3.length == 1) {
            j3 = 0;
            if (jArr3[0] == 0) {
                jM53977c = AbstractC5288xp.m53977c(((long[]) AbstractC5288xp.m53932a(c4591lo.f56134i))[0], 1000000L, c4591lo.f56128c);
            }
            iArr = c4766no.f56998i;
            iArr2 = c4766no.f56999j;
            jArr = c4766no.f57000k;
            zArr = c4766no.f57001l;
            int i8 = iM46098j4;
            if (c4591lo.f56127b == 2 || (i4 & 1) == 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            i6 = i5 + c4766no.f56997h[i3];
            boolean z9 = z2;
            j4 = c4591lo.f56128c;
            j5 = jM53977c;
            j6 = c4766no.f57007r;
            i7 = i5;
            while (i7 < i6) {
                if (z5) {
                    iM46098j = c4177ah.m46098j();
                } else {
                    iM46098j = c4536k6.f55723b;
                }
                int iM48704a = m48704a(iM46098j);
                if (z6) {
                    iM46098j2 = c4177ah.m46098j();
                } else {
                    iM46098j2 = c4536k6.f55724c;
                }
                int iM48704a2 = m48704a(iM46098j2);
                if (z7) {
                    iM46098j3 = c4177ah.m46098j();
                } else if (i7 == 0 || !z4) {
                    iM46098j3 = c4536k6.f55725d;
                } else {
                    iM46098j3 = i8;
                }
                if (z8) {
                    iArr2[i7] = (int) ((((long) c4177ah.m46098j()) * 1000000) / j4);
                } else {
                    iArr2[i7] = 0;
                }
                jM53977c2 = AbstractC5288xp.m53977c(j6, 1000000L, j4) - j5;
                jArr[i7] = jM53977c2;
                if (!c4766no.f57008s) {
                    jArr[i7] = jM53977c2 + bVar2.f55175d.f57870h;
                }
                iArr[i7] = iM48704a2;
                if (((iM46098j3 >> 16) & 1) == 0 || (z9 && i7 != 0)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                zArr[i7] = z3;
                j6 += (long) iM48704a;
                i7++;
                bVar2 = bVar;
                z5 = z5;
                j4 = j4;
                z4 = z4;
                z8 = z8;
                z6 = z6;
                z7 = z7;
            }
            c4766no.f57007r = j6;
            return i6;
        }
        j3 = 0;
        jM53977c = j3;
        iArr = c4766no.f56998i;
        iArr2 = c4766no.f56999j;
        jArr = c4766no.f57000k;
        zArr = c4766no.f57001l;
        int i9 = iM46098j4;
        if (c4591lo.f56127b == 2) {
            z2 = false;
        } else {
            z2 = false;
        }
        i6 = i5 + c4766no.f56997h[i3];
        boolean z10 = z2;
        j4 = c4591lo.f56128c;
        j5 = jM53977c;
        j6 = c4766no.f57007r;
        i7 = i5;
        while (i7 < i6) {
            if (z5) {
                iM46098j = c4177ah.m46098j();
            } else {
                iM46098j = c4536k6.f55723b;
            }
            int iM48704a3 = m48704a(iM46098j);
            if (z6) {
                iM46098j2 = c4177ah.m46098j();
            } else {
                iM46098j2 = c4536k6.f55724c;
            }
            int iM48704a4 = m48704a(iM46098j2);
            if (z7) {
                iM46098j3 = c4177ah.m46098j();
            } else if (i7 == 0) {
                iM46098j3 = c4536k6.f55725d;
            } else {
                iM46098j3 = c4536k6.f55725d;
            }
            if (z8) {
                iArr2[i7] = (int) ((((long) c4177ah.m46098j()) * 1000000) / j4);
            } else {
                iArr2[i7] = 0;
            }
            jM53977c2 = AbstractC5288xp.m53977c(j6, 1000000L, j4) - j5;
            jArr[i7] = jM53977c2;
            if (!c4766no.f57008s) {
                jArr[i7] = jM53977c2 + bVar2.f55175d.f57870h;
            }
            iArr[i7] = iM48704a4;
            if (((iM46098j3 >> 16) & 1) == 0) {
                z3 = false;
            } else {
                z3 = false;
            }
            zArr[i7] = z3;
            j6 += (long) iM48704a3;
            i7++;
            bVar2 = bVar;
            z5 = z5;
            j4 = j4;
            z4 = z4;
            z8 = z8;
            z6 = z6;
            z7 = z7;
        }
        c4766no.f57007r = j6;
        return i6;
    }

    /* JADX INFO: renamed from: a */
    private static Pair m48706a(C4177ah c4177ah, long j3) throws C4250ch {
        long jM46073B;
        long jM46073B2;
        c4177ah.m46093f(8);
        int iM48892c = AbstractC4494j1.m48892c(c4177ah.m46098j());
        c4177ah.m46095g(4);
        long jM46113y = c4177ah.m46113y();
        if (iM48892c == 0) {
            jM46073B = c4177ah.m46113y();
            jM46073B2 = c4177ah.m46113y();
        } else {
            jM46073B = c4177ah.m46073B();
            jM46073B2 = c4177ah.m46073B();
        }
        long j4 = jM46073B;
        long j5 = j3 + jM46073B2;
        long jM53977c = AbstractC5288xp.m53977c(j4, 1000000L, jM46113y);
        c4177ah.m46095g(2);
        int iM46074C = c4177ah.m46074C();
        int[] iArr = new int[iM46074C];
        long[] jArr = new long[iM46074C];
        long[] jArr2 = new long[iM46074C];
        long[] jArr3 = new long[iM46074C];
        long j6 = j4;
        long j7 = jM53977c;
        int i3 = 0;
        while (i3 < iM46074C) {
            int iM46098j = c4177ah.m46098j();
            if ((iM46098j & Integer.MIN_VALUE) != 0) {
                throw C4250ch.m46849a("Unhandled indirect reference", null);
            }
            long jM46113y2 = c4177ah.m46113y();
            iArr[i3] = iM46098j & Integer.MAX_VALUE;
            jArr[i3] = j5;
            jArr3[i3] = j7;
            long j8 = j6 + jM46113y2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            int i4 = iM46074C;
            int[] iArr2 = iArr;
            long jM53977c2 = AbstractC5288xp.m53977c(j8, 1000000L, jM46113y);
            jArr4[i3] = jM53977c2 - jArr5[i3];
            c4177ah.m46095g(4);
            j5 += (long) iArr2[i3];
            i3++;
            iArr = iArr2;
            jArr3 = jArr5;
            jArr2 = jArr4;
            jArr = jArr;
            iM46074C = i4;
            j6 = j8;
            j7 = jM53977c2;
        }
        return Pair.create(Long.valueOf(jM53977c), new C4386g3(iArr, jArr, jArr2, jArr3));
    }

    /* JADX INFO: renamed from: a */
    private static b m48707a(SparseArray sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j3 = Long.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            b bVar2 = (b) sparseArray.valueAt(i3);
            if ((bVar2.f55183l || bVar2.f55177f != bVar2.f55175d.f57864b) && (!bVar2.f55183l || bVar2.f55179h != bVar2.f55173b.f56994e)) {
                long jM48748b = bVar2.m48748b();
                if (jM48748b < j3) {
                    bVar = bVar2;
                    j3 = jM48748b;
                }
            }
        }
        return bVar;
    }

    /* JADX INFO: renamed from: a */
    private static b m48708a(C4177ah c4177ah, SparseArray sparseArray, boolean z2) {
        c4177ah.m46093f(8);
        int iM48891b = AbstractC4494j1.m48891b(c4177ah.m46098j());
        b bVar = (b) (z2 ? sparseArray.valueAt(0) : sparseArray.get(c4177ah.m46098j()));
        if (bVar == null) {
            return null;
        }
        if ((iM48891b & 1) != 0) {
            long jM46073B = c4177ah.m46073B();
            C4766no c4766no = bVar.f55173b;
            c4766no.f56992c = jM46073B;
            c4766no.f56993d = jM46073B;
        }
        C4536k6 c4536k6 = bVar.f55176e;
        bVar.f55173b.f56990a = new C4536k6((iM48891b & 2) != 0 ? c4177ah.m46098j() - 1 : c4536k6.f55722a, (iM48891b & 8) != 0 ? c4177ah.m46098j() : c4536k6.f55723b, (iM48891b & 16) != 0 ? c4177ah.m46098j() : c4536k6.f55724c, (iM48891b & 32) != 0 ? c4177ah.m46098j() : c4536k6.f55725d);
        return bVar;
    }

    /* JADX INFO: renamed from: a */
    private C4536k6 m48709a(SparseArray sparseArray, int i3) {
        return sparseArray.size() == 1 ? (C4536k6) sparseArray.valueAt(0) : (C4536k6) AbstractC4198b1.m46363a((C4536k6) sparseArray.get(i3));
    }

    /* JADX INFO: renamed from: a */
    private static C5269x6 m48710a(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC4494j1.b bVar = (AbstractC4494j1.b) list.get(i3);
            if (bVar.f55341a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrM46087c = bVar.f55345b.m46087c();
                UUID uuidM49075c = AbstractC4511ji.m49075c(bArrM46087c);
                if (uuidM49075c == null) {
                    AbstractC4791oc.m50452d("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new C5269x6.b(uuidM49075c, MimeTypes.VIDEO_MP4, bArrM46087c));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new C5269x6(arrayList);
    }

    /* JADX INFO: renamed from: a */
    private void m48711a(long j3) {
        while (!this.f55157n.isEmpty()) {
            a aVar = (a) this.f55157n.removeFirst();
            this.f55165v -= aVar.f55171b;
            long jM48595a = aVar.f55170a + j3;
            C4444ho c4444ho = this.f55153j;
            if (c4444ho != null) {
                jM48595a = c4444ho.m48595a(jM48595a);
            }
            for (InterfaceC4883qo interfaceC4883qo : this.f55141F) {
                interfaceC4883qo.mo46617a(jM48595a, 1, aVar.f55171b, this.f55165v, null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48712a(C4177ah c4177ah) {
        long jM53977c;
        String str;
        long jM53977c2;
        String str2;
        long jM46113y;
        long jM48595a;
        if (this.f55141F.length == 0) {
            return;
        }
        c4177ah.m46093f(8);
        int iM48892c = AbstractC4494j1.m48892c(c4177ah.m46098j());
        if (iM48892c == 0) {
            String str3 = (String) AbstractC4198b1.m46363a((Object) c4177ah.m46108t());
            String str4 = (String) AbstractC4198b1.m46363a((Object) c4177ah.m46108t());
            long jM46113y2 = c4177ah.m46113y();
            jM53977c = AbstractC5288xp.m53977c(c4177ah.m46113y(), 1000000L, jM46113y2);
            long j3 = this.f55168y;
            long j4 = j3 != C16907C.TIME_UNSET ? j3 + jM53977c : -9223372036854775807L;
            str = str3;
            jM53977c2 = AbstractC5288xp.m53977c(c4177ah.m46113y(), 1000L, jM46113y2);
            str2 = str4;
            jM46113y = c4177ah.m46113y();
            jM48595a = j4;
        } else {
            if (iM48892c != 1) {
                AbstractC4791oc.m50452d("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iM48892c);
                return;
            }
            long jM46113y3 = c4177ah.m46113y();
            jM48595a = AbstractC5288xp.m53977c(c4177ah.m46073B(), 1000000L, jM46113y3);
            long jM53977c3 = AbstractC5288xp.m53977c(c4177ah.m46113y(), 1000L, jM46113y3);
            long jM46113y4 = c4177ah.m46113y();
            str = (String) AbstractC4198b1.m46363a((Object) c4177ah.m46108t());
            jM53977c2 = jM53977c3;
            jM46113y = jM46113y4;
            str2 = (String) AbstractC4198b1.m46363a((Object) c4177ah.m46108t());
            jM53977c = -9223372036854775807L;
        }
        byte[] bArr = new byte[c4177ah.m46076a()];
        c4177ah.m46083a(bArr, 0, c4177ah.m46076a());
        C4177ah c4177ah2 = new C4177ah(this.f55154k.m53763a(new C5196v7(str, str2, jM53977c2, jM46113y, bArr)));
        int iM46076a = c4177ah2.m46076a();
        for (InterfaceC4883qo interfaceC4883qo : this.f55141F) {
            c4177ah2.m46093f(0);
            interfaceC4883qo.mo46618a(c4177ah2, iM46076a);
        }
        if (jM48595a == C16907C.TIME_UNSET) {
            this.f55157n.addLast(new a(jM53977c, iM46076a));
            this.f55165v += iM46076a;
            return;
        }
        C4444ho c4444ho = this.f55153j;
        if (c4444ho != null) {
            jM48595a = c4444ho.m48595a(jM48595a);
        }
        for (InterfaceC4883qo interfaceC4883qo2 : this.f55141F) {
            interfaceC4883qo2.mo46617a(jM48595a, 1, iM46076a, 0, null);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m48713a(C4177ah c4177ah, int i3, C4766no c4766no) throws C4250ch {
        c4177ah.m46093f(i3 + 8);
        int iM48891b = AbstractC4494j1.m48891b(c4177ah.m46098j());
        if ((iM48891b & 1) != 0) {
            throw C4250ch.m46848a("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z2 = (iM48891b & 2) != 0;
        int iM46072A = c4177ah.m46072A();
        if (iM46072A == 0) {
            Arrays.fill(c4766no.f57003n, 0, c4766no.f56995f, false);
            return;
        }
        if (iM46072A == c4766no.f56995f) {
            Arrays.fill(c4766no.f57003n, 0, iM46072A, z2);
            c4766no.m50316b(c4177ah.m46076a());
            c4766no.m50314a(c4177ah);
        } else {
            throw C4250ch.m46849a("Senc sample count " + iM46072A + " is different from fragment sample count" + c4766no.f56995f, null);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m48714a(C4177ah c4177ah, C4766no c4766no) throws C4250ch {
        c4177ah.m46093f(8);
        int iM46098j = c4177ah.m46098j();
        if ((AbstractC4494j1.m48891b(iM46098j) & 1) == 1) {
            c4177ah.m46095g(8);
        }
        int iM46072A = c4177ah.m46072A();
        if (iM46072A == 1) {
            c4766no.f56993d += AbstractC4494j1.m48892c(iM46098j) == 0 ? c4177ah.m46113y() : c4177ah.m46073B();
        } else {
            throw C4250ch.m46849a("Unexpected saio entry count: " + iM46072A, null);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m48715a(C4177ah c4177ah, C4766no c4766no, byte[] bArr) throws C4250ch {
        c4177ah.m46093f(8);
        c4177ah.m46083a(bArr, 0, 16);
        if (Arrays.equals(bArr, f55134J)) {
            m48713a(c4177ah, 16, c4766no);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48716a(AbstractC4494j1.a aVar) throws C4250ch {
        int i3 = aVar.f55341a;
        if (i3 == 1836019574) {
            m48732c(aVar);
        } else if (i3 == 1836019558) {
            m48726b(aVar);
        } else {
            if (this.f55156m.isEmpty()) {
                return;
            }
            ((AbstractC4494j1.a) this.f55156m.peek()).m48893a(aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m48717a(AbstractC4494j1.a aVar, SparseArray sparseArray, boolean z2, int i3, byte[] bArr) throws C4250ch {
        int size = aVar.f55344d.size();
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC4494j1.a aVar2 = (AbstractC4494j1.a) aVar.f55344d.get(i4);
            if (aVar2.f55341a == 1953653094) {
                m48727b(aVar2, sparseArray, z2, i3, bArr);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m48718a(AbstractC4494j1.a aVar, b bVar, int i3) throws C4250ch {
        List list = aVar.f55343c;
        int size = list.size();
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            AbstractC4494j1.b bVar2 = (AbstractC4494j1.b) list.get(i6);
            if (bVar2.f55341a == 1953658222) {
                C4177ah c4177ah = bVar2.f55345b;
                c4177ah.m46093f(12);
                int iM46072A = c4177ah.m46072A();
                if (iM46072A > 0) {
                    i5 += iM46072A;
                    i4++;
                }
            }
        }
        bVar.f55179h = 0;
        bVar.f55178g = 0;
        bVar.f55177f = 0;
        bVar.f55173b.m50313a(i4, i5);
        int i7 = 0;
        int iM48705a = 0;
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC4494j1.b bVar3 = (AbstractC4494j1.b) list.get(i8);
            if (bVar3.f55341a == 1953658222) {
                iM48705a = m48705a(bVar, i7, i3, bVar3.f55345b, iM48705a);
                i7++;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m48719a(AbstractC4494j1.a aVar, String str, C4766no c4766no) throws C4250ch {
        byte[] bArr = null;
        C4177ah c4177ah = null;
        C4177ah c4177ah2 = null;
        for (int i3 = 0; i3 < aVar.f55343c.size(); i3++) {
            AbstractC4494j1.b bVar = (AbstractC4494j1.b) aVar.f55343c.get(i3);
            C4177ah c4177ah3 = bVar.f55345b;
            int i4 = bVar.f55341a;
            if (i4 == 1935828848) {
                c4177ah3.m46093f(12);
                if (c4177ah3.m46098j() == 1936025959) {
                    c4177ah = c4177ah3;
                }
            } else if (i4 == 1936158820) {
                c4177ah3.m46093f(12);
                if (c4177ah3.m46098j() == 1936025959) {
                    c4177ah2 = c4177ah3;
                }
            }
        }
        if (c4177ah == null || c4177ah2 == null) {
            return;
        }
        c4177ah.m46093f(8);
        int iM48892c = AbstractC4494j1.m48892c(c4177ah.m46098j());
        c4177ah.m46095g(4);
        if (iM48892c == 1) {
            c4177ah.m46095g(4);
        }
        if (c4177ah.m46098j() != 1) {
            throw C4250ch.m46848a("Entry count in sbgp != 1 (unsupported).");
        }
        c4177ah2.m46093f(8);
        int iM48892c2 = AbstractC4494j1.m48892c(c4177ah2.m46098j());
        c4177ah2.m46095g(4);
        if (iM48892c2 == 1) {
            if (c4177ah2.m46113y() == 0) {
                throw C4250ch.m46848a("Variable length description in sgpd found (unsupported)");
            }
        } else if (iM48892c2 >= 2) {
            c4177ah2.m46095g(4);
        }
        if (c4177ah2.m46113y() != 1) {
            throw C4250ch.m46848a("Entry count in sgpd != 1 (unsupported).");
        }
        c4177ah2.m46095g(1);
        int iM46111w = c4177ah2.m46111w();
        int i5 = (iM46111w & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        int i6 = iM46111w & 15;
        boolean z2 = c4177ah2.m46111w() == 1;
        if (z2) {
            int iM46111w2 = c4177ah2.m46111w();
            byte[] bArr2 = new byte[16];
            c4177ah2.m46083a(bArr2, 0, 16);
            if (iM46111w2 == 0) {
                int iM46111w3 = c4177ah2.m46111w();
                bArr = new byte[iM46111w3];
                c4177ah2.m46083a(bArr, 0, iM46111w3);
            }
            c4766no.f57002m = true;
            c4766no.f57004o = new C4729mo(z2, str, iM46111w2, bArr2, i5, i6, bArr);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48720a(AbstractC4494j1.b bVar, long j3) throws C4250ch {
        if (!this.f55156m.isEmpty()) {
            ((AbstractC4494j1.a) this.f55156m.peek()).m48894a(bVar);
            return;
        }
        int i3 = bVar.f55341a;
        if (i3 != 1936286840) {
            if (i3 == 1701671783) {
                m48712a(bVar.f55345b);
            }
        } else {
            Pair pairM48706a = m48706a(bVar.f55345b, j3);
            this.f55168y = ((Long) pairM48706a.first).longValue();
            this.f55140E.mo46156a((InterfaceC4476ij) pairM48706a.second);
            this.f55143H = true;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m48721a(C4729mo c4729mo, C4177ah c4177ah, C4766no c4766no) throws C4250ch {
        int i3;
        int i4 = c4729mo.f56808d;
        c4177ah.m46093f(8);
        if ((AbstractC4494j1.m48891b(c4177ah.m46098j()) & 1) == 1) {
            c4177ah.m46095g(8);
        }
        int iM46111w = c4177ah.m46111w();
        int iM46072A = c4177ah.m46072A();
        if (iM46072A > c4766no.f56995f) {
            throw C4250ch.m46849a("Saiz sample count " + iM46072A + " is greater than fragment sample count" + c4766no.f56995f, null);
        }
        if (iM46111w == 0) {
            boolean[] zArr = c4766no.f57003n;
            i3 = 0;
            for (int i5 = 0; i5 < iM46072A; i5++) {
                int iM46111w2 = c4177ah.m46111w();
                i3 += iM46111w2;
                zArr[i5] = iM46111w2 > i4;
            }
        } else {
            i3 = iM46111w * iM46072A;
            Arrays.fill(c4766no.f57003n, 0, iM46072A, iM46111w > i4);
        }
        Arrays.fill(c4766no.f57003n, iM46072A, c4766no.f56995f, false);
        if (i3 > 0) {
            c4766no.m50316b(i3);
        }
    }

    /* JADX INFO: renamed from: b */
    private static long m48722b(C4177ah c4177ah) {
        c4177ah.m46093f(8);
        return AbstractC4494j1.m48892c(c4177ah.m46098j()) == 0 ? c4177ah.m46113y() : c4177ah.m46073B();
    }

    /* JADX INFO: renamed from: b */
    private void m48723b() {
        this.f55159p = 0;
        this.f55162s = 0;
    }

    /* JADX INFO: renamed from: b */
    private void m48724b(long j3) throws C4250ch {
        while (!this.f55156m.isEmpty() && ((AbstractC4494j1.a) this.f55156m.peek()).f55342b == j3) {
            m48716a((AbstractC4494j1.a) this.f55156m.pop());
        }
        m48723b();
    }

    /* JADX INFO: renamed from: b */
    private static void m48725b(C4177ah c4177ah, C4766no c4766no) throws C4250ch {
        m48713a(c4177ah, 0, c4766no);
    }

    /* JADX INFO: renamed from: b */
    private void m48726b(AbstractC4494j1.a aVar) throws C4250ch {
        m48717a(aVar, this.f55147d, this.f55145b != null, this.f55144a, this.f55151h);
        C5269x6 c5269x6M48710a = m48710a(aVar.f55343c);
        if (c5269x6M48710a != null) {
            int size = this.f55147d.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((b) this.f55147d.valueAt(i3)).m48747a(c5269x6M48710a);
            }
        }
        if (this.f55166w != C16907C.TIME_UNSET) {
            int size2 = this.f55147d.size();
            for (int i4 = 0; i4 < size2; i4++) {
                ((b) this.f55147d.valueAt(i4)).m48745a(this.f55166w);
            }
            this.f55166w = C16907C.TIME_UNSET;
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m48727b(AbstractC4494j1.a aVar, SparseArray sparseArray, boolean z2, int i3, byte[] bArr) throws C4250ch {
        b bVarM48708a = m48708a(((AbstractC4494j1.b) AbstractC4198b1.m46363a(aVar.m48896e(1952868452))).f55345b, sparseArray, z2);
        if (bVarM48708a == null) {
            return;
        }
        C4766no c4766no = bVarM48708a.f55173b;
        long j3 = c4766no.f57007r;
        boolean z3 = c4766no.f57008s;
        bVarM48708a.m48753g();
        bVarM48708a.f55183l = true;
        AbstractC4494j1.b bVarM48896e = aVar.m48896e(1952867444);
        if (bVarM48896e == null || (i3 & 2) != 0) {
            c4766no.f57007r = j3;
            c4766no.f57008s = z3;
        } else {
            c4766no.f57007r = m48730c(bVarM48896e.f55345b);
            c4766no.f57008s = true;
        }
        m48718a(aVar, bVarM48708a, i3);
        C4729mo c4729moM49599a = bVarM48708a.f55175d.f57863a.m49599a(((C4536k6) AbstractC4198b1.m46363a(c4766no.f56990a)).f55722a);
        AbstractC4494j1.b bVarM48896e2 = aVar.m48896e(1935763834);
        if (bVarM48896e2 != null) {
            m48721a((C4729mo) AbstractC4198b1.m46363a(c4729moM49599a), bVarM48896e2.f55345b, c4766no);
        }
        AbstractC4494j1.b bVarM48896e3 = aVar.m48896e(1935763823);
        if (bVarM48896e3 != null) {
            m48714a(bVarM48896e3.f55345b, c4766no);
        }
        AbstractC4494j1.b bVarM48896e4 = aVar.m48896e(1936027235);
        if (bVarM48896e4 != null) {
            m48725b(bVarM48896e4.f55345b, c4766no);
        }
        m48719a(aVar, c4729moM49599a != null ? c4729moM49599a.f56806b : null, c4766no);
        int size = aVar.f55343c.size();
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC4494j1.b bVar = (AbstractC4494j1.b) aVar.f55343c.get(i4);
            if (bVar.f55341a == 1970628964) {
                m48715a(bVar.f55345b, c4766no, bArr);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m48728b(int i3) {
        return i3 == 1836019574 || i3 == 1953653099 || i3 == 1835297121 || i3 == 1835626086 || i3 == 1937007212 || i3 == 1836019558 || i3 == 1953653094 || i3 == 1836475768 || i3 == 1701082227;
    }

    /* JADX INFO: renamed from: b */
    private boolean m48729b(InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        if (this.f55162s == 0) {
            if (!interfaceC4538k8.mo45804a(this.f55155l.m46087c(), 0, 8, true)) {
                return false;
            }
            this.f55162s = 8;
            this.f55155l.m46093f(0);
            this.f55161r = this.f55155l.m46113y();
            this.f55160q = this.f55155l.m46098j();
        }
        long j3 = this.f55161r;
        if (j3 == 1) {
            interfaceC4538k8.mo45813d(this.f55155l.m46087c(), 8, 8);
            this.f55162s += 8;
            this.f55161r = this.f55155l.m46073B();
        } else if (j3 == 0) {
            long jMo45801a = interfaceC4538k8.mo45801a();
            if (jMo45801a == -1 && !this.f55156m.isEmpty()) {
                jMo45801a = ((AbstractC4494j1.a) this.f55156m.peek()).f55342b;
            }
            if (jMo45801a != -1) {
                this.f55161r = (jMo45801a - interfaceC4538k8.mo45814f()) + ((long) this.f55162s);
            }
        }
        if (this.f55161r < this.f55162s) {
            throw C4250ch.m46848a("Atom size less than header length (unsupported).");
        }
        long jMo45814f = interfaceC4538k8.mo45814f() - ((long) this.f55162s);
        int i3 = this.f55160q;
        if ((i3 == 1836019558 || i3 == 1835295092) && !this.f55143H) {
            this.f55140E.mo46156a(new InterfaceC4476ij.b(this.f55167x, jMo45814f));
            this.f55143H = true;
        }
        if (this.f55160q == 1836019558) {
            int size = this.f55147d.size();
            for (int i4 = 0; i4 < size; i4++) {
                C4766no c4766no = ((b) this.f55147d.valueAt(i4)).f55173b;
                c4766no.f56991b = jMo45814f;
                c4766no.f56993d = jMo45814f;
                c4766no.f56992c = jMo45814f;
            }
        }
        int i5 = this.f55160q;
        if (i5 == 1835295092) {
            this.f55169z = null;
            this.f55164u = jMo45814f + this.f55161r;
            this.f55159p = 2;
            return true;
        }
        if (m48728b(i5)) {
            long jMo45814f2 = (interfaceC4538k8.mo45814f() + this.f55161r) - 8;
            this.f55156m.push(new AbstractC4494j1.a(this.f55160q, jMo45814f2));
            if (this.f55161r == this.f55162s) {
                m48724b(jMo45814f2);
            } else {
                m48723b();
            }
        } else if (m48734c(this.f55160q)) {
            if (this.f55162s != 8) {
                throw C4250ch.m46848a("Leaf atom defines extended atom size (unsupported).");
            }
            long j4 = this.f55161r;
            if (j4 > 2147483647L) {
                throw C4250ch.m46848a("Leaf atom with length > 2147483647 (unsupported).");
            }
            C4177ah c4177ah = new C4177ah((int) j4);
            System.arraycopy(this.f55155l.m46087c(), 0, c4177ah.m46087c(), 0, 8);
            this.f55163t = c4177ah;
            this.f55159p = 1;
        } else {
            if (this.f55161r > 2147483647L) {
                throw C4250ch.m46848a("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f55163t = null;
            this.f55159p = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static long m48730c(C4177ah c4177ah) {
        c4177ah.m46093f(8);
        return AbstractC4494j1.m48892c(c4177ah.m46098j()) == 1 ? c4177ah.m46073B() : c4177ah.m46113y();
    }

    /* JADX INFO: renamed from: c */
    private void m48731c() {
        int i3;
        InterfaceC4883qo[] interfaceC4883qoArr = new InterfaceC4883qo[2];
        this.f55141F = interfaceC4883qoArr;
        InterfaceC4883qo interfaceC4883qo = this.f55158o;
        int i4 = 0;
        if (interfaceC4883qo != null) {
            interfaceC4883qoArr[0] = interfaceC4883qo;
            i3 = 1;
        } else {
            i3 = 0;
        }
        int i5 = 100;
        if ((this.f55144a & 4) != 0) {
            interfaceC4883qoArr[i3] = this.f55140E.mo46151a(100, 5);
            i5 = 101;
            i3++;
        }
        InterfaceC4883qo[] interfaceC4883qoArr2 = (InterfaceC4883qo[]) AbstractC5288xp.m53952a(this.f55141F, i3);
        this.f55141F = interfaceC4883qoArr2;
        for (InterfaceC4883qo interfaceC4883qo2 : interfaceC4883qoArr2) {
            interfaceC4883qo2.mo46621a(f55135K);
        }
        this.f55142G = new InterfaceC4883qo[this.f55146c.size()];
        while (i4 < this.f55142G.length) {
            InterfaceC4883qo interfaceC4883qoMo46151a = this.f55140E.mo46151a(i5, 3);
            interfaceC4883qoMo46151a.mo46621a((C4318e9) this.f55146c.get(i4));
            this.f55142G[i4] = interfaceC4883qoMo46151a;
            i4++;
            i5++;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m48732c(AbstractC4494j1.a aVar) {
        int i3 = 0;
        AbstractC4198b1.m46370b(this.f55145b == null, "Unexpected moov box.");
        C5269x6 c5269x6M48710a = m48710a(aVar.f55343c);
        AbstractC4494j1.a aVar2 = (AbstractC4494j1.a) AbstractC4198b1.m46363a(aVar.m48895d(1836475768));
        SparseArray sparseArray = new SparseArray();
        int size = aVar2.f55343c.size();
        long jM48722b = -9223372036854775807L;
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC4494j1.b bVar = (AbstractC4494j1.b) aVar2.f55343c.get(i4);
            int i5 = bVar.f55341a;
            if (i5 == 1953654136) {
                Pair pairM48735d = m48735d(bVar.f55345b);
                sparseArray.put(((Integer) pairM48735d.first).intValue(), (C4536k6) pairM48735d.second);
            } else if (i5 == 1835362404) {
                jM48722b = m48722b(bVar.f55345b);
            }
        }
        List listM49181a = AbstractC4531k1.m49181a(aVar, new C5309y9(), jM48722b, c5269x6M48710a, (this.f55144a & 16) != 0, false, new Function() { // from class: com.applovin.impl.hy
            @Override // com.applovin.exoplayer2.common.base.Function
            public final Object apply(Object obj) {
                return this.f55020b.m48740a((C4591lo) obj);
            }
        });
        int size2 = listM49181a.size();
        if (this.f55147d.size() != 0) {
            AbstractC4198b1.m46369b(this.f55147d.size() == size2);
            while (i3 < size2) {
                C4920ro c4920ro = (C4920ro) listM49181a.get(i3);
                C4591lo c4591lo = c4920ro.f57863a;
                ((b) this.f55147d.get(c4591lo.f56126a)).m48746a(c4920ro, m48709a(sparseArray, c4591lo.f56126a));
                i3++;
            }
            return;
        }
        while (i3 < size2) {
            C4920ro c4920ro2 = (C4920ro) listM49181a.get(i3);
            C4591lo c4591lo2 = c4920ro2.f57863a;
            this.f55147d.put(c4591lo2.f56126a, new b(this.f55140E.mo46151a(i3, c4591lo2.f56127b), c4920ro2, m48709a(sparseArray, c4591lo2.f56126a)));
            this.f55167x = Math.max(this.f55167x, c4591lo2.f56130e);
            i3++;
        }
        this.f55140E.mo46164c();
    }

    /* JADX INFO: renamed from: c */
    private void m48733c(InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        int i3 = ((int) this.f55161r) - this.f55162s;
        C4177ah c4177ah = this.f55163t;
        if (c4177ah != null) {
            interfaceC4538k8.mo45813d(c4177ah.m46087c(), 8, i3);
            m48720a(new AbstractC4494j1.b(this.f55160q, c4177ah), interfaceC4538k8.mo45814f());
        } else {
            interfaceC4538k8.mo45802a(i3);
        }
        m48724b(interfaceC4538k8.mo45814f());
    }

    /* JADX INFO: renamed from: c */
    private static boolean m48734c(int i3) {
        return i3 == 1751411826 || i3 == 1835296868 || i3 == 1836476516 || i3 == 1936286840 || i3 == 1937011556 || i3 == 1937011827 || i3 == 1668576371 || i3 == 1937011555 || i3 == 1937011578 || i3 == 1937013298 || i3 == 1937007471 || i3 == 1668232756 || i3 == 1937011571 || i3 == 1952867444 || i3 == 1952868452 || i3 == 1953196132 || i3 == 1953654136 || i3 == 1953658222 || i3 == 1886614376 || i3 == 1935763834 || i3 == 1935763823 || i3 == 1936027235 || i3 == 1970628964 || i3 == 1935828848 || i3 == 1936158820 || i3 == 1701606260 || i3 == 1835362404 || i3 == 1701671783;
    }

    /* JADX INFO: renamed from: d */
    private static Pair m48735d(C4177ah c4177ah) {
        c4177ah.m46093f(12);
        return Pair.create(Integer.valueOf(c4177ah.m46098j()), new C4536k6(c4177ah.m46098j() - 1, c4177ah.m46098j(), c4177ah.m46098j(), c4177ah.m46098j()));
    }

    /* JADX INFO: renamed from: d */
    private void m48736d(InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        int size = this.f55147d.size();
        long j3 = Long.MAX_VALUE;
        b bVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            C4766no c4766no = ((b) this.f55147d.valueAt(i3)).f55173b;
            if (c4766no.f57006q) {
                long j4 = c4766no.f56993d;
                if (j4 < j3) {
                    bVar = (b) this.f55147d.valueAt(i3);
                    j3 = j4;
                }
            }
        }
        if (bVar == null) {
            this.f55159p = 3;
            return;
        }
        int iMo45814f = (int) (j3 - interfaceC4538k8.mo45814f());
        if (iMo45814f < 0) {
            throw C4250ch.m46849a("Offset to encryption data was negative.", null);
        }
        interfaceC4538k8.mo45802a(iMo45814f);
        bVar.f55173b.m50315a(interfaceC4538k8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC4501j8[] m48737d() {
        return new InterfaceC4501j8[]{new C4466i9()};
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: e */
    private boolean m48738e(InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        int iMo46614a;
        b bVarM48707a = this.f55169z;
        Throwable th = null;
        if (bVarM48707a == null) {
            bVarM48707a = m48707a(this.f55147d);
            if (bVarM48707a == null) {
                int iMo45814f = (int) (this.f55164u - interfaceC4538k8.mo45814f());
                if (iMo45814f < 0) {
                    throw C4250ch.m46849a("Offset to end of mdat was negative.", null);
                }
                interfaceC4538k8.mo45802a(iMo45814f);
                m48723b();
                return false;
            }
            int iM48748b = (int) (bVarM48707a.m48748b() - interfaceC4538k8.mo45814f());
            if (iM48748b < 0) {
                AbstractC4791oc.m50452d("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iM48748b = 0;
            }
            interfaceC4538k8.mo45802a(iM48748b);
            this.f55169z = bVarM48707a;
        }
        int i3 = 4;
        int i4 = 1;
        if (this.f55159p == 3) {
            int iM48750d = bVarM48707a.m48750d();
            this.f55136A = iM48750d;
            if (bVarM48707a.f55177f < bVarM48707a.f55180i) {
                interfaceC4538k8.mo45802a(iM48750d);
                bVarM48707a.m48754h();
                if (!bVarM48707a.m48752f()) {
                    this.f55169z = null;
                }
                this.f55159p = 3;
                return true;
            }
            if (bVarM48707a.f55175d.f57863a.f56132g == 1) {
                this.f55136A = iM48750d - 8;
                interfaceC4538k8.mo45802a(8);
            }
            if ("audio/ac4".equals(bVarM48707a.f55175d.f57863a.f56131f.f54146m)) {
                this.f55137B = bVarM48707a.m48744a(this.f55136A, 7);
                AbstractC4741n.m50189a(this.f55136A, this.f55152i);
                bVarM48707a.f55172a.mo46618a(this.f55152i, 7);
                this.f55137B += 7;
            } else {
                this.f55137B = bVarM48707a.m48744a(this.f55136A, 0);
            }
            this.f55136A += this.f55137B;
            this.f55159p = 4;
            this.f55138C = 0;
        }
        C4591lo c4591lo = bVarM48707a.f55175d.f57863a;
        InterfaceC4883qo interfaceC4883qo = bVarM48707a.f55172a;
        long jM48749c = bVarM48707a.m48749c();
        C4444ho c4444ho = this.f55153j;
        if (c4444ho != null) {
            jM48749c = c4444ho.m48595a(jM48749c);
        }
        long j3 = jM48749c;
        if (c4591lo.f56135j == 0) {
            while (true) {
                int i5 = this.f55137B;
                int i6 = this.f55136A;
                if (i5 >= i6) {
                    break;
                }
                this.f55137B += interfaceC4883qo.mo46614a((InterfaceC4351f5) interfaceC4538k8, i6 - i5, false);
            }
        } else {
            byte[] bArrM46087c = this.f55149f.m46087c();
            bArrM46087c[0] = 0;
            bArrM46087c[1] = 0;
            bArrM46087c[2] = 0;
            int i7 = c4591lo.f56135j;
            int i8 = i7 + 1;
            int i9 = 4 - i7;
            while (this.f55137B < this.f55136A) {
                int i10 = this.f55138C;
                if (i10 == 0) {
                    interfaceC4538k8.mo45813d(bArrM46087c, i9, i8);
                    this.f55149f.m46093f(0);
                    int iM46098j = this.f55149f.m46098j();
                    if (iM46098j < i4) {
                        throw C4250ch.m46849a("Invalid NAL length", th);
                    }
                    this.f55138C = iM46098j - 1;
                    this.f55148e.m46093f(0);
                    interfaceC4883qo.mo46618a(this.f55148e, i3);
                    interfaceC4883qo.mo46618a(this.f55149f, i4);
                    this.f55139D = this.f55142G.length > 0 && AbstractC5315yf.m54161a(c4591lo.f56131f.f54146m, bArrM46087c[i3]);
                    this.f55137B += 5;
                    this.f55136A += i9;
                } else {
                    if (this.f55139D) {
                        this.f55150g.m46089d(i10);
                        interfaceC4538k8.mo45813d(this.f55150g.m46087c(), 0, this.f55138C);
                        interfaceC4883qo.mo46618a(this.f55150g, this.f55138C);
                        iMo46614a = this.f55138C;
                        int iM54164c = AbstractC5315yf.m54164c(this.f55150g.m46087c(), this.f55150g.m46090e());
                        this.f55150g.m46093f("video/hevc".equals(c4591lo.f56131f.f54146m) ? 1 : 0);
                        this.f55150g.m46091e(iM54164c);
                        AbstractC4236c3.m46758a(j3, this.f55150g, this.f55142G);
                    } else {
                        iMo46614a = interfaceC4883qo.mo46614a((InterfaceC4351f5) interfaceC4538k8, i10, false);
                    }
                    this.f55137B += iMo46614a;
                    this.f55138C -= iMo46614a;
                    th = null;
                    i3 = 4;
                    i4 = 1;
                }
            }
        }
        int iM48743a = bVarM48707a.m48743a();
        C4729mo c4729moM48751e = bVarM48707a.m48751e();
        interfaceC4883qo.mo46617a(j3, iM48743a, this.f55136A, 0, c4729moM48751e != null ? c4729moM48751e.f56807c : null);
        m48711a(j3);
        if (!bVarM48707a.m48752f()) {
            this.f55169z = null;
        }
        this.f55159p = 3;
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public int mo47009a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) throws C4250ch {
        while (true) {
            int i3 = this.f55159p;
            if (i3 != 0) {
                if (i3 == 1) {
                    m48733c(interfaceC4538k8);
                } else if (i3 == 2) {
                    m48736d(interfaceC4538k8);
                } else if (m48738e(interfaceC4538k8)) {
                    return 0;
                }
            } else if (!m48729b(interfaceC4538k8)) {
                return -1;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    protected C4591lo m48740a(C4591lo c4591lo) {
        return c4591lo;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47010a() {
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47011a(long j3, long j4) {
        int size = this.f55147d.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((b) this.f55147d.valueAt(i3)).m48753g();
        }
        this.f55157n.clear();
        this.f55165v = 0;
        this.f55166w = j4;
        this.f55156m.clear();
        m48723b();
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47012a(InterfaceC4575l8 interfaceC4575l8) {
        this.f55140E = interfaceC4575l8;
        m48723b();
        m48731c();
        C4591lo c4591lo = this.f55145b;
        if (c4591lo != null) {
            this.f55147d.put(0, new b(interfaceC4575l8.mo46151a(0, c4591lo.f56127b), new C4920ro(this.f55145b, new long[0], new int[0], 0, new long[0], new int[0], 0L), new C4536k6(0, 0, 0, 0)));
            this.f55140E.mo46164c();
        }
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public boolean mo47013a(InterfaceC4538k8 interfaceC4538k8) {
        return AbstractC4587lk.m49572a(interfaceC4538k8);
    }
}
