package com.applovin.impl;

import android.os.Looper;

/* JADX INFO: renamed from: com.applovin.impl.bj */
/* JADX INFO: loaded from: classes11.dex */
public class C4216bj implements InterfaceC4883qo {

    /* JADX INFO: renamed from: A */
    private boolean f53367A;

    /* JADX INFO: renamed from: B */
    private C4318e9 f53368B;

    /* JADX INFO: renamed from: C */
    private C4318e9 f53369C;

    /* JADX INFO: renamed from: D */
    private int f53370D;

    /* JADX INFO: renamed from: E */
    private boolean f53371E;

    /* JADX INFO: renamed from: F */
    private boolean f53372F;

    /* JADX INFO: renamed from: G */
    private long f53373G;

    /* JADX INFO: renamed from: H */
    private boolean f53374H;

    /* JADX INFO: renamed from: a */
    private final C4179aj f53375a;

    /* JADX INFO: renamed from: d */
    private final InterfaceC4126a7 f53378d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC5343z6.a f53379e;

    /* JADX INFO: renamed from: f */
    private final Looper f53380f;

    /* JADX INFO: renamed from: g */
    private d f53381g;

    /* JADX INFO: renamed from: h */
    private C4318e9 f53382h;

    /* JADX INFO: renamed from: i */
    private InterfaceC5306y6 f53383i;

    /* JADX INFO: renamed from: q */
    private int f53391q;

    /* JADX INFO: renamed from: r */
    private int f53392r;

    /* JADX INFO: renamed from: s */
    private int f53393s;

    /* JADX INFO: renamed from: t */
    private int f53394t;

    /* JADX INFO: renamed from: x */
    private boolean f53398x;

    /* JADX INFO: renamed from: b */
    private final b f53376b = new b();

    /* JADX INFO: renamed from: j */
    private int f53384j = 1000;

    /* JADX INFO: renamed from: k */
    private int[] f53385k = new int[1000];

    /* JADX INFO: renamed from: l */
    private long[] f53386l = new long[1000];

    /* JADX INFO: renamed from: o */
    private long[] f53389o = new long[1000];

    /* JADX INFO: renamed from: n */
    private int[] f53388n = new int[1000];

    /* JADX INFO: renamed from: m */
    private int[] f53387m = new int[1000];

    /* JADX INFO: renamed from: p */
    private InterfaceC4883qo.a[] f53390p = new InterfaceC4883qo.a[1000];

    /* JADX INFO: renamed from: c */
    private final C4879qk f53377c = new C4879qk(new InterfaceC4863q4() { // from class: com.applovin.impl.eu
        @Override // com.applovin.impl.InterfaceC4863q4
        public final void accept(Object obj) {
            C4216bj.m46600a((C4216bj.c) obj);
        }
    });

    /* JADX INFO: renamed from: u */
    private long f53395u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v */
    private long f53396v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: w */
    private long f53397w = Long.MIN_VALUE;

    /* JADX INFO: renamed from: z */
    private boolean f53400z = true;

    /* JADX INFO: renamed from: y */
    private boolean f53399y = true;

    /* JADX INFO: renamed from: com.applovin.impl.bj$b */
    /* JADX INFO: loaded from: classes9.dex */
    static final class b {

        /* JADX INFO: renamed from: a */
        public int f53401a;

        /* JADX INFO: renamed from: b */
        public long f53402b;

        /* JADX INFO: renamed from: c */
        public InterfaceC4883qo.a f53403c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.bj$c */
    /* JADX INFO: loaded from: classes9.dex */
    static final class c {

        /* JADX INFO: renamed from: a */
        public final C4318e9 f53404a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC4126a7.b f53405b;

        private c(C4318e9 c4318e9, InterfaceC4126a7.b bVar) {
            this.f53404a = c4318e9;
            this.f53405b = bVar;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.bj$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo46155a(C4318e9 c4318e9);
    }

    protected C4216bj(InterfaceC4742n0 interfaceC4742n0, Looper looper, InterfaceC4126a7 interfaceC4126a7, InterfaceC5343z6.a aVar) {
        this.f53380f = looper;
        this.f53378d = interfaceC4126a7;
        this.f53379e = aVar;
        this.f53375a = new C4179aj(interfaceC4742n0);
    }

    /* JADX INFO: renamed from: a */
    private int m46593a(int i3, int i4, long j3, boolean z2) {
        int i5 = -1;
        for (int i6 = 0; i6 < i4; i6++) {
            long j4 = this.f53389o[i3];
            if (j4 > j3) {
                break;
            }
            if (!z2 || (this.f53388n[i3] & 1) != 0) {
                i5 = i6;
                if (j4 == j3) {
                    break;
                }
            }
            i3++;
            if (i3 == this.f53384j) {
                i3 = 0;
            }
        }
        return i5;
    }

    /* JADX INFO: renamed from: a */
    private synchronized int m46594a(C4355f9 c4355f9, C4784o5 c4784o5, boolean z2, boolean z3, b bVar) {
        try {
            c4784o5.f57079d = false;
            if (!m46610h()) {
                if (!z3 && !this.f53398x) {
                    C4318e9 c4318e9 = this.f53369C;
                    if (c4318e9 == null || (!z2 && c4318e9 == this.f53382h)) {
                        return -3;
                    }
                    m46601a((C4318e9) AbstractC4198b1.m46363a(c4318e9), c4355f9);
                    return -5;
                }
                c4784o5.m49370e(4);
                return -4;
            }
            C4318e9 c4318e10 = ((c) this.f53377c.m50878c(m46631e())).f53404a;
            if (!z2 && c4318e10 == this.f53382h) {
                int iM46608d = m46608d(this.f53394t);
                if (!m46609e(iM46608d)) {
                    c4784o5.f57079d = true;
                    return -3;
                }
                c4784o5.m49370e(this.f53388n[iM46608d]);
                long j3 = this.f53389o[iM46608d];
                c4784o5.f57080f = j3;
                if (j3 < this.f53395u) {
                    c4784o5.m49365b(Integer.MIN_VALUE);
                }
                bVar.f53401a = this.f53387m[iM46608d];
                bVar.f53402b = this.f53386l[iM46608d];
                bVar.f53403c = this.f53390p[iM46608d];
                return -4;
            }
            m46601a(c4318e10, c4355f9);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized long m46595a() {
        int i3 = this.f53391q;
        if (i3 == 0) {
            return -1L;
        }
        return m46596a(i3);
    }

    /* JADX INFO: renamed from: a */
    private long m46596a(int i3) {
        this.f53396v = Math.max(this.f53396v, m46606c(i3));
        this.f53391q -= i3;
        int i4 = this.f53392r + i3;
        this.f53392r = i4;
        int i5 = this.f53393s + i3;
        this.f53393s = i5;
        int i6 = this.f53384j;
        if (i5 >= i6) {
            this.f53393s = i5 - i6;
        }
        int i7 = this.f53394t - i3;
        this.f53394t = i7;
        if (i7 < 0) {
            this.f53394t = 0;
        }
        this.f53377c.m50877b(i4);
        if (this.f53391q != 0) {
            return this.f53386l[this.f53393s];
        }
        int i8 = this.f53393s;
        if (i8 == 0) {
            i8 = this.f53384j;
        }
        int i9 = i8 - 1;
        return this.f53386l[i9] + ((long) this.f53387m[i9]);
    }

    /* JADX INFO: renamed from: a */
    private synchronized long m46597a(long j3, boolean z2, boolean z3) {
        int i3;
        try {
            int i4 = this.f53391q;
            if (i4 != 0) {
                long[] jArr = this.f53389o;
                int i5 = this.f53393s;
                if (j3 >= jArr[i5]) {
                    if (z3 && (i3 = this.f53394t) != i4) {
                        i4 = i3 + 1;
                    }
                    int iM46593a = m46593a(i5, i4, j3, z2);
                    if (iM46593a == -1) {
                        return -1L;
                    }
                    return m46596a(iM46593a);
                }
            }
            return -1L;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4216bj m46598a(InterfaceC4742n0 interfaceC4742n0, Looper looper, InterfaceC4126a7 interfaceC4126a7, InterfaceC5343z6.a aVar) {
        return new C4216bj(interfaceC4742n0, (Looper) AbstractC4198b1.m46363a(looper), (InterfaceC4126a7) AbstractC4198b1.m46363a(interfaceC4126a7), (InterfaceC5343z6.a) AbstractC4198b1.m46363a(aVar));
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m46599a(long j3, int i3, long j4, int i4, InterfaceC4883qo.a aVar) {
        try {
            int i5 = this.f53391q;
            if (i5 > 0) {
                int iM46608d = m46608d(i5 - 1);
                AbstractC4198b1.m46366a(this.f53386l[iM46608d] + ((long) this.f53387m[iM46608d]) <= j4);
            }
            this.f53398x = (536870912 & i3) != 0;
            this.f53397w = Math.max(this.f53397w, j3);
            int iM46608d2 = m46608d(this.f53391q);
            this.f53389o[iM46608d2] = j3;
            this.f53386l[iM46608d2] = j4;
            this.f53387m[iM46608d2] = i4;
            this.f53388n[iM46608d2] = i3;
            this.f53390p[iM46608d2] = aVar;
            this.f53385k[iM46608d2] = this.f53370D;
            if (this.f53377c.m50879c() || !((c) this.f53377c.m50876b()).f53404a.equals(this.f53369C)) {
                InterfaceC4126a7 interfaceC4126a7 = this.f53378d;
                this.f53377c.m50875a(m46634g(), new c((C4318e9) AbstractC4198b1.m46363a(this.f53369C), interfaceC4126a7 != null ? interfaceC4126a7.mo45818b((Looper) AbstractC4198b1.m46363a(this.f53380f), this.f53379e, this.f53369C) : InterfaceC4126a7.b.f52872a));
            }
            int i6 = this.f53391q + 1;
            this.f53391q = i6;
            int i7 = this.f53384j;
            if (i6 == i7) {
                int i8 = i7 + 1000;
                int[] iArr = new int[i8];
                long[] jArr = new long[i8];
                long[] jArr2 = new long[i8];
                int[] iArr2 = new int[i8];
                int[] iArr3 = new int[i8];
                InterfaceC4883qo.a[] aVarArr = new InterfaceC4883qo.a[i8];
                int i9 = this.f53393s;
                int i10 = i7 - i9;
                System.arraycopy(this.f53386l, i9, jArr, 0, i10);
                System.arraycopy(this.f53389o, this.f53393s, jArr2, 0, i10);
                System.arraycopy(this.f53388n, this.f53393s, iArr2, 0, i10);
                System.arraycopy(this.f53387m, this.f53393s, iArr3, 0, i10);
                System.arraycopy(this.f53390p, this.f53393s, aVarArr, 0, i10);
                System.arraycopy(this.f53385k, this.f53393s, iArr, 0, i10);
                int i11 = this.f53393s;
                System.arraycopy(this.f53386l, 0, jArr, i10, i11);
                System.arraycopy(this.f53389o, 0, jArr2, i10, i11);
                System.arraycopy(this.f53388n, 0, iArr2, i10, i11);
                System.arraycopy(this.f53387m, 0, iArr3, i10, i11);
                System.arraycopy(this.f53390p, 0, aVarArr, i10, i11);
                System.arraycopy(this.f53385k, 0, iArr, i10, i11);
                this.f53386l = jArr;
                this.f53389o = jArr2;
                this.f53388n = iArr2;
                this.f53387m = iArr3;
                this.f53390p = aVarArr;
                this.f53385k = iArr;
                this.f53393s = 0;
                this.f53384j = i8;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m46600a(c cVar) {
        cVar.f53405b.mo45820a();
    }

    /* JADX INFO: renamed from: a */
    private void m46601a(C4318e9 c4318e9, C4355f9 c4355f9) {
        C4318e9 c4318e10 = this.f53382h;
        boolean z2 = c4318e10 == null;
        C5269x6 c5269x6 = z2 ? null : c4318e10.f54149p;
        this.f53382h = c4318e9;
        C5269x6 c5269x7 = c4318e9.f54149p;
        InterfaceC4126a7 interfaceC4126a7 = this.f53378d;
        c4355f9.f54389b = interfaceC4126a7 != null ? c4318e9.m47507a(interfaceC4126a7.mo45815a(c4318e9)) : c4318e9;
        c4355f9.f54388a = this.f53383i;
        if (this.f53378d == null) {
            return;
        }
        if (z2 || !AbstractC5288xp.m53949a(c5269x6, c5269x7)) {
            InterfaceC5306y6 interfaceC5306y6 = this.f53383i;
            InterfaceC5306y6 interfaceC5306y6Mo45816a = this.f53378d.mo45816a((Looper) AbstractC4198b1.m46363a(this.f53380f), this.f53379e, c4318e9);
            this.f53383i = interfaceC5306y6Mo45816a;
            c4355f9.f54388a = interfaceC5306y6Mo45816a;
            if (interfaceC5306y6 != null) {
                interfaceC5306y6.mo52573a(this.f53379e);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized boolean m46602a(long j3) {
        if (this.f53391q == 0) {
            return j3 > this.f53396v;
        }
        if (m46630d() >= j3) {
            return false;
        }
        m46604b(this.f53392r + m46603b(j3));
        return true;
    }

    /* JADX INFO: renamed from: b */
    private int m46603b(long j3) {
        int i3 = this.f53391q;
        int iM46608d = m46608d(i3 - 1);
        while (i3 > this.f53394t && this.f53389o[iM46608d] >= j3) {
            i3--;
            iM46608d--;
            if (iM46608d == -1) {
                iM46608d = this.f53384j - 1;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    private long m46604b(int i3) {
        int iM46634g = m46634g() - i3;
        boolean z2 = false;
        AbstractC4198b1.m46366a(iM46634g >= 0 && iM46634g <= this.f53391q - this.f53394t);
        int i4 = this.f53391q - iM46634g;
        this.f53391q = i4;
        this.f53397w = Math.max(this.f53396v, m46606c(i4));
        if (iM46634g == 0 && this.f53398x) {
            z2 = true;
        }
        this.f53398x = z2;
        this.f53377c.m50874a(i3);
        int i5 = this.f53391q;
        if (i5 == 0) {
            return 0L;
        }
        int iM46608d = m46608d(i5 - 1);
        return this.f53386l[iM46608d] + ((long) this.f53387m[iM46608d]);
    }

    /* JADX INFO: renamed from: c */
    private long m46606c(int i3) {
        long jMax = Long.MIN_VALUE;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int iM46608d = m46608d(i3 - 1);
        for (int i4 = 0; i4 < i3; i4++) {
            jMax = Math.max(jMax, this.f53389o[iM46608d]);
            if ((this.f53388n[iM46608d] & 1) != 0) {
                break;
            }
            iM46608d--;
            if (iM46608d == -1) {
                iM46608d = this.f53384j - 1;
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: c */
    private synchronized boolean m46607c(C4318e9 c4318e9) {
        try {
            this.f53400z = false;
            if (AbstractC5288xp.m53949a(c4318e9, this.f53369C)) {
                return false;
            }
            if (this.f53377c.m50879c() || !((c) this.f53377c.m50876b()).f53404a.equals(c4318e9)) {
                this.f53369C = c4318e9;
            } else {
                this.f53369C = ((c) this.f53377c.m50876b()).f53404a;
            }
            C4318e9 c4318e10 = this.f53369C;
            this.f53371E = AbstractC4435hf.m48534a(c4318e10.f54146m, c4318e10.f54143j);
            this.f53372F = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    private int m46608d(int i3) {
        int i4 = this.f53393s + i3;
        int i5 = this.f53384j;
        return i4 < i5 ? i4 : i4 - i5;
    }

    /* JADX INFO: renamed from: e */
    private boolean m46609e(int i3) {
        InterfaceC5306y6 interfaceC5306y6 = this.f53383i;
        return interfaceC5306y6 == null || interfaceC5306y6.mo52575b() == 4 || ((this.f53388n[i3] & 1073741824) == 0 && this.f53383i.mo52577c());
    }

    /* JADX INFO: renamed from: h */
    private boolean m46610h() {
        return this.f53394t != this.f53391q;
    }

    /* JADX INFO: renamed from: m */
    private void m46611m() {
        InterfaceC5306y6 interfaceC5306y6 = this.f53383i;
        if (interfaceC5306y6 != null) {
            interfaceC5306y6.mo52573a(this.f53379e);
            this.f53383i = null;
            this.f53382h = null;
        }
    }

    /* JADX INFO: renamed from: o */
    private synchronized void m46612o() {
        this.f53394t = 0;
        this.f53375a.m46207c();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m46613a(long j3, boolean z2) {
        int iM46608d = m46608d(this.f53394t);
        if (m46610h() && j3 >= this.f53389o[iM46608d]) {
            if (j3 > this.f53397w && z2) {
                return this.f53391q - this.f53394t;
            }
            int iM46593a = m46593a(iM46608d, this.f53391q - this.f53394t, j3, true);
            if (iM46593a == -1) {
                return 0;
            }
            return iM46593a;
        }
        return 0;
    }

    @Override // com.applovin.impl.InterfaceC4883qo
    /* JADX INFO: renamed from: a */
    public /* synthetic */ int mo46614a(InterfaceC4351f5 interfaceC4351f5, int i3, boolean z2) {
        return y10.m54061a(this, interfaceC4351f5, i3, z2);
    }

    @Override // com.applovin.impl.InterfaceC4883qo
    /* JADX INFO: renamed from: a */
    public final int mo46615a(InterfaceC4351f5 interfaceC4351f5, int i3, boolean z2, int i4) {
        return this.f53375a.m46200a(interfaceC4351f5, i3, z2);
    }

    /* JADX INFO: renamed from: a */
    public int m46616a(C4355f9 c4355f9, C4784o5 c4784o5, int i3, boolean z2) {
        int iM46594a = m46594a(c4355f9, c4784o5, (i3 & 2) != 0, z2, this.f53376b);
        if (iM46594a == -4 && !c4784o5.m49371e()) {
            boolean z3 = (i3 & 1) != 0;
            if ((i3 & 4) == 0) {
                if (z3) {
                    this.f53375a.m46204a(c4784o5, this.f53376b);
                } else {
                    this.f53375a.m46206b(c4784o5, this.f53376b);
                }
            }
            if (!z3) {
                this.f53394t++;
            }
        }
        return iM46594a;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    @Override // com.applovin.impl.InterfaceC4883qo
    /* JADX INFO: renamed from: a */
    public void mo46617a(long j3, int i3, int i4, int i5, InterfaceC4883qo.a aVar) {
        int i6;
        if (this.f53367A) {
            mo46621a((C4318e9) AbstractC4198b1.m46368b(this.f53368B));
        }
        int i7 = i3 & 1;
        boolean z2 = i7 != 0;
        if (this.f53399y) {
            if (!z2) {
                return;
            } else {
                this.f53399y = false;
            }
        }
        long j4 = this.f53373G + j3;
        if (!this.f53371E) {
            i6 = i3;
        } else {
            if (j4 < this.f53395u) {
                return;
            }
            if (i7 == 0) {
                if (!this.f53372F) {
                    AbstractC4791oc.m50452d("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f53369C);
                    this.f53372F = true;
                }
                i6 = i3 | 1;
            } else {
                i6 = i3;
            }
        }
        if (this.f53374H) {
            if (!z2 || !m46602a(j4)) {
                return;
            } else {
                this.f53374H = false;
            }
        }
        m46599a(j4, i6, (this.f53375a.m46201a() - ((long) i4)) - ((long) i5), i4, aVar);
    }

    @Override // com.applovin.impl.InterfaceC4883qo
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo46618a(C4177ah c4177ah, int i3) {
        y10.m54062b(this, c4177ah, i3);
    }

    @Override // com.applovin.impl.InterfaceC4883qo
    /* JADX INFO: renamed from: a */
    public final void mo46619a(C4177ah c4177ah, int i3, int i4) {
        this.f53375a.m46203a(c4177ah, i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m46620a(d dVar) {
        this.f53381g = dVar;
    }

    @Override // com.applovin.impl.InterfaceC4883qo
    /* JADX INFO: renamed from: a */
    public final void mo46621a(C4318e9 c4318e9) {
        C4318e9 c4318e9M46623b = m46623b(c4318e9);
        this.f53367A = false;
        this.f53368B = c4318e9;
        boolean zM46607c = m46607c(c4318e9M46623b);
        d dVar = this.f53381g;
        if (dVar == null || !zM46607c) {
            return;
        }
        dVar.mo46155a(c4318e9M46623b);
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m46622a(boolean z2) {
        C4318e9 c4318e9;
        boolean z3 = true;
        if (m46610h()) {
            if (((c) this.f53377c.m50878c(m46631e())).f53404a != this.f53382h) {
                return true;
            }
            return m46609e(m46608d(this.f53394t));
        }
        if (!z2 && !this.f53398x && ((c4318e9 = this.f53369C) == null || c4318e9 == this.f53382h)) {
            z3 = false;
        }
        return z3;
    }

    /* JADX INFO: renamed from: b */
    protected C4318e9 m46623b(C4318e9 c4318e9) {
        return (this.f53373G == 0 || c4318e9.f54150q == Long.MAX_VALUE) ? c4318e9 : c4318e9.m47506a().m47542a(c4318e9.f54150q + this.f53373G).m47549a();
    }

    /* JADX INFO: renamed from: b */
    public final void m46624b() {
        this.f53375a.m46202a(m46595a());
    }

    /* JADX INFO: renamed from: b */
    public final void m46625b(long j3, boolean z2, boolean z3) {
        this.f53375a.m46202a(m46597a(j3, z2, z3));
    }

    /* JADX INFO: renamed from: b */
    public void m46626b(boolean z2) {
        this.f53375a.m46205b();
        this.f53391q = 0;
        this.f53392r = 0;
        this.f53393s = 0;
        this.f53394t = 0;
        this.f53399y = true;
        this.f53395u = Long.MIN_VALUE;
        this.f53396v = Long.MIN_VALUE;
        this.f53397w = Long.MIN_VALUE;
        this.f53398x = false;
        this.f53377c.m50873a();
        if (z2) {
            this.f53368B = null;
            this.f53369C = null;
            this.f53400z = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m46627b(long j3, boolean z2) {
        m46612o();
        int iM46608d = m46608d(this.f53394t);
        if (m46610h() && j3 >= this.f53389o[iM46608d] && (j3 <= this.f53397w || z2)) {
            int iM46593a = m46593a(iM46608d, this.f53391q - this.f53394t, j3, true);
            if (iM46593a == -1) {
                return false;
            }
            this.f53395u = j3;
            this.f53394t += iM46593a;
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized long m46628c() {
        return this.f53397w;
    }

    /* JADX INFO: renamed from: c */
    public final void m46629c(long j3) {
        this.f53395u = j3;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized long m46630d() {
        return Math.max(this.f53396v, m46606c(this.f53394t));
    }

    /* JADX INFO: renamed from: e */
    public final int m46631e() {
        return this.f53392r + this.f53394t;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized C4318e9 m46632f() {
        return this.f53400z ? null : this.f53369C;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    /* JADX INFO: renamed from: f */
    public final synchronized void m46633f(int i3) {
        boolean z2;
        if (i3 >= 0) {
            try {
                if (this.f53394t + i3 <= this.f53391q) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z2 = false;
        }
        AbstractC4198b1.m46366a(z2);
        this.f53394t += i3;
    }

    /* JADX INFO: renamed from: g */
    public final int m46634g() {
        return this.f53392r + this.f53391q;
    }

    /* JADX INFO: renamed from: i */
    public final synchronized boolean m46635i() {
        return this.f53398x;
    }

    /* JADX INFO: renamed from: j */
    public void m46636j() {
        InterfaceC5306y6 interfaceC5306y6 = this.f53383i;
        if (interfaceC5306y6 != null && interfaceC5306y6.mo52575b() == 1) {
            throw ((InterfaceC5306y6.a) AbstractC4198b1.m46363a(this.f53383i.getError()));
        }
    }

    /* JADX INFO: renamed from: k */
    public void m46637k() {
        m46624b();
        m46611m();
    }

    /* JADX INFO: renamed from: l */
    public void m46638l() {
        m46626b(true);
        m46611m();
    }

    /* JADX INFO: renamed from: n */
    public final void m46639n() {
        m46626b(false);
    }
}
