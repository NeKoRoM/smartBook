package com.applovin.impl;

import android.os.Handler;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.zd */
/* JADX INFO: loaded from: classes12.dex */
final class C5350zd {

    /* JADX INFO: renamed from: a */
    private final AbstractC4370fo.b f60882a = new AbstractC4370fo.b();

    /* JADX INFO: renamed from: b */
    private final AbstractC4370fo.d f60883b = new AbstractC4370fo.d();

    /* JADX INFO: renamed from: c */
    private final C4896r0 f60884c;

    /* JADX INFO: renamed from: d */
    private final Handler f60885d;

    /* JADX INFO: renamed from: e */
    private long f60886e;

    /* JADX INFO: renamed from: f */
    private int f60887f;

    /* JADX INFO: renamed from: g */
    private boolean f60888g;

    /* JADX INFO: renamed from: h */
    private C5239wd f60889h;

    /* JADX INFO: renamed from: i */
    private C5239wd f60890i;

    /* JADX INFO: renamed from: j */
    private C5239wd f60891j;

    /* JADX INFO: renamed from: k */
    private int f60892k;

    /* JADX INFO: renamed from: l */
    private Object f60893l;

    /* JADX INFO: renamed from: m */
    private long f60894m;

    public C5350zd(C4896r0 c4896r0, Handler handler) {
        this.f60884c = c4896r0;
        this.f60885d = handler;
    }

    /* JADX INFO: renamed from: a */
    private long m54423a(AbstractC4370fo abstractC4370fo, Object obj) {
        int iMo46326a;
        int i3 = abstractC4370fo.mo46329a(obj, this.f60882a).f54486c;
        Object obj2 = this.f60893l;
        if (obj2 != null && (iMo46326a = abstractC4370fo.mo46326a(obj2)) != -1 && abstractC4370fo.m48070a(iMo46326a, this.f60882a).f54486c == i3) {
            return this.f60894m;
        }
        for (C5239wd c5239wdM53477d = this.f60889h; c5239wdM53477d != null; c5239wdM53477d = c5239wdM53477d.m53477d()) {
            if (c5239wdM53477d.f60061b.equals(obj)) {
                return c5239wdM53477d.f60065f.f60647a.f60425d;
            }
        }
        for (C5239wd c5239wdM53477d2 = this.f60889h; c5239wdM53477d2 != null; c5239wdM53477d2 = c5239wdM53477d2.m53477d()) {
            int iMo46326a2 = abstractC4370fo.mo46326a(c5239wdM53477d2.f60061b);
            if (iMo46326a2 != -1 && abstractC4370fo.m48070a(iMo46326a2, this.f60882a).f54486c == i3) {
                return c5239wdM53477d2.f60065f.f60647a.f60425d;
            }
        }
        long j3 = this.f60886e;
        this.f60886e = 1 + j3;
        if (this.f60889h == null) {
            this.f60893l = obj;
            this.f60894m = j3;
        }
        return j3;
    }

    /* JADX INFO: renamed from: a */
    private long m54424a(AbstractC4370fo abstractC4370fo, Object obj, int i3) {
        abstractC4370fo.mo46329a(obj, this.f60882a);
        long jM48088b = this.f60882a.m48088b(i3);
        return jM48088b == Long.MIN_VALUE ? this.f60882a.f54487d : jM48088b + this.f60882a.m48090c(i3);
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC4174ae.a m54425a(AbstractC4370fo abstractC4370fo, Object obj, long j3, long j4, AbstractC4370fo.b bVar) {
        abstractC4370fo.mo46329a(obj, bVar);
        int iM48086b = bVar.m48086b(j3);
        return iM48086b == -1 ? new InterfaceC4174ae.a(obj, j4, bVar.m48081a(j3)) : new InterfaceC4174ae.a(obj, iM48086b, bVar.m48091d(iM48086b), j4);
    }

    /* JADX INFO: renamed from: a */
    private C5313yd m54426a(AbstractC4370fo abstractC4370fo, InterfaceC4174ae.a aVar, long j3, long j4) {
        abstractC4370fo.mo46329a(aVar.f60422a, this.f60882a);
        return aVar.m53832a() ? m54428a(abstractC4370fo, aVar.f60422a, aVar.f60423b, aVar.f60424c, j3, aVar.f60425d) : m54429a(abstractC4370fo, aVar.f60422a, j4, j3, aVar.f60425d);
    }

    /* JADX INFO: renamed from: a */
    private C5313yd m54427a(AbstractC4370fo abstractC4370fo, C5239wd c5239wd, long j3) {
        long j4;
        C5313yd c5313yd = c5239wd.f60065f;
        long jM53480f = (c5239wd.m53480f() + c5313yd.f60651e) - j3;
        if (c5313yd.f60653g) {
            long j5 = 0;
            int iM48067a = abstractC4370fo.m48067a(abstractC4370fo.mo46326a(c5313yd.f60647a.f60422a), this.f60882a, this.f60883b, this.f60887f, this.f60888g);
            if (iM48067a == -1) {
                return null;
            }
            int i3 = abstractC4370fo.mo46328a(iM48067a, this.f60882a, true).f54486c;
            Object obj = this.f60882a.f54485b;
            long j6 = c5313yd.f60647a.f60425d;
            if (abstractC4370fo.m48071a(i3, this.f60883b).f54513p == iM48067a) {
                Pair pairM48069a = abstractC4370fo.m48069a(this.f60883b, this.f60882a, i3, C16907C.TIME_UNSET, Math.max(0L, jM53480f));
                if (pairM48069a == null) {
                    return null;
                }
                obj = pairM48069a.first;
                long jLongValue = ((Long) pairM48069a.second).longValue();
                C5239wd c5239wdM53477d = c5239wd.m53477d();
                if (c5239wdM53477d == null || !c5239wdM53477d.f60061b.equals(obj)) {
                    j6 = this.f60886e;
                    this.f60886e = 1 + j6;
                } else {
                    j6 = c5239wdM53477d.f60065f.f60647a.f60425d;
                }
                j4 = jLongValue;
                j5 = C16907C.TIME_UNSET;
            } else {
                j4 = 0;
            }
            return m54426a(abstractC4370fo, m54425a(abstractC4370fo, obj, j4, j6, this.f60882a), j5, j4);
        }
        InterfaceC4174ae.a aVar = c5313yd.f60647a;
        abstractC4370fo.mo46329a(aVar.f60422a, this.f60882a);
        if (!aVar.m53832a()) {
            int iM48091d = this.f60882a.m48091d(aVar.f60426e);
            if (iM48091d != this.f60882a.m48080a(aVar.f60426e)) {
                return m54428a(abstractC4370fo, aVar.f60422a, aVar.f60426e, iM48091d, c5313yd.f60651e, aVar.f60425d);
            }
            return m54429a(abstractC4370fo, aVar.f60422a, m54424a(abstractC4370fo, aVar.f60422a, aVar.f60426e), c5313yd.f60651e, aVar.f60425d);
        }
        int i4 = aVar.f60423b;
        int iM48080a = this.f60882a.m48080a(i4);
        if (iM48080a == -1) {
            return null;
        }
        int iM48085b = this.f60882a.m48085b(i4, aVar.f60424c);
        if (iM48085b < iM48080a) {
            return m54428a(abstractC4370fo, aVar.f60422a, i4, iM48085b, c5313yd.f60649c, aVar.f60425d);
        }
        long jLongValue2 = c5313yd.f60649c;
        if (jLongValue2 == C16907C.TIME_UNSET) {
            AbstractC4370fo.d dVar = this.f60883b;
            AbstractC4370fo.b bVar = this.f60882a;
            Pair pairM48069a2 = abstractC4370fo.m48069a(dVar, bVar, bVar.f54486c, C16907C.TIME_UNSET, Math.max(0L, jM53480f));
            if (pairM48069a2 == null) {
                return null;
            }
            jLongValue2 = ((Long) pairM48069a2.second).longValue();
        }
        return m54429a(abstractC4370fo, aVar.f60422a, Math.max(m54424a(abstractC4370fo, aVar.f60422a, aVar.f60423b), jLongValue2), c5313yd.f60649c, aVar.f60425d);
    }

    /* JADX INFO: renamed from: a */
    private C5313yd m54428a(AbstractC4370fo abstractC4370fo, Object obj, int i3, int i4, long j3, long j4) {
        InterfaceC4174ae.a aVar = new InterfaceC4174ae.a(obj, i3, i4, j4);
        long jM48082a = abstractC4370fo.mo46329a(aVar.f60422a, this.f60882a).m48082a(aVar.f60423b, aVar.f60424c);
        long jM48087b = i4 == this.f60882a.m48091d(i3) ? this.f60882a.m48087b() : 0L;
        return new C5313yd(aVar, (jM48082a == C16907C.TIME_UNSET || jM48087b < jM48082a) ? jM48087b : Math.max(0L, jM48082a - 1), j3, C16907C.TIME_UNSET, jM48082a, this.f60882a.m48096f(aVar.f60423b), false, false, false);
    }

    /* JADX INFO: renamed from: a */
    private C5313yd m54429a(AbstractC4370fo abstractC4370fo, Object obj, long j3, long j4, long j5) {
        long jMax = j3;
        abstractC4370fo.mo46329a(obj, this.f60882a);
        int iM48081a = this.f60882a.m48081a(jMax);
        InterfaceC4174ae.a aVar = new InterfaceC4174ae.a(obj, j5, iM48081a);
        boolean zM54434a = m54434a(aVar);
        boolean zM54436a = m54436a(abstractC4370fo, aVar);
        boolean zM54437a = m54437a(abstractC4370fo, aVar, zM54434a);
        boolean z2 = iM48081a != -1 && this.f60882a.m48096f(iM48081a);
        long jM48088b = iM48081a != -1 ? this.f60882a.m48088b(iM48081a) : -9223372036854775807L;
        long j6 = (jM48088b == C16907C.TIME_UNSET || jM48088b == Long.MIN_VALUE) ? this.f60882a.f54487d : jM48088b;
        if (j6 != C16907C.TIME_UNSET && jMax >= j6) {
            jMax = Math.max(0L, j6 - 1);
        }
        return new C5313yd(aVar, jMax, j4, jM48088b, j6, z2, zM54434a, zM54436a, zM54437a);
    }

    /* JADX INFO: renamed from: a */
    private C5313yd m54430a(C4796oh c4796oh) {
        return m54426a(c4796oh.f57229a, c4796oh.f57230b, c4796oh.f57231c, c4796oh.f57247s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m54431a(AbstractC4283db.a aVar, InterfaceC4174ae.a aVar2) {
        this.f60884c.m51060a(aVar.m47276a(), aVar2);
    }

    /* JADX INFO: renamed from: a */
    private boolean m54433a(long j3, long j4) {
        return j3 == C16907C.TIME_UNSET || j3 == j4;
    }

    /* JADX INFO: renamed from: a */
    private boolean m54434a(InterfaceC4174ae.a aVar) {
        return !aVar.m53832a() && aVar.f60426e == -1;
    }

    /* JADX INFO: renamed from: a */
    private boolean m54435a(AbstractC4370fo abstractC4370fo) {
        C5239wd c5239wdM53477d = this.f60889h;
        if (c5239wdM53477d == null) {
            return true;
        }
        int iMo46326a = abstractC4370fo.mo46326a(c5239wdM53477d.f60061b);
        while (true) {
            iMo46326a = abstractC4370fo.m48067a(iMo46326a, this.f60882a, this.f60883b, this.f60887f, this.f60888g);
            while (c5239wdM53477d.m53477d() != null && !c5239wdM53477d.f60065f.f60653g) {
                c5239wdM53477d = c5239wdM53477d.m53477d();
            }
            C5239wd c5239wdM53477d2 = c5239wdM53477d.m53477d();
            if (iMo46326a == -1 || c5239wdM53477d2 == null || abstractC4370fo.mo46326a(c5239wdM53477d2.f60061b) != iMo46326a) {
                break;
            }
            c5239wdM53477d = c5239wdM53477d2;
        }
        boolean zM54450a = m54450a(c5239wdM53477d);
        c5239wdM53477d.f60065f = m54444a(abstractC4370fo, c5239wdM53477d.f60065f);
        return !zM54450a;
    }

    /* JADX INFO: renamed from: a */
    private boolean m54436a(AbstractC4370fo abstractC4370fo, InterfaceC4174ae.a aVar) {
        if (m54434a(aVar)) {
            return abstractC4370fo.m48071a(abstractC4370fo.mo46329a(aVar.f60422a, this.f60882a).f54486c, this.f60883b).f54514q == abstractC4370fo.mo46326a(aVar.f60422a);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m54437a(AbstractC4370fo abstractC4370fo, InterfaceC4174ae.a aVar, boolean z2) {
        int iMo46326a = abstractC4370fo.mo46326a(aVar.f60422a);
        return !abstractC4370fo.m48071a(abstractC4370fo.m48070a(iMo46326a, this.f60882a).f54486c, this.f60883b).f54507j && abstractC4370fo.m48073b(iMo46326a, this.f60882a, this.f60883b, this.f60887f, this.f60888g) && z2;
    }

    /* JADX INFO: renamed from: a */
    private boolean m54438a(C5313yd c5313yd, C5313yd c5313yd2) {
        return c5313yd.f60648b == c5313yd2.f60648b && c5313yd.f60647a.equals(c5313yd2.f60647a);
    }

    /* JADX INFO: renamed from: g */
    private void m54439g() {
        if (this.f60884c != null) {
            final AbstractC4283db.a aVarM47270f = AbstractC4283db.m47270f();
            for (C5239wd c5239wdM53477d = this.f60889h; c5239wdM53477d != null; c5239wdM53477d = c5239wdM53477d.m53477d()) {
                aVarM47270f.m47277b(c5239wdM53477d.f60065f.f60647a);
            }
            C5239wd c5239wd = this.f60890i;
            final InterfaceC4174ae.a aVar = c5239wd == null ? null : c5239wd.f60065f.f60647a;
            this.f60885d.post(new Runnable() { // from class: com.applovin.impl.ha0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54924b.m54431a(aVarM47270f, aVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC4174ae.a m54440a(AbstractC4370fo abstractC4370fo, Object obj, long j3) {
        return m54425a(abstractC4370fo, obj, j3, m54423a(abstractC4370fo, obj), this.f60882a);
    }

    /* JADX INFO: renamed from: a */
    public C5239wd m54441a() {
        C5239wd c5239wd = this.f60889h;
        if (c5239wd == null) {
            return null;
        }
        if (c5239wd == this.f60890i) {
            this.f60890i = c5239wd.m53477d();
        }
        this.f60889h.m53485l();
        int i3 = this.f60892k - 1;
        this.f60892k = i3;
        if (i3 == 0) {
            this.f60891j = null;
            C5239wd c5239wd2 = this.f60889h;
            this.f60893l = c5239wd2.f60061b;
            this.f60894m = c5239wd2.f60065f.f60647a.f60425d;
        }
        this.f60889h = this.f60889h.m53477d();
        m54439g();
        return this.f60889h;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    /* JADX INFO: renamed from: a */
    public C5239wd m54442a(InterfaceC4914ri[] interfaceC4914riArr, AbstractC5213vo abstractC5213vo, InterfaceC4742n0 interfaceC4742n0, C4323ee c4323ee, C5313yd c5313yd, C5250wo c5250wo) {
        long jM53480f;
        C5239wd c5239wd = this.f60891j;
        if (c5239wd != null) {
            jM53480f = (c5239wd.m53480f() + this.f60891j.f60065f.f60651e) - c5313yd.f60648b;
        } else if (c5313yd.f60647a.m53832a()) {
            jM53480f = c5313yd.f60649c;
            if (jM53480f == C16907C.TIME_UNSET) {
                jM53480f = 0;
            }
        } else {
            jM53480f = 0;
        }
        C5239wd c5239wd2 = new C5239wd(interfaceC4914riArr, jM53480f, abstractC5213vo, interfaceC4742n0, c4323ee, c5313yd, c5250wo);
        C5239wd c5239wd3 = this.f60891j;
        if (c5239wd3 != null) {
            c5239wd3.m53471a(c5239wd2);
        } else {
            this.f60889h = c5239wd2;
            this.f60890i = c5239wd2;
        }
        this.f60893l = null;
        this.f60891j = c5239wd2;
        this.f60892k++;
        m54439g();
        return c5239wd2;
    }

    /* JADX INFO: renamed from: a */
    public C5313yd m54443a(long j3, C4796oh c4796oh) {
        C5239wd c5239wd = this.f60891j;
        return c5239wd == null ? m54430a(c4796oh) : m54427a(c4796oh.f57229a, c5239wd, j3);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX INFO: renamed from: a */
    public C5313yd m54444a(AbstractC4370fo abstractC4370fo, C5313yd c5313yd) {
        long jM48089c;
        long j3;
        int i3;
        boolean zM48096f;
        int i4;
        InterfaceC4174ae.a aVar = c5313yd.f60647a;
        boolean zM54434a = m54434a(aVar);
        boolean zM54436a = m54436a(abstractC4370fo, aVar);
        boolean zM54437a = m54437a(abstractC4370fo, aVar, zM54434a);
        abstractC4370fo.mo46329a(c5313yd.f60647a.f60422a, this.f60882a);
        long jM48088b = (aVar.m53832a() || (i4 = aVar.f60426e) == -1) ? -9223372036854775807L : this.f60882a.m48088b(i4);
        if (!aVar.m53832a()) {
            if (jM48088b == C16907C.TIME_UNSET || jM48088b == Long.MIN_VALUE) {
                jM48089c = this.f60882a.m48089c();
            } else {
                j3 = jM48088b;
            }
            if (aVar.m53832a()) {
                zM48096f = this.f60882a.m48096f(aVar.f60423b);
            } else {
                i3 = aVar.f60426e;
                if (i3 == -1 && this.f60882a.m48096f(i3)) {
                    zM48096f = true;
                } else {
                    zM48096f = false;
                }
            }
            return new C5313yd(aVar, c5313yd.f60648b, c5313yd.f60649c, jM48088b, j3, zM48096f, zM54434a, zM54436a, zM54437a);
        }
        jM48089c = this.f60882a.m48082a(aVar.f60423b, aVar.f60424c);
        j3 = jM48089c;
        if (aVar.m53832a()) {
            zM48096f = this.f60882a.m48096f(aVar.f60423b);
        } else {
            i3 = aVar.f60426e;
            if (i3 == -1) {
                zM48096f = false;
            } else {
                zM48096f = false;
            }
        }
        return new C5313yd(aVar, c5313yd.f60648b, c5313yd.f60649c, jM48088b, j3, zM48096f, zM54434a, zM54436a, zM54437a);
    }

    /* JADX INFO: renamed from: a */
    public void m54445a(long j3) {
        C5239wd c5239wd = this.f60891j;
        if (c5239wd != null) {
            c5239wd.m53473b(j3);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m54446a(AbstractC4370fo abstractC4370fo, int i3) {
        this.f60887f = i3;
        return m54435a(abstractC4370fo);
    }

    /* JADX INFO: renamed from: a */
    public boolean m54447a(AbstractC4370fo abstractC4370fo, long j3, long j4) {
        boolean zM54450a;
        C5313yd c5313ydM54444a;
        C5239wd c5239wdM53477d = this.f60889h;
        C5239wd c5239wd = null;
        while (c5239wdM53477d != null) {
            C5313yd c5313yd = c5239wdM53477d.f60065f;
            if (c5239wd != null) {
                C5313yd c5313ydM54427a = m54427a(abstractC4370fo, c5239wd, j3);
                if (c5313ydM54427a == null) {
                    zM54450a = m54450a(c5239wd);
                } else if (m54438a(c5313yd, c5313ydM54427a)) {
                    c5313ydM54444a = c5313ydM54427a;
                } else {
                    zM54450a = m54450a(c5239wd);
                }
                return !zM54450a;
            }
            c5313ydM54444a = m54444a(abstractC4370fo, c5313yd);
            c5239wdM53477d.f60065f = c5313ydM54444a.m54150a(c5313yd.f60649c);
            if (!m54433a(c5313yd.f60651e, c5313ydM54444a.f60651e)) {
                c5239wdM53477d.m53486m();
                long j5 = c5313ydM54444a.f60651e;
                return (m54450a(c5239wdM53477d) || (c5239wdM53477d == this.f60890i && !c5239wdM53477d.f60065f.f60652f && ((j4 > Long.MIN_VALUE ? 1 : (j4 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j4 > ((j5 > C16907C.TIME_UNSET ? 1 : (j5 == C16907C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : c5239wdM53477d.m53479e(j5)) ? 1 : (j4 == ((j5 > C16907C.TIME_UNSET ? 1 : (j5 == C16907C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : c5239wdM53477d.m53479e(j5)) ? 0 : -1)) >= 0))) ? false : true;
            }
            c5239wd = c5239wdM53477d;
            c5239wdM53477d = c5239wdM53477d.m53477d();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m54448a(AbstractC4370fo abstractC4370fo, boolean z2) {
        this.f60888g = z2;
        return m54435a(abstractC4370fo);
    }

    /* JADX INFO: renamed from: a */
    public boolean m54449a(InterfaceC5202vd interfaceC5202vd) {
        C5239wd c5239wd = this.f60891j;
        return c5239wd != null && c5239wd.f60060a == interfaceC5202vd;
    }

    /* JADX INFO: renamed from: a */
    public boolean m54450a(C5239wd c5239wd) {
        boolean z2 = false;
        AbstractC4198b1.m46369b(c5239wd != null);
        if (c5239wd.equals(this.f60891j)) {
            return false;
        }
        this.f60891j = c5239wd;
        while (c5239wd.m53477d() != null) {
            c5239wd = c5239wd.m53477d();
            if (c5239wd == this.f60890i) {
                this.f60890i = this.f60889h;
                z2 = true;
            }
            c5239wd.m53485l();
            this.f60892k--;
        }
        this.f60891j.m53471a((C5239wd) null);
        m54439g();
        return z2;
    }

    /* JADX INFO: renamed from: b */
    public C5239wd m54451b() {
        C5239wd c5239wd = this.f60890i;
        AbstractC4198b1.m46369b((c5239wd == null || c5239wd.m53477d() == null) ? false : true);
        this.f60890i = this.f60890i.m53477d();
        m54439g();
        return this.f60890i;
    }

    /* JADX INFO: renamed from: c */
    public void m54452c() {
        if (this.f60892k == 0) {
            return;
        }
        C5239wd c5239wdM53477d = (C5239wd) AbstractC4198b1.m46368b(this.f60889h);
        this.f60893l = c5239wdM53477d.f60061b;
        this.f60894m = c5239wdM53477d.f60065f.f60647a.f60425d;
        while (c5239wdM53477d != null) {
            c5239wdM53477d.m53485l();
            c5239wdM53477d = c5239wdM53477d.m53477d();
        }
        this.f60889h = null;
        this.f60891j = null;
        this.f60890i = null;
        this.f60892k = 0;
        m54439g();
    }

    /* JADX INFO: renamed from: d */
    public C5239wd m54453d() {
        return this.f60891j;
    }

    /* JADX INFO: renamed from: e */
    public C5239wd m54454e() {
        return this.f60889h;
    }

    /* JADX INFO: renamed from: f */
    public C5239wd m54455f() {
        return this.f60890i;
    }

    /* JADX INFO: renamed from: h */
    public boolean m54456h() {
        C5239wd c5239wd = this.f60891j;
        return c5239wd == null || (!c5239wd.f60065f.f60655i && c5239wd.m53484j() && this.f60891j.f60065f.f60651e != C16907C.TIME_UNSET && this.f60892k < 100);
    }
}
