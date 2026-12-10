package com.applovin.impl;

import android.util.Pair;

/* JADX INFO: renamed from: com.applovin.impl.b */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC4196b extends AbstractC4370fo {

    /* JADX INFO: renamed from: c */
    private final int f53208c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC5245wj f53209d;

    /* JADX INFO: renamed from: f */
    private final boolean f53210f;

    public AbstractC4196b(boolean z2, InterfaceC5245wj interfaceC5245wj) {
        this.f53210f = z2;
        this.f53209d = interfaceC5245wj;
        this.f53208c = interfaceC5245wj.mo53507a();
    }

    /* JADX INFO: renamed from: a */
    private int m46320a(int i3, boolean z2) {
        if (z2) {
            return this.f53209d.mo53508a(i3);
        }
        if (i3 < this.f53208c - 1) {
            return i3 + 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static Object m46321a(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    /* JADX INFO: renamed from: b */
    private int m46322b(int i3, boolean z2) {
        if (z2) {
            return this.f53209d.mo53511b(i3);
        }
        if (i3 > 0) {
            return i3 - 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static Object m46323c(Object obj) {
        return ((Pair) obj).second;
    }

    /* JADX INFO: renamed from: d */
    public static Object m46324d(Object obj) {
        return ((Pair) obj).first;
    }

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: a */
    public int mo46325a(int i3, int i4, boolean z2) {
        if (this.f53210f) {
            if (i4 == 1) {
                i4 = 2;
            }
            z2 = false;
        }
        int iMo46336e = mo46336e(i3);
        int iMo46339h = mo46339h(iMo46336e);
        int iMo46325a = mo46340i(iMo46336e).mo46325a(i3 - iMo46339h, i4 != 2 ? i4 : 0, z2);
        if (iMo46325a != -1) {
            return iMo46339h + iMo46325a;
        }
        int iM46320a = m46320a(iMo46336e, z2);
        while (iM46320a != -1 && mo46340i(iM46320a).m48074c()) {
            iM46320a = m46320a(iM46320a, z2);
        }
        if (iM46320a != -1) {
            return mo46339h(iM46320a) + mo46340i(iM46320a).mo46327a(z2);
        }
        if (i4 == 2) {
            return mo46327a(z2);
        }
        return -1;
    }

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: a */
    public final int mo46326a(Object obj) {
        int iMo46326a;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objM46324d = m46324d(obj);
        Object objM46323c = m46323c(obj);
        int iMo46332b = mo46332b(objM46324d);
        if (iMo46332b == -1 || (iMo46326a = mo46340i(iMo46332b).mo46326a(objM46323c)) == -1) {
            return -1;
        }
        return mo46338g(iMo46332b) + iMo46326a;
    }

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: a */
    public int mo46327a(boolean z2) {
        if (this.f53208c == 0) {
            return -1;
        }
        if (this.f53210f) {
            z2 = false;
        }
        int iMo53510b = z2 ? this.f53209d.mo53510b() : 0;
        while (mo46340i(iMo53510b).m48074c()) {
            iMo53510b = m46320a(iMo53510b, z2);
            if (iMo53510b == -1) {
                return -1;
            }
        }
        return mo46339h(iMo53510b) + mo46340i(iMo53510b).mo46327a(z2);
    }

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: a */
    public final AbstractC4370fo.b mo46328a(int i3, AbstractC4370fo.b bVar, boolean z2) {
        int iMo46335d = mo46335d(i3);
        int iMo46339h = mo46339h(iMo46335d);
        mo46340i(iMo46335d).mo46328a(i3 - mo46338g(iMo46335d), bVar, z2);
        bVar.f54486c += iMo46339h;
        if (z2) {
            bVar.f54485b = m46321a(mo46337f(iMo46335d), AbstractC4198b1.m46363a(bVar.f54485b));
        }
        return bVar;
    }

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: a */
    public final AbstractC4370fo.b mo46329a(Object obj, AbstractC4370fo.b bVar) {
        Object objM46324d = m46324d(obj);
        Object objM46323c = m46323c(obj);
        int iMo46332b = mo46332b(objM46324d);
        int iMo46339h = mo46339h(iMo46332b);
        mo46340i(iMo46332b).mo46329a(objM46323c, bVar);
        bVar.f54486c += iMo46339h;
        bVar.f54485b = obj;
        return bVar;
    }

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: a */
    public final AbstractC4370fo.d mo46330a(int i3, AbstractC4370fo.d dVar, long j3) {
        int iMo46336e = mo46336e(i3);
        int iMo46339h = mo46339h(iMo46336e);
        int iMo46338g = mo46338g(iMo46336e);
        mo46340i(iMo46336e).mo46330a(i3 - iMo46339h, dVar, j3);
        Object objMo46337f = mo46337f(iMo46336e);
        if (!AbstractC4370fo.d.f54495s.equals(dVar.f54499a)) {
            objMo46337f = m46321a(objMo46337f, dVar.f54499a);
        }
        dVar.f54499a = objMo46337f;
        dVar.f54513p += iMo46338g;
        dVar.f54514q += iMo46338g;
        return dVar;
    }

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: b */
    public int mo46331b(int i3, int i4, boolean z2) {
        if (this.f53210f) {
            if (i4 == 1) {
                i4 = 2;
            }
            z2 = false;
        }
        int iMo46336e = mo46336e(i3);
        int iMo46339h = mo46339h(iMo46336e);
        int iMo46331b = mo46340i(iMo46336e).mo46331b(i3 - iMo46339h, i4 != 2 ? i4 : 0, z2);
        if (iMo46331b != -1) {
            return iMo46339h + iMo46331b;
        }
        int iM46322b = m46322b(iMo46336e, z2);
        while (iM46322b != -1 && mo46340i(iM46322b).m48074c()) {
            iM46322b = m46322b(iM46322b, z2);
        }
        if (iM46322b != -1) {
            return mo46339h(iM46322b) + mo46340i(iM46322b).mo46333b(z2);
        }
        if (i4 == 2) {
            return mo46333b(z2);
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    protected abstract int mo46332b(Object obj);

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: b */
    public int mo46333b(boolean z2) {
        int i3 = this.f53208c;
        if (i3 == 0) {
            return -1;
        }
        if (this.f53210f) {
            z2 = false;
        }
        int iMo53513c = z2 ? this.f53209d.mo53513c() : i3 - 1;
        while (mo46340i(iMo53513c).m48074c()) {
            iMo53513c = m46322b(iMo53513c, z2);
            if (iMo53513c == -1) {
                return -1;
            }
        }
        return mo46339h(iMo53513c) + mo46340i(iMo53513c).mo46333b(z2);
    }

    @Override // com.applovin.impl.AbstractC4370fo
    /* JADX INFO: renamed from: b */
    public final Object mo46334b(int i3) {
        int iMo46335d = mo46335d(i3);
        return m46321a(mo46337f(iMo46335d), mo46340i(iMo46335d).mo46334b(i3 - mo46338g(iMo46335d)));
    }

    /* JADX INFO: renamed from: d */
    protected abstract int mo46335d(int i3);

    /* JADX INFO: renamed from: e */
    protected abstract int mo46336e(int i3);

    /* JADX INFO: renamed from: f */
    protected abstract Object mo46337f(int i3);

    /* JADX INFO: renamed from: g */
    protected abstract int mo46338g(int i3);

    /* JADX INFO: renamed from: h */
    protected abstract int mo46339h(int i3);

    /* JADX INFO: renamed from: i */
    protected abstract AbstractC4370fo mo46340i(int i3);
}
