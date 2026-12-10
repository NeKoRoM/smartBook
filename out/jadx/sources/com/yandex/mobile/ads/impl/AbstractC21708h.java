package com.yandex.mobile.ads.impl;

import android.util.Pair;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.h */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC21708h extends cy1 {

    /* JADX INFO: renamed from: c */
    private final int f153034c;

    /* JADX INFO: renamed from: d */
    private final or1 f153035d;

    /* JADX INFO: renamed from: e */
    private final boolean f153036e = false;

    public AbstractC21708h(or1 or1Var) {
        this.f153035d = or1Var;
        this.f153034c = or1Var.mo139526b();
    }

    /* JADX INFO: renamed from: a */
    public static Object m136860a(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    /* JADX INFO: renamed from: c */
    public static Object m136861c(Object obj) {
        return ((Pair) obj).second;
    }

    /* JADX INFO: renamed from: d */
    public static Object m136862d(Object obj) {
        return ((Pair) obj).first;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0036, code lost:
    
        r0 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0036, code lost:
    
        r0 = r0 + 1;
     */
    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo135126a(int i3, int i4, boolean z2) {
        int iMo139525a;
        if (this.f153036e) {
            if (i4 == 1) {
                i4 = 2;
            }
            z2 = false;
        }
        int iMo136865c = mo136865c(i3);
        int iMo136868f = mo136868f(iMo136865c);
        int iMo135126a = mo136869g(iMo136865c).mo135126a(i3 - iMo136868f, i4 != 2 ? i4 : 0, z2);
        if (iMo135126a != -1) {
            return iMo136868f + iMo135126a;
        }
        if (z2) {
            iMo139525a = this.f153035d.mo139525a(iMo136865c);
        } else {
            iMo139525a = iMo136865c < this.f153034c - 1 ? iMo139525a + 1 : -1;
        }
        while (iMo139525a != -1 && mo136869g(iMo139525a).m135140c()) {
            if (z2) {
                iMo139525a = this.f153035d.mo139525a(iMo139525a);
            } else if (iMo139525a < this.f153034c - 1) {
            }
        }
        if (iMo139525a != -1) {
            return mo136869g(iMo139525a).mo135129a(z2) + mo136868f(iMo139525a);
        }
        if (i4 == 2) {
            return mo135129a(z2);
        }
        return -1;
    }

    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: a */
    public final int mo135128a(Object obj) {
        int iMo135128a;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iMo136864b = mo136864b(obj2);
        if (iMo136864b == -1 || (iMo135128a = mo136869g(iMo136864b).mo135128a(obj3)) == -1) {
            return -1;
        }
        return mo136867e(iMo136864b) + iMo135128a;
    }

    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: a */
    public final int mo135129a(boolean z2) {
        if (this.f153034c == 0) {
            return -1;
        }
        if (this.f153036e) {
            z2 = false;
        }
        int iMo139524a = z2 ? this.f153035d.mo139524a() : 0;
        while (mo136869g(iMo139524a).m135140c()) {
            if (z2) {
                iMo139524a = this.f153035d.mo139525a(iMo139524a);
            } else {
                iMo139524a = iMo139524a < this.f153034c + (-1) ? iMo139524a + 1 : -1;
            }
            if (iMo139524a == -1) {
                return -1;
            }
        }
        return mo136869g(iMo139524a).mo135129a(z2) + mo136868f(iMo139524a);
    }

    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: a */
    public final cy1.C21439b mo135133a(int i3, cy1.C21439b c21439b, boolean z2) {
        int iMo136863b = mo136863b(i3);
        int iMo136868f = mo136868f(iMo136863b);
        mo136869g(iMo136863b).mo135133a(i3 - mo136867e(iMo136863b), c21439b, z2);
        c21439b.f151188d += iMo136868f;
        if (z2) {
            Object objMo136866d = mo136866d(iMo136863b);
            Object obj = c21439b.f151187c;
            obj.getClass();
            c21439b.f151187c = Pair.create(objMo136866d, obj);
        }
        return c21439b;
    }

    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: a */
    public final cy1.C21439b mo135134a(Object obj, cy1.C21439b c21439b) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iMo136864b = mo136864b(obj2);
        int iMo136868f = mo136868f(iMo136864b);
        mo136869g(iMo136864b).mo135134a(obj3, c21439b);
        c21439b.f151188d += iMo136868f;
        c21439b.f151187c = obj;
        return c21439b;
    }

    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: a */
    public final cy1.C21441d mo135135a(int i3, cy1.C21441d c21441d, long j3) {
        int iMo136865c = mo136865c(i3);
        int iMo136868f = mo136868f(iMo136865c);
        int iMo136867e = mo136867e(iMo136865c);
        mo136869g(iMo136865c).mo135135a(i3 - iMo136868f, c21441d, j3);
        Object objMo136866d = mo136866d(iMo136865c);
        if (!cy1.C21441d.f151197s.equals(c21441d.f151201b)) {
            objMo136866d = Pair.create(objMo136866d, c21441d.f151201b);
        }
        c21441d.f151201b = objMo136866d;
        c21441d.f151215p += iMo136867e;
        c21441d.f151216q += iMo136867e;
        return c21441d;
    }

    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: a */
    public final Object mo135136a(int i3) {
        int iMo136863b = mo136863b(i3);
        return Pair.create(mo136866d(iMo136863b), mo136869g(iMo136863b).mo135136a(i3 - mo136867e(iMo136863b)));
    }

    /* JADX INFO: renamed from: b */
    protected abstract int mo136863b(int i3);

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0033, code lost:
    
        r0 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0033, code lost:
    
        r0 = r0 - 1;
     */
    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo135138b(int i3, int i4, boolean z2) {
        int iMo139530d;
        if (this.f153036e) {
            if (i4 == 1) {
                i4 = 2;
            }
            z2 = false;
        }
        int iMo136865c = mo136865c(i3);
        int iMo136868f = mo136868f(iMo136865c);
        int iMo135138b = mo136869g(iMo136865c).mo135138b(i3 - iMo136868f, i4 != 2 ? i4 : 0, z2);
        if (iMo135138b != -1) {
            return iMo136868f + iMo135138b;
        }
        if (z2) {
            iMo139530d = this.f153035d.mo139530d(iMo136865c);
        } else {
            iMo139530d = iMo136865c > 0 ? iMo139530d - 1 : -1;
        }
        while (iMo139530d != -1 && mo136869g(iMo139530d).m135140c()) {
            if (z2) {
                iMo139530d = this.f153035d.mo139530d(iMo139530d);
            } else if (iMo139530d > 0) {
            }
        }
        if (iMo139530d != -1) {
            return mo136869g(iMo139530d).mo135139b(z2) + mo136868f(iMo139530d);
        }
        if (i4 == 2) {
            return mo135139b(z2);
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    protected abstract int mo136864b(Object obj);

    @Override // com.yandex.mobile.ads.impl.cy1
    /* JADX INFO: renamed from: b */
    public final int mo135139b(boolean z2) {
        int i3 = this.f153034c;
        if (i3 == 0) {
            return -1;
        }
        if (this.f153036e) {
            z2 = false;
        }
        int iMo139528c = z2 ? this.f153035d.mo139528c() : i3 - 1;
        while (mo136869g(iMo139528c).m135140c()) {
            if (z2) {
                iMo139528c = this.f153035d.mo139530d(iMo139528c);
            } else {
                iMo139528c = iMo139528c > 0 ? iMo139528c - 1 : -1;
            }
            if (iMo139528c == -1) {
                return -1;
            }
        }
        return mo136869g(iMo139528c).mo135139b(z2) + mo136868f(iMo139528c);
    }

    /* JADX INFO: renamed from: c */
    protected abstract int mo136865c(int i3);

    /* JADX INFO: renamed from: d */
    protected abstract Object mo136866d(int i3);

    /* JADX INFO: renamed from: e */
    protected abstract int mo136867e(int i3);

    /* JADX INFO: renamed from: f */
    protected abstract int mo136868f(int i3);

    /* JADX INFO: renamed from: g */
    protected abstract cy1 mo136869g(int i3);
}
