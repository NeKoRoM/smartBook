package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.hl */
/* JADX INFO: loaded from: classes8.dex */
public final class C24166hl implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final C23731Qd f164981a = new C23731Qd();

    /* JADX INFO: renamed from: b */
    public final C24021ca f164982b = new C24021ca();

    /* JADX INFO: renamed from: c */
    public final C23571Jl f164983c = new C23571Jl();

    /* JADX INFO: renamed from: d */
    public final C24357p2 f164984d = new C24357p2();

    /* JADX INFO: renamed from: e */
    public final C24540w3 f164985e = new C24540w3();

    /* JADX INFO: renamed from: f */
    public final C24305n2 f164986f = new C24305n2();

    /* JADX INFO: renamed from: g */
    public final C24543w6 f164987g = new C24543w6();

    /* JADX INFO: renamed from: h */
    public final C23475Fl f164988h = new C23475Fl();

    /* JADX INFO: renamed from: i */
    public final C23801Tc f164989i = new C23801Tc();

    /* JADX INFO: renamed from: j */
    public final C24624z9 f164990j = new C24624z9();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24246kl toModel(@NonNull C24610yl c24610yl) {
        C24220jl c24220jl = new C24220jl(this.f164982b.toModel(c24610yl.f166021i));
        c24220jl.f165121a = c24610yl.f166013a;
        c24220jl.f165130j = c24610yl.f166022j;
        c24220jl.f165123c = c24610yl.f166016d;
        c24220jl.f165122b = Arrays.asList(c24610yl.f166015c);
        c24220jl.f165127g = Arrays.asList(c24610yl.f166019g);
        c24220jl.f165126f = Arrays.asList(c24610yl.f166018f);
        c24220jl.f165124d = c24610yl.f166017e;
        c24220jl.f165125e = c24610yl.f166030r;
        c24220jl.f165128h = Arrays.asList(c24610yl.f166027o);
        c24220jl.f165131k = c24610yl.f166023k;
        c24220jl.f165132l = c24610yl.f166024l;
        c24220jl.f165137q = c24610yl.f166025m;
        c24220jl.f165135o = c24610yl.f166014b;
        c24220jl.f165136p = c24610yl.f166029q;
        c24220jl.f165140t = c24610yl.f166031s;
        c24220jl.f165141u = c24610yl.f166032t;
        c24220jl.f165138r = c24610yl.f166026n;
        c24220jl.f165142v = c24610yl.f166033u;
        c24220jl.f165143w = new RetryPolicyConfig(c24610yl.f166035w, c24610yl.f166036x);
        c24220jl.f165129i = this.f164987g.toModel(c24610yl.f166020h);
        C24532vl c24532vl = c24610yl.f166034v;
        if (c24532vl != null) {
            this.f164981a.getClass();
            c24220jl.f165134n = new C23707Pd(c24532vl.f165882a, c24532vl.f165883b);
        }
        C24584xl c24584xl = c24610yl.f166028p;
        if (c24584xl != null) {
            this.f164983c.getClass();
            c24220jl.f165139s = new C23547Il(c24584xl.f165971a);
        }
        C24376pl c24376pl = c24610yl.f166038z;
        if (c24376pl != null) {
            this.f164984d.getClass();
            c24220jl.f165144x = new BillingConfig(c24376pl.f165537a, c24376pl.f165538b);
        }
        C24402ql c24402ql = c24610yl.f166037y;
        if (c24402ql != null) {
            this.f164985e.getClass();
            c24220jl.f165145y = new C24488u3(c24402ql.f165604a);
        }
        C24350ol c24350ol = c24610yl.f166009A;
        if (c24350ol != null) {
            c24220jl.f165146z = this.f164986f.toModel(c24350ol);
        }
        C24558wl c24558wl = c24610yl.f166010B;
        if (c24558wl != null) {
            this.f164988h.getClass();
            c24220jl.f165118A = new C23451El(c24558wl.f165920a);
        }
        c24220jl.f165119B = this.f164989i.toModel(c24610yl.f166011C);
        C24454sl c24454sl = c24610yl.f166012D;
        if (c24454sl != null) {
            this.f164990j.getClass();
            c24220jl.f165120C = new C24598y9(c24454sl.f165716a);
        }
        return new C24246kl(c24220jl);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24610yl fromModel(@NonNull C24246kl c24246kl) {
        C24610yl c24610yl = new C24610yl();
        c24610yl.f166031s = c24246kl.f165232u;
        c24610yl.f166032t = c24246kl.f165233v;
        String str = c24246kl.f165212a;
        if (str != null) {
            c24610yl.f166013a = str;
        }
        List list = c24246kl.f165217f;
        if (list != null) {
            c24610yl.f166018f = (String[]) list.toArray(new String[list.size()]);
        }
        List list2 = c24246kl.f165218g;
        if (list2 != null) {
            c24610yl.f166019g = (String[]) list2.toArray(new String[list2.size()]);
        }
        List list3 = c24246kl.f165213b;
        if (list3 != null) {
            c24610yl.f166015c = (String[]) list3.toArray(new String[list3.size()]);
        }
        List list4 = c24246kl.f165219h;
        if (list4 != null) {
            c24610yl.f166027o = (String[]) list4.toArray(new String[list4.size()]);
        }
        Map<String, ? extends List<String>> map = c24246kl.f165220i;
        if (map != null) {
            c24610yl.f166020h = this.f164987g.fromModel(map);
        }
        C23707Pd c23707Pd = c24246kl.f165230s;
        if (c23707Pd != null) {
            c24610yl.f166034v = this.f164981a.fromModel(c23707Pd);
        }
        String str2 = c24246kl.f165221j;
        if (str2 != null) {
            c24610yl.f166022j = str2;
        }
        String str3 = c24246kl.f165214c;
        if (str3 != null) {
            c24610yl.f166016d = str3;
        }
        String str4 = c24246kl.f165215d;
        if (str4 != null) {
            c24610yl.f166017e = str4;
        }
        String str5 = c24246kl.f165216e;
        if (str5 != null) {
            c24610yl.f166030r = str5;
        }
        c24610yl.f166021i = this.f164982b.fromModel(c24246kl.f165224m);
        String str6 = c24246kl.f165222k;
        if (str6 != null) {
            c24610yl.f166023k = str6;
        }
        String str7 = c24246kl.f165223l;
        if (str7 != null) {
            c24610yl.f166024l = str7;
        }
        c24610yl.f166025m = c24246kl.f165227p;
        c24610yl.f166014b = c24246kl.f165225n;
        c24610yl.f166029q = c24246kl.f165226o;
        RetryPolicyConfig retryPolicyConfig = c24246kl.f165231t;
        c24610yl.f166035w = retryPolicyConfig.maxIntervalSeconds;
        c24610yl.f166036x = retryPolicyConfig.exponentialMultiplier;
        String str8 = c24246kl.f165228q;
        if (str8 != null) {
            c24610yl.f166026n = str8;
        }
        C23547Il c23547Il = c24246kl.f165229r;
        if (c23547Il != null) {
            this.f164983c.getClass();
            C24584xl c24584xl = new C24584xl();
            c24584xl.f165971a = c23547Il.f163419a;
            c24610yl.f166028p = c24584xl;
        }
        c24610yl.f166033u = c24246kl.f165234w;
        BillingConfig billingConfig = c24246kl.f165235x;
        if (billingConfig != null) {
            c24610yl.f166038z = this.f164984d.fromModel(billingConfig);
        }
        C24488u3 c24488u3 = c24246kl.f165236y;
        if (c24488u3 != null) {
            this.f164985e.getClass();
            C24402ql c24402ql = new C24402ql();
            c24402ql.f165604a = c24488u3.f165810a;
            c24610yl.f166037y = c24402ql;
        }
        C24279m2 c24279m2 = c24246kl.f165237z;
        if (c24279m2 != null) {
            c24610yl.f166009A = this.f164986f.fromModel(c24279m2);
        }
        c24610yl.f166010B = this.f164988h.fromModel(c24246kl.f165209A);
        c24610yl.f166011C = this.f164989i.fromModel(c24246kl.f165210B);
        c24610yl.f166012D = this.f164990j.fromModel(c24246kl.f165211C);
        return c24610yl;
    }
}
