package com.applovin.impl;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Function;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.of */
/* JADX INFO: loaded from: classes6.dex */
public final class C4794of implements InterfaceC4501j8, InterfaceC4476ij {

    /* JADX INFO: renamed from: y */
    public static final InterfaceC4750n8 f57199y = new InterfaceC4750n8() { // from class: com.applovin.impl.v00
        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public final InterfaceC4501j8[] mo46398a() {
            return C4794of.m50559f();
        }

        @Override // com.applovin.impl.InterfaceC4750n8
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC4501j8[] mo46399a(Uri uri, Map map) {
            return e00.m47411a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f57200a;

    /* JADX INFO: renamed from: b */
    private final C4177ah f57201b;

    /* JADX INFO: renamed from: c */
    private final C4177ah f57202c;

    /* JADX INFO: renamed from: d */
    private final C4177ah f57203d;

    /* JADX INFO: renamed from: e */
    private final C4177ah f57204e;

    /* JADX INFO: renamed from: f */
    private final ArrayDeque f57205f;

    /* JADX INFO: renamed from: g */
    private final C4724mj f57206g;

    /* JADX INFO: renamed from: h */
    private final List f57207h;

    /* JADX INFO: renamed from: i */
    private int f57208i;

    /* JADX INFO: renamed from: j */
    private int f57209j;

    /* JADX INFO: renamed from: k */
    private long f57210k;

    /* JADX INFO: renamed from: l */
    private int f57211l;

    /* JADX INFO: renamed from: m */
    private C4177ah f57212m;

    /* JADX INFO: renamed from: n */
    private int f57213n;

    /* JADX INFO: renamed from: o */
    private int f57214o;

    /* JADX INFO: renamed from: p */
    private int f57215p;

    /* JADX INFO: renamed from: q */
    private int f57216q;

    /* JADX INFO: renamed from: r */
    private InterfaceC4575l8 f57217r;

    /* JADX INFO: renamed from: s */
    private a[] f57218s;

    /* JADX INFO: renamed from: t */
    private long[][] f57219t;

    /* JADX INFO: renamed from: u */
    private int f57220u;

    /* JADX INFO: renamed from: v */
    private long f57221v;

    /* JADX INFO: renamed from: w */
    private int f57222w;

    /* JADX INFO: renamed from: x */
    private C4720mf f57223x;

    /* JADX INFO: renamed from: com.applovin.impl.of$a */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final C4591lo f57224a;

        /* JADX INFO: renamed from: b */
        public final C4920ro f57225b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC4883qo f57226c;

        /* JADX INFO: renamed from: d */
        public int f57227d;

        public a(C4591lo c4591lo, C4920ro c4920ro, InterfaceC4883qo interfaceC4883qo) {
            this.f57224a = c4591lo;
            this.f57225b = c4920ro;
            this.f57226c = interfaceC4883qo;
        }
    }

    public C4794of() {
        this(0);
    }

    public C4794of(int i3) {
        this.f57200a = i3;
        this.f57208i = (i3 & 4) != 0 ? 3 : 0;
        this.f57206g = new C4724mj();
        this.f57207h = new ArrayList();
        this.f57204e = new C4177ah(16);
        this.f57205f = new ArrayDeque();
        this.f57201b = new C4177ah(AbstractC5315yf.f60657a);
        this.f57202c = new C4177ah(4);
        this.f57203d = new C4177ah();
        this.f57213n = -1;
    }

    /* JADX INFO: renamed from: a */
    private static int m50539a(int i3) {
        if (i3 != 1751476579) {
            return i3 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: a */
    private static int m50540a(C4177ah c4177ah) {
        c4177ah.m46093f(8);
        int iM50539a = m50539a(c4177ah.m46098j());
        if (iM50539a != 0) {
            return iM50539a;
        }
        c4177ah.m46095g(4);
        while (c4177ah.m46076a() > 0) {
            int iM50539a2 = m50539a(c4177ah.m46098j());
            if (iM50539a2 != 0) {
                return iM50539a2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private static int m50541a(C4920ro c4920ro, long j3) {
        int iM51312a = c4920ro.m51312a(j3);
        return iM51312a == -1 ? c4920ro.m51313b(j3) : iM51312a;
    }

    /* JADX INFO: renamed from: a */
    private static long m50542a(C4920ro c4920ro, long j3, long j4) {
        int iM50541a = m50541a(c4920ro, j3);
        return iM50541a == -1 ? j4 : Math.min(c4920ro.f57865c[iM50541a], j4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C4591lo m50543a(C4591lo c4591lo) {
        return c4591lo;
    }

    /* JADX INFO: renamed from: a */
    private void m50544a(AbstractC4494j1.a aVar) {
        C4175af c4175af;
        C4175af c4175af2;
        C4175af c4175af3;
        C4175af c4175af4;
        C4175af c4175af5;
        int i3;
        int i4;
        ArrayList arrayList = new ArrayList();
        boolean z2 = this.f57222w == 1;
        C5309y9 c5309y9 = new C5309y9();
        AbstractC4494j1.b bVarM48896e = aVar.m48896e(1969517665);
        if (bVarM48896e != null) {
            Pair pairM49176a = AbstractC4531k1.m49176a(bVarM48896e);
            C4175af c4175af6 = (C4175af) pairM49176a.first;
            C4175af c4175af7 = (C4175af) pairM49176a.second;
            if (c4175af6 != null) {
                c5309y9.m54128a(c4175af6);
            }
            c4175af2 = c4175af7;
            c4175af = c4175af6;
        } else {
            c4175af = null;
            c4175af2 = null;
        }
        AbstractC4494j1.a aVarM48895d = aVar.m48895d(1835365473);
        C4175af c4175afM49191b = aVarM48895d != null ? AbstractC4531k1.m49191b(aVarM48895d) : null;
        C4175af c4175af8 = c4175af;
        List listM49181a = AbstractC4531k1.m49181a(aVar, c5309y9, C16907C.TIME_UNSET, (C5269x6) null, (this.f57200a & 1) != 0, z2, new Function() { // from class: com.applovin.impl.u00
            @Override // com.applovin.exoplayer2.common.base.Function
            public final Object apply(Object obj) {
                return C4794of.m50543a((C4591lo) obj);
            }
        });
        InterfaceC4575l8 interfaceC4575l8 = (InterfaceC4575l8) AbstractC4198b1.m46363a(this.f57217r);
        int size = listM49181a.size();
        long j3 = C16907C.TIME_UNSET;
        long jMax = -9223372036854775807L;
        int i5 = 0;
        int size2 = -1;
        while (i5 < size) {
            C4920ro c4920ro = (C4920ro) listM49181a.get(i5);
            if (c4920ro.f57864b == 0) {
                c4175af3 = c4175af2;
                c4175af4 = c4175af8;
                i3 = 1;
                c4175af5 = c4175afM49191b;
            } else {
                C4591lo c4591lo = c4920ro.f57863a;
                C4175af c4175af9 = c4175afM49191b;
                c4175af3 = c4175af2;
                long j4 = c4591lo.f56130e;
                if (j4 == j3) {
                    j4 = c4920ro.f57870h;
                }
                jMax = Math.max(jMax, j4);
                a aVar2 = new a(c4591lo, c4920ro, interfaceC4575l8.mo46151a(i5, c4591lo.f56127b));
                int i6 = c4920ro.f57867e + 30;
                C4318e9.b bVarM47506a = c4591lo.f56131f.m47506a();
                bVarM47506a.m47563i(i6);
                if (c4591lo.f56127b == 2 && j4 > 0 && (i4 = c4920ro.f57864b) > 1) {
                    bVarM47506a.m47540a(i4 / (j4 / 1000000.0f));
                }
                AbstractC4398gf.m48277a(c4591lo.f56127b, c5309y9, bVarM47506a);
                c4175af4 = c4175af8;
                c4175af5 = c4175af9;
                AbstractC4398gf.m48276a(c4591lo.f56127b, c4175af4, c4175af5, bVarM47506a, c4175af3, this.f57207h.isEmpty() ? null : new C4175af(this.f57207h));
                aVar2.f57226c.mo46621a(bVarM47506a.m47549a());
                if (c4591lo.f56127b == 2 && size2 == -1) {
                    size2 = arrayList.size();
                }
                arrayList.add(aVar2);
                i3 = 1;
            }
            i5 += i3;
            c4175af8 = c4175af4;
            c4175afM49191b = c4175af5;
            c4175af2 = c4175af3;
            listM49181a = listM49181a;
            size = size;
            j3 = C16907C.TIME_UNSET;
        }
        this.f57220u = size2;
        this.f57221v = jMax;
        a[] aVarArr = (a[]) arrayList.toArray(new a[0]);
        this.f57218s = aVarArr;
        this.f57219t = m50545a(aVarArr);
        interfaceC4575l8.mo46164c();
        interfaceC4575l8.mo46156a(this);
    }

    /* JADX INFO: renamed from: a */
    private static long[][] m50545a(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i3 = 0; i3 < aVarArr.length; i3++) {
            jArr[i3] = new long[aVarArr[i3].f57225b.f57864b];
            jArr2[i3] = aVarArr[i3].f57225b.f57868f[0];
        }
        long j3 = 0;
        int i4 = 0;
        while (i4 < aVarArr.length) {
            long j4 = Long.MAX_VALUE;
            int i5 = -1;
            for (int i6 = 0; i6 < aVarArr.length; i6++) {
                if (!zArr[i6]) {
                    long j5 = jArr2[i6];
                    if (j5 <= j4) {
                        i5 = i6;
                        j4 = j5;
                    }
                }
            }
            int i7 = iArr[i5];
            long[] jArr3 = jArr[i5];
            jArr3[i7] = j3;
            C4920ro c4920ro = aVarArr[i5].f57225b;
            j3 += (long) c4920ro.f57866d[i7];
            int i8 = i7 + 1;
            iArr[i5] = i8;
            if (i8 < jArr3.length) {
                jArr2[i5] = c4920ro.f57868f[i8];
            } else {
                zArr[i5] = true;
                i4++;
            }
        }
        return jArr;
    }

    /* JADX INFO: renamed from: b */
    private void m50547b(InterfaceC4538k8 interfaceC4538k8) {
        this.f57203d.m46089d(8);
        interfaceC4538k8.mo45811c(this.f57203d.m46087c(), 0, 8);
        AbstractC4531k1.m49182a(this.f57203d);
        interfaceC4538k8.mo45802a(this.f57203d.m46088d());
        interfaceC4538k8.mo45807b();
    }

    /* JADX INFO: renamed from: b */
    private static boolean m50548b(int i3) {
        return i3 == 1836019574 || i3 == 1953653099 || i3 == 1835297121 || i3 == 1835626086 || i3 == 1937007212 || i3 == 1701082227 || i3 == 1835365473;
    }

    /* JADX INFO: renamed from: b */
    private boolean m50549b(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        boolean z2;
        long j3 = this.f57210k - ((long) this.f57211l);
        long jMo45814f = interfaceC4538k8.mo45814f() + j3;
        C4177ah c4177ah = this.f57212m;
        if (c4177ah == null) {
            if (j3 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                interfaceC4538k8.mo45802a((int) j3);
            } else {
                c5132th.f59257a = interfaceC4538k8.mo45814f() + j3;
                z2 = true;
            }
            m50555d(jMo45814f);
            return (z2 || this.f57208i == 2) ? false : true;
        }
        interfaceC4538k8.mo45813d(c4177ah.m46087c(), this.f57211l, (int) j3);
        if (this.f57209j == 1718909296) {
            this.f57222w = m50540a(c4177ah);
        } else if (!this.f57205f.isEmpty()) {
            ((AbstractC4494j1.a) this.f57205f.peek()).m48894a(new AbstractC4494j1.b(this.f57209j, c4177ah));
        }
        z2 = false;
        m50555d(jMo45814f);
        if (z2) {
        }
    }

    /* JADX INFO: renamed from: c */
    private int m50550c(long j3) {
        int i3 = -1;
        int i4 = -1;
        long j4 = Long.MAX_VALUE;
        boolean z2 = true;
        long j5 = Long.MAX_VALUE;
        boolean z3 = true;
        long j6 = Long.MAX_VALUE;
        for (int i5 = 0; i5 < ((a[]) AbstractC5288xp.m53932a((Object) this.f57218s)).length; i5++) {
            a aVar = this.f57218s[i5];
            int i6 = aVar.f57227d;
            C4920ro c4920ro = aVar.f57225b;
            if (i6 != c4920ro.f57864b) {
                long j7 = c4920ro.f57865c[i6];
                long j8 = ((long[][]) AbstractC5288xp.m53932a((Object) this.f57219t))[i5][i6];
                long j9 = j7 - j3;
                boolean z4 = j9 < 0 || j9 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                if ((!z4 && z3) || (z4 == z3 && j9 < j6)) {
                    z3 = z4;
                    j6 = j9;
                    i4 = i5;
                    j5 = j8;
                }
                if (j8 < j4) {
                    z2 = z4;
                    i3 = i5;
                    j4 = j8;
                }
            }
        }
        return (j4 == Long.MAX_VALUE || !z2 || j5 < j4 + 10485760) ? i4 : i3;
    }

    /* JADX INFO: renamed from: c */
    private int m50551c(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) throws C4250ch {
        long jMo45814f = interfaceC4538k8.mo45814f();
        if (this.f57213n == -1) {
            int iM50550c = m50550c(jMo45814f);
            this.f57213n = iM50550c;
            if (iM50550c == -1) {
                return -1;
            }
        }
        a aVar = ((a[]) AbstractC5288xp.m53932a((Object) this.f57218s))[this.f57213n];
        InterfaceC4883qo interfaceC4883qo = aVar.f57226c;
        int i3 = aVar.f57227d;
        C4920ro c4920ro = aVar.f57225b;
        long j3 = c4920ro.f57865c[i3];
        int i4 = c4920ro.f57866d[i3];
        long j4 = (j3 - jMo45814f) + ((long) this.f57214o);
        if (j4 < 0 || j4 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            c5132th.f59257a = j3;
            return 1;
        }
        if (aVar.f57224a.f56132g == 1) {
            j4 += 8;
            i4 -= 8;
        }
        interfaceC4538k8.mo45802a((int) j4);
        C4591lo c4591lo = aVar.f57224a;
        if (c4591lo.f56135j == 0) {
            if ("audio/ac4".equals(c4591lo.f56131f.f54146m)) {
                if (this.f57215p == 0) {
                    AbstractC4741n.m50189a(i4, this.f57203d);
                    interfaceC4883qo.mo46618a(this.f57203d, 7);
                    this.f57215p += 7;
                }
                i4 += 7;
            }
            while (true) {
                int i5 = this.f57215p;
                if (i5 >= i4) {
                    break;
                }
                int iMo46614a = interfaceC4883qo.mo46614a((InterfaceC4351f5) interfaceC4538k8, i4 - i5, false);
                this.f57214o += iMo46614a;
                this.f57215p += iMo46614a;
                this.f57216q -= iMo46614a;
            }
        } else {
            byte[] bArrM46087c = this.f57202c.m46087c();
            bArrM46087c[0] = 0;
            bArrM46087c[1] = 0;
            bArrM46087c[2] = 0;
            int i6 = aVar.f57224a.f56135j;
            int i7 = 4 - i6;
            while (this.f57215p < i4) {
                int i8 = this.f57216q;
                if (i8 == 0) {
                    interfaceC4538k8.mo45813d(bArrM46087c, i7, i6);
                    this.f57214o += i6;
                    this.f57202c.m46093f(0);
                    int iM46098j = this.f57202c.m46098j();
                    if (iM46098j < 0) {
                        throw C4250ch.m46849a("Invalid NAL length", null);
                    }
                    this.f57216q = iM46098j;
                    this.f57201b.m46093f(0);
                    interfaceC4883qo.mo46618a(this.f57201b, 4);
                    this.f57215p += 4;
                    i4 += i7;
                } else {
                    int iMo46614a2 = interfaceC4883qo.mo46614a((InterfaceC4351f5) interfaceC4538k8, i8, false);
                    this.f57214o += iMo46614a2;
                    this.f57215p += iMo46614a2;
                    this.f57216q -= iMo46614a2;
                }
            }
        }
        int i9 = i4;
        C4920ro c4920ro2 = aVar.f57225b;
        interfaceC4883qo.mo46617a(c4920ro2.f57868f[i3], c4920ro2.f57869g[i3], i9, 0, null);
        aVar.f57227d++;
        this.f57213n = -1;
        this.f57214o = 0;
        this.f57215p = 0;
        this.f57216q = 0;
        return 0;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m50552c(int i3) {
        return i3 == 1835296868 || i3 == 1836476516 || i3 == 1751411826 || i3 == 1937011556 || i3 == 1937011827 || i3 == 1937011571 || i3 == 1668576371 || i3 == 1701606260 || i3 == 1937011555 || i3 == 1937011578 || i3 == 1937013298 || i3 == 1937007471 || i3 == 1668232756 || i3 == 1953196132 || i3 == 1718909296 || i3 == 1969517665 || i3 == 1801812339 || i3 == 1768715124;
    }

    /* JADX INFO: renamed from: c */
    private boolean m50553c(InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        AbstractC4494j1.a aVar;
        if (this.f57211l == 0) {
            if (!interfaceC4538k8.mo45804a(this.f57204e.m46087c(), 0, 8, true)) {
                m50560g();
                return false;
            }
            this.f57211l = 8;
            this.f57204e.m46093f(0);
            this.f57210k = this.f57204e.m46113y();
            this.f57209j = this.f57204e.m46098j();
        }
        long j3 = this.f57210k;
        if (j3 == 1) {
            interfaceC4538k8.mo45813d(this.f57204e.m46087c(), 8, 8);
            this.f57211l += 8;
            this.f57210k = this.f57204e.m46073B();
        } else if (j3 == 0) {
            long jMo45801a = interfaceC4538k8.mo45801a();
            if (jMo45801a == -1 && (aVar = (AbstractC4494j1.a) this.f57205f.peek()) != null) {
                jMo45801a = aVar.f55342b;
            }
            if (jMo45801a != -1) {
                this.f57210k = (jMo45801a - interfaceC4538k8.mo45814f()) + ((long) this.f57211l);
            }
        }
        if (this.f57210k < this.f57211l) {
            throw C4250ch.m46848a("Atom size less than header length (unsupported).");
        }
        if (m50548b(this.f57209j)) {
            long jMo45814f = interfaceC4538k8.mo45814f();
            long j4 = this.f57210k;
            long j5 = this.f57211l;
            long j6 = (jMo45814f + j4) - j5;
            if (j4 != j5 && this.f57209j == 1835365473) {
                m50547b(interfaceC4538k8);
            }
            this.f57205f.push(new AbstractC4494j1.a(this.f57209j, j6));
            if (this.f57210k == this.f57211l) {
                m50555d(j6);
            } else {
                m50556e();
            }
        } else if (m50552c(this.f57209j)) {
            AbstractC4198b1.m46369b(this.f57211l == 8);
            AbstractC4198b1.m46369b(this.f57210k <= 2147483647L);
            C4177ah c4177ah = new C4177ah((int) this.f57210k);
            System.arraycopy(this.f57204e.m46087c(), 0, c4177ah.m46087c(), 0, 8);
            this.f57212m = c4177ah;
            this.f57208i = 1;
        } else {
            m50557e(interfaceC4538k8.mo45814f() - ((long) this.f57211l));
            this.f57212m = null;
            this.f57208i = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private int m50554d(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) throws C4250ch {
        int iM50145a = this.f57206g.m50145a(interfaceC4538k8, c5132th, this.f57207h);
        if (iM50145a == 1 && c5132th.f59257a == 0) {
            m50556e();
        }
        return iM50145a;
    }

    /* JADX INFO: renamed from: d */
    private void m50555d(long j3) {
        while (!this.f57205f.isEmpty() && ((AbstractC4494j1.a) this.f57205f.peek()).f55342b == j3) {
            AbstractC4494j1.a aVar = (AbstractC4494j1.a) this.f57205f.pop();
            if (aVar.f55341a == 1836019574) {
                m50544a(aVar);
                this.f57205f.clear();
                this.f57208i = 2;
            } else if (!this.f57205f.isEmpty()) {
                ((AbstractC4494j1.a) this.f57205f.peek()).m48893a(aVar);
            }
        }
        if (this.f57208i != 2) {
            m50556e();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m50556e() {
        this.f57208i = 0;
        this.f57211l = 0;
    }

    /* JADX INFO: renamed from: e */
    private void m50557e(long j3) {
        if (this.f57209j == 1836086884) {
            long j4 = this.f57211l;
            this.f57223x = new C4720mf(0L, j3, C16907C.TIME_UNSET, j3 + j4, this.f57210k - j4);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m50558f(long j3) {
        for (a aVar : this.f57218s) {
            C4920ro c4920ro = aVar.f57225b;
            int iM51312a = c4920ro.m51312a(j3);
            if (iM51312a == -1) {
                iM51312a = c4920ro.m51313b(j3);
            }
            aVar.f57227d = iM51312a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ InterfaceC4501j8[] m50559f() {
        return new InterfaceC4501j8[]{new C4794of()};
    }

    /* JADX INFO: renamed from: g */
    private void m50560g() {
        if (this.f57222w != 2 || (this.f57200a & 2) == 0) {
            return;
        }
        InterfaceC4575l8 interfaceC4575l8 = (InterfaceC4575l8) AbstractC4198b1.m46363a(this.f57217r);
        interfaceC4575l8.mo46151a(0, 4).mo46621a(new C4318e9.b().m47543a(this.f57223x == null ? null : new C4175af(this.f57223x)).m47549a());
        interfaceC4575l8.mo46164c();
        interfaceC4575l8.mo46156a(new InterfaceC4476ij.b(C16907C.TIME_UNSET));
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public int mo47009a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        while (true) {
            int i3 = this.f57208i;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        return m50551c(interfaceC4538k8, c5132th);
                    }
                    if (i3 == 3) {
                        return m50554d(interfaceC4538k8, c5132th);
                    }
                    throw new IllegalStateException();
                }
                if (m50549b(interfaceC4538k8, c5132th)) {
                    return 1;
                }
            } else if (!m50553c(interfaceC4538k8)) {
                return -1;
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47010a() {
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47011a(long j3, long j4) {
        this.f57205f.clear();
        this.f57211l = 0;
        this.f57213n = -1;
        this.f57214o = 0;
        this.f57215p = 0;
        this.f57216q = 0;
        if (j3 != 0) {
            if (this.f57218s != null) {
                m50558f(j4);
            }
        } else if (this.f57208i != 3) {
            m50556e();
        } else {
            this.f57206g.m50146a();
            this.f57207h.clear();
        }
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47012a(InterfaceC4575l8 interfaceC4575l8) {
        this.f57217r = interfaceC4575l8;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public boolean mo47013a(InterfaceC4538k8 interfaceC4538k8) {
        return AbstractC4587lk.m49573a(interfaceC4538k8, (this.f57200a & 2) != 0);
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public InterfaceC4476ij.a mo47397b(long j3) {
        long j4;
        long jM50542a;
        long j5;
        long j6;
        int iM51313b;
        if (((a[]) AbstractC4198b1.m46363a(this.f57218s)).length == 0) {
            return new InterfaceC4476ij.a(C4549kj.f55885c);
        }
        int i3 = this.f57220u;
        if (i3 != -1) {
            C4920ro c4920ro = this.f57218s[i3].f57225b;
            int iM50541a = m50541a(c4920ro, j3);
            if (iM50541a == -1) {
                return new InterfaceC4476ij.a(C4549kj.f55885c);
            }
            long j7 = c4920ro.f57868f[iM50541a];
            j4 = c4920ro.f57865c[iM50541a];
            if (j7 >= j3 || iM50541a >= c4920ro.f57864b - 1 || (iM51313b = c4920ro.m51313b(j3)) == -1 || iM51313b == iM50541a) {
                j6 = -1;
                j5 = -9223372036854775807L;
            } else {
                j5 = c4920ro.f57868f[iM51313b];
                j6 = c4920ro.f57865c[iM51313b];
            }
            jM50542a = j6;
            j3 = j7;
        } else {
            j4 = Long.MAX_VALUE;
            jM50542a = -1;
            j5 = -9223372036854775807L;
        }
        int i4 = 0;
        while (true) {
            a[] aVarArr = this.f57218s;
            if (i4 >= aVarArr.length) {
                break;
            }
            if (i4 != this.f57220u) {
                C4920ro c4920ro2 = aVarArr[i4].f57225b;
                long jM50542a2 = m50542a(c4920ro2, j3, j4);
                if (j5 != C16907C.TIME_UNSET) {
                    jM50542a = m50542a(c4920ro2, j5, jM50542a);
                }
                j4 = jM50542a2;
            }
            i4++;
        }
        C4549kj c4549kj = new C4549kj(j3, j4);
        return j5 == C16907C.TIME_UNSET ? new InterfaceC4476ij.a(c4549kj) : new InterfaceC4476ij.a(c4549kj, new C4549kj(j5, jM50542a));
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public boolean mo47398b() {
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: d */
    public long mo47400d() {
        return this.f57221v;
    }
}
