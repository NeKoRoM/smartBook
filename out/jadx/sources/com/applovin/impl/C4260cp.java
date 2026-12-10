package com.applovin.impl;

import android.net.Uri;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import okio.Segment;

/* JADX INFO: renamed from: com.applovin.impl.cp */
/* JADX INFO: loaded from: classes6.dex */
public final class C4260cp implements InterfaceC4501j8 {

    /* JADX INFO: renamed from: t */
    public static final InterfaceC4750n8 f53718t = new InterfaceC4750n8() { // from class: com.applovin.impl.ru
        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public final InterfaceC4501j8[] mo46398a() {
            return C4260cp.m46998c();
        }

        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC4501j8[] mo46399a(Uri uri, Map map) {
            return e00.m47411a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f53719a;

    /* JADX INFO: renamed from: b */
    private final int f53720b;

    /* JADX INFO: renamed from: c */
    private final List f53721c;

    /* JADX INFO: renamed from: d */
    private final C4177ah f53722d;

    /* JADX INFO: renamed from: e */
    private final SparseIntArray f53723e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC4297dp.c f53724f;

    /* JADX INFO: renamed from: g */
    private final SparseArray f53725g;

    /* JADX INFO: renamed from: h */
    private final SparseBooleanArray f53726h;

    /* JADX INFO: renamed from: i */
    private final SparseBooleanArray f53727i;

    /* JADX INFO: renamed from: j */
    private final C4222bp f53728j;

    /* JADX INFO: renamed from: k */
    private C4185ap f53729k;

    /* JADX INFO: renamed from: l */
    private InterfaceC4575l8 f53730l;

    /* JADX INFO: renamed from: m */
    private int f53731m;

    /* JADX INFO: renamed from: n */
    private boolean f53732n;

    /* JADX INFO: renamed from: o */
    private boolean f53733o;

    /* JADX INFO: renamed from: p */
    private boolean f53734p;

    /* JADX INFO: renamed from: q */
    private InterfaceC4297dp f53735q;

    /* JADX INFO: renamed from: r */
    private int f53736r;

    /* JADX INFO: renamed from: s */
    private int f53737s;

    /* JADX INFO: renamed from: com.applovin.impl.cp$a */
    private class a implements InterfaceC4402gj {

        /* JADX INFO: renamed from: a */
        private final C5353zg f53738a = new C5353zg(new byte[4]);

        public a() {
        }

        @Override // com.applovin.impl.InterfaceC4402gj
        /* JADX INFO: renamed from: a */
        public void mo47014a(C4177ah c4177ah) {
            if (c4177ah.m46111w() == 0 && (c4177ah.m46111w() & 128) != 0) {
                c4177ah.m46095g(6);
                int iM46076a = c4177ah.m46076a() / 4;
                for (int i3 = 0; i3 < iM46076a; i3++) {
                    c4177ah.m46080a(this.f53738a, 4);
                    int iM54469a = this.f53738a.m54469a(16);
                    this.f53738a.m54482d(3);
                    if (iM54469a == 0) {
                        this.f53738a.m54482d(13);
                    } else {
                        int iM54469a2 = this.f53738a.m54469a(13);
                        if (C4260cp.this.f53725g.get(iM54469a2) == null) {
                            C4260cp.this.f53725g.put(iM54469a2, new C4439hj(C4260cp.this.new b(iM54469a2)));
                            C4260cp.m46999d(C4260cp.this);
                        }
                    }
                }
                if (C4260cp.this.f53719a != 2) {
                    C4260cp.this.f53725g.remove(0);
                }
            }
        }

        @Override // com.applovin.impl.InterfaceC4402gj
        /* JADX INFO: renamed from: a */
        public void mo47015a(C4444ho c4444ho, InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.cp$b */
    private class b implements InterfaceC4402gj {

        /* JADX INFO: renamed from: a */
        private final C5353zg f53740a = new C5353zg(new byte[5]);

        /* JADX INFO: renamed from: b */
        private final SparseArray f53741b = new SparseArray();

        /* JADX INFO: renamed from: c */
        private final SparseIntArray f53742c = new SparseIntArray();

        /* JADX INFO: renamed from: d */
        private final int f53743d;

        public b(int i3) {
            this.f53743d = i3;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x004d  */
        /* JADX WARN: Code duplicated, block: B:27:0x0054  */
        /* JADX WARN: Code duplicated, block: B:32:0x0063  */
        /* JADX INFO: renamed from: a */
        private InterfaceC4297dp.b m47016a(C4177ah c4177ah, int i3) {
            int iM46088d = c4177ah.m46088d();
            int i4 = i3 + iM46088d;
            int i5 = -1;
            String strTrim = null;
            ArrayList arrayList = null;
            while (c4177ah.m46088d() < i4) {
                int iM46111w = c4177ah.m46111w();
                int iM46088d2 = c4177ah.m46088d() + c4177ah.m46111w();
                if (iM46088d2 > i4) {
                    break;
                }
                if (iM46111w == 5) {
                    long jM46113y = c4177ah.m46113y();
                    if (jM46113y == 1094921523) {
                        i5 = TsExtractor.TS_STREAM_TYPE_AC3;
                    } else if (jM46113y == 1161904947) {
                        i5 = TsExtractor.TS_STREAM_TYPE_E_AC3;
                    } else if (jM46113y == 1094921524) {
                        i5 = 172;
                    } else if (jM46113y == 1212503619) {
                        i5 = 36;
                    }
                } else if (iM46111w == 106) {
                    i5 = TsExtractor.TS_STREAM_TYPE_AC3;
                } else if (iM46111w == 122) {
                    i5 = TsExtractor.TS_STREAM_TYPE_E_AC3;
                } else if (iM46111w == 127) {
                    if (c4177ah.m46111w() == 21) {
                        i5 = 172;
                    }
                } else if (iM46111w == 123) {
                    i5 = TsExtractor.TS_STREAM_TYPE_DTS;
                } else if (iM46111w == 10) {
                    strTrim = c4177ah.m46086c(3).trim();
                } else if (iM46111w == 89) {
                    ArrayList arrayList2 = new ArrayList();
                    while (c4177ah.m46088d() < iM46088d2) {
                        String strTrim2 = c4177ah.m46086c(3).trim();
                        int iM46111w2 = c4177ah.m46111w();
                        byte[] bArr = new byte[4];
                        c4177ah.m46083a(bArr, 0, 4);
                        arrayList2.add(new InterfaceC4297dp.a(strTrim2, iM46111w2, bArr));
                    }
                    arrayList = arrayList2;
                    i5 = 89;
                } else if (iM46111w == 111) {
                    i5 = 257;
                }
                c4177ah.m46095g(iM46088d2 - c4177ah.m46088d());
            }
            c4177ah.m46093f(i4);
            return new InterfaceC4297dp.b(i5, strTrim, arrayList, Arrays.copyOfRange(c4177ah.m46087c(), iM46088d, i4));
        }

        @Override // com.applovin.impl.InterfaceC4402gj
        /* JADX INFO: renamed from: a */
        public void mo47014a(C4177ah c4177ah) {
            C4444ho c4444ho;
            if (c4177ah.m46111w() != 2) {
                return;
            }
            if (C4260cp.this.f53719a == 1 || C4260cp.this.f53719a == 2 || C4260cp.this.f53731m == 1) {
                c4444ho = (C4444ho) C4260cp.this.f53721c.get(0);
            } else {
                c4444ho = new C4444ho(((C4444ho) C4260cp.this.f53721c.get(0)).m48594a());
                C4260cp.this.f53721c.add(c4444ho);
            }
            if ((c4177ah.m46111w() & 128) == 0) {
                return;
            }
            c4177ah.m46095g(1);
            int iM46074C = c4177ah.m46074C();
            int i3 = 3;
            c4177ah.m46095g(3);
            c4177ah.m46080a(this.f53740a, 2);
            this.f53740a.m54482d(3);
            int i4 = 13;
            C4260cp.this.f53737s = this.f53740a.m54469a(13);
            c4177ah.m46080a(this.f53740a, 2);
            int i5 = 4;
            this.f53740a.m54482d(4);
            c4177ah.m46095g(this.f53740a.m54469a(12));
            if (C4260cp.this.f53719a == 2 && C4260cp.this.f53735q == null) {
                InterfaceC4297dp.b bVar = new InterfaceC4297dp.b(21, null, null, AbstractC5288xp.f60492f);
                C4260cp c4260cp = C4260cp.this;
                c4260cp.f53735q = c4260cp.f53724f.mo47381a(21, bVar);
                if (C4260cp.this.f53735q != null) {
                    C4260cp.this.f53735q.mo47379a(c4444ho, C4260cp.this.f53730l, new InterfaceC4297dp.d(iM46074C, 21, Segment.SIZE));
                }
            }
            this.f53741b.clear();
            this.f53742c.clear();
            int iM46076a = c4177ah.m46076a();
            while (iM46076a > 0) {
                c4177ah.m46080a(this.f53740a, 5);
                int iM54469a = this.f53740a.m54469a(8);
                this.f53740a.m54482d(i3);
                int iM54469a2 = this.f53740a.m54469a(i4);
                this.f53740a.m54482d(i5);
                int iM54469a3 = this.f53740a.m54469a(12);
                InterfaceC4297dp.b bVarM47016a = m47016a(c4177ah, iM54469a3);
                if (iM54469a == 6 || iM54469a == 5) {
                    iM54469a = bVarM47016a.f54028a;
                }
                iM46076a -= iM54469a3 + 5;
                int i6 = C4260cp.this.f53719a == 2 ? iM54469a : iM54469a2;
                if (!C4260cp.this.f53726h.get(i6)) {
                    InterfaceC4297dp interfaceC4297dpMo47381a = (C4260cp.this.f53719a == 2 && iM54469a == 21) ? C4260cp.this.f53735q : C4260cp.this.f53724f.mo47381a(iM54469a, bVarM47016a);
                    if (C4260cp.this.f53719a != 2 || iM54469a2 < this.f53742c.get(i6, Segment.SIZE)) {
                        this.f53742c.put(i6, iM54469a2);
                        this.f53741b.put(i6, interfaceC4297dpMo47381a);
                    }
                }
                i3 = 3;
                i5 = 4;
                i4 = 13;
            }
            int size = this.f53742c.size();
            for (int i7 = 0; i7 < size; i7++) {
                int iKeyAt = this.f53742c.keyAt(i7);
                int iValueAt = this.f53742c.valueAt(i7);
                C4260cp.this.f53726h.put(iKeyAt, true);
                C4260cp.this.f53727i.put(iValueAt, true);
                InterfaceC4297dp interfaceC4297dp = (InterfaceC4297dp) this.f53741b.valueAt(i7);
                if (interfaceC4297dp != null) {
                    if (interfaceC4297dp != C4260cp.this.f53735q) {
                        interfaceC4297dp.mo47379a(c4444ho, C4260cp.this.f53730l, new InterfaceC4297dp.d(iM46074C, iKeyAt, Segment.SIZE));
                    }
                    C4260cp.this.f53725g.put(iValueAt, interfaceC4297dp);
                }
            }
            if (C4260cp.this.f53719a == 2) {
                if (C4260cp.this.f53732n) {
                    return;
                }
                C4260cp.this.f53730l.mo46164c();
                C4260cp.this.f53731m = 0;
                C4260cp.this.f53732n = true;
                return;
            }
            C4260cp.this.f53725g.remove(this.f53743d);
            C4260cp c4260cp2 = C4260cp.this;
            c4260cp2.f53731m = c4260cp2.f53719a == 1 ? 0 : C4260cp.this.f53731m - 1;
            if (C4260cp.this.f53731m == 0) {
                C4260cp.this.f53730l.mo46164c();
                C4260cp.this.f53732n = true;
            }
        }

        @Override // com.applovin.impl.InterfaceC4402gj
        /* JADX INFO: renamed from: a */
        public void mo47015a(C4444ho c4444ho, InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        }
    }

    public C4260cp() {
        this(0);
    }

    public C4260cp(int i3) {
        this(1, i3, 112800);
    }

    public C4260cp(int i3, int i4, int i5) {
        this(i3, new C4444ho(0L), new C4610m6(i4), i5);
    }

    public C4260cp(int i3, C4444ho c4444ho, InterfaceC4297dp.c cVar, int i4) {
        this.f53724f = (InterfaceC4297dp.c) AbstractC4198b1.m46363a(cVar);
        this.f53720b = i4;
        this.f53719a = i3;
        if (i3 == 1 || i3 == 2) {
            this.f53721c = Collections.singletonList(c4444ho);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f53721c = arrayList;
            arrayList.add(c4444ho);
        }
        this.f53722d = new C4177ah(new byte[9400], 0);
        this.f53726h = new SparseBooleanArray();
        this.f53727i = new SparseBooleanArray();
        this.f53725g = new SparseArray();
        this.f53723e = new SparseIntArray();
        this.f53728j = new C4222bp(i4);
        this.f53730l = InterfaceC4575l8.f56045e;
        this.f53737s = -1;
        m47000d();
    }

    /* JADX INFO: renamed from: a */
    private void m46990a(long j3) {
        if (this.f53733o) {
            return;
        }
        this.f53733o = true;
        if (this.f53728j.m46717a() == C16907C.TIME_UNSET) {
            this.f53730l.mo46156a(new InterfaceC4476ij.b(this.f53728j.m46717a()));
            return;
        }
        C4185ap c4185ap = new C4185ap(this.f53728j.m46718b(), this.f53728j.m46717a(), j3, this.f53737s, this.f53720b);
        this.f53729k = c4185ap;
        this.f53730l.mo46156a(c4185ap.m48645a());
    }

    /* JADX INFO: renamed from: a */
    private boolean m46991a(int i3) {
        return this.f53719a == 2 || this.f53732n || !this.f53727i.get(i3, false);
    }

    /* JADX INFO: renamed from: b */
    private int m46993b() throws C4250ch {
        int iM46088d = this.f53722d.m46088d();
        int iM46090e = this.f53722d.m46090e();
        int iM47683a = AbstractC4334ep.m47683a(this.f53722d.m46087c(), iM46088d, iM46090e);
        this.f53722d.m46093f(iM47683a);
        int i3 = iM47683a + 188;
        if (i3 > iM46090e) {
            int i4 = this.f53736r + (iM47683a - iM46088d);
            this.f53736r = i4;
            if (this.f53719a == 2 && i4 > 376) {
                throw C4250ch.m46849a("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            this.f53736r = 0;
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    private boolean m46996b(InterfaceC4538k8 interfaceC4538k8) {
        byte[] bArrM46087c = this.f53722d.m46087c();
        if (9400 - this.f53722d.m46088d() < 188) {
            int iM46076a = this.f53722d.m46076a();
            if (iM46076a > 0) {
                System.arraycopy(bArrM46087c, this.f53722d.m46088d(), bArrM46087c, 0, iM46076a);
            }
            this.f53722d.m46082a(bArrM46087c, iM46076a);
        }
        while (this.f53722d.m46076a() < 188) {
            int iM46090e = this.f53722d.m46090e();
            int iMo45800a = interfaceC4538k8.mo45800a(bArrM46087c, iM46090e, 9400 - iM46090e);
            if (iMo45800a == -1) {
                return false;
            }
            this.f53722d.m46091e(iM46090e + iMo45800a);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC4501j8[] m46998c() {
        return new InterfaceC4501j8[]{new C4260cp()};
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ int m46999d(C4260cp c4260cp) {
        int i3 = c4260cp.f53731m;
        c4260cp.f53731m = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: d */
    private void m47000d() {
        this.f53726h.clear();
        this.f53725g.clear();
        SparseArray sparseArrayMo47380a = this.f53724f.mo47380a();
        int size = sparseArrayMo47380a.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f53725g.put(sparseArrayMo47380a.keyAt(i3), (InterfaceC4297dp) sparseArrayMo47380a.valueAt(i3));
        }
        this.f53725g.put(0, new C4439hj(new a()));
        this.f53735q = null;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public int mo47009a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) throws C4250ch {
        long jMo45801a = interfaceC4538k8.mo45801a();
        if (this.f53732n) {
            if (jMo45801a != -1 && this.f53719a != 2 && !this.f53728j.m46719c()) {
                return this.f53728j.m46716a(interfaceC4538k8, c5132th, this.f53737s);
            }
            m46990a(jMo45801a);
            if (this.f53734p) {
                this.f53734p = false;
                mo47011a(0L, 0L);
                if (interfaceC4538k8.mo45814f() != 0) {
                    c5132th.f59257a = 0L;
                    return 1;
                }
            }
            C4185ap c4185ap = this.f53729k;
            if (c4185ap != null && c4185ap.m48650b()) {
                return this.f53729k.m48643a(interfaceC4538k8, c5132th);
            }
        }
        if (!m46996b(interfaceC4538k8)) {
            return -1;
        }
        int iM46993b = m46993b();
        int iM46090e = this.f53722d.m46090e();
        if (iM46993b > iM46090e) {
            return 0;
        }
        int iM46098j = this.f53722d.m46098j();
        if ((8388608 & iM46098j) != 0) {
            this.f53722d.m46093f(iM46993b);
            return 0;
        }
        int i3 = (4194304 & iM46098j) != 0 ? 1 : 0;
        int i4 = (2096896 & iM46098j) >> 8;
        boolean z2 = (iM46098j & 32) != 0;
        InterfaceC4297dp interfaceC4297dp = (iM46098j & 16) != 0 ? (InterfaceC4297dp) this.f53725g.get(i4) : null;
        if (interfaceC4297dp == null) {
            this.f53722d.m46093f(iM46993b);
            return 0;
        }
        if (this.f53719a != 2) {
            int i5 = iM46098j & 15;
            int i6 = this.f53723e.get(i4, i5 - 1);
            this.f53723e.put(i4, i5);
            if (i6 == i5) {
                this.f53722d.m46093f(iM46993b);
                return 0;
            }
            if (i5 != ((i6 + 1) & 15)) {
                interfaceC4297dp.mo47377a();
            }
        }
        if (z2) {
            int iM46111w = this.f53722d.m46111w();
            i3 |= (this.f53722d.m46111w() & 64) != 0 ? 2 : 0;
            this.f53722d.m46095g(iM46111w - 1);
        }
        boolean z3 = this.f53732n;
        if (m46991a(i4)) {
            this.f53722d.m46091e(iM46993b);
            interfaceC4297dp.mo47378a(this.f53722d, i3);
            this.f53722d.m46091e(iM46090e);
        }
        if (this.f53719a != 2 && !z3 && this.f53732n && jMo45801a != -1) {
            this.f53734p = true;
        }
        this.f53722d.m46093f(iM46993b);
        return 0;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47010a() {
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47011a(long j3, long j4) {
        C4185ap c4185ap;
        AbstractC4198b1.m46369b(this.f53719a != 2);
        int size = this.f53721c.size();
        for (int i3 = 0; i3 < size; i3++) {
            C4444ho c4444ho = (C4444ho) this.f53721c.get(i3);
            boolean z2 = c4444ho.m48598c() == C16907C.TIME_UNSET;
            if (!z2) {
                long jM48594a = c4444ho.m48594a();
                if (jM48594a != C16907C.TIME_UNSET && jM48594a != 0 && jM48594a != j4) {
                    c4444ho.m48599d(j4);
                }
            } else if (z2) {
                c4444ho.m48599d(j4);
            }
        }
        if (j4 != 0 && (c4185ap = this.f53729k) != null) {
            c4185ap.m48648b(j4);
        }
        this.f53722d.m46089d(0);
        this.f53723e.clear();
        for (int i4 = 0; i4 < this.f53725g.size(); i4++) {
            ((InterfaceC4297dp) this.f53725g.valueAt(i4)).mo47377a();
        }
        this.f53736r = 0;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47012a(InterfaceC4575l8 interfaceC4575l8) {
        this.f53730l = interfaceC4575l8;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public boolean mo47013a(InterfaceC4538k8 interfaceC4538k8) {
        byte[] bArrM46087c = this.f53722d.m46087c();
        interfaceC4538k8.mo45811c(bArrM46087c, 0, 940);
        for (int i3 = 0; i3 < 188; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= 5) {
                    interfaceC4538k8.mo45802a(i3);
                    return true;
                }
                if (bArrM46087c[(i4 * 188) + i3] != 71) {
                    break;
                }
                i4++;
            }
        }
        return false;
    }
}
