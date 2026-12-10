package io.appmetrica.analytics.impl;

import android.content.Context;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.p386db.DatabaseScript;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.modulesapi.internal.common.TableDescription;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServicesDatabase;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Z6 */
/* JADX INFO: loaded from: classes13.dex */
public final class C23939Z6 {

    /* JADX INFO: renamed from: t */
    public static volatile C23939Z6 f164258t;

    /* JADX INFO: renamed from: e */
    public final Context f164263e;

    /* JADX INFO: renamed from: f */
    public C23915Y6 f164264f;

    /* JADX INFO: renamed from: g */
    public C23915Y6 f164265g;

    /* JADX INFO: renamed from: h */
    public C24202j3 f164266h;

    /* JADX INFO: renamed from: i */
    public C24228k3 f164267i;

    /* JADX INFO: renamed from: j */
    public C24202j3 f164268j;

    /* JADX INFO: renamed from: k */
    public C24228k3 f164269k;

    /* JADX INFO: renamed from: l */
    public C24288mb f164270l;

    /* JADX INFO: renamed from: m */
    public C24314nb f164271m;

    /* JADX INFO: renamed from: n */
    public C24351om f164272n;

    /* JADX INFO: renamed from: o */
    public C24377pm f164273o;

    /* JADX INFO: renamed from: p */
    public C24288mb f164274p;

    /* JADX INFO: renamed from: q */
    public C24314nb f164275q;

    /* JADX INFO: renamed from: r */
    public C23752Rb f164276r;

    /* JADX INFO: renamed from: a */
    public final HashMap f164259a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f164260b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f164261c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final C23628M6 f164262d = AbstractC23385C5.m144014a();

    /* JADX INFO: renamed from: s */
    public final C23991b7 f164277s = new C23991b7();

    public C23939Z6(Context context) {
        this.f164263e = context;
    }

    /* JADX INFO: renamed from: a */
    public static C23939Z6 m144815a(Context context) {
        if (f164258t == null) {
            synchronized (C23939Z6.class) {
                try {
                    if (f164258t == null) {
                        f164258t = new C23939Z6(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164258t;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized IBinaryDataHelper m144816a(C23937Z4 c23937z4) {
        IBinaryDataHelper c24202j3;
        String str = new C23841V4(c23937z4).f163939a;
        c24202j3 = (IBinaryDataHelper) this.f164261c.get(str);
        if (c24202j3 == null) {
            c24202j3 = new C24202j3(new C24427rk(m144821c(c23937z4)));
            this.f164261c.put(str, c24202j3);
        }
        return c24202j3;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC23440Ea m144817a() {
        try {
            if (this.f164275q == null) {
                this.f164275q = new C24314nb(m144824f());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f164275q;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized InterfaceC23440Ea m144818b() {
        return m144824f();
    }

    /* JADX INFO: renamed from: b */
    public final synchronized InterfaceC23440Ea m144819b(C23937Z4 c23937z4) {
        InterfaceC23440Ea c24288mb;
        String str = new C23841V4(c23937z4).f163939a;
        c24288mb = (InterfaceC23440Ea) this.f164260b.get(str);
        if (c24288mb == null) {
            c24288mb = new C24288mb(new C24427rk(m144821c(c23937z4)));
            this.f164260b.put(str, c24288mb);
        }
        return c24288mb;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized InterfaceC23440Ea m144820c() {
        try {
            if (this.f164271m == null) {
                if (this.f164270l == null) {
                    this.f164270l = new C24288mb(new C24427rk(m144826h()));
                }
                this.f164271m = new C24314nb(this.f164270l);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f164271m;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized C23915Y6 m144821c(C23937Z4 c23937z4) {
        C23915Y6 c23915y6;
        try {
            C23841V4 c23841v4 = new C23841V4(c23937z4);
            c23915y6 = (C23915Y6) this.f164259a.get(c23841v4.f163939a);
            if (c23915y6 == null) {
                Context context = this.f164263e;
                C23991b7 c23991b7 = this.f164277s;
                String strM144857a = new C23964a7(c23991b7.f164410a, c23991b7.f164411b, false).m144857a(context, c23841v4);
                C23628M6 c23628m6 = this.f164262d;
                c23628m6.getClass();
                String str = c23937z4.f164242b;
                if (str == null) {
                    str = C14170v8.h.f104162Z;
                }
                String str2 = String.format("component-%s", str);
                C24113fm c24113fm = c23628m6.f163563c;
                C23867W6 c23867w6 = c23628m6.f163561a;
                C23676O6 c23676o6 = c23867w6.f164021a;
                C23700P6 c23700p6 = c23867w6.f164022b;
                C24287ma c24287ma = new C24287ma(false);
                c24287ma.m145459a(Integer.valueOf(InterfaceC13347c3.d.b.INSTANCE_DESTROYED), new C23913Y4());
                C24167hm c24167hm = new C24167hm(str2, c23628m6.f163562b.f165861a);
                c24113fm.getClass();
                c23915y6 = new C23915Y6(context, strM144857a, new C24140gm(c23676o6, c23700p6, c24287ma, c24167hm), PublicLogger.getAnonymousInstance());
                this.f164259a.put(c23841v4.f163939a, c23915y6);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c23915y6;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized InterfaceC23440Ea m144822d() {
        try {
            if (this.f164270l == null) {
                this.f164270l = new C24288mb(new C24427rk(m144826h()));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f164270l;
    }

    /* JADX INFO: renamed from: e */
    public final IBinaryDataHelper m144823e() {
        if (this.f164268j == null) {
            if (this.f164265g == null) {
                Context context = this.f164263e;
                C23991b7 c23991b7 = this.f164277s;
                String strM144857a = new C23964a7(c23991b7.f164410a, c23991b7.f164411b, false).m144857a(context, new C24539w2());
                C23628M6 c23628m6 = this.f164262d;
                c23628m6.getClass();
                HashMap map = new HashMap();
                map.put("binary_data", AbstractC24568x5.f165941a);
                C24113fm c24113fm = c23628m6.f163563c;
                C23867W6 c23867w6 = c23628m6.f163561a;
                C23724Q6 c23724q6 = c23867w6.f164027g;
                C23747R6 c23747r6 = c23867w6.f164028h;
                C24287ma c24287ma = new C24287ma(false);
                C24167hm c24167hm = new C24167hm("auto_inapp", map);
                c24113fm.getClass();
                this.f164265g = new C23915Y6(context, strM144857a, new C24140gm(c23724q6, c23747r6, c24287ma, c24167hm), PublicLogger.getAnonymousInstance());
            }
            this.f164268j = new C24202j3(new C24427rk(this.f164265g));
        }
        return this.f164268j;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC23440Ea m144824f() {
        C23752Rb c23752Rb;
        if (this.f164274p == null) {
            synchronized (this) {
                try {
                    if (this.f164276r == null) {
                        C23991b7 c23991b7 = this.f164277s;
                        String strM144857a = new C23964a7(c23991b7.f164410a, c23991b7.f164411b, true).m144857a(this.f164263e, new C24015c4());
                        Context context = this.f164263e;
                        C23628M6 c23628m6 = this.f164262d;
                        c23628m6.getClass();
                        HashMap map = new HashMap();
                        map.put("preferences", InterfaceC24620z5.f166056a);
                        C24113fm c24113fm = c23628m6.f163563c;
                        C23867W6 c23867w6 = c23628m6.f163561a;
                        C23771S6 c23771s6 = c23867w6.f164023c;
                        C23795T6 c23795t6 = c23867w6.f164024d;
                        C24287ma c24287ma = new C24287ma(false);
                        c24287ma.m145459a(Integer.valueOf(InterfaceC13347c3.d.b.INSTANCE_DESTROYED), new C24042d4());
                        C24167hm c24167hm = new C24167hm("service database", map);
                        c24113fm.getClass();
                        this.f164276r = new C23752Rb(context, strM144857a, new C23846V9(strM144857a), new C24140gm(c23771s6, c23795t6, c24287ma, c24167hm));
                    }
                    c23752Rb = this.f164276r;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f164274p = new C24288mb(c23752Rb);
        }
        return this.f164274p;
    }

    /* JADX INFO: renamed from: g */
    public final IBinaryDataHelper m144825g() {
        if (this.f164266h == null) {
            this.f164266h = new C24202j3(new C24427rk(m144826h()));
        }
        return this.f164266h;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized C23915Y6 m144826h() {
        try {
            if (this.f164264f == null) {
                Context context = this.f164263e;
                C23991b7 c23991b7 = this.f164277s;
                String strM144857a = new C23964a7(c23991b7.f164410a, c23991b7.f164411b, true).m144857a(context, new C24400qj());
                C23628M6 c23628m6 = this.f164262d;
                c23628m6.getClass();
                HashMap map = new HashMap();
                map.put("preferences", InterfaceC24620z5.f166056a);
                map.put("binary_data", AbstractC24568x5.f165941a);
                map.put("temp_cache", AbstractC24429rm.f165658a);
                Iterator<ModuleServicesDatabase> it = C24235ka.f165164C.m145381m().mo143939a().iterator();
                while (it.hasNext()) {
                    for (TableDescription tableDescription : it.next().getTables()) {
                        map.put(tableDescription.getTableName(), tableDescription.getColumnNames());
                    }
                }
                C24113fm c24113fm = c23628m6.f163563c;
                C23867W6 c23867w6 = c23628m6.f163561a;
                C23819U6 c23819u6 = c23867w6.f164025e;
                C23843V6 c23843v6 = c23867w6.f164026f;
                C24287ma c24287ma = new C24287ma(false);
                c24287ma.m145459a(Integer.valueOf(IronSourceConstants.FIRST_INSTANCE_RESULT), new C24426rj());
                Iterator<ModuleServicesDatabase> it2 = C24235ka.f165164C.m145381m().mo143939a().iterator();
                while (it2.hasNext()) {
                    Iterator<TableDescription> it3 = it2.next().getTables().iterator();
                    while (it3.hasNext()) {
                        for (Map.Entry<Integer, DatabaseScript> entry : it3.next().getDatabaseProviderUpgradeScript().entrySet()) {
                            c24287ma.m145459a(entry.getKey(), entry.getValue());
                        }
                    }
                }
                C24167hm c24167hm = new C24167hm("service database", map);
                c24113fm.getClass();
                this.f164264f = new C23915Y6(context, strM144857a, new C24140gm(c23819u6, c23843v6, c24287ma, c24167hm), PublicLogger.getAnonymousInstance());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f164264f;
    }
}
