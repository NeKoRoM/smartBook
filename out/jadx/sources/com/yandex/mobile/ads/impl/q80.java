package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.monetization.ads.exo.drm.DrmInitData;
import com.monetization.ads.exo.metadata.emsg.EventMessage;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes14.dex */
public final class q80 implements g40 {

    /* JADX INFO: renamed from: F */
    private static final byte[] f157163F;

    /* JADX INFO: renamed from: G */
    private static final k80 f157164G;

    /* JADX INFO: renamed from: A */
    private boolean f157165A;

    /* JADX INFO: renamed from: B */
    private i40 f157166B;

    /* JADX INFO: renamed from: C */
    private ty1[] f157167C;

    /* JADX INFO: renamed from: D */
    private ty1[] f157168D;

    /* JADX INFO: renamed from: E */
    private boolean f157169E;

    /* JADX INFO: renamed from: a */
    private final List<k80> f157170a;

    /* JADX INFO: renamed from: b */
    private final SparseArray<C22303b> f157171b;

    /* JADX INFO: renamed from: c */
    private final ca1 f157172c;

    /* JADX INFO: renamed from: d */
    private final ca1 f157173d;

    /* JADX INFO: renamed from: e */
    private final ca1 f157174e;

    /* JADX INFO: renamed from: f */
    private final byte[] f157175f;

    /* JADX INFO: renamed from: g */
    private final ca1 f157176g;

    /* JADX INFO: renamed from: h */
    private final l20 f157177h;

    /* JADX INFO: renamed from: i */
    private final ca1 f157178i;

    /* JADX INFO: renamed from: j */
    private final ArrayDeque<AbstractC22127nf.a> f157179j;

    /* JADX INFO: renamed from: k */
    private final ArrayDeque<C22302a> f157180k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private final ty1 f157181l;

    /* JADX INFO: renamed from: m */
    private int f157182m;

    /* JADX INFO: renamed from: n */
    private int f157183n;

    /* JADX INFO: renamed from: o */
    private long f157184o;

    /* JADX INFO: renamed from: p */
    private int f157185p;

    /* JADX INFO: renamed from: q */
    @Nullable
    private ca1 f157186q;

    /* JADX INFO: renamed from: r */
    private long f157187r;

    /* JADX INFO: renamed from: s */
    private int f157188s;

    /* JADX INFO: renamed from: t */
    private long f157189t;

    /* JADX INFO: renamed from: u */
    private long f157190u;

    /* JADX INFO: renamed from: v */
    private long f157191v;

    /* JADX INFO: renamed from: w */
    @Nullable
    private C22303b f157192w;

    /* JADX INFO: renamed from: x */
    private int f157193x;

    /* JADX INFO: renamed from: y */
    private int f157194y;

    /* JADX INFO: renamed from: z */
    private int f157195z;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q80$a */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class C22302a {

        /* JADX INFO: renamed from: a */
        public final long f157196a;

        /* JADX INFO: renamed from: b */
        public final boolean f157197b;

        /* JADX INFO: renamed from: c */
        public final int f157198c;

        public C22302a(int i3, long j3, boolean z2) {
            this.f157196a = j3;
            this.f157197b = z2;
            this.f157198c = i3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q80$b */
    private static final class C22303b {

        /* JADX INFO: renamed from: a */
        public final ty1 f157199a;

        /* JADX INFO: renamed from: d */
        public uy1 f157202d;

        /* JADX INFO: renamed from: e */
        public C22528tx f157203e;

        /* JADX INFO: renamed from: f */
        public int f157204f;

        /* JADX INFO: renamed from: g */
        public int f157205g;

        /* JADX INFO: renamed from: h */
        public int f157206h;

        /* JADX INFO: renamed from: i */
        public int f157207i;

        /* JADX INFO: renamed from: l */
        private boolean f157210l;

        /* JADX INFO: renamed from: b */
        public final qy1 f157200b = new qy1();

        /* JADX INFO: renamed from: c */
        public final ca1 f157201c = new ca1();

        /* JADX INFO: renamed from: j */
        private final ca1 f157208j = new ca1(1);

        /* JADX INFO: renamed from: k */
        private final ca1 f157209k = new ca1();

        public C22303b(ty1 ty1Var, uy1 uy1Var, C22528tx c22528tx) {
            this.f157199a = ty1Var;
            this.f157202d = uy1Var;
            this.f157203e = c22528tx;
            m140001a(uy1Var, c22528tx);
        }

        /* JADX INFO: renamed from: a */
        public final int m139999a(int i3, int i4) {
            ca1 ca1Var;
            py1 py1VarM140000a = m140000a();
            if (py1VarM140000a == null) {
                return 0;
            }
            int length = py1VarM140000a.f157017d;
            if (length != 0) {
                ca1Var = this.f157200b.f157505n;
            } else {
                byte[] bArr = py1VarM140000a.f157018e;
                int i5 = u12.f159069a;
                this.f157209k.m134756a(bArr.length, bArr);
                ca1 ca1Var2 = this.f157209k;
                length = bArr.length;
                ca1Var = ca1Var2;
            }
            qy1 qy1Var = this.f157200b;
            boolean z2 = qy1Var.f157502k && qy1Var.f157503l[this.f157204f];
            boolean z3 = z2 || i4 != 0;
            this.f157208j.m134762c()[0] = (byte) ((z3 ? 128 : 0) | length);
            this.f157208j.m134766e(0);
            this.f157199a.mo136068b(1, this.f157208j);
            this.f157199a.mo136068b(length, ca1Var);
            if (!z3) {
                return length + 1;
            }
            if (!z2) {
                this.f157201c.m134761c(8);
                byte[] bArrM134762c = this.f157201c.m134762c();
                bArrM134762c[0] = 0;
                bArrM134762c[1] = 1;
                bArrM134762c[2] = (byte) 0;
                bArrM134762c[3] = (byte) (i4 & 255);
                bArrM134762c[4] = (byte) ((i3 >> 24) & 255);
                bArrM134762c[5] = (byte) ((i3 >> 16) & 255);
                bArrM134762c[6] = (byte) ((i3 >> 8) & 255);
                bArrM134762c[7] = (byte) (i3 & 255);
                this.f157199a.mo136068b(8, this.f157201c);
                return length + 9;
            }
            ca1 ca1Var3 = this.f157200b.f157505n;
            int iM134788z = ca1Var3.m134788z();
            ca1Var3.m134768f(-2);
            int i6 = (iM134788z * 6) + 2;
            if (i4 != 0) {
                this.f157201c.m134761c(i6);
                byte[] bArrM134762c2 = this.f157201c.m134762c();
                ca1Var3.m134758a(bArrM134762c2, 0, i6);
                int i7 = (((bArrM134762c2[2] & 255) << 8) | (bArrM134762c2[3] & 255)) + i4;
                bArrM134762c2[2] = (byte) ((i7 >> 8) & 255);
                bArrM134762c2[3] = (byte) (i7 & 255);
                ca1Var3 = this.f157201c;
            }
            this.f157199a.mo136068b(i6, ca1Var3);
            return length + 1 + i6;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final py1 m140000a() {
            if (!this.f157210l) {
                return null;
            }
            qy1 qy1Var = this.f157200b;
            C22528tx c22528tx = qy1Var.f157492a;
            int i3 = u12.f159069a;
            int i4 = c22528tx.f159016a;
            py1 py1VarM139719a = qy1Var.f157504m;
            if (py1VarM139719a == null) {
                py1VarM139719a = this.f157202d.f159636a.m139719a(i4);
            }
            if (py1VarM139719a == null || !py1VarM139719a.f157014a) {
                return null;
            }
            return py1VarM139719a;
        }

        /* JADX INFO: renamed from: a */
        public final void m140001a(uy1 uy1Var, C22528tx c22528tx) {
            this.f157202d = uy1Var;
            this.f157203e = c22528tx;
            this.f157199a.mo136066a(uy1Var.f159636a.f156536f);
            m140002b();
        }

        /* JADX INFO: renamed from: b */
        public final void m140002b() {
            qy1 qy1Var = this.f157200b;
            qy1Var.f157495d = 0;
            qy1Var.f157507p = 0L;
            qy1Var.f157508q = false;
            qy1Var.f157502k = false;
            qy1Var.f157506o = false;
            qy1Var.f157504m = null;
            this.f157204f = 0;
            this.f157206h = 0;
            this.f157205g = 0;
            this.f157207i = 0;
            this.f157210l = false;
        }
    }

    static {
        new k40() { // from class: com.yandex.mobile.ads.impl.ur2
            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public final g40[] mo134005a() {
                return q80.m139994a();
            }

            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public /* synthetic */ g40[] mo134006a(Uri uri, Map map) {
                return gm2.m136768a(this, uri, map);
            }
        };
        f157163F = new byte[]{-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};
        f157164G = new k80.C21912a().m138037e(MimeTypes.APPLICATION_EMSG).m138026a();
    }

    public q80(int i3) {
        this(Collections.emptyList());
    }

    public q80(List list) {
        this(list, 0);
    }

    public q80(List list, int i3) {
        this.f157170a = Collections.unmodifiableList(list);
        this.f157181l = null;
        this.f157177h = new l20();
        this.f157178i = new ca1(16);
        this.f157172c = new ca1(dz0.f151738a);
        this.f157173d = new ca1(5);
        this.f157174e = new ca1();
        byte[] bArr = new byte[16];
        this.f157175f = bArr;
        this.f157176g = new ca1(bArr);
        this.f157179j = new ArrayDeque<>();
        this.f157180k = new ArrayDeque<>();
        this.f157171b = new SparseArray<>();
        this.f157190u = C16907C.TIME_UNSET;
        this.f157189t = C16907C.TIME_UNSET;
        this.f157191v = C16907C.TIME_UNSET;
        this.f157166B = i40.f153457a;
        this.f157167C = new ty1[0];
        this.f157168D = new ty1[0];
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static DrmInitData m139990a(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC22127nf.b bVar = (AbstractC22127nf.b) arrayList.get(i3);
            if (bVar.f155893a == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArrM134762c = bVar.f155897b.m134762c();
                UUID uuidM140718c = sg1.m140718c(bArrM134762c);
                if (uuidM140718c == null) {
                    oo0.m139506d("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new DrmInitData.SchemeData(uuidM140718c, null, MimeTypes.VIDEO_MP4, bArrM134762c));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new DrmInitData(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0231 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0233  */
    /* JADX WARN: Code duplicated, block: B:112:0x023e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0248 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x024a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0253  */
    /* JADX WARN: Code duplicated, block: B:119:0x0259 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x025b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0260  */
    /* JADX WARN: Code duplicated, block: B:124:0x0267  */
    /* JADX WARN: Code duplicated, block: B:126:0x026b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0278  */
    /* JADX WARN: Code duplicated, block: B:130:0x0296  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:285:0x02d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x02c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0132  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX INFO: renamed from: a */
    private void m139991a(long j3) throws ga1 {
        AbstractC22127nf.a aVarPop;
        int i3;
        q80 q80Var;
        int i4;
        int i5;
        byte[] bArr;
        int i6;
        byte[] bArr2;
        int i7;
        boolean z2;
        byte[] bArr3;
        long j4;
        int[] iArr;
        long[] jArr;
        boolean[] zArr;
        int i8;
        long j5;
        qy1 qy1Var;
        long j6;
        int i9;
        int iM134770h;
        int iM134770h2;
        int iM134770h3;
        int iM134770h4;
        long jM141287a;
        qy1 qy1Var2;
        boolean z3;
        int i10;
        q80 q80Var2 = this;
        loop0: while (true) {
            int i11 = 8;
            ?? r5 = 1;
            while (true) {
                if (q80Var2.f157179j.isEmpty() || q80Var2.f157179j.peek().f155894b != j3) {
                    break loop0;
                }
                aVarPop = q80Var2.f157179j.pop();
                i3 = aVarPop.f155893a;
                if (i3 == 1836019574) {
                    q80Var2.m139993a(aVarPop);
                }
            }
            if (i3 == 1836019558) {
                SparseArray<C22303b> sparseArray = q80Var2.f157171b;
                byte[] bArr4 = q80Var2.f157175f;
                int size = aVarPop.f155896d.size();
                int i12 = 0;
                while (i12 < size) {
                    AbstractC22127nf.a aVar = (AbstractC22127nf.a) aVarPop.f155896d.get(i12);
                    if (aVar.f155893a == 1953653094) {
                        AbstractC22127nf.b bVarM139120c = aVar.m139120c(1952868452);
                        bVarM139120c.getClass();
                        ca1 ca1Var = bVarM139120c.f155897b;
                        ca1Var.m134766e(i11);
                        int iM134770h5 = ca1Var.m134770h();
                        C22303b c22303b = sparseArray.get(ca1Var.m134770h());
                        if (c22303b == null) {
                            c22303b = null;
                        } else {
                            if ((iM134770h5 & 1) != 0) {
                                long jM134787y = ca1Var.m134787y();
                                qy1 qy1Var3 = c22303b.f157200b;
                                qy1Var3.f157493b = jM134787y;
                                qy1Var3.f157494c = jM134787y;
                            }
                            C22528tx c22528tx = c22303b.f157203e;
                            c22303b.f157200b.f157492a = new C22528tx((iM134770h5 & 2) != 0 ? ca1Var.m134770h() - r5 : c22528tx.f159016a, (iM134770h5 & 8) != 0 ? ca1Var.m134770h() : c22528tx.f159017b, (iM134770h5 & 16) != 0 ? ca1Var.m134770h() : c22528tx.f159018c, (iM134770h5 & 32) != 0 ? ca1Var.m134770h() : c22528tx.f159019d);
                        }
                        if (c22303b != null) {
                            qy1 qy1Var4 = c22303b.f157200b;
                            long j7 = qy1Var4.f157507p;
                            boolean z4 = qy1Var4.f157508q;
                            c22303b.m140002b();
                            c22303b.f157210l = r5;
                            AbstractC22127nf.b bVarM139120c2 = aVar.m139120c(1952867444);
                            if (bVarM139120c2 != null) {
                                ca1 ca1Var2 = bVarM139120c2.f155897b;
                                ca1Var2.m134766e(i11);
                                qy1Var4.f157507p = ((ca1Var2.m134770h() >> 24) & 255) == r5 ? ca1Var2.m134787y() : ca1Var2.m134784v();
                                qy1Var4.f157508q = r5;
                            } else {
                                qy1Var4.f157507p = j7;
                                qy1Var4.f157508q = z4;
                            }
                            ArrayList arrayList = aVar.f155895c;
                            int size2 = arrayList.size();
                            int i13 = 0;
                            int i14 = 0;
                            int i15 = 0;
                            while (true) {
                                i6 = 1953658222;
                                if (i13 >= size2) {
                                    break;
                                }
                                AbstractC22127nf.b bVar = (AbstractC22127nf.b) arrayList.get(i13);
                                if (bVar.f155893a == 1953658222) {
                                    ca1 ca1Var3 = bVar.f155897b;
                                    ca1Var3.m134766e(12);
                                    int iM134786x = ca1Var3.m134786x();
                                    if (iM134786x > 0) {
                                        i14 += iM134786x;
                                        i10 = 1;
                                        i15++;
                                    } else {
                                        i10 = 1;
                                    }
                                } else {
                                    i10 = 1;
                                }
                                i13 += i10;
                            }
                            c22303b.f157206h = 0;
                            c22303b.f157205g = 0;
                            c22303b.f157204f = 0;
                            qy1 qy1Var5 = c22303b.f157200b;
                            qy1Var5.f157495d = i15;
                            qy1Var5.f157496e = i14;
                            if (qy1Var5.f157498g.length < i15) {
                                qy1Var5.f157497f = new long[i15];
                                qy1Var5.f157498g = new int[i15];
                            }
                            if (qy1Var5.f157499h.length < i14) {
                                int i16 = (i14 * 125) / 100;
                                qy1Var5.f157499h = new int[i16];
                                qy1Var5.f157500i = new long[i16];
                                qy1Var5.f157501j = new boolean[i16];
                                qy1Var5.f157503l = new boolean[i16];
                            }
                            int i17 = 0;
                            int i18 = 0;
                            int i19 = 0;
                            while (i17 < size2) {
                                AbstractC22127nf.b bVar2 = (AbstractC22127nf.b) arrayList.get(i17);
                                if (bVar2.f155893a == i6) {
                                    int i20 = i18 + 1;
                                    ca1 ca1Var4 = bVar2.f155897b;
                                    ca1Var4.m134766e(8);
                                    int iM134770h6 = ca1Var4.m134770h();
                                    oy1 oy1Var = c22303b.f157202d.f159636a;
                                    qy1 qy1Var6 = c22303b.f157200b;
                                    C22528tx c22528tx2 = qy1Var6.f157492a;
                                    int i21 = u12.f159069a;
                                    qy1Var6.f157498g[i18] = ca1Var4.m134786x();
                                    long[] jArr2 = qy1Var6.f157497f;
                                    long j8 = qy1Var6.f157493b;
                                    jArr2[i18] = j8;
                                    if ((iM134770h6 & 1) != 0) {
                                        jArr2[i18] = j8 + ((long) ca1Var4.m134770h());
                                    }
                                    boolean z5 = (iM134770h6 & 4) != 0;
                                    int iM134770h7 = c22528tx2.f159019d;
                                    if (z5) {
                                        iM134770h7 = ca1Var4.m134770h();
                                    }
                                    boolean z6 = (iM134770h6 & 256) != 0;
                                    boolean z7 = (iM134770h6 & 512) != 0;
                                    boolean z8 = (iM134770h6 & 1024) != 0;
                                    boolean z9 = (iM134770h6 & C13781a.f101803n) != 0;
                                    long[] jArr3 = oy1Var.f156538h;
                                    int i22 = iM134770h7;
                                    if (jArr3 != null) {
                                        bArr3 = bArr4;
                                        if (jArr3.length == 1 && jArr3[0] == 0) {
                                            j4 = oy1Var.f156539i[0];
                                        }
                                        iArr = qy1Var6.f157499h;
                                        jArr = qy1Var6.f157500i;
                                        zArr = qy1Var6.f157501j;
                                        i8 = qy1Var6.f157498g[i18] + i19;
                                        j5 = oy1Var.f156533c;
                                        qy1Var = qy1Var6;
                                        j6 = qy1Var6.f157507p;
                                        i9 = i19;
                                        while (i9 < i8) {
                                            if (z6) {
                                                iM134770h = ca1Var4.m134770h();
                                            } else {
                                                iM134770h = c22528tx2.f159017b;
                                            }
                                            if (iM134770h >= 0) {
                                                throw ga1.m136630a("Unexpected negative value: " + iM134770h, (Exception) null);
                                            }
                                            if (z7) {
                                                iM134770h2 = ca1Var4.m134770h();
                                            } else {
                                                iM134770h2 = c22528tx2.f159018c;
                                            }
                                            if (iM134770h2 >= 0) {
                                                throw ga1.m136630a("Unexpected negative value: " + iM134770h2, (Exception) null);
                                            }
                                            if (z8) {
                                                iM134770h3 = ca1Var4.m134770h();
                                            } else if (i9 == 0 || !z5) {
                                                iM134770h3 = c22528tx2.f159019d;
                                            } else {
                                                iM134770h3 = i22;
                                            }
                                            if (z9) {
                                                iM134770h4 = ca1Var4.m134770h();
                                            } else {
                                                iM134770h4 = 0;
                                            }
                                            jM141287a = u12.m141287a((((long) iM134770h4) + j6) - j4, 1000000L, j5);
                                            jArr[i9] = jM141287a;
                                            long j9 = j5;
                                            qy1Var2 = qy1Var;
                                            if (!qy1Var2.f157508q) {
                                                jArr[i9] = jM141287a + c22303b.f157202d.f159643h;
                                            }
                                            iArr[i9] = iM134770h2;
                                            if (((iM134770h3 >> 16) & 1) == 0) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            zArr[i9] = z3;
                                            j6 += (long) iM134770h;
                                            i9++;
                                            qy1Var = qy1Var2;
                                            j5 = j9;
                                            i8 = i8;
                                            z6 = z6;
                                            z7 = z7;
                                            z5 = z5;
                                            z8 = z8;
                                            z9 = z9;
                                        }
                                        int i23 = i8;
                                        qy1Var.f157507p = j6;
                                        i18 = i20;
                                        i19 = i23;
                                    } else {
                                        bArr3 = bArr4;
                                    }
                                    j4 = 0;
                                    iArr = qy1Var6.f157499h;
                                    jArr = qy1Var6.f157500i;
                                    zArr = qy1Var6.f157501j;
                                    i8 = qy1Var6.f157498g[i18] + i19;
                                    j5 = oy1Var.f156533c;
                                    qy1Var = qy1Var6;
                                    j6 = qy1Var6.f157507p;
                                    i9 = i19;
                                    while (i9 < i8) {
                                        if (z6) {
                                            iM134770h = ca1Var4.m134770h();
                                        } else {
                                            iM134770h = c22528tx2.f159017b;
                                        }
                                        if (iM134770h >= 0) {
                                            throw ga1.m136630a("Unexpected negative value: " + iM134770h, (Exception) null);
                                        }
                                        if (z7) {
                                            iM134770h2 = ca1Var4.m134770h();
                                        } else {
                                            iM134770h2 = c22528tx2.f159018c;
                                        }
                                        if (iM134770h2 >= 0) {
                                            throw ga1.m136630a("Unexpected negative value: " + iM134770h2, (Exception) null);
                                        }
                                        if (z8) {
                                            iM134770h3 = ca1Var4.m134770h();
                                        } else if (i9 == 0) {
                                            iM134770h3 = c22528tx2.f159019d;
                                        } else {
                                            iM134770h3 = c22528tx2.f159019d;
                                        }
                                        if (z9) {
                                            iM134770h4 = ca1Var4.m134770h();
                                        } else {
                                            iM134770h4 = 0;
                                        }
                                        jM141287a = u12.m141287a((((long) iM134770h4) + j6) - j4, 1000000L, j5);
                                        jArr[i9] = jM141287a;
                                        long j10 = j5;
                                        qy1Var2 = qy1Var;
                                        if (!qy1Var2.f157508q) {
                                            jArr[i9] = jM141287a + c22303b.f157202d.f159643h;
                                        }
                                        iArr[i9] = iM134770h2;
                                        if (((iM134770h3 >> 16) & 1) == 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        zArr[i9] = z3;
                                        j6 += (long) iM134770h;
                                        i9++;
                                        qy1Var = qy1Var2;
                                        j5 = j10;
                                        i8 = i8;
                                        z6 = z6;
                                        z7 = z7;
                                        z5 = z5;
                                        z8 = z8;
                                        z9 = z9;
                                    }
                                    int i24 = i8;
                                    qy1Var.f157507p = j6;
                                    i18 = i20;
                                    i19 = i24;
                                } else {
                                    aVarPop = aVarPop;
                                    bArr3 = bArr4;
                                    i12 = i12;
                                    c22303b = c22303b;
                                }
                                i17++;
                                arrayList = arrayList;
                                size2 = size2;
                                size = size;
                                qy1Var4 = qy1Var4;
                                aVarPop = aVarPop;
                                i12 = i12;
                                c22303b = c22303b;
                                bArr4 = bArr3;
                                aVar = aVar;
                                i6 = 1953658222;
                            }
                            aVarPop = aVarPop;
                            byte[] bArr5 = bArr4;
                            i5 = size;
                            i4 = i12;
                            oy1 oy1Var2 = c22303b.f157202d.f159636a;
                            C22528tx c22528tx3 = qy1Var4.f157492a;
                            c22528tx3.getClass();
                            py1 py1VarM139719a = oy1Var2.m139719a(c22528tx3.f159016a);
                            AbstractC22127nf.b bVarM139120c3 = aVar.m139120c(1935763834);
                            if (bVarM139120c3 != null) {
                                py1VarM139719a.getClass();
                                ca1 ca1Var5 = bVarM139120c3.f155897b;
                                int i25 = py1VarM139719a.f157017d;
                                ca1Var5.m134766e(8);
                                if ((ca1Var5.m134770h() & 1) == 1) {
                                    ca1Var5.m134768f(8);
                                }
                                int iM134782t = ca1Var5.m134782t();
                                int iM134786x2 = ca1Var5.m134786x();
                                if (iM134786x2 > qy1Var4.f157496e) {
                                    throw ga1.m136630a("Saiz sample count " + iM134786x2 + " is greater than fragment sample count" + qy1Var4.f157496e, (Exception) null);
                                }
                                if (iM134782t == 0) {
                                    boolean[] zArr2 = qy1Var4.f157503l;
                                    i7 = 0;
                                    for (int i26 = 0; i26 < iM134786x2; i26++) {
                                        int iM134782t2 = ca1Var5.m134782t();
                                        i7 += iM134782t2;
                                        zArr2[i26] = iM134782t2 > i25;
                                    }
                                    z2 = false;
                                } else {
                                    boolean z10 = iM134782t > i25;
                                    i7 = iM134782t * iM134786x2;
                                    z2 = false;
                                    Arrays.fill(qy1Var4.f157503l, 0, iM134786x2, z10);
                                }
                                Arrays.fill(qy1Var4.f157503l, iM134786x2, qy1Var4.f157496e, z2);
                                if (i7 > 0) {
                                    qy1Var4.f157505n.m134761c(i7);
                                    qy1Var4.f157502k = true;
                                    qy1Var4.f157506o = true;
                                }
                            }
                            AbstractC22127nf.b bVarM139120c4 = aVar.m139120c(1935763823);
                            if (bVarM139120c4 != null) {
                                ca1 ca1Var6 = bVarM139120c4.f155897b;
                                ca1Var6.m134766e(8);
                                int iM134770h8 = ca1Var6.m134770h();
                                if ((iM134770h8 & 1) == 1) {
                                    ca1Var6.m134768f(8);
                                }
                                int iM134786x3 = ca1Var6.m134786x();
                                if (iM134786x3 != 1) {
                                    throw ga1.m136630a("Unexpected saio entry count: " + iM134786x3, (Exception) null);
                                }
                                qy1Var4.f157494c += ((iM134770h8 >> 24) & 255) == 0 ? ca1Var6.m134784v() : ca1Var6.m134787y();
                            }
                            byte[] bArr6 = null;
                            AbstractC22127nf.b bVarM139120c5 = aVar.m139120c(1936027235);
                            if (bVarM139120c5 != null) {
                                m139992a(bVarM139120c5.f155897b, 0, qy1Var4);
                            }
                            String str = py1VarM139719a != null ? py1VarM139719a.f157015b : null;
                            ca1 ca1Var7 = null;
                            ca1 ca1Var8 = null;
                            for (int i27 = 0; i27 < aVar.f155895c.size(); i27++) {
                                AbstractC22127nf.b bVar3 = (AbstractC22127nf.b) aVar.f155895c.get(i27);
                                ca1 ca1Var9 = bVar3.f155897b;
                                int i28 = bVar3.f155893a;
                                if (i28 == 1935828848) {
                                    ca1Var9.m134766e(12);
                                    if (ca1Var9.m134770h() == 1936025959) {
                                        ca1Var7 = ca1Var9;
                                    }
                                } else if (i28 == 1936158820) {
                                    ca1Var9.m134766e(12);
                                    if (ca1Var9.m134770h() == 1936025959) {
                                        ca1Var8 = ca1Var9;
                                    }
                                }
                            }
                            if (ca1Var7 != null && ca1Var8 != null) {
                                ca1Var7.m134766e(8);
                                int iM134770h9 = (ca1Var7.m134770h() >> 24) & 255;
                                ca1Var7.m134768f(4);
                                if (iM134770h9 == 1) {
                                    ca1Var7.m134768f(4);
                                }
                                if (ca1Var7.m134770h() != 1) {
                                    throw ga1.m136629a("Entry count in sbgp != 1 (unsupported).");
                                }
                                ca1Var8.m134766e(8);
                                int iM134770h10 = (ca1Var8.m134770h() >> 24) & 255;
                                ca1Var8.m134768f(4);
                                if (iM134770h10 == 1) {
                                    if (ca1Var8.m134784v() == 0) {
                                        throw ga1.m136629a("Variable length description in sgpd found (unsupported)");
                                    }
                                } else if (iM134770h10 >= 2) {
                                    ca1Var8.m134768f(4);
                                }
                                if (ca1Var8.m134784v() != 1) {
                                    throw ga1.m136629a("Entry count in sgpd != 1 (unsupported).");
                                }
                                ca1Var8.m134768f(1);
                                int iM134782t3 = ca1Var8.m134782t();
                                int i29 = (iM134782t3 & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                                int i30 = iM134782t3 & 15;
                                boolean z11 = ca1Var8.m134782t() == 1;
                                if (z11) {
                                    int iM134782t4 = ca1Var8.m134782t();
                                    byte[] bArr7 = new byte[16];
                                    ca1Var8.m134758a(bArr7, 0, 16);
                                    if (iM134782t4 == 0) {
                                        int iM134782t5 = ca1Var8.m134782t();
                                        bArr6 = new byte[iM134782t5];
                                        ca1Var8.m134758a(bArr6, 0, iM134782t5);
                                    }
                                    qy1Var4.f157502k = true;
                                    qy1Var4.f157504m = new py1(z11, str, iM134782t4, bArr7, i29, i30, bArr6);
                                }
                            }
                            int size3 = aVar.f155895c.size();
                            int i31 = 0;
                            while (i31 < size3) {
                                AbstractC22127nf.b bVar4 = (AbstractC22127nf.b) aVar.f155895c.get(i31);
                                if (bVar4.f155893a == 1970628964) {
                                    ca1 ca1Var10 = bVar4.f155897b;
                                    ca1Var10.m134766e(8);
                                    bArr2 = bArr5;
                                    ca1Var10.m134758a(bArr2, 0, 16);
                                    if (Arrays.equals(bArr2, f157163F)) {
                                        m139992a(ca1Var10, 16, qy1Var4);
                                    }
                                } else {
                                    bArr2 = bArr5;
                                }
                                i31++;
                                bArr5 = bArr2;
                            }
                            bArr = bArr5;
                        }
                        i12 = i4 + 1;
                        bArr4 = bArr;
                        sparseArray = sparseArray;
                        size = i5;
                        aVarPop = aVarPop;
                        i11 = 8;
                        r5 = 1;
                    } else {
                        sparseArray = sparseArray;
                    }
                    bArr = bArr4;
                    i5 = size;
                    i4 = i12;
                    i12 = i4 + 1;
                    bArr4 = bArr;
                    sparseArray = sparseArray;
                    size = i5;
                    aVarPop = aVarPop;
                    i11 = 8;
                    r5 = 1;
                }
                DrmInitData drmInitDataM139990a = m139990a(aVarPop.f155895c);
                q80Var = this;
                if (drmInitDataM139990a != null) {
                    int size4 = q80Var.f157171b.size();
                    for (int i32 = 0; i32 < size4; i32++) {
                        C22303b c22303bValueAt = q80Var.f157171b.valueAt(i32);
                        oy1 oy1Var3 = c22303bValueAt.f157202d.f159636a;
                        C22528tx c22528tx4 = c22303bValueAt.f157200b.f157492a;
                        int i33 = u12.f159069a;
                        py1 py1VarM139719a2 = oy1Var3.m139719a(c22528tx4.f159016a);
                        c22303bValueAt.f157199a.mo136066a(c22303bValueAt.f157202d.f159636a.f156536f.m137954a().m138020a(drmInitDataM139990a.m116089a(py1VarM139719a2 != null ? py1VarM139719a2.f157015b : null)).m138026a());
                    }
                }
                if (q80Var.f157189t != C16907C.TIME_UNSET) {
                    int size5 = q80Var.f157171b.size();
                    for (int i34 = 0; i34 < size5; i34++) {
                        C22303b c22303bValueAt2 = q80Var.f157171b.valueAt(i34);
                        long j11 = q80Var.f157189t;
                        int i35 = c22303bValueAt2.f157204f;
                        while (true) {
                            qy1 qy1Var7 = c22303bValueAt2.f157200b;
                            if (i35 >= qy1Var7.f157496e || qy1Var7.f157500i[i35] >= j11) {
                                break;
                            }
                            if (qy1Var7.f157501j[i35]) {
                                c22303bValueAt2.f157207i = i35;
                            }
                            i35++;
                        }
                    }
                    q80Var.f157189t = C16907C.TIME_UNSET;
                }
            } else {
                q80Var = q80Var2;
                if (!q80Var.f157179j.isEmpty()) {
                    q80Var.f157179j.peek().f155896d.add(aVarPop);
                }
            }
            q80Var2 = q80Var;
        }
        q80 q80Var3 = q80Var2;
        q80Var3.f157182m = 0;
        q80Var3.f157185p = 0;
    }

    /* JADX INFO: renamed from: a */
    private static void m139992a(ca1 ca1Var, int i3, qy1 qy1Var) throws ga1 {
        ca1Var.m134766e(i3 + 8);
        int iM134770h = ca1Var.m134770h();
        if ((iM134770h & 1) != 0) {
            throw ga1.m136629a("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z2 = (iM134770h & 2) != 0;
        int iM134786x = ca1Var.m134786x();
        if (iM134786x == 0) {
            Arrays.fill(qy1Var.f157503l, 0, qy1Var.f157496e, false);
            return;
        }
        if (iM134786x != qy1Var.f157496e) {
            throw ga1.m136630a("Senc sample count " + iM134786x + " is different from fragment sample count" + qy1Var.f157496e, (Exception) null);
        }
        Arrays.fill(qy1Var.f157503l, 0, iM134786x, z2);
        qy1Var.f157505n.m134761c(ca1Var.m134753a());
        qy1Var.f157502k = true;
        qy1Var.f157506o = true;
        ca1Var.m134758a(qy1Var.f157505n.m134762c(), 0, qy1Var.f157505n.m134765e());
        qy1Var.f157505n.m134766e(0);
        qy1Var.f157506o = false;
    }

    /* JADX INFO: renamed from: a */
    private void m139993a(AbstractC22127nf.a aVar) throws ga1 {
        C22528tx c22528tx;
        C22528tx c22528tx2;
        DrmInitData drmInitDataM139990a = m139990a(aVar.f155895c);
        AbstractC22127nf.a aVarM139119b = aVar.m139119b(1836475768);
        aVarM139119b.getClass();
        SparseArray sparseArray = new SparseArray();
        int size = aVarM139119b.f155895c.size();
        long jM134784v = -9223372036854775807L;
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC22127nf.b bVar = (AbstractC22127nf.b) aVarM139119b.f155895c.get(i3);
            int i4 = bVar.f155893a;
            if (i4 == 1953654136) {
                ca1 ca1Var = bVar.f155897b;
                ca1Var.m134766e(12);
                Pair pairCreate = Pair.create(Integer.valueOf(ca1Var.m134770h()), new C22528tx(ca1Var.m134770h() - 1, ca1Var.m134770h(), ca1Var.m134770h(), ca1Var.m134770h()));
                sparseArray.put(((Integer) pairCreate.first).intValue(), (C22528tx) pairCreate.second);
            } else if (i4 == 1835362404) {
                ca1 ca1Var2 = bVar.f155897b;
                ca1Var2.m134766e(8);
                jM134784v = ((ca1Var2.m134770h() >> 24) & 255) == 0 ? ca1Var2.m134784v() : ca1Var2.m134787y();
            }
        }
        ArrayList arrayListM139419a = C22184of.m139419a(aVar, new ha0(), jM134784v, drmInitDataM139990a, false, false, new ea0() { // from class: com.yandex.mobile.ads.impl.vr2
            @Override // com.yandex.mobile.ads.impl.ea0
            public final Object apply(Object obj) {
                return this.f160282a.m139996a((oy1) obj);
            }
        });
        int size2 = arrayListM139419a.size();
        if (this.f157171b.size() == 0) {
            for (int i5 = 0; i5 < size2; i5++) {
                uy1 uy1Var = (uy1) arrayListM139419a.get(i5);
                oy1 oy1Var = uy1Var.f159636a;
                ty1 ty1VarMo135627a = this.f157166B.mo135627a(i5, oy1Var.f156532b);
                int i6 = oy1Var.f156531a;
                if (sparseArray.size() == 1) {
                    c22528tx2 = (C22528tx) sparseArray.valueAt(0);
                } else {
                    c22528tx2 = (C22528tx) sparseArray.get(i6);
                    c22528tx2.getClass();
                }
                this.f157171b.put(oy1Var.f156531a, new C22303b(ty1VarMo135627a, uy1Var, c22528tx2));
                this.f157190u = Math.max(this.f157190u, oy1Var.f156535e);
            }
            this.f157166B.mo135628a();
            return;
        }
        if (this.f157171b.size() != size2) {
            throw new IllegalStateException();
        }
        for (int i7 = 0; i7 < size2; i7++) {
            uy1 uy1Var2 = (uy1) arrayListM139419a.get(i7);
            oy1 oy1Var2 = uy1Var2.f159636a;
            C22303b c22303b = this.f157171b.get(oy1Var2.f156531a);
            int i8 = oy1Var2.f156531a;
            if (sparseArray.size() == 1) {
                c22528tx = (C22528tx) sparseArray.valueAt(0);
            } else {
                c22528tx = (C22528tx) sparseArray.get(i8);
                c22528tx.getClass();
            }
            c22303b.m140001a(uy1Var2, c22528tx);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static g40[] m139994a() {
        return new g40[]{new q80(0)};
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0211  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v20 */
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
    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        int i3;
        Exception exc;
        ?? r9;
        String str;
        String str2;
        long jM141287a;
        long jM134784v;
        long j3;
        long j4;
        long jM134787y;
        long jM134787y2;
        C22303b c22303b;
        int i4;
        int iMo136067b;
        boolean z2;
        loop0: while (true) {
            i3 = 1;
            while (true) {
                int i5 = this.f157182m;
                exc = null;
                r9 = 0;
                if (i5 == 0) {
                    if (this.f157185p == 0) {
                        if (!((C21435cx) h40Var).mo135101a(this.f157178i.m134762c(), 0, 8, true)) {
                            return -1;
                        }
                        this.f157185p = 8;
                        this.f157178i.m134766e(0);
                        this.f157184o = this.f157178i.m134784v();
                        this.f157183n = this.f157178i.m134770h();
                    }
                    long j5 = this.f157184o;
                    if (j5 == 1) {
                        ((C21435cx) h40Var).mo135101a(this.f157178i.m134762c(), 8, 8, false);
                        this.f157185p += 8;
                        this.f157184o = this.f157178i.m134787y();
                    } else if (j5 == 0) {
                        C21435cx c21435cx = (C21435cx) h40Var;
                        long jMo135102b = c21435cx.mo135102b();
                        if (jMo135102b == -1 && !this.f157179j.isEmpty()) {
                            jMo135102b = this.f157179j.peek().f155894b;
                        }
                        if (jMo135102b != -1) {
                            this.f157184o = (jMo135102b - c21435cx.mo135097a()) + ((long) this.f157185p);
                        }
                    }
                    if (this.f157184o < this.f157185p) {
                        throw ga1.m136629a("Atom size less than header length (unsupported).");
                    }
                    C21435cx c21435cx2 = (C21435cx) h40Var;
                    long jMo135097a = c21435cx2.mo135097a() - ((long) this.f157185p);
                    int i6 = this.f157183n;
                    if ((i6 == 1836019558 || i6 == 1835295092) && !this.f157169E) {
                        this.f157166B.mo135629a(new lq1.C22017b(this.f157190u, jMo135097a));
                        this.f157169E = true;
                    }
                    if (this.f157183n == 1836019558) {
                        int size = this.f157171b.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            qy1 qy1Var = this.f157171b.valueAt(i7).f157200b;
                            qy1Var.getClass();
                            qy1Var.f157494c = jMo135097a;
                            qy1Var.f157493b = jMo135097a;
                        }
                    }
                    int i8 = this.f157183n;
                    if (i8 == 1835295092) {
                        this.f157192w = null;
                        this.f157187r = jMo135097a + this.f157184o;
                        this.f157182m = 2;
                        break;
                    }
                    if (i8 == 1836019574 || i8 == 1953653099 || i8 == 1835297121 || i8 == 1835626086 || i8 == 1937007212 || i8 == 1836019558 || i8 == 1953653094 || i8 == 1836475768 || i8 == 1701082227) {
                        long jMo135097a2 = (c21435cx2.mo135097a() + this.f157184o) - 8;
                        this.f157179j.push(new AbstractC22127nf.a(this.f157183n, jMo135097a2));
                        if (this.f157184o != this.f157185p) {
                            this.f157182m = 0;
                            this.f157185p = 0;
                            break;
                        }
                        m139991a(jMo135097a2);
                        break;
                    }
                    if (i8 == 1751411826 || i8 == 1835296868 || i8 == 1836476516 || i8 == 1936286840 || i8 == 1937011556 || i8 == 1937011827 || i8 == 1668576371 || i8 == 1937011555 || i8 == 1937011578 || i8 == 1937013298 || i8 == 1937007471 || i8 == 1668232756 || i8 == 1937011571 || i8 == 1952867444 || i8 == 1952868452 || i8 == 1953196132 || i8 == 1953654136 || i8 == 1953658222 || i8 == 1886614376 || i8 == 1935763834 || i8 == 1935763823 || i8 == 1936027235 || i8 == 1970628964 || i8 == 1935828848 || i8 == 1936158820 || i8 == 1701606260 || i8 == 1835362404 || i8 == 1701671783) {
                        if (this.f157185p != 8) {
                            throw ga1.m136629a("Leaf atom defines extended atom size (unsupported).");
                        }
                        long j6 = this.f157184o;
                        if (j6 > 2147483647L) {
                            throw ga1.m136629a("Leaf atom with length > 2147483647 (unsupported).");
                        }
                        ca1 ca1Var = new ca1((int) j6);
                        System.arraycopy(this.f157178i.m134762c(), 0, ca1Var.m134762c(), 0, 8);
                        this.f157186q = ca1Var;
                        this.f157182m = 1;
                        break;
                    }
                    if (this.f157184o > 2147483647L) {
                        throw ga1.m136629a("Skipping atom with length > 2147483647 (unsupported).");
                    }
                    this.f157186q = null;
                    i3 = 1;
                    this.f157182m = 1;
                } else {
                    if (i5 == i3) {
                        int i9 = ((int) this.f157184o) - this.f157185p;
                        ca1 ca1Var2 = this.f157186q;
                        if (ca1Var2 != null) {
                            C21435cx c21435cx3 = (C21435cx) h40Var;
                            c21435cx3.mo135101a(ca1Var2.m134762c(), 8, i9, false);
                            int i10 = this.f157183n;
                            AbstractC22127nf.b bVar = new AbstractC22127nf.b(i10, ca1Var2);
                            long jMo135097a3 = c21435cx3.mo135097a();
                            if (!this.f157179j.isEmpty()) {
                                this.f157179j.peek().f155895c.add(bVar);
                            } else if (i10 == 1936286840) {
                                ca1Var2.m134766e(8);
                                int iM134770h = (ca1Var2.m134770h() >> 24) & 255;
                                ca1Var2.m134768f(4);
                                long jM134784v2 = ca1Var2.m134784v();
                                if (iM134770h == 0) {
                                    jM134787y = ca1Var2.m134784v();
                                    jM134787y2 = ca1Var2.m134784v();
                                } else {
                                    jM134787y = ca1Var2.m134787y();
                                    jM134787y2 = ca1Var2.m134787y();
                                }
                                long j7 = jM134787y;
                                long j8 = jM134787y2 + jMo135097a3;
                                long jM141287a2 = u12.m141287a(j7, 1000000L, jM134784v2);
                                ca1Var2.m134768f(2);
                                int iM134788z = ca1Var2.m134788z();
                                int[] iArr = new int[iM134788z];
                                long[] jArr = new long[iM134788z];
                                long[] jArr2 = new long[iM134788z];
                                long[] jArr3 = new long[iM134788z];
                                long jM141287a3 = jM141287a2;
                                int i11 = 0;
                                while (i11 < iM134788z) {
                                    int iM134770h2 = ca1Var2.m134770h();
                                    if ((iM134770h2 & Integer.MIN_VALUE) != 0) {
                                        throw ga1.m136630a("Unhandled indirect reference", (Exception) null);
                                    }
                                    long jM134784v3 = ca1Var2.m134784v();
                                    iArr[i11] = iM134770h2 & Integer.MAX_VALUE;
                                    jArr[i11] = j8;
                                    jArr3[i11] = jM141287a3;
                                    long j9 = j7 + jM134784v3;
                                    long[] jArr4 = jArr3;
                                    int i12 = i11;
                                    long[] jArr5 = jArr2;
                                    jM141287a3 = u12.m141287a(j9, 1000000L, jM134784v2);
                                    jArr5[i12] = jM141287a3 - jArr4[i12];
                                    ca1Var2.m134768f(4);
                                    j8 += (long) iArr[i12];
                                    i11 = i12 + 1;
                                    jArr3 = jArr4;
                                    jArr = jArr;
                                    jArr2 = jArr5;
                                    j7 = j9;
                                    iM134788z = iM134788z;
                                }
                                Pair pairCreate = Pair.create(Long.valueOf(jM141287a2), new C21619fm(iArr, jArr, jArr2, jArr3));
                                this.f157191v = ((Long) pairCreate.first).longValue();
                                this.f157166B.mo135629a((lq1) pairCreate.second);
                                this.f157169E = true;
                            } else if (i10 == 1701671783 && this.f157167C.length != 0) {
                                ca1Var2.m134766e(8);
                                int iM134770h3 = (ca1Var2.m134770h() >> 24) & 255;
                                if (iM134770h3 == 0) {
                                    String strM134779q = ca1Var2.m134779q();
                                    strM134779q.getClass();
                                    String strM134779q2 = ca1Var2.m134779q();
                                    strM134779q2.getClass();
                                    long jM134784v4 = ca1Var2.m134784v();
                                    long jM141287a4 = u12.m141287a(ca1Var2.m134784v(), 1000000L, jM134784v4);
                                    long j10 = this.f157191v;
                                    long j11 = j10 != C16907C.TIME_UNSET ? j10 + jM141287a4 : -9223372036854775807L;
                                    str = strM134779q;
                                    str2 = strM134779q2;
                                    jM141287a = u12.m141287a(ca1Var2.m134784v(), 1000L, jM134784v4);
                                    jM134784v = ca1Var2.m134784v();
                                    j3 = jM141287a4;
                                    j4 = j11;
                                } else if (iM134770h3 != 1) {
                                    hn0.m137068a("Skipping unsupported emsg version: ", iM134770h3, "FragmentedMp4Extractor");
                                } else {
                                    long jM134784v5 = ca1Var2.m134784v();
                                    long jM141287a5 = u12.m141287a(ca1Var2.m134787y(), 1000000L, jM134784v5);
                                    long jM141287a6 = u12.m141287a(ca1Var2.m134784v(), 1000L, jM134784v5);
                                    long jM134784v6 = ca1Var2.m134784v();
                                    String strM134779q3 = ca1Var2.m134779q();
                                    strM134779q3.getClass();
                                    String strM134779q4 = ca1Var2.m134779q();
                                    strM134779q4.getClass();
                                    str = strM134779q3;
                                    str2 = strM134779q4;
                                    jM141287a = jM141287a6;
                                    j4 = jM141287a5;
                                    jM134784v = jM134784v6;
                                    j3 = -9223372036854775807L;
                                }
                                byte[] bArr = new byte[ca1Var2.m134753a()];
                                ca1Var2.m134758a(bArr, 0, ca1Var2.m134753a());
                                ca1 ca1Var3 = new ca1(this.f157177h.m138368a(new EventMessage(str, str2, jM141287a, jM134784v, bArr)));
                                int iM134753a = ca1Var3.m134753a();
                                for (ty1 ty1Var : this.f157167C) {
                                    ca1Var3.m134766e(0);
                                    ty1Var.mo136064a(iM134753a, ca1Var3);
                                }
                                if (j4 == C16907C.TIME_UNSET) {
                                    this.f157180k.addLast(new C22302a(iM134753a, j3, true));
                                    this.f157188s += iM134753a;
                                } else if (this.f157180k.isEmpty()) {
                                    for (ty1 ty1Var2 : this.f157167C) {
                                        ty1Var2.mo136065a(j4, 1, iM134753a, 0, null);
                                    }
                                } else {
                                    this.f157180k.addLast(new C22302a(iM134753a, j4, false));
                                    this.f157188s += iM134753a;
                                }
                            }
                        } else {
                            ((C21435cx) h40Var).mo135098a(i9);
                        }
                        m139991a(((C21435cx) h40Var).mo135097a());
                        break;
                    }
                    long j12 = Long.MAX_VALUE;
                    if (i5 != 2) {
                        c22303b = this.f157192w;
                        if (c22303b != null) {
                            break loop0;
                        }
                        SparseArray<C22303b> sparseArray = this.f157171b;
                        int size2 = sparseArray.size();
                        long j13 = Long.MAX_VALUE;
                        C22303b c22303b2 = null;
                        for (int i13 = 0; i13 < size2; i13 += i3) {
                            C22303b c22303bValueAt = sparseArray.valueAt(i13);
                            boolean z3 = c22303bValueAt.f157210l;
                            if ((z3 || c22303bValueAt.f157204f != c22303bValueAt.f157202d.f159637b) && (!z3 || c22303bValueAt.f157206h != c22303bValueAt.f157200b.f157495d)) {
                                long j14 = !z3 ? c22303bValueAt.f157202d.f159638c[c22303bValueAt.f157204f] : c22303bValueAt.f157200b.f157497f[c22303bValueAt.f157206h];
                                if (j14 < j13) {
                                    c22303b2 = c22303bValueAt;
                                    j13 = j14;
                                }
                            }
                        }
                        if (c22303b2 != null) {
                            C21435cx c21435cx4 = (C21435cx) h40Var;
                            int iMo135097a = (int) ((!c22303b2.f157210l ? c22303b2.f157202d.f159638c[c22303b2.f157204f] : c22303b2.f157200b.f157497f[c22303b2.f157206h]) - c21435cx4.mo135097a());
                            if (iMo135097a < 0) {
                                oo0.m139506d("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                iMo135097a = 0;
                            }
                            c21435cx4.mo135098a(iMo135097a);
                            this.f157192w = c22303b2;
                            c22303b = c22303b2;
                            break loop0;
                        }
                        C21435cx c21435cx5 = (C21435cx) h40Var;
                        int iMo135097a2 = (int) (this.f157187r - c21435cx5.mo135097a());
                        if (iMo135097a2 < 0) {
                            throw ga1.m136630a("Offset to end of mdat was negative.", (Exception) null);
                        }
                        c21435cx5.mo135098a(iMo135097a2);
                        this.f157182m = 0;
                        this.f157185p = 0;
                    } else {
                        int size3 = this.f157171b.size();
                        C22303b c22303bValueAt2 = null;
                        for (int i14 = 0; i14 < size3; i14 += i3) {
                            qy1 qy1Var2 = this.f157171b.valueAt(i14).f157200b;
                            if (qy1Var2.f157506o) {
                                long j15 = qy1Var2.f157494c;
                                if (j15 < j12) {
                                    c22303bValueAt2 = this.f157171b.valueAt(i14);
                                    j12 = j15;
                                }
                            }
                        }
                        if (c22303bValueAt2 == null) {
                            this.f157182m = 3;
                        } else {
                            C21435cx c21435cx6 = (C21435cx) h40Var;
                            int iMo135097a3 = (int) (j12 - c21435cx6.mo135097a());
                            if (iMo135097a3 < 0) {
                                throw ga1.m136630a("Offset to encryption data was negative.", (Exception) null);
                            }
                            c21435cx6.mo135098a(iMo135097a3);
                            qy1 qy1Var3 = c22303bValueAt2.f157200b;
                            c21435cx6.mo135101a(qy1Var3.f157505n.m134762c(), 0, qy1Var3.f157505n.m134765e(), false);
                            qy1Var3.f157505n.m134766e(0);
                            qy1Var3.f157506o = false;
                        }
                    }
                }
            }
        }
        char c3 = 6;
        if (this.f157182m == 3) {
            int i15 = !c22303b.f157210l ? c22303b.f157202d.f159639d[c22303b.f157204f] : c22303b.f157200b.f157499h[c22303b.f157204f];
            this.f157193x = i15;
            if (c22303b.f157204f < c22303b.f157207i) {
                ((C21435cx) h40Var).mo135098a(i15);
                py1 py1VarM140000a = c22303b.m140000a();
                if (py1VarM140000a != null) {
                    ca1 ca1Var4 = c22303b.f157200b.f157505n;
                    int i16 = py1VarM140000a.f157017d;
                    if (i16 != 0) {
                        ca1Var4.m134768f(i16);
                    }
                    qy1 qy1Var4 = c22303b.f157200b;
                    int i17 = c22303b.f157204f;
                    if (qy1Var4.f157502k && qy1Var4.f157503l[i17]) {
                        ca1Var4.m134768f(ca1Var4.m134788z() * 6);
                    }
                }
                c22303b.f157204f += i3;
                if (c22303b.f157210l) {
                    int i18 = c22303b.f157205g + i3;
                    c22303b.f157205g = i18;
                    int[] iArr2 = c22303b.f157200b.f157498g;
                    int i19 = c22303b.f157206h;
                    if (i18 == iArr2[i19]) {
                        c22303b.f157206h = i19 + i3;
                        c22303b.f157205g = 0;
                        this.f157192w = null;
                    }
                } else {
                    this.f157192w = null;
                }
                this.f157182m = 3;
                return 0;
            }
            if (c22303b.f157202d.f159636a.f156537g == i3) {
                this.f157193x = i15 - 8;
                ((C21435cx) h40Var).mo135098a(8);
            }
            if ("audio/ac4".equals(c22303b.f157202d.f159636a.f156536f.f154455m)) {
                this.f157194y = c22303b.m139999a(this.f157193x, 7);
                C22665w.m142271a(this.f157193x, this.f157176g);
                c22303b.f157199a.mo136064a(7, this.f157176g);
                this.f157194y += 7;
            } else {
                this.f157194y = c22303b.m139999a(this.f157193x, 0);
            }
            this.f157193x += this.f157194y;
            this.f157182m = 4;
            this.f157195z = 0;
        }
        uy1 uy1Var = c22303b.f157202d;
        oy1 oy1Var = uy1Var.f159636a;
        ty1 ty1Var3 = c22303b.f157199a;
        long j16 = c22303b.f157210l ? c22303b.f157200b.f157500i[c22303b.f157204f] : uy1Var.f159641f[c22303b.f157204f];
        if (oy1Var.f156540j == 0) {
            while (true) {
                int i20 = this.f157194y;
                int i21 = this.f157193x;
                if (i20 >= i21) {
                    break;
                }
                this.f157194y += ty1Var3.mo136067b(h40Var, i21 - i20, false);
            }
        } else {
            byte[] bArrM134762c = this.f157173d.m134762c();
            bArrM134762c[0] = 0;
            bArrM134762c[i3] = 0;
            bArrM134762c[2] = 0;
            int i22 = oy1Var.f156540j;
            int i23 = i22 + 1;
            int i24 = 4 - i22;
            while (this.f157194y < this.f157193x) {
                int i25 = this.f157195z;
                if (i25 == 0) {
                    ((C21435cx) h40Var).mo135101a(bArrM134762c, i24, i23, r9);
                    this.f157173d.m134766e(r9);
                    int iM134770h4 = this.f157173d.m134770h();
                    if (iM134770h4 < i3) {
                        throw ga1.m136630a("Invalid NAL length", exc);
                    }
                    this.f157195z = iM134770h4 - i3;
                    this.f157172c.m134766e(r9);
                    ty1Var3.mo136064a(4, this.f157172c);
                    ty1Var3.mo136064a(i3, this.f157173d);
                    if (this.f157168D.length > 0) {
                        String str3 = oy1Var.f156536f.f154455m;
                        byte b3 = bArrM134762c[4];
                        byte[] bArr2 = dz0.f151738a;
                        if (("video/avc".equals(str3) && (b3 & Ascii.f52492US) == c3) || ("video/hevc".equals(str3) && ((b3 & 126) >> i3) == 39)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    this.f157165A = z2;
                    this.f157194y += 5;
                    this.f157193x += i24;
                } else {
                    if (this.f157165A) {
                        this.f157174e.m134761c(i25);
                        ((C21435cx) h40Var).mo135101a(this.f157174e.m134762c(), 0, this.f157195z, false);
                        ty1Var3.mo136064a(this.f157195z, this.f157174e);
                        iMo136067b = this.f157195z;
                        int iM135614a = dz0.m135614a(this.f157174e.m134765e(), this.f157174e.m134762c());
                        this.f157174e.m134766e("video/hevc".equals(oy1Var.f156536f.f154455m) ? 1 : 0);
                        this.f157174e.m134764d(iM135614a);
                        C22845yl.m143261a(j16, this.f157174e, this.f157168D);
                    } else {
                        iMo136067b = ty1Var3.mo136067b(h40Var, i25, false);
                    }
                    this.f157194y += iMo136067b;
                    this.f157195z -= iMo136067b;
                    c3 = 6;
                    exc = null;
                }
                r9 = 0;
            }
        }
        int i26 = c22303b.f157210l ? c22303b.f157200b.f157501j[c22303b.f157204f] ? 1 : 0 : c22303b.f157202d.f159642g[c22303b.f157204f];
        if (c22303b.m140000a() != null) {
            i26 |= 1073741824;
        }
        int i27 = i26;
        py1 py1VarM140000a2 = c22303b.m140000a();
        ty1Var3.mo136065a(j16, i27, this.f157193x, 0, py1VarM140000a2 != null ? py1VarM140000a2.f157016c : null);
        while (!this.f157180k.isEmpty()) {
            C22302a c22302aRemoveFirst = this.f157180k.removeFirst();
            this.f157188s -= c22302aRemoveFirst.f157198c;
            long j17 = c22302aRemoveFirst.f157196a;
            if (c22302aRemoveFirst.f157197b) {
                j17 += j16;
            }
            ty1[] ty1VarArr = this.f157167C;
            int length = ty1VarArr.length;
            for (int i28 = 0; i28 < length; i28 += i3) {
                ty1VarArr[i28].mo136065a(j17, 1, c22302aRemoveFirst.f157198c, this.f157188s, null);
            }
        }
        c22303b.f157204f += i3;
        if (c22303b.f157210l) {
            int i29 = c22303b.f157205g + i3;
            c22303b.f157205g = i29;
            int[] iArr3 = c22303b.f157200b.f157498g;
            int i30 = c22303b.f157206h;
            if (i29 == iArr3[i30]) {
                c22303b.f157206h = i30 + i3;
                i4 = 0;
                c22303b.f157205g = 0;
            } else {
                i4 = 0;
            }
            this.f157182m = 3;
            return i4;
        }
        i4 = 0;
        this.f157192w = null;
        this.f157182m = 3;
        return i4;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    protected final oy1 m139996a(@Nullable oy1 oy1Var) {
        return oy1Var;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        int size = this.f157171b.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f157171b.valueAt(i3).m140002b();
        }
        this.f157180k.clear();
        this.f157188s = 0;
        this.f157189t = j4;
        this.f157179j.clear();
        this.f157182m = 0;
        this.f157185p = 0;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        int i3;
        this.f157166B = i40Var;
        int i4 = 0;
        this.f157182m = 0;
        this.f157185p = 0;
        ty1[] ty1VarArr = new ty1[2];
        this.f157167C = ty1VarArr;
        ty1 ty1Var = this.f157181l;
        if (ty1Var != null) {
            ty1VarArr[0] = ty1Var;
            i3 = 1;
        } else {
            i3 = 0;
        }
        ty1[] ty1VarArr2 = (ty1[]) u12.m141303a(i3, ty1VarArr);
        this.f157167C = ty1VarArr2;
        for (ty1 ty1Var2 : ty1VarArr2) {
            ty1Var2.mo136066a(f157164G);
        }
        this.f157168D = new ty1[this.f157170a.size()];
        int i5 = 100;
        while (i4 < this.f157168D.length) {
            int i6 = i5 + 1;
            ty1 ty1VarMo135627a = this.f157166B.mo135627a(i5, 3);
            ty1VarMo135627a.mo136066a(this.f157170a.get(i4));
            this.f157168D[i4] = ty1VarMo135627a;
            i4++;
            i5 = i6;
        }
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        return yt1.m143344a((C21435cx) h40Var);
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
