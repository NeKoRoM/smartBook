package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.internal.CounterConfiguration;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Nh */
/* JADX INFO: loaded from: classes10.dex */
public final class C23663Nh {

    /* JADX INFO: renamed from: a */
    public final C23793T4 f163619a;

    /* JADX INFO: renamed from: b */
    public final C23692Om f163620b;

    /* JADX INFO: renamed from: c */
    public final C23687Oh f163621c;

    /* JADX INFO: renamed from: d */
    public final C24118g0 f163622d;

    /* JADX INFO: renamed from: e */
    public InterfaceC23738Qk f163623e;

    /* JADX INFO: renamed from: f */
    public final C24270lj f163624f;

    public C23663Nh(C24118g0 c24118g0, C23692Om c23692Om, C23793T4 c23793t4, C24270lj c24270lj) {
        this(c24118g0, c23692Om, c23793t4, c24270lj, new C23687Oh(c24118g0, c24270lj));
    }

    public C23663Nh(C24118g0 c24118g0, C23692Om c23692Om, C23793T4 c23793t4, C24270lj c24270lj, C23687Oh c23687Oh) {
        this.f163622d = c24118g0;
        this.f163619a = c23793t4;
        this.f163620b = c23692Om;
        this.f163624f = c24270lj;
        this.f163621c = c23687Oh;
    }

    /* JADX INFO: renamed from: a */
    public static C23794T5 m144410a(C23794T5 c23794t5, C23925Yg c23925Yg) {
        if (AbstractC24442s9.f165690a.contains(Integer.valueOf(c23794t5.f163861d))) {
            c23794t5.f163860c = c23925Yg.m144790d();
        }
        return c23794t5;
    }

    /* JADX INFO: renamed from: a */
    public final void m144411a(C23710Pg c23710Pg) {
        C23925Yg c23925Yg = c23710Pg.f163721e;
        InterfaceC23738Qk interfaceC23738Qk = this.f163623e;
        if (interfaceC23738Qk != null) {
            c23925Yg.f164187b.setUuid(((C23714Pk) interfaceC23738Qk).m144479g());
        } else {
            c23925Yg.getClass();
        }
        this.f163621c.m144445a(c23710Pg);
    }

    /* JADX INFO: renamed from: a */
    public final void m144412a(C23714Pk c23714Pk) {
        this.f163623e = c23714Pk;
        this.f163619a.f164187b.setUuid(c23714Pk.m144479g());
    }

    /* JADX INFO: renamed from: a */
    public final void m144413a(C23794T5 c23794t5, C23925Yg c23925Yg, int i3, Map map) {
        String str;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        this.f163622d.m145156b();
        if (!AbstractC24168hn.m145267a(map)) {
            c23794t5.setValue(AbstractC23995bb.m144926b(map));
            m144410a(c23794t5, c23925Yg);
        }
        C23755Re c23755Re = new C23755Re(c23925Yg.f164186a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(c23925Yg.f164187b);
        synchronized (c23925Yg) {
            str = c23925Yg.f164216f;
        }
        m144411a(new C23710Pg(c23794t5, false, i3, null, new C23925Yg(c23755Re, counterConfiguration, str)));
    }

    /* JADX INFO: renamed from: a */
    public final void m144414a(String str) {
        C23755Re c23755Re = this.f163619a.f164186a;
        synchronized (c23755Re) {
            c23755Re.f163793a.put("PROCESS_CFG_DISTRIBUTION_REFERRER", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m144415a(HashMap map) {
        C23755Re c23755Re = this.f163619a.f164186a;
        synchronized (c23755Re) {
            c23755Re.f163793a.put("PROCESS_CFG_CLIDS", AbstractC23995bb.m144926b(map));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m144416a(List list) {
        C23755Re c23755Re = this.f163619a.f164186a;
        synchronized (c23755Re) {
            c23755Re.f163793a.put("PROCESS_CFG_CUSTOM_HOSTS", AbstractC24168hn.m145266a((Collection) list) ? null : new JSONArray((Collection) list).toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m144417b(String str) {
        C23755Re c23755Re = this.f163619a.f164186a;
        synchronized (c23755Re) {
            c23755Re.f163793a.put("PROCESS_CFG_INSTALL_REFERRER_SOURCE", str);
        }
    }
}
