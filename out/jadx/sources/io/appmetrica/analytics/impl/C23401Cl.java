package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.executors.SynchronizedBlockingExecutor;
import io.appmetrica.analytics.networktasks.internal.AllHostsExponentialBackoffPolicy;
import io.appmetrica.analytics.networktasks.internal.DefaultResponseValidityChecker;
import io.appmetrica.analytics.networktasks.internal.FinalConfigProvider;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Cl */
/* JADX INFO: loaded from: classes4.dex */
public final class C23401Cl {

    /* JADX INFO: renamed from: a */
    public final C23426Dl f163069a;

    /* JADX INFO: renamed from: b */
    public volatile NetworkTask f163070b;

    public C23401Cl(@NotNull C23426Dl c23426Dl) {
        this.f163069a = c23426Dl;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C23937Z4 m144038a() {
        return this.f163069a.f163130f;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c  */
    @VisibleForTesting
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C24139gl m144039a(@NotNull C24085el c24085el, @NotNull C24032cl c24032cl, long j3) {
        String str;
        String strM144225a = AbstractC23523Hl.m144225a(c24032cl.f164550h);
        Map map = c24032cl.f164551i.f163364a;
        String str2 = c24085el.f164736j;
        String str3 = m144049e().f164907k;
        if (!AbstractC23523Hl.m144227a(AbstractC23523Hl.m144226a(str2))) {
            str2 = AbstractC23523Hl.m144227a(AbstractC23523Hl.m144226a(str3)) ? str3 : null;
        }
        String str4 = m144049e().f164897a;
        if (str4 == null) {
            str = c24085el.f164734h;
        } else {
            str = StringsKt.m158041n0(str4) ? null : str4;
            if (str == null) {
                str = c24085el.f164734h;
            }
        }
        C24220jl c24220jl = new C24220jl(c24085el.f164728b);
        String str5 = c24085el.f164735i;
        c24220jl.f165135o = this.f163069a.f163133i.currentTimeSeconds();
        c24220jl.f165121a = m144049e().f164900d;
        c24220jl.f165123c = c24085el.f164730d;
        c24220jl.f165126f = c24085el.f164729c;
        c24220jl.f165127g = c24032cl.f164547e;
        c24220jl.f165122b = c24085el.f164731e;
        c24220jl.f165124d = c24085el.f164732f;
        c24220jl.f165125e = c24085el.f164733g;
        c24220jl.f165128h = c24085el.f164740n;
        c24220jl.f165129i = c24085el.f164741o;
        c24220jl.f165130j = str2;
        c24220jl.f165131k = strM144225a;
        this.f163069a.f163135k.getClass();
        HashMap mapM144226a = AbstractC23523Hl.m144226a(str2);
        c24220jl.f165137q = AbstractC24168hn.m145267a(map) ? AbstractC24168hn.m145267a((Map) mapM144226a) : mapM144226a.equals(map);
        c24220jl.f165132l = AbstractC23523Hl.m144225a(map);
        c24220jl.f165138r = c24085el.f164739m;
        c24220jl.f165134n = c24085el.f164737k;
        c24220jl.f165139s = c24085el.f164742p;
        c24220jl.f165136p = true;
        c24220jl.f165140t = j3;
        C24032cl c24032clM144048d = m144048d();
        if (c24032clM144048d.f164556n == 0) {
            c24032clM144048d.f164556n = j3;
        }
        c24220jl.f165141u = c24032clM144048d.f164556n;
        c24220jl.f165142v = false;
        c24220jl.f165143w = c24085el.f164743q;
        c24220jl.f165145y = c24085el.f164745s;
        c24220jl.f165144x = c24085el.f164744r;
        c24220jl.f165146z = c24085el.f164746t;
        c24220jl.f165118A = c24085el.f164747u;
        c24220jl.f165119B = c24085el.f164748v;
        c24220jl.f165120C = c24085el.f164749w;
        return new C24139gl(str, str5, new C24246kl(c24220jl));
    }

    /* JADX INFO: renamed from: a */
    public final void m144040a(@NotNull EnumC23594Kk enumC23594Kk) {
        synchronized (this) {
            this.f163070b = null;
        }
        C23426Dl c23426Dl = this.f163069a;
        c23426Dl.f163128d.m144204a(c23426Dl.f163130f.f164241a, enumC23594Kk, m144049e());
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m144041a(@NotNull C23978al c23978al) {
        try {
            this.f163069a.f163136l.mo144288a(c23978al);
            C24032cl c24032clM144048d = m144048d();
            if (c24032clM144048d.f164553k) {
                List list = c24032clM144048d.f164552j;
                if (list == null || list.isEmpty()) {
                    List list2 = c24032clM144048d.f164547e;
                    if (list2 != null && (!list2.isEmpty())) {
                        C24139gl c24139glM144049e = m144049e();
                        C24246kl c24246kl = c24139glM144049e.f164899c;
                        C24220jl c24220jlM145413a = c24246kl.m145413a(c24246kl.f165224m);
                        String str = c24139glM144049e.f164897a;
                        String str2 = c24139glM144049e.f164898b;
                        c24220jlM145413a.f165127g = null;
                        C24139gl c24139gl = new C24139gl(str, str2, new C24246kl(c24220jlM145413a));
                        m144046b(c24139gl);
                        m144043a(c24139gl);
                    }
                } else if (!AbstractC24168hn.m145265a(list, c24032clM144048d.f164547e)) {
                    C24139gl c24139glM144049e2 = m144049e();
                    C24246kl c24246kl2 = c24139glM144049e2.f164899c;
                    C24220jl c24220jlM145413a2 = c24246kl2.m145413a(c24246kl2.f165224m);
                    String str3 = c24139glM144049e2.f164897a;
                    String str4 = c24139glM144049e2.f164898b;
                    c24220jlM145413a2.f165127g = list;
                    C24139gl c24139gl2 = new C24139gl(str3, str4, new C24246kl(c24220jlM145413a2));
                    m144046b(c24139gl2);
                    m144043a(c24139gl2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX INFO: renamed from: a */
    public final void m144042a(@NotNull C24085el c24085el, @NotNull C24032cl c24032cl, @Nullable Map<String, ? extends List<String>> map) {
        Long lValueOf;
        C24139gl c24139glM144039a;
        synchronized (this) {
            if (AbstractC24168hn.m145267a((Map) map)) {
                lValueOf = null;
            } else {
                List list = (List) CollectionUtils.getFromMapIgnoreCase(map, "Date");
                if (AbstractC24168hn.m145266a((Collection) list)) {
                    lValueOf = null;
                } else {
                    try {
                        lValueOf = Long.valueOf(new SimpleDateFormat("E, d MMM yyyy HH:mm:ss z", Locale.US).parse((String) list.get(0)).getTime());
                    } catch (Throwable unused) {
                        lValueOf = null;
                    }
                }
            }
            long jLongValue = lValueOf != null ? lValueOf.longValue() : 0L;
            AbstractC24218jj.f165113a.m145407a(jLongValue, c24085el.f164738l);
            c24139glM144039a = m144039a(c24085el, c24032cl, jLongValue);
            m144052h();
            m144046b(c24139glM144039a);
            Unit unit = Unit.f175455a;
        }
        m144043a(c24139glM144039a);
    }

    /* JADX INFO: renamed from: a */
    public final void m144043a(C24139gl c24139gl) {
        ArrayList arrayList;
        C23426Dl c23426Dl = this.f163069a;
        C23498Gk c23498Gk = c23426Dl.f163128d;
        String str = c23426Dl.f163126b;
        synchronized (c23498Gk.f163297a.f163416b) {
            try {
                C23546Ik c23546Ik = c23498Gk.f163297a;
                c23546Ik.f163417c = c24139gl;
                Collection collection = (Collection) c23546Ik.f163415a.f165318a.get(str);
                arrayList = collection == null ? new ArrayList() : new ArrayList(collection);
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC23761Rk) it.next()).mo144324a(c24139gl);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m144044a(@Nullable List<String> list, @NotNull Map<String, String> map) {
        return !AbstractC24059dl.m145043a(m144049e(), list, map, new C23376Bl(this));
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Context m144045b() {
        return this.f163069a.f163125a;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m144046b(C24139gl c24139gl) {
        this.f163069a.f163136l.m145870a(c24139gl);
        C24112fl c24112fl = this.f163069a.f163131g;
        c24112fl.f164812b.m145814a(c24139gl.f164897a);
        c24112fl.f164812b.m145816b(c24139gl.f164898b);
        c24112fl.f164811a.save(c24139gl.f164899c);
        this.f163069a.f163129e.mo143955a(c24139gl);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final synchronized NetworkTask m144047c() {
        NetworkTask networkTask;
        try {
            if (m144051g()) {
                if (this.f163070b == null) {
                    C24032cl c24032clM144048d = m144048d();
                    C24394qd c24394qd = C24394qd.f165578a;
                    C23929Yk c23929Yk = new C23929Yk(new C23368Bd(), C24235ka.f165164C.m145381m());
                    FinalConfigProvider finalConfigProvider = new FinalConfigProvider(c24032clM144048d);
                    this.f163070b = new NetworkTask(new SynchronizedBlockingExecutor(), new C24494u9(this.f163069a.f163125a), new AllHostsExponentialBackoffPolicy(C24394qd.f165578a.m145712a(EnumC24342od.STARTUP)), new C23351Al(this, new C23785Sk(), new FullUrlFormer(c23929Yk, finalConfigProvider), new RequestDataHolder(), new ResponseDataHolder(new DefaultResponseValidityChecker()), finalConfigProvider), CollectionsKt.m151042n(), C24394qd.f165580c);
                }
                networkTask = this.f163070b;
            } else {
                networkTask = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return networkTask;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final C24032cl m144048d() {
        return (C24032cl) this.f163069a.f163136l.m145868a();
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final C24139gl m144049e() {
        C24139gl c24139gl;
        C23570Jk c23570Jk = this.f163069a.f163136l;
        synchronized (c23570Jk) {
            c24139gl = c23570Jk.f165813c.f163699a;
        }
        return c24139gl;
    }

    /* JADX INFO: renamed from: f */
    public final void m144050f() {
        C24139gl c24139gl;
        C23570Jk c23570Jk = this.f163069a.f163136l;
        synchronized (c23570Jk) {
            c24139gl = c23570Jk.f165813c.f163699a;
        }
        C24246kl c24246kl = c24139gl.f164899c;
        C24220jl c24220jlM145413a = c24246kl.m145413a(c24246kl.f165224m);
        String strM144297a = c24139gl.f164897a;
        String str = c24139gl.f164898b;
        C24274ln c24274ln = this.f163069a.f163138n;
        String str2 = c24139gl.f164900d;
        c24274ln.getClass();
        if (!C24274ln.m145448a(str2)) {
            c24220jlM145413a.f165121a = this.f163069a.f163137m.m144785a().f166092id;
        }
        String str3 = c24139gl.f164897a;
        if (str3 == null || str3.length() == 0) {
            strM144297a = this.f163069a.f163132h.m144297a();
            str = "";
        }
        List<String> list = this.f163069a.f163127c.f164368e;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        c24220jlM145413a.f165127g = list;
        C24139gl c24139gl2 = new C24139gl(strM144297a, str, new C24246kl(c24220jlM145413a));
        m144046b(c24139gl2);
        m144043a(c24139gl2);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c A[PHI: r2
      0x005c: PHI (r2v4 boolean) = (r2v3 boolean), (r2v7 boolean), (r2v7 boolean) binds: [B:13:0x0025, B:22:0x0057, B:23:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: g */
    public final synchronized boolean m144051g() {
        boolean z2;
        boolean z3;
        synchronized (this) {
            try {
                C24139gl c24139glM144049e = m144049e();
                Set set = AbstractC24059dl.f164606a;
                boolean z4 = false;
                if (!c24139glM144049e.f164919w) {
                    z2 = AbstractC24059dl.f164607b.currentTimeSeconds() > c24139glM144049e.f164911o + ((long) c24139glM144049e.f164894A.f163208a);
                }
                if (!z2) {
                    if (AbstractC24059dl.m145044a(c24139glM144049e.f164900d) && AbstractC24059dl.m145044a(c24139glM144049e.f164897a) && AbstractC24059dl.m145044a(c24139glM144049e.f164898b)) {
                        z4 = true;
                    }
                    z2 = !z4;
                    C23792T3 c23792t3 = this.f163069a.f163135k;
                    Map map = m144048d().f164550h;
                    C23721Q3 c23721q3 = this.f163069a.f163134j;
                    c23792t3.getClass();
                    z3 = (!z4 || C23792T3.m144581a(map, c24139glM144049e, c23721q3)) ? z2 : true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z3;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m144052h() {
        this.f163070b = null;
    }
}
