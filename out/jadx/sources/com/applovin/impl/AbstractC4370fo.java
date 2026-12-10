package com.applovin.impl;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.fo */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC4370fo implements InterfaceC4781o2 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4370fo f54481a = new a();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC4781o2.a f54482b = new InterfaceC4781o2.a() { // from class: com.applovin.impl.hx
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return AbstractC4370fo.m48062a(bundle);
        }
    };

    /* JADX INFO: renamed from: com.applovin.impl.fo$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a extends AbstractC4370fo {
        a() {
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public int mo48066a() {
            return 0;
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public int mo46326a(Object obj) {
            return -1;
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public b mo46328a(int i3, b bVar, boolean z2) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public d mo46330a(int i3, d dVar, long j3) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: b */
        public int mo48072b() {
            return 0;
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: b */
        public Object mo46334b(int i3) {
            throw new IndexOutOfBoundsException();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.fo$b */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class b implements InterfaceC4781o2 {

        /* JADX INFO: renamed from: i */
        public static final InterfaceC4781o2.a f54483i = new InterfaceC4781o2.a() { // from class: com.applovin.impl.ix
            @Override // com.applovin.impl.InterfaceC4781o2.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC4781o2 mo46319a(Bundle bundle) {
                return AbstractC4370fo.b.m48075a(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        public Object f54484a;

        /* JADX INFO: renamed from: b */
        public Object f54485b;

        /* JADX INFO: renamed from: c */
        public int f54486c;

        /* JADX INFO: renamed from: d */
        public long f54487d;

        /* JADX INFO: renamed from: f */
        public long f54488f;

        /* JADX INFO: renamed from: g */
        public boolean f54489g;

        /* JADX INFO: renamed from: h */
        private C5151u f54490h = C5151u.f59315h;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static b m48075a(Bundle bundle) {
            int i3 = bundle.getInt(m48078g(0), 0);
            long j3 = bundle.getLong(m48078g(1), C16907C.TIME_UNSET);
            long j4 = bundle.getLong(m48078g(2), 0L);
            boolean z2 = bundle.getBoolean(m48078g(3));
            Bundle bundle2 = bundle.getBundle(m48078g(4));
            C5151u c5151u = bundle2 != null ? (C5151u) C5151u.f59317j.mo46319a(bundle2) : C5151u.f59315h;
            b bVar = new b();
            bVar.m48084a(null, null, i3, j3, j4, c5151u, z2);
            return bVar;
        }

        /* JADX INFO: renamed from: g */
        private static String m48078g(int i3) {
            return Integer.toString(i3, 36);
        }

        /* JADX INFO: renamed from: a */
        public int m48079a() {
            return this.f54490h.f59319b;
        }

        /* JADX INFO: renamed from: a */
        public int m48080a(int i3) {
            return this.f54490h.m52743a(i3).f59326b;
        }

        /* JADX INFO: renamed from: a */
        public int m48081a(long j3) {
            return this.f54490h.m52742a(j3, this.f54487d);
        }

        /* JADX INFO: renamed from: a */
        public long m48082a(int i3, int i4) {
            C5151u.a aVarM52743a = this.f54490h.m52743a(i3);
            return aVarM52743a.f59326b != -1 ? aVarM52743a.f59329f[i4] : C16907C.TIME_UNSET;
        }

        /* JADX INFO: renamed from: a */
        public b m48083a(Object obj, Object obj2, int i3, long j3, long j4) {
            return m48084a(obj, obj2, i3, j3, j4, C5151u.f59315h, false);
        }

        /* JADX INFO: renamed from: a */
        public b m48084a(Object obj, Object obj2, int i3, long j3, long j4, C5151u c5151u, boolean z2) {
            this.f54484a = obj;
            this.f54485b = obj2;
            this.f54486c = i3;
            this.f54487d = j3;
            this.f54488f = j4;
            this.f54490h = c5151u;
            this.f54489g = z2;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public int m48085b(int i3, int i4) {
            return this.f54490h.m52743a(i3).m52751a(i4);
        }

        /* JADX INFO: renamed from: b */
        public int m48086b(long j3) {
            return this.f54490h.m52744b(j3, this.f54487d);
        }

        /* JADX INFO: renamed from: b */
        public long m48087b() {
            return this.f54490h.f59320c;
        }

        /* JADX INFO: renamed from: b */
        public long m48088b(int i3) {
            return this.f54490h.m52743a(i3).f59325a;
        }

        /* JADX INFO: renamed from: c */
        public long m48089c() {
            return this.f54487d;
        }

        /* JADX INFO: renamed from: c */
        public long m48090c(int i3) {
            return this.f54490h.m52743a(i3).f59330g;
        }

        /* JADX INFO: renamed from: d */
        public int m48091d(int i3) {
            return this.f54490h.m52743a(i3).m52750a();
        }

        /* JADX INFO: renamed from: d */
        public long m48092d() {
            return AbstractC5117t2.m52560b(this.f54488f);
        }

        /* JADX INFO: renamed from: e */
        public long m48093e() {
            return this.f54488f;
        }

        /* JADX INFO: renamed from: e */
        public boolean m48094e(int i3) {
            return !this.f54490h.m52743a(i3).m52752b();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !b.class.equals(obj.getClass())) {
                return false;
            }
            b bVar = (b) obj;
            return AbstractC5288xp.m53949a(this.f54484a, bVar.f54484a) && AbstractC5288xp.m53949a(this.f54485b, bVar.f54485b) && this.f54486c == bVar.f54486c && this.f54487d == bVar.f54487d && this.f54488f == bVar.f54488f && this.f54489g == bVar.f54489g && AbstractC5288xp.m53949a(this.f54490h, bVar.f54490h);
        }

        /* JADX INFO: renamed from: f */
        public int m48095f() {
            return this.f54490h.f59322f;
        }

        /* JADX INFO: renamed from: f */
        public boolean m48096f(int i3) {
            return this.f54490h.m52743a(i3).f59331h;
        }

        public int hashCode() {
            Object obj = this.f54484a;
            int iHashCode = ((obj == null ? 0 : obj.hashCode()) + 217) * 31;
            Object obj2 = this.f54485b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f54486c) * 31;
            long j3 = this.f54487d;
            int i3 = (iHashCode2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f54488f;
            return ((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f54489g ? 1 : 0)) * 31) + this.f54490h.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.fo$c */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class c extends AbstractC4370fo {

        /* JADX INFO: renamed from: c */
        private final AbstractC4283db f54491c;

        /* JADX INFO: renamed from: d */
        private final AbstractC4283db f54492d;

        /* JADX INFO: renamed from: f */
        private final int[] f54493f;

        /* JADX INFO: renamed from: g */
        private final int[] f54494g;

        public c(AbstractC4283db abstractC4283db, AbstractC4283db abstractC4283db2, int[] iArr) {
            AbstractC4198b1.m46366a(abstractC4283db.size() == iArr.length);
            this.f54491c = abstractC4283db;
            this.f54492d = abstractC4283db2;
            this.f54493f = iArr;
            this.f54494g = new int[iArr.length];
            for (int i3 = 0; i3 < iArr.length; i3++) {
                this.f54494g[iArr[i3]] = i3;
            }
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public int mo48066a() {
            return this.f54492d.size();
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public int mo46325a(int i3, int i4, boolean z2) {
            if (i4 == 1) {
                return i3;
            }
            if (i3 != mo46333b(z2)) {
                return z2 ? this.f54493f[this.f54494g[i3] + 1] : i3 + 1;
            }
            if (i4 == 2) {
                return mo46327a(z2);
            }
            return -1;
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public int mo46326a(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public int mo46327a(boolean z2) {
            if (m48074c()) {
                return -1;
            }
            if (z2) {
                return this.f54493f[0];
            }
            return 0;
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public b mo46328a(int i3, b bVar, boolean z2) {
            b bVar2 = (b) this.f54492d.get(i3);
            bVar.m48084a(bVar2.f54484a, bVar2.f54485b, bVar2.f54486c, bVar2.f54487d, bVar2.f54488f, bVar2.f54490h, bVar2.f54489g);
            return bVar;
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: a */
        public d mo46330a(int i3, d dVar, long j3) {
            d dVar2 = (d) this.f54491c.get(i3);
            dVar.m48101a(dVar2.f54499a, dVar2.f54501c, dVar2.f54502d, dVar2.f54503f, dVar2.f54504g, dVar2.f54505h, dVar2.f54506i, dVar2.f54507j, dVar2.f54509l, dVar2.f54511n, dVar2.f54512o, dVar2.f54513p, dVar2.f54514q, dVar2.f54515r);
            dVar.f54510m = dVar2.f54510m;
            return dVar;
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: b */
        public int mo48072b() {
            return this.f54491c.size();
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: b */
        public int mo46331b(int i3, int i4, boolean z2) {
            if (i4 == 1) {
                return i3;
            }
            if (i3 != mo46327a(z2)) {
                return z2 ? this.f54493f[this.f54494g[i3] - 1] : i3 - 1;
            }
            if (i4 == 2) {
                return mo46333b(z2);
            }
            return -1;
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: b */
        public int mo46333b(boolean z2) {
            if (m48074c()) {
                return -1;
            }
            return z2 ? this.f54493f[mo48072b() - 1] : mo48072b() - 1;
        }

        @Override // com.applovin.impl.AbstractC4370fo
        /* JADX INFO: renamed from: b */
        public Object mo46334b(int i3) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.fo$d */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class d implements InterfaceC4781o2 {

        /* JADX INFO: renamed from: s */
        public static final Object f54495s = new Object();

        /* JADX INFO: renamed from: t */
        private static final Object f54496t = new Object();

        /* JADX INFO: renamed from: u */
        private static final C4946sd f54497u = new C4946sd.c().m51509b("com.applovin.exoplayer2.Timeline").m51505a(Uri.EMPTY).m51508a();

        /* JADX INFO: renamed from: v */
        public static final InterfaceC4781o2.a f54498v = new InterfaceC4781o2.a() { // from class: com.applovin.impl.jx
            @Override // com.applovin.impl.InterfaceC4781o2.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC4781o2 mo46319a(Bundle bundle) {
                return AbstractC4370fo.d.m48097a(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public Object f54500b;

        /* JADX INFO: renamed from: d */
        public Object f54502d;

        /* JADX INFO: renamed from: f */
        public long f54503f;

        /* JADX INFO: renamed from: g */
        public long f54504g;

        /* JADX INFO: renamed from: h */
        public long f54505h;

        /* JADX INFO: renamed from: i */
        public boolean f54506i;

        /* JADX INFO: renamed from: j */
        public boolean f54507j;

        /* JADX INFO: renamed from: k */
        public boolean f54508k;

        /* JADX INFO: renamed from: l */
        public C4946sd.f f54509l;

        /* JADX INFO: renamed from: m */
        public boolean f54510m;

        /* JADX INFO: renamed from: n */
        public long f54511n;

        /* JADX INFO: renamed from: o */
        public long f54512o;

        /* JADX INFO: renamed from: p */
        public int f54513p;

        /* JADX INFO: renamed from: q */
        public int f54514q;

        /* JADX INFO: renamed from: r */
        public long f54515r;

        /* JADX INFO: renamed from: a */
        public Object f54499a = f54495s;

        /* JADX INFO: renamed from: c */
        public C4946sd f54501c = f54497u;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static d m48097a(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(m48098a(1));
            C4946sd c4946sd = bundle2 != null ? (C4946sd) C4946sd.f57999h.mo46319a(bundle2) : null;
            long j3 = bundle.getLong(m48098a(2), C16907C.TIME_UNSET);
            long j4 = bundle.getLong(m48098a(3), C16907C.TIME_UNSET);
            long j5 = bundle.getLong(m48098a(4), C16907C.TIME_UNSET);
            boolean z2 = bundle.getBoolean(m48098a(5), false);
            boolean z3 = bundle.getBoolean(m48098a(6), false);
            Bundle bundle3 = bundle.getBundle(m48098a(7));
            C4946sd.f fVar = bundle3 != null ? (C4946sd.f) C4946sd.f.f58043h.mo46319a(bundle3) : null;
            boolean z4 = bundle.getBoolean(m48098a(8), false);
            long j6 = bundle.getLong(m48098a(9), 0L);
            long j7 = bundle.getLong(m48098a(10), C16907C.TIME_UNSET);
            int i3 = bundle.getInt(m48098a(11), 0);
            int i4 = bundle.getInt(m48098a(12), 0);
            long j8 = bundle.getLong(m48098a(13), 0L);
            d dVar = new d();
            dVar.m48101a(f54496t, c4946sd, null, j3, j4, j5, z2, z3, fVar, j6, j7, i3, i4, j8);
            dVar.f54510m = z4;
            return dVar;
        }

        /* JADX INFO: renamed from: a */
        private static String m48098a(int i3) {
            return Integer.toString(i3, 36);
        }

        /* JADX INFO: renamed from: a */
        public long m48100a() {
            return AbstractC5288xp.m53924a(this.f54505h);
        }

        /* JADX INFO: renamed from: a */
        public d m48101a(Object obj, C4946sd c4946sd, Object obj2, long j3, long j4, long j5, boolean z2, boolean z3, C4946sd.f fVar, long j6, long j7, int i3, int i4, long j8) {
            C4946sd.g gVar;
            this.f54499a = obj;
            this.f54501c = c4946sd != null ? c4946sd : f54497u;
            this.f54500b = (c4946sd == null || (gVar = c4946sd.f58001b) == null) ? null : gVar.f58060g;
            this.f54502d = obj2;
            this.f54503f = j3;
            this.f54504g = j4;
            this.f54505h = j5;
            this.f54506i = z2;
            this.f54507j = z3;
            this.f54508k = fVar != null;
            this.f54509l = fVar;
            this.f54511n = j6;
            this.f54512o = j7;
            this.f54513p = i3;
            this.f54514q = i4;
            this.f54515r = j8;
            this.f54510m = false;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public long m48102b() {
            return AbstractC5117t2.m52560b(this.f54511n);
        }

        /* JADX INFO: renamed from: c */
        public long m48103c() {
            return this.f54511n;
        }

        /* JADX INFO: renamed from: d */
        public long m48104d() {
            return AbstractC5117t2.m52560b(this.f54512o);
        }

        /* JADX INFO: renamed from: e */
        public boolean m48105e() {
            AbstractC4198b1.m46369b(this.f54508k == (this.f54509l != null));
            return this.f54509l != null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !d.class.equals(obj.getClass())) {
                return false;
            }
            d dVar = (d) obj;
            return AbstractC5288xp.m53949a(this.f54499a, dVar.f54499a) && AbstractC5288xp.m53949a(this.f54501c, dVar.f54501c) && AbstractC5288xp.m53949a(this.f54502d, dVar.f54502d) && AbstractC5288xp.m53949a(this.f54509l, dVar.f54509l) && this.f54503f == dVar.f54503f && this.f54504g == dVar.f54504g && this.f54505h == dVar.f54505h && this.f54506i == dVar.f54506i && this.f54507j == dVar.f54507j && this.f54510m == dVar.f54510m && this.f54511n == dVar.f54511n && this.f54512o == dVar.f54512o && this.f54513p == dVar.f54513p && this.f54514q == dVar.f54514q && this.f54515r == dVar.f54515r;
        }

        public int hashCode() {
            int iHashCode = (((this.f54499a.hashCode() + 217) * 31) + this.f54501c.hashCode()) * 31;
            Object obj = this.f54502d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            C4946sd.f fVar = this.f54509l;
            int iHashCode3 = fVar != null ? fVar.hashCode() : 0;
            long j3 = this.f54503f;
            int i3 = (((iHashCode2 + iHashCode3) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f54504g;
            int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.f54505h;
            int i5 = (((((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (this.f54506i ? 1 : 0)) * 31) + (this.f54507j ? 1 : 0)) * 31) + (this.f54510m ? 1 : 0)) * 31;
            long j6 = this.f54511n;
            int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
            long j7 = this.f54512o;
            int i7 = (((((i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + this.f54513p) * 31) + this.f54514q) * 31;
            long j8 = this.f54515r;
            return i7 + ((int) (j8 ^ (j8 >>> 32)));
        }
    }

    protected AbstractC4370fo() {
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC4283db m48061a(InterfaceC4781o2.a aVar, IBinder iBinder) {
        if (iBinder == null) {
            return AbstractC4283db.m47271h();
        }
        AbstractC4283db.a aVar2 = new AbstractC4283db.a();
        AbstractC4283db abstractC4283dbM49624a = AbstractBinderC4606m2.m49624a(iBinder);
        for (int i3 = 0; i3 < abstractC4283dbM49624a.size(); i3++) {
            aVar2.m47277b(aVar.mo46319a((Bundle) abstractC4283dbM49624a.get(i3)));
        }
        return aVar2.m47276a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static AbstractC4370fo m48062a(Bundle bundle) {
        AbstractC4283db abstractC4283dbM48061a = m48061a(d.f54498v, AbstractC4744n2.m50202a(bundle, m48065c(0)));
        AbstractC4283db abstractC4283dbM48061a2 = m48061a(b.f54483i, AbstractC4744n2.m50202a(bundle, m48065c(1)));
        int[] intArray = bundle.getIntArray(m48065c(2));
        if (intArray == null) {
            intArray = m48063a(abstractC4283dbM48061a.size());
        }
        return new c(abstractC4283dbM48061a, abstractC4283dbM48061a2, intArray);
    }

    /* JADX INFO: renamed from: a */
    private static int[] m48063a(int i3) {
        int[] iArr = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i4] = i4;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: c */
    private static String m48065c(int i3) {
        return Integer.toString(i3, 36);
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo48066a();

    /* JADX INFO: renamed from: a */
    public int mo46325a(int i3, int i4, boolean z2) {
        if (i4 == 0) {
            if (i3 == mo46333b(z2)) {
                return -1;
            }
            return i3 + 1;
        }
        if (i4 == 1) {
            return i3;
        }
        if (i4 == 2) {
            return i3 == mo46333b(z2) ? mo46327a(z2) : i3 + 1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: a */
    public final int m48067a(int i3, b bVar, d dVar, int i4, boolean z2) {
        int i5 = m48070a(i3, bVar).f54486c;
        if (m48071a(i5, dVar).f54514q != i3) {
            return i3 + 1;
        }
        int iMo46325a = mo46325a(i5, i4, z2);
        if (iMo46325a == -1) {
            return -1;
        }
        return m48071a(iMo46325a, dVar).f54513p;
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo46326a(Object obj);

    /* JADX INFO: renamed from: a */
    public int mo46327a(boolean z2) {
        return m48074c() ? -1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public final Pair m48068a(d dVar, b bVar, int i3, long j3) {
        return (Pair) AbstractC4198b1.m46363a(m48069a(dVar, bVar, i3, j3, 0L));
    }

    /* JADX INFO: renamed from: a */
    public final Pair m48069a(d dVar, b bVar, int i3, long j3, long j4) {
        AbstractC4198b1.m46362a(i3, 0, mo48072b());
        mo46330a(i3, dVar, j4);
        if (j3 == C16907C.TIME_UNSET) {
            j3 = dVar.m48103c();
            if (j3 == C16907C.TIME_UNSET) {
                return null;
            }
        }
        int i4 = dVar.f54513p;
        m48070a(i4, bVar);
        while (i4 < dVar.f54514q && bVar.f54488f != j3) {
            int i5 = i4 + 1;
            if (m48070a(i5, bVar).f54488f > j3) {
                break;
            }
            i4 = i5;
        }
        mo46328a(i4, bVar, true);
        long jMin = j3 - bVar.f54488f;
        long j5 = bVar.f54487d;
        if (j5 != C16907C.TIME_UNSET) {
            jMin = Math.min(jMin, j5 - 1);
        }
        return Pair.create(AbstractC4198b1.m46363a(bVar.f54485b), Long.valueOf(Math.max(0L, jMin)));
    }

    /* JADX INFO: renamed from: a */
    public final b m48070a(int i3, b bVar) {
        return mo46328a(i3, bVar, false);
    }

    /* JADX INFO: renamed from: a */
    public abstract b mo46328a(int i3, b bVar, boolean z2);

    /* JADX INFO: renamed from: a */
    public b mo46329a(Object obj, b bVar) {
        return mo46328a(mo46326a(obj), bVar, true);
    }

    /* JADX INFO: renamed from: a */
    public final d m48071a(int i3, d dVar) {
        return mo46330a(i3, dVar, 0L);
    }

    /* JADX INFO: renamed from: a */
    public abstract d mo46330a(int i3, d dVar, long j3);

    /* JADX INFO: renamed from: b */
    public abstract int mo48072b();

    /* JADX INFO: renamed from: b */
    public int mo46331b(int i3, int i4, boolean z2) {
        if (i4 == 0) {
            if (i3 == mo46327a(z2)) {
                return -1;
            }
            return i3 - 1;
        }
        if (i4 == 1) {
            return i3;
        }
        if (i4 == 2) {
            return i3 == mo46327a(z2) ? mo46333b(z2) : i3 - 1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: b */
    public int mo46333b(boolean z2) {
        if (m48074c()) {
            return -1;
        }
        return mo48072b() - 1;
    }

    /* JADX INFO: renamed from: b */
    public abstract Object mo46334b(int i3);

    /* JADX INFO: renamed from: b */
    public final boolean m48073b(int i3, b bVar, d dVar, int i4, boolean z2) {
        return m48067a(i3, bVar, dVar, i4, z2) == -1;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m48074c() {
        return mo48072b() == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC4370fo)) {
            return false;
        }
        AbstractC4370fo abstractC4370fo = (AbstractC4370fo) obj;
        if (abstractC4370fo.mo48072b() != mo48072b() || abstractC4370fo.mo48066a() != mo48066a()) {
            return false;
        }
        d dVar = new d();
        b bVar = new b();
        d dVar2 = new d();
        b bVar2 = new b();
        for (int i3 = 0; i3 < mo48072b(); i3++) {
            if (!m48071a(i3, dVar).equals(abstractC4370fo.m48071a(i3, dVar2))) {
                return false;
            }
        }
        for (int i4 = 0; i4 < mo48066a(); i4++) {
            if (!mo46328a(i4, bVar, true).equals(abstractC4370fo.mo46328a(i4, bVar2, true))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        d dVar = new d();
        b bVar = new b();
        int iMo48072b = mo48072b() + 217;
        for (int i3 = 0; i3 < mo48072b(); i3++) {
            iMo48072b = (iMo48072b * 31) + m48071a(i3, dVar).hashCode();
        }
        int iMo48066a = (iMo48072b * 31) + mo48066a();
        for (int i4 = 0; i4 < mo48066a(); i4++) {
            iMo48066a = (iMo48066a * 31) + mo46328a(i4, bVar, true).hashCode();
        }
        return iMo48066a;
    }
}
