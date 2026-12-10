package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceProvider;
import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;
import io.appmetrica.analytics.locationapi.internal.LocationClient;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ka */
/* JADX INFO: loaded from: classes7.dex */
public final class C24235ka {

    /* JADX INFO: renamed from: C */
    public static volatile C24235ka f165164C;

    /* JADX INFO: renamed from: a */
    public final Context f165167a;

    /* JADX INFO: renamed from: b */
    public volatile C23395Cf f165168b;

    /* JADX INFO: renamed from: c */
    public volatile C23436E6 f165169c;

    /* JADX INFO: renamed from: e */
    public volatile C23935Z2 f165171e;

    /* JADX INFO: renamed from: f */
    public volatile C23423Di f165172f;

    /* JADX INFO: renamed from: g */
    public volatile C23764S f165173g;

    /* JADX INFO: renamed from: h */
    public volatile C23986b2 f165174h;

    /* JADX INFO: renamed from: i */
    public volatile PlatformIdentifiers f165175i;

    /* JADX INFO: renamed from: j */
    public volatile C23588Ke f165176j;

    /* JADX INFO: renamed from: k */
    public volatile C23721Q3 f165177k;

    /* JADX INFO: renamed from: l */
    public volatile C24395qe f165178l;

    /* JADX INFO: renamed from: m */
    public volatile C24560wn f165179m;

    /* JADX INFO: renamed from: n */
    public volatile C24503ui f165180n;

    /* JADX INFO: renamed from: o */
    public volatile C24626zb f165181o;

    /* JADX INFO: renamed from: p */
    public C23375Bk f165182p;

    /* JADX INFO: renamed from: r */
    public volatile C23349Aj f165184r;

    /* JADX INFO: renamed from: w */
    public volatile InterfaceC23416Db f165189w;

    /* JADX INFO: renamed from: x */
    public volatile C24247km f165190x;

    /* JADX INFO: renamed from: y */
    public volatile C24505uk f165191y;

    /* JADX INFO: renamed from: z */
    public volatile C23921Yc f165192z;

    /* JADX INFO: renamed from: q */
    public final C24209ja f165183q = new C24209ja();

    /* JADX INFO: renamed from: s */
    public final C23392Cc f165185s = new C23392Cc();

    /* JADX INFO: renamed from: t */
    public final C23442Ec f165186t = new C23442Ec();

    /* JADX INFO: renamed from: u */
    public final C24193il f165187u = new C24193il();

    /* JADX INFO: renamed from: v */
    public final C24374pj f165188v = new C24374pj();

    /* JADX INFO: renamed from: A */
    public final C24290md f165165A = new C24290md();

    /* JADX INFO: renamed from: B */
    public final UtilityServiceProvider f165166B = new UtilityServiceProvider();

    /* JADX INFO: renamed from: d */
    public final C24504uj f165170d = new C24504uj();

    public C24235ka(Context context) {
        this.f165167a = context;
    }

    /* JADX INFO: renamed from: a */
    public static void m145366a(Context context) {
        if (f165164C == null) {
            synchronized (C24235ka.class) {
                try {
                    if (f165164C == null) {
                        f165164C = new C24235ka(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static C24235ka m145367h() {
        return f165164C;
    }

    /* JADX INFO: renamed from: A */
    public final synchronized C24560wn m145368A() {
        try {
            if (this.f165179m == null) {
                this.f165179m = new C24560wn(this.f165167a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f165179m;
    }

    /* JADX INFO: renamed from: B */
    public final void m145369B() {
        if (this.f165176j == null) {
            synchronized (this) {
                try {
                    if (this.f165176j == null) {
                        AbstractC23786Sl abstractC23786SlM144537a = C23762Rl.m144537a(C24499ue.class);
                        Context context = this.f165167a;
                        ProtobufStateStorage<Object> protobufStateStorageMo144352a = abstractC23786SlM144537a.mo144352a(context, abstractC23786SlM144537a.mo144353c(context));
                        C24499ue c24499ue = (C24499ue) protobufStateStorageMo144352a.read();
                        this.f165176j = new C23588Ke(this.f165167a, protobufStateStorageMo144352a, new C23369Be(), new C24447se(c24499ue), new C23564Je(), new C23344Ae(this.f165167a), new C23468Fe(m145367h().m145391w()), new C24525ve(), c24499ue, "[PreloadInfoStorage]");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final WaitForActivationDelayBarrier m145370a() {
        return this.f165166B.getActivationBarrier();
    }

    /* JADX INFO: renamed from: b */
    public final C23986b2 m145371b() {
        C23986b2 c23986b2 = this.f165174h;
        if (c23986b2 == null) {
            synchronized (this) {
                try {
                    c23986b2 = this.f165174h;
                    if (c23986b2 == null) {
                        c23986b2 = new C23986b2(this.f165167a, AbstractC24013c2.m144961a());
                        this.f165174h = c23986b2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c23986b2;
    }

    /* JADX INFO: renamed from: c */
    public final C24147h2 m145372c() {
        return m145377i().f166061b;
    }

    /* JADX INFO: renamed from: d */
    public final C23721Q3 m145373d() {
        if (this.f165177k == null) {
            synchronized (this) {
                try {
                    if (this.f165177k == null) {
                        AbstractC23786Sl abstractC23786SlM144537a = C23762Rl.m144537a(C23553J3.class);
                        Context context = this.f165167a;
                        ProtobufStateStorage<Object> protobufStateStorageMo144352a = abstractC23786SlM144537a.mo144352a(context, abstractC23786SlM144537a.mo144353c(context));
                        this.f165177k = new C23721Q3(this.f165167a, protobufStateStorageMo144352a, new C23744R3(), new C23433E3(), new C23816U3(), new C24217ji(this.f165167a), new C23768S3(m145391w()), new C23457F3(), (C23553J3) protobufStateStorageMo144352a.read(), "[ClidsInfoStorage]");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f165177k;
    }

    /* JADX INFO: renamed from: e */
    public final Context m145374e() {
        return this.f165167a;
    }

    /* JADX INFO: renamed from: f */
    public final C23436E6 m145375f() {
        if (this.f165169c == null) {
            synchronized (this) {
                try {
                    if (this.f165169c == null) {
                        this.f165169c = new C23436E6(new C23411D6(m145391w()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f165169c;
    }

    /* JADX INFO: renamed from: g */
    public final PermissionExtractor m145376g() {
        C24505uk c24505uk = this.f165191y;
        if (c24505uk != null) {
            return c24505uk;
        }
        synchronized (this) {
            try {
                C24505uk c24505uk2 = this.f165191y;
                if (c24505uk2 != null) {
                    return c24505uk2;
                }
                C24505uk c24505uk3 = new C24505uk(m145381m().f162964c.getAskForPermissionStrategy());
                this.f165191y = c24505uk3;
                return c24505uk3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final C24626zb m145377i() {
        C24626zb c24626zb = this.f165181o;
        if (c24626zb == null) {
            synchronized (this) {
                try {
                    c24626zb = this.f165181o;
                    if (c24626zb == null) {
                        c24626zb = new C24626zb(new C23863W2(this.f165167a, this.f165170d.m145893a()), new C24147h2());
                        this.f165181o = c24626zb;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c24626zb;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC23416Db m145378j() {
        InterfaceC23416Db c23465Fb = this.f165189w;
        if (c23465Fb == null) {
            synchronized (this) {
                try {
                    c23465Fb = this.f165189w;
                    if (c23465Fb == null) {
                        Context context = this.f165167a;
                        LocationClient locationClient = (LocationClient) ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor("io.appmetrica.analytics.location.internal.LocationClientImpl", LocationClient.class);
                        c23465Fb = locationClient == null ? new C23465Fb() : new C23441Eb(context, new C23585Kb(), locationClient);
                        this.f165189w = c23465Fb;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c23465Fb;
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC23416Db m145379k() {
        return m145378j();
    }

    /* JADX INFO: renamed from: l */
    public final C23442Ec m145380l() {
        return this.f165186t;
    }

    /* JADX INFO: renamed from: m */
    public final C23349Aj m145381m() {
        C23349Aj c23349Aj = this.f165184r;
        if (c23349Aj == null) {
            synchronized (this) {
                try {
                    c23349Aj = this.f165184r;
                    if (c23349Aj == null) {
                        c23349Aj = new C23349Aj();
                        this.f165184r = c23349Aj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c23349Aj;
    }

    /* JADX INFO: renamed from: n */
    public final C23921Yc m145382n() {
        C23921Yc c23921Yc = this.f165192z;
        if (c23921Yc == null) {
            synchronized (this) {
                try {
                    c23921Yc = this.f165192z;
                    if (c23921Yc == null) {
                        c23921Yc = new C23921Yc(this.f165167a, new C24222jn());
                        this.f165192z = c23921Yc;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c23921Yc;
    }

    /* JADX INFO: renamed from: o */
    public final C24290md m145383o() {
        return this.f165165A;
    }

    /* JADX INFO: renamed from: p */
    public final PlatformIdentifiers m145384p() {
        PlatformIdentifiers platformIdentifiers = this.f165175i;
        if (platformIdentifiers == null) {
            synchronized (this) {
                try {
                    platformIdentifiers = this.f165175i;
                    if (platformIdentifiers == null) {
                        platformIdentifiers = new PlatformIdentifiers(m145390v(), m145371b());
                        this.f165175i = platformIdentifiers;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return platformIdentifiers;
    }

    /* JADX INFO: renamed from: q */
    public final C23588Ke m145385q() {
        m145369B();
        return this.f165176j;
    }

    /* JADX INFO: renamed from: r */
    public final C23395Cf m145386r() {
        if (this.f165168b == null) {
            synchronized (this) {
                try {
                    if (this.f165168b == null) {
                        this.f165168b = new C23395Cf(this.f165167a, f165164C.m145368A().f165923c);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f165168b;
    }

    /* JADX INFO: renamed from: s */
    public final C24503ui m145387s() {
        C24503ui c24503ui = this.f165180n;
        if (c24503ui == null) {
            synchronized (this) {
                try {
                    c24503ui = this.f165180n;
                    if (c24503ui == null) {
                        c24503ui = new C24503ui(this.f165167a);
                        this.f165180n = c24503ui;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c24503ui;
    }

    /* JADX INFO: renamed from: t */
    public final synchronized C23423Di m145388t() {
        return this.f165172f;
    }

    /* JADX INFO: renamed from: u */
    public final C24504uj m145389u() {
        return this.f165170d;
    }

    /* JADX INFO: renamed from: v */
    public final C23764S m145390v() {
        C23764S c23764s = this.f165173g;
        if (c23764s == null) {
            synchronized (this) {
                try {
                    c23764s = this.f165173g;
                    if (c23764s == null) {
                        c23764s = new C23764S(new C23693P(), new C23621M(), new C23597L(), this.f165170d.m145893a(), "ServiceInternal");
                        this.f165187u.m145332a(c23764s);
                        this.f165173g = c23764s;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c23764s;
    }

    /* JADX INFO: renamed from: w */
    public final C24395qe m145391w() {
        if (this.f165178l == null) {
            synchronized (this) {
                try {
                    if (this.f165178l == null) {
                        this.f165178l = new C24395qe(C23939Z6.m144815a(this.f165167a).m144820c());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f165178l;
    }

    /* JADX INFO: renamed from: x */
    public final synchronized InterfaceC23767S2 m145392x() {
        try {
            if (this.f165182p == null) {
                C23375Bk c23375Bk = new C23375Bk(this.f165167a);
                this.f165182p = c23375Bk;
                this.f165187u.m145332a(c23375Bk);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f165182p;
    }

    /* JADX INFO: renamed from: y */
    public final C24193il m145393y() {
        return this.f165187u;
    }

    /* JADX INFO: renamed from: z */
    public final C24247km m145394z() {
        C24247km c24247km = this.f165190x;
        if (c24247km == null) {
            synchronized (this) {
                try {
                    c24247km = this.f165190x;
                    if (c24247km == null) {
                        c24247km = new C24247km(this.f165167a);
                        this.f165190x = c24247km;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c24247km;
    }
}
