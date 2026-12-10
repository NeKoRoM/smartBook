package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public final class f02 implements g40 {

    /* JADX INFO: renamed from: a */
    private final int f152227a;

    /* JADX INFO: renamed from: b */
    private final int f152228b;

    /* JADX INFO: renamed from: c */
    private final List<jy1> f152229c;

    /* JADX INFO: renamed from: d */
    private final ca1 f152230d;

    /* JADX INFO: renamed from: e */
    private final SparseIntArray f152231e;

    /* JADX INFO: renamed from: f */
    private final g02.InterfaceC21637c f152232f;

    /* JADX INFO: renamed from: g */
    private final SparseArray<g02> f152233g;

    /* JADX INFO: renamed from: h */
    private final SparseBooleanArray f152234h;

    /* JADX INFO: renamed from: i */
    private final SparseBooleanArray f152235i;

    /* JADX INFO: renamed from: j */
    private final e02 f152236j;

    /* JADX INFO: renamed from: k */
    private d02 f152237k;

    /* JADX INFO: renamed from: l */
    private i40 f152238l;

    /* JADX INFO: renamed from: m */
    private int f152239m;

    /* JADX INFO: renamed from: n */
    private boolean f152240n;

    /* JADX INFO: renamed from: o */
    private boolean f152241o;

    /* JADX INFO: renamed from: p */
    private boolean f152242p;

    /* JADX INFO: renamed from: q */
    @Nullable
    private g02 f152243q;

    /* JADX INFO: renamed from: r */
    private int f152244r;

    /* JADX INFO: renamed from: s */
    private int f152245s;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f02$a */
    /* JADX INFO: loaded from: classes2.dex */
    private class C21578a implements jq1 {

        /* JADX INFO: renamed from: a */
        private final ba1 f152246a = new ba1(new byte[4]);

        public C21578a() {
        }

        @Override // com.yandex.mobile.ads.impl.jq1
        /* JADX INFO: renamed from: a */
        public final void mo136060a(ca1 ca1Var) {
            if (ca1Var.m134782t() == 0 && (ca1Var.m134782t() & 128) != 0) {
                ca1Var.m134768f(6);
                int iM134753a = ca1Var.m134753a() / 4;
                for (int i3 = 0; i3 < iM134753a; i3++) {
                    ba1 ba1Var = this.f152246a;
                    ca1Var.m134758a(ba1Var.f150263a, 0, 4);
                    ba1Var.m134272c(0);
                    int iM134269b = this.f152246a.m134269b(16);
                    this.f152246a.m134274d(3);
                    if (iM134269b == 0) {
                        this.f152246a.m134274d(13);
                    } else {
                        int iM134269b2 = this.f152246a.m134269b(13);
                        if (f02.this.f152233g.get(iM134269b2) == null) {
                            f02 f02Var = f02.this;
                            f02Var.f152233g.put(iM134269b2, new kq1(f02Var.new C21579b(iM134269b2)));
                            f02.this.f152239m++;
                        }
                    }
                }
                f02 f02Var2 = f02.this;
                if (f02Var2.f152227a != 2) {
                    f02Var2.f152233g.remove(0);
                }
            }
        }

        @Override // com.yandex.mobile.ads.impl.jq1
        /* JADX INFO: renamed from: a */
        public final void mo136061a(jy1 jy1Var, i40 i40Var, g02.C21638d c21638d) {
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f02$b */
    /* JADX INFO: loaded from: classes14.dex */
    private class C21579b implements jq1 {

        /* JADX INFO: renamed from: a */
        private final ba1 f152248a = new ba1(new byte[5]);

        /* JADX INFO: renamed from: b */
        private final SparseArray<g02> f152249b = new SparseArray<>();

        /* JADX INFO: renamed from: c */
        private final SparseIntArray f152250c = new SparseIntArray();

        /* JADX INFO: renamed from: d */
        private final int f152251d;

        public C21579b(int i3) {
            this.f152251d = i3;
        }

        /* JADX WARN: Code duplicated, block: B:47:0x015a  */
        /* JADX WARN: Code duplicated, block: B:50:0x0161  */
        /* JADX WARN: Code duplicated, block: B:55:0x016e  */
        @Override // com.yandex.mobile.ads.impl.jq1
        /* JADX INFO: renamed from: a */
        public final void mo136060a(ca1 ca1Var) {
            jy1 jy1Var;
            if (ca1Var.m134782t() != 2) {
                return;
            }
            f02 f02Var = f02.this;
            int i3 = f02Var.f152227a;
            int i4 = 0;
            if (i3 == 1 || i3 == 2 || f02Var.f152239m == 1) {
                jy1Var = (jy1) f02Var.f152229c.get(0);
            } else {
                jy1Var = new jy1(((jy1) f02Var.f152229c.get(0)).m137875a());
                f02.this.f152229c.add(jy1Var);
            }
            if ((ca1Var.m134782t() & 128) == 0) {
                return;
            }
            ca1Var.m134768f(1);
            int iM134788z = ca1Var.m134788z();
            int i5 = 3;
            ca1Var.m134768f(3);
            ba1 ba1Var = this.f152248a;
            ca1Var.m134758a(ba1Var.f150263a, 0, 2);
            ba1Var.m134272c(0);
            this.f152248a.m134274d(3);
            int i6 = 13;
            f02.this.f152245s = this.f152248a.m134269b(13);
            ba1 ba1Var2 = this.f152248a;
            ca1Var.m134758a(ba1Var2.f150263a, 0, 2);
            ba1Var2.m134272c(0);
            int i7 = 4;
            this.f152248a.m134274d(4);
            int i8 = 12;
            ca1Var.m134768f(this.f152248a.m134269b(12));
            f02 f02Var2 = f02.this;
            int i9 = 21;
            if (f02Var2.f152227a == 2 && f02Var2.f152243q == null) {
                g02.C21636b c21636b = new g02.C21636b(21, null, null, u12.f159074f);
                f02 f02Var3 = f02.this;
                f02Var3.f152243q = f02Var3.f152232f.mo136511a(21, c21636b);
                f02 f02Var4 = f02.this;
                g02 g02Var = f02Var4.f152243q;
                if (g02Var != null) {
                    g02Var.mo136509a(jy1Var, f02Var4.f152238l, new g02.C21638d(iM134788z, 21, Segment.SIZE));
                }
            }
            this.f152249b.clear();
            this.f152250c.clear();
            int iM134753a = ca1Var.m134753a();
            while (iM134753a > 0) {
                ba1 ba1Var3 = this.f152248a;
                int i10 = 5;
                ca1Var.m134758a(ba1Var3.f150263a, i4, 5);
                ba1Var3.m134272c(i4);
                int iM134269b = this.f152248a.m134269b(8);
                this.f152248a.m134274d(i5);
                int iM134269b2 = this.f152248a.m134269b(i6);
                this.f152248a.m134274d(i7);
                int iM134269b3 = this.f152248a.m134269b(i8);
                int iM134763d = ca1Var.m134763d();
                int i11 = iM134763d + iM134269b3;
                int i12 = -1;
                String strTrim = null;
                ArrayList arrayList = null;
                while (ca1Var.m134763d() < i11) {
                    int iM134782t = ca1Var.m134782t();
                    int iM134763d2 = ca1Var.m134763d() + ca1Var.m134782t();
                    if (iM134763d2 > i11) {
                        break;
                    }
                    if (iM134782t == i10) {
                        long jM134784v = ca1Var.m134784v();
                        if (jM134784v == 1094921523) {
                            i12 = TsExtractor.TS_STREAM_TYPE_AC3;
                        } else if (jM134784v == 1161904947) {
                            i12 = TsExtractor.TS_STREAM_TYPE_E_AC3;
                        } else if (jM134784v == 1094921524) {
                            i12 = 172;
                        } else if (jM134784v == 1212503619) {
                            i12 = 36;
                        }
                    } else if (iM134782t == 106) {
                        i12 = TsExtractor.TS_STREAM_TYPE_AC3;
                    } else if (iM134782t == 122) {
                        i12 = TsExtractor.TS_STREAM_TYPE_E_AC3;
                    } else if (iM134782t == 127) {
                        if (ca1Var.m134782t() == i9) {
                            i12 = 172;
                        }
                    } else if (iM134782t == 123) {
                        i12 = TsExtractor.TS_STREAM_TYPE_DTS;
                    } else if (iM134782t == 10) {
                        strTrim = ca1Var.m134754a(i5, C21557em.f152019c).trim();
                    } else if (iM134782t == 89) {
                        ArrayList arrayList2 = new ArrayList();
                        while (ca1Var.m134763d() < iM134763d2) {
                            String strTrim2 = ca1Var.m134754a(i5, C21557em.f152019c).trim();
                            ca1Var.m134782t();
                            byte[] bArr = new byte[4];
                            ca1Var.m134758a(bArr, 0, 4);
                            arrayList2.add(new g02.C21635a(strTrim2, bArr));
                            i5 = 3;
                        }
                        arrayList = arrayList2;
                        i12 = 89;
                    } else if (iM134782t == 111) {
                        i12 = 257;
                    }
                    ca1Var.m134768f(iM134763d2 - ca1Var.m134763d());
                    i10 = 5;
                    i5 = 3;
                    i9 = 21;
                }
                ca1Var.m134766e(i11);
                g02.C21636b c21636b2 = new g02.C21636b(i12, strTrim, arrayList, Arrays.copyOfRange(ca1Var.m134762c(), iM134763d, i11));
                if (iM134269b == 6 || iM134269b == 5) {
                    iM134269b = i12;
                }
                iM134753a -= iM134269b3 + 5;
                f02 f02Var5 = f02.this;
                int i13 = f02Var5.f152227a == 2 ? iM134269b : iM134269b2;
                if (!f02Var5.f152234h.get(i13)) {
                    f02 f02Var6 = f02.this;
                    g02 g02VarMo136511a = (f02Var6.f152227a == 2 && iM134269b == 21) ? f02Var6.f152243q : f02Var6.f152232f.mo136511a(iM134269b, c21636b2);
                    if (f02.this.f152227a != 2 || iM134269b2 < this.f152250c.get(i13, Segment.SIZE)) {
                        this.f152250c.put(i13, iM134269b2);
                        this.f152249b.put(i13, g02VarMo136511a);
                    }
                }
                i4 = 0;
                i5 = 3;
                i7 = 4;
                i6 = 13;
                i8 = 12;
                i9 = 21;
            }
            int size = this.f152250c.size();
            for (int i14 = 0; i14 < size; i14++) {
                int iKeyAt = this.f152250c.keyAt(i14);
                int iValueAt = this.f152250c.valueAt(i14);
                f02.this.f152234h.put(iKeyAt, true);
                f02.this.f152235i.put(iValueAt, true);
                g02 g02VarValueAt = this.f152249b.valueAt(i14);
                if (g02VarValueAt != null) {
                    f02 f02Var7 = f02.this;
                    if (g02VarValueAt != f02Var7.f152243q) {
                        g02VarValueAt.mo136509a(jy1Var, f02Var7.f152238l, new g02.C21638d(iM134788z, iKeyAt, Segment.SIZE));
                    }
                    f02.this.f152233g.put(iValueAt, g02VarValueAt);
                }
            }
            f02 f02Var8 = f02.this;
            if (f02Var8.f152227a == 2) {
                if (f02Var8.f152240n) {
                    return;
                }
                f02Var8.f152238l.mo135628a();
                f02 f02Var9 = f02.this;
                f02Var9.f152239m = 0;
                f02Var9.f152240n = true;
                return;
            }
            f02Var8.f152233g.remove(this.f152251d);
            f02 f02Var10 = f02.this;
            int i15 = f02Var10.f152227a == 1 ? 0 : f02Var10.f152239m - 1;
            f02Var10.f152239m = i15;
            if (i15 == 0) {
                f02Var10.f152238l.mo135628a();
                f02.this.f152240n = true;
            }
        }

        @Override // com.yandex.mobile.ads.impl.jq1
        /* JADX INFO: renamed from: a */
        public final void mo136061a(jy1 jy1Var, i40 i40Var, g02.C21638d c21638d) {
        }
    }

    static {
        new k40() { // from class: com.yandex.mobile.ads.impl.fk2
            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public final g40[] mo134005a() {
                return f02.m136043a();
            }

            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public /* synthetic */ g40[] mo134006a(Uri uri, Map map) {
                return gm2.m136768a(this, uri, map);
            }
        };
    }

    public f02(int i3) {
        this(new jy1(0L), new C22911zx());
    }

    public f02(jy1 jy1Var, C22911zx c22911zx) {
        this.f152232f = (g02.InterfaceC21637c) C21988le.m138527a(c22911zx);
        this.f152228b = 112800;
        this.f152227a = 1;
        this.f152229c = Collections.singletonList(jy1Var);
        this.f152230d = new ca1(0, new byte[9400]);
        this.f152234h = new SparseBooleanArray();
        this.f152235i = new SparseBooleanArray();
        this.f152233g = new SparseArray<>();
        this.f152231e = new SparseIntArray();
        this.f152236j = new e02();
        this.f152238l = i40.f153457a;
        this.f152245s = -1;
        m136044b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static g40[] m136043a() {
        return new g40[]{new f02(0)};
    }

    /* JADX INFO: renamed from: b */
    private void m136044b() {
        this.f152234h.clear();
        this.f152233g.clear();
        SparseArray<g02> sparseArrayMo136510a = this.f152232f.mo136510a();
        int size = sparseArrayMo136510a.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f152233g.put(sparseArrayMo136510a.keyAt(i3), sparseArrayMo136510a.valueAt(i3));
        }
        this.f152233g.put(0, new kq1(new C21578a()));
        this.f152243q = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v7 */
    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        ?? r14;
        ?? r15;
        long j3;
        boolean z2;
        boolean z3;
        C21435cx c21435cx = (C21435cx) h40Var;
        long jMo135102b = c21435cx.mo135102b();
        if (!this.f152240n) {
            r14 = 1;
            r15 = 0;
        } else {
            if (jMo135102b != -1 && this.f152227a != 2 && !this.f152236j.m135625c()) {
                return this.f152236j.m135622a(c21435cx, od1Var, this.f152245s);
            }
            if (this.f152241o) {
                j3 = 0;
                z2 = true;
                z3 = false;
            } else {
                this.f152241o = true;
                if (this.f152236j.m135623a() != C16907C.TIME_UNSET) {
                    j3 = 0;
                    z3 = false;
                    z2 = true;
                    d02 d02Var = new d02(this.f152236j.m135624b(), this.f152236j.m135623a(), jMo135102b, this.f152245s, this.f152228b);
                    this.f152237k = d02Var;
                    this.f152238l.mo135629a(d02Var.m135797a());
                } else {
                    j3 = 0;
                    z2 = true;
                    z3 = false;
                    this.f152238l.mo135629a(new lq1.C22017b(this.f152236j.m135623a(), 0L));
                }
            }
            if (this.f152242p) {
                this.f152242p = z3;
                mo134117a(j3, j3);
                if (c21435cx.mo135097a() != j3) {
                    od1Var.f156251a = j3;
                    return z2 ? 1 : 0;
                }
            }
            d02 d02Var2 = this.f152237k;
            if (d02Var2 != null && d02Var2.m135799b()) {
                return this.f152237k.m135796a(c21435cx, od1Var);
            }
            r14 = z2;
            r15 = z3;
        }
        byte[] bArrM134762c = this.f152230d.m134762c();
        if (9400 - this.f152230d.m134763d() < 188) {
            int iM134753a = this.f152230d.m134753a();
            if (iM134753a > 0) {
                System.arraycopy(bArrM134762c, this.f152230d.m134763d(), bArrM134762c, r15, iM134753a);
            }
            this.f152230d.m134756a(iM134753a, bArrM134762c);
        }
        while (this.f152230d.m134753a() < 188) {
            int iM134765e = this.f152230d.m134765e();
            int i3 = c21435cx.read(bArrM134762c, iM134765e, 9400 - iM134765e);
            if (i3 == -1) {
                return -1;
            }
            this.f152230d.m134764d(iM134765e + i3);
        }
        int iM134763d = this.f152230d.m134763d();
        int iM134765e2 = this.f152230d.m134765e();
        byte[] bArrM134762c2 = this.f152230d.m134762c();
        int i4 = iM134763d;
        while (i4 < iM134765e2 && bArrM134762c2[i4] != 71) {
            i4++;
        }
        this.f152230d.m134766e(i4);
        int i5 = i4 + 188;
        if (i5 > iM134765e2) {
            int i6 = (i4 - iM134763d) + this.f152244r;
            this.f152244r = i6;
            if (this.f152227a == 2 && i6 > 376) {
                throw ga1.m136630a("Cannot find sync byte. Most likely not a Transport Stream.", (Exception) null);
            }
        } else {
            this.f152244r = r15;
        }
        int iM134765e3 = this.f152230d.m134765e();
        if (i5 > iM134765e3) {
            return r15;
        }
        int iM134770h = this.f152230d.m134770h();
        if ((8388608 & iM134770h) != 0) {
            this.f152230d.m134766e(i5);
            return r15;
        }
        int i7 = (4194304 & iM134770h) != 0 ? 1 : 0;
        int i8 = (2096896 & iM134770h) >> 8;
        boolean z4 = (iM134770h & 32) != 0;
        g02 g02Var = (iM134770h & 16) != 0 ? this.f152233g.get(i8) : null;
        if (g02Var == null) {
            this.f152230d.m134766e(i5);
            return r15;
        }
        if (this.f152227a != 2) {
            int i9 = iM134770h & 15;
            int i10 = this.f152231e.get(i8, i9 - 1);
            this.f152231e.put(i8, i9);
            if (i10 == i9) {
                this.f152230d.m134766e(i5);
                return r15;
            }
            if (i9 != ((i10 + r14) & 15)) {
                g02Var.mo136507a();
            }
        }
        if (z4) {
            int iM134782t = this.f152230d.m134782t();
            i7 |= (this.f152230d.m134782t() & 64) != 0 ? 2 : 0;
            this.f152230d.m134768f(iM134782t - r14);
        }
        boolean z5 = this.f152240n;
        if (this.f152227a == 2 || z5 || !this.f152235i.get(i8, r15)) {
            this.f152230d.m134764d(i5);
            g02Var.mo136508a(i7, this.f152230d);
            this.f152230d.m134764d(iM134765e3);
        }
        if (this.f152227a != 2 && !z5 && this.f152240n && jMo135102b != -1) {
            this.f152242p = r14;
        }
        this.f152230d.m134766e(i5);
        return r15;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        d02 d02Var;
        if (this.f152227a == 2) {
            throw new IllegalStateException();
        }
        int size = this.f152229c.size();
        for (int i3 = 0; i3 < size; i3++) {
            jy1 jy1Var = this.f152229c.get(i3);
            boolean z2 = jy1Var.m137879c() == C16907C.TIME_UNSET;
            if (!z2) {
                long jM137875a = jy1Var.m137875a();
                if (jM137875a != C16907C.TIME_UNSET && jM137875a != 0 && jM137875a != j4) {
                    jy1Var.m137880c(j4);
                }
            } else if (z2) {
                jy1Var.m137880c(j4);
            }
        }
        if (j4 != 0 && (d02Var = this.f152237k) != null) {
            d02Var.m135798a(j4);
        }
        this.f152230d.m134761c(0);
        this.f152231e.clear();
        for (int i4 = 0; i4 < this.f152233g.size(); i4++) {
            this.f152233g.valueAt(i4).mo136507a();
        }
        this.f152244r = 0;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        this.f152238l = i40Var;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        byte[] bArrM134762c = this.f152230d.m134762c();
        C21435cx c21435cx = (C21435cx) h40Var;
        c21435cx.mo135105b(bArrM134762c, 0, 940, false);
        for (int i3 = 0; i3 < 188; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= 5) {
                    c21435cx.mo135098a(i3);
                    return true;
                }
                if (bArrM134762c[(i4 * 188) + i3] != 71) {
                    break;
                }
                i4++;
            }
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
