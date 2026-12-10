package com.yandex.mobile.ads.impl;

import android.util.Base64;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qx */
/* JADX INFO: loaded from: classes.dex */
public final class C22343qx {

    /* JADX INFO: renamed from: h */
    public static final qw1<String> f157468h = new qw1() { // from class: com.yandex.mobile.ads.impl.bs2
        @Override // com.yandex.mobile.ads.impl.qw1
        public final Object get() {
            return C22343qx.m140176a();
        }
    };

    /* JADX INFO: renamed from: i */
    private static final Random f157469i = new Random();

    /* JADX INFO: renamed from: a */
    private final cy1.C21441d f157470a;

    /* JADX INFO: renamed from: b */
    private final cy1.C21439b f157471b;

    /* JADX INFO: renamed from: c */
    private final HashMap<String, a> f157472c;

    /* JADX INFO: renamed from: d */
    private final qw1<String> f157473d;

    /* JADX INFO: renamed from: e */
    private dc1 f157474e;

    /* JADX INFO: renamed from: f */
    private cy1 f157475f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private String f157476g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qx$a */
    private final class a {

        /* JADX INFO: renamed from: a */
        private final String f157477a;

        /* JADX INFO: renamed from: b */
        private int f157478b;

        /* JADX INFO: renamed from: c */
        private long f157479c;

        /* JADX INFO: renamed from: d */
        private ds0.C21498b f157480d;

        /* JADX INFO: renamed from: e */
        private boolean f157481e;

        /* JADX INFO: renamed from: f */
        private boolean f157482f;

        public a(String str, int i3, @Nullable ds0.C21498b c21498b) {
            this.f157477a = str;
            this.f157478b = i3;
            this.f157479c = c21498b == null ? -1L : c21498b.f162000d;
            if (c21498b == null || !c21498b.m143605a()) {
                return;
            }
            this.f157480d = c21498b;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m140196a(InterfaceC22492tb.a aVar) {
            long j3 = this.f157479c;
            if (j3 == -1) {
                return false;
            }
            ds0.C21498b c21498b = aVar.f158716d;
            if (c21498b == null) {
                return this.f157478b != aVar.f158715c;
            }
            if (c21498b.f162000d > j3) {
                return true;
            }
            if (this.f157480d == null) {
                return false;
            }
            int iMo135128a = aVar.f158714b.mo135128a(c21498b.f161997a);
            int iMo135128a2 = aVar.f158714b.mo135128a(this.f157480d.f161997a);
            ds0.C21498b c21498b2 = aVar.f158716d;
            if (c21498b2.f162000d < this.f157480d.f162000d || iMo135128a < iMo135128a2) {
                return false;
            }
            if (iMo135128a > iMo135128a2) {
                return true;
            }
            if (!c21498b2.m143605a()) {
                int i3 = aVar.f158716d.f162001e;
                return i3 == -1 || i3 > this.f157480d.f161998b;
            }
            ds0.C21498b c21498b3 = aVar.f158716d;
            int i4 = c21498b3.f161998b;
            int i5 = c21498b3.f161999c;
            ds0.C21498b c21498b4 = this.f157480d;
            int i6 = c21498b4.f161998b;
            return i4 > i6 || (i4 == i6 && i5 > c21498b4.f161999c);
        }
    }

    public C22343qx() {
        this(f157468h);
    }

    public C22343qx(qw1<String> qw1Var) {
        this.f157473d = qw1Var;
        this.f157470a = new cy1.C21441d();
        this.f157471b = new cy1.C21439b();
        this.f157472c = new HashMap<>();
        this.f157475f = cy1.f151184b;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private a m140175a(int i3, @Nullable ds0.C21498b c21498b) {
        long j3;
        a aVar = null;
        long j4 = Long.MAX_VALUE;
        for (a aVar2 : this.f157472c.values()) {
            if (aVar2.f157479c == -1 && i3 == aVar2.f157478b && c21498b != null) {
                aVar2.f157479c = c21498b.f162000d;
            }
            if (c21498b != null) {
                ds0.C21498b c21498b2 = aVar2.f157480d;
                if (c21498b2 == null) {
                    if (!c21498b.m143605a() && c21498b.f162000d == aVar2.f157479c) {
                        j3 = aVar2.f157479c;
                        if (j3 != -1) {
                        }
                        aVar = aVar2;
                        j4 = j3;
                    }
                } else if (c21498b.f162000d == c21498b2.f162000d && c21498b.f161998b == c21498b2.f161998b && c21498b.f161999c == c21498b2.f161999c) {
                    j3 = aVar2.f157479c;
                    if (j3 != -1) {
                    }
                    aVar = aVar2;
                    j4 = j3;
                }
            } else if (i3 == aVar2.f157478b) {
                j3 = aVar2.f157479c;
                if (j3 != -1 || j3 < j4) {
                    aVar = aVar2;
                    j4 = j3;
                } else if (j3 == j4) {
                    int i4 = u12.f159069a;
                    if (aVar.f157480d != null && aVar2.f157480d != null) {
                        aVar = aVar2;
                    }
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = this.f157473d.get();
        a aVar3 = new a(str, i3, c21498b);
        this.f157472c.put(str, aVar3);
        return aVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static String m140176a() {
        byte[] bArr = new byte[12];
        f157469i.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    @RequiresNonNull
    /* JADX INFO: renamed from: b */
    private void m140177b(InterfaceC22492tb.a aVar) {
        ds0.C21498b c21498b;
        if (aVar.f158714b.m135140c()) {
            this.f157476g = null;
            return;
        }
        a aVar2 = this.f157472c.get(this.f157476g);
        this.f157476g = m140175a(aVar.f158715c, aVar.f158716d).f157477a;
        m140184c(aVar);
        ds0.C21498b c21498b2 = aVar.f158716d;
        if (c21498b2 == null || !c21498b2.m143605a()) {
            return;
        }
        if (aVar2 != null) {
            long j3 = aVar2.f157479c;
            ds0.C21498b c21498b3 = aVar.f158716d;
            if (j3 == c21498b3.f162000d && (c21498b = aVar2.f157480d) != null && c21498b.f161998b == c21498b3.f161998b && c21498b.f161999c == c21498b3.f161999c) {
                return;
            }
        }
        ds0.C21498b c21498b4 = aVar.f158716d;
        m140175a(aVar.f158715c, new ds0.C21498b(c21498b4.f161997a, c21498b4.f162000d));
        this.f157474e.getClass();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized String m140179a(cy1 cy1Var, ds0.C21498b c21498b) {
        return m140175a(cy1Var.mo135134a(c21498b.f161997a, this.f157471b).f151188d, c21498b).f157477a;
    }

    /* JADX INFO: renamed from: a */
    public final void m140180a(dc1 dc1Var) {
        this.f157474e = dc1Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m140181a(InterfaceC22492tb.a aVar) {
        dc1 dc1Var;
        this.f157476g = null;
        Iterator<a> it = this.f157472c.values().iterator();
        while (it.hasNext()) {
            a next = it.next();
            it.remove();
            if (next.f157481e && (dc1Var = this.f157474e) != null) {
                ((vr0) dc1Var).m142232b(aVar, next.f157477a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m140182a(InterfaceC22492tb.a aVar, int i3) {
        try {
            this.f157474e.getClass();
            boolean z2 = i3 == 0;
            Iterator<a> it = this.f157472c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.m140196a(aVar)) {
                    it.remove();
                    if (next.f157481e) {
                        boolean zEquals = next.f157477a.equals(this.f157476g);
                        if (z2 && zEquals) {
                            boolean unused = next.f157482f;
                        }
                        if (zEquals) {
                            this.f157476g = null;
                        }
                        ((vr0) this.f157474e).m142232b(aVar, next.f157477a);
                    }
                }
            }
            m140177b(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final synchronized String m140183b() {
        return this.f157476g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        if (r1.f162000d < r2) goto L20;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m140184c(InterfaceC22492tb.a aVar) {
        try {
            this.f157474e.getClass();
            if (aVar.f158714b.m135140c()) {
                return;
            }
            a aVar2 = this.f157472c.get(this.f157476g);
            ds0.C21498b c21498b = aVar.f158716d;
            if (c21498b != null && aVar2 != null) {
                long j3 = aVar2.f157479c;
                if (j3 == -1) {
                    if (aVar2.f157478b != aVar.f158715c) {
                        return;
                    }
                }
            }
            a aVarM140175a = m140175a(aVar.f158715c, c21498b);
            if (this.f157476g == null) {
                this.f157476g = aVarM140175a.f157477a;
            }
            ds0.C21498b c21498b2 = aVar.f158716d;
            if (c21498b2 != null && c21498b2.m143605a()) {
                ds0.C21498b c21498b3 = aVar.f158716d;
                Object obj = c21498b3.f161997a;
                a aVarM140175a2 = m140175a(aVar.f158715c, new ds0.C21498b(c21498b3.f161998b, c21498b3.f162000d, obj));
                if (!aVarM140175a2.f157481e) {
                    aVarM140175a2.f157481e = true;
                    aVar.f158714b.mo135134a(aVar.f158716d.f161997a, this.f157471b);
                    Math.max(0L, u12.m141309b(this.f157471b.f151190f) + u12.m141309b(this.f157471b.m135152b(aVar.f158716d.f161998b)));
                    this.f157474e.getClass();
                }
            }
            if (!aVarM140175a.f157481e) {
                aVarM140175a.f157481e = true;
                this.f157474e.getClass();
            }
            if (aVarM140175a.f157477a.equals(this.f157476g) && !aVarM140175a.f157482f) {
                aVarM140175a.f157482f = true;
                ((vr0) this.f157474e).m142228a(aVar, aVarM140175a.f157477a);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009a A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:4:0x0016, B:6:0x001c, B:8:0x002f, B:21:0x006a, B:31:0x0085, B:33:0x008e, B:35:0x009a, B:36:0x009d, B:24:0x0070, B:29:0x007f, B:27:0x0077, B:13:0x0039, B:14:0x0048, B:16:0x0050, B:18:0x005a, B:19:0x0066, B:37:0x00aa), top: B:42:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0016 A[SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public final synchronized void m140185d(InterfaceC22492tb.a aVar) {
        ds0.C21498b c21498b;
        try {
            this.f157474e.getClass();
            cy1 cy1Var = this.f157475f;
            this.f157475f = aVar.f158714b;
            Iterator<a> it = this.f157472c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                cy1 cy1Var2 = this.f157475f;
                int i3 = next.f157478b;
                if (i3 < cy1Var.mo135137b()) {
                    cy1Var.mo135135a(i3, C22343qx.this.f157470a, 0L);
                    int i4 = C22343qx.this.f157470a.f151215p;
                    while (true) {
                        if (i4 > C22343qx.this.f157470a.f151216q) {
                            i3 = -1;
                            break;
                        }
                        int iMo135128a = cy1Var2.mo135128a(cy1Var.mo135136a(i4));
                        if (iMo135128a != -1) {
                            i3 = cy1Var2.mo135133a(iMo135128a, C22343qx.this.f157471b, false).f151188d;
                            break;
                        }
                        i4++;
                    }
                } else if (i3 >= cy1Var2.mo135137b()) {
                    i3 = -1;
                    break;
                }
                next.f157478b = i3;
                if (i3 == -1 || ((c21498b = next.f157480d) != null && cy1Var2.mo135128a(c21498b.f161997a) == -1)) {
                    it.remove();
                    if (!next.f157481e) {
                        if (next.f157477a.equals(this.f157476g)) {
                            this.f157476g = null;
                        }
                        ((vr0) this.f157474e).m142232b(aVar, next.f157477a);
                    }
                } else if (next.m140196a(aVar)) {
                    it.remove();
                    if (!next.f157481e) {
                        if (next.f157477a.equals(this.f157476g)) {
                            this.f157476g = null;
                        }
                        ((vr0) this.f157474e).m142232b(aVar, next.f157477a);
                    }
                }
            }
            m140177b(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
