package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.gl */
/* JADX INFO: loaded from: classes8.dex */
public final class C24139gl {

    /* JADX INFO: renamed from: A */
    public final C23451El f164894A;

    /* JADX INFO: renamed from: B */
    public final Map f164895B;

    /* JADX INFO: renamed from: C */
    public final C24598y9 f164896C;

    /* JADX INFO: renamed from: a */
    public final String f164897a;

    /* JADX INFO: renamed from: b */
    public final String f164898b;

    /* JADX INFO: renamed from: c */
    public final C24246kl f164899c;

    /* JADX INFO: renamed from: d */
    public final String f164900d;

    /* JADX INFO: renamed from: e */
    public final List f164901e;

    /* JADX INFO: renamed from: f */
    public final List f164902f;

    /* JADX INFO: renamed from: g */
    public final List f164903g;

    /* JADX INFO: renamed from: h */
    public final Map f164904h;

    /* JADX INFO: renamed from: i */
    public final String f164905i;

    /* JADX INFO: renamed from: j */
    public final String f164906j;

    /* JADX INFO: renamed from: k */
    public final String f164907k;

    /* JADX INFO: renamed from: l */
    public final String f164908l;

    /* JADX INFO: renamed from: m */
    public final String f164909m;

    /* JADX INFO: renamed from: n */
    public final C24619z4 f164910n;

    /* JADX INFO: renamed from: o */
    public final long f164911o;

    /* JADX INFO: renamed from: p */
    public final boolean f164912p;

    /* JADX INFO: renamed from: q */
    public final boolean f164913q;

    /* JADX INFO: renamed from: r */
    public final String f164914r;

    /* JADX INFO: renamed from: s */
    public final C23707Pd f164915s;

    /* JADX INFO: renamed from: t */
    public final RetryPolicyConfig f164916t;

    /* JADX INFO: renamed from: u */
    public final long f164917u;

    /* JADX INFO: renamed from: v */
    public final long f164918v;

    /* JADX INFO: renamed from: w */
    public final boolean f164919w;

    /* JADX INFO: renamed from: x */
    public final BillingConfig f164920x;

    /* JADX INFO: renamed from: y */
    public final C24488u3 f164921y;

    /* JADX INFO: renamed from: z */
    public final C24279m2 f164922z;

    public C24139gl(String str, String str2, C24246kl c24246kl) {
        this.f164897a = str;
        this.f164898b = str2;
        this.f164899c = c24246kl;
        this.f164900d = c24246kl.f165212a;
        this.f164901e = c24246kl.f165213b;
        this.f164902f = c24246kl.f165217f;
        this.f164903g = c24246kl.f165218g;
        this.f164904h = c24246kl.f165220i;
        this.f164905i = c24246kl.f165214c;
        this.f164906j = c24246kl.f165215d;
        this.f164907k = c24246kl.f165221j;
        this.f164908l = c24246kl.f165222k;
        this.f164909m = c24246kl.f165223l;
        this.f164910n = c24246kl.f165224m;
        this.f164911o = c24246kl.f165225n;
        this.f164912p = c24246kl.f165226o;
        this.f164913q = c24246kl.f165227p;
        this.f164914r = c24246kl.f165228q;
        this.f164915s = c24246kl.f165230s;
        this.f164916t = c24246kl.f165231t;
        this.f164917u = c24246kl.f165232u;
        this.f164918v = c24246kl.f165233v;
        this.f164919w = c24246kl.f165234w;
        this.f164920x = c24246kl.f165235x;
        this.f164921y = c24246kl.f165236y;
        this.f164922z = c24246kl.f165237z;
        this.f164894A = c24246kl.f165209A;
        this.f164895B = c24246kl.f165210B;
        this.f164896C = c24246kl.f165211C;
    }

    /* JADX INFO: renamed from: a */
    public final String m145218a() {
        return this.f164897a;
    }

    /* JADX INFO: renamed from: b */
    public final String m145219b() {
        return this.f164898b;
    }

    /* JADX INFO: renamed from: c */
    public final long m145220c() {
        return this.f164918v;
    }

    /* JADX INFO: renamed from: d */
    public final long m145221d() {
        return this.f164917u;
    }

    /* JADX INFO: renamed from: e */
    public final String m145222e() {
        return this.f164900d;
    }

    public final String toString() {
        return "StartupState(deviceId=" + this.f164897a + ", deviceIdHash=" + this.f164898b + ", startupStateModel=" + this.f164899c + ')';
    }
}
