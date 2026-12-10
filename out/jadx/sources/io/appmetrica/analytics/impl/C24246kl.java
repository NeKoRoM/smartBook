package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.kl */
/* JADX INFO: loaded from: classes8.dex */
public final class C24246kl {

    /* JADX INFO: renamed from: A */
    public final C23451El f165209A;

    /* JADX INFO: renamed from: B */
    public final Map f165210B;

    /* JADX INFO: renamed from: C */
    public final C24598y9 f165211C;

    /* JADX INFO: renamed from: a */
    public final String f165212a;

    /* JADX INFO: renamed from: b */
    public final List f165213b;

    /* JADX INFO: renamed from: c */
    public final String f165214c;

    /* JADX INFO: renamed from: d */
    public final String f165215d;

    /* JADX INFO: renamed from: e */
    public final String f165216e;

    /* JADX INFO: renamed from: f */
    public final List f165217f;

    /* JADX INFO: renamed from: g */
    public final List f165218g;

    /* JADX INFO: renamed from: h */
    public final List f165219h;

    /* JADX INFO: renamed from: i */
    public final Map f165220i;

    /* JADX INFO: renamed from: j */
    public final String f165221j;

    /* JADX INFO: renamed from: k */
    public final String f165222k;

    /* JADX INFO: renamed from: l */
    public final String f165223l;

    /* JADX INFO: renamed from: m */
    public final C24619z4 f165224m;

    /* JADX INFO: renamed from: n */
    public final long f165225n;

    /* JADX INFO: renamed from: o */
    public final boolean f165226o;

    /* JADX INFO: renamed from: p */
    public final boolean f165227p;

    /* JADX INFO: renamed from: q */
    public final String f165228q;

    /* JADX INFO: renamed from: r */
    public final C23547Il f165229r;

    /* JADX INFO: renamed from: s */
    public final C23707Pd f165230s;

    /* JADX INFO: renamed from: t */
    public final RetryPolicyConfig f165231t;

    /* JADX INFO: renamed from: u */
    public final long f165232u;

    /* JADX INFO: renamed from: v */
    public final long f165233v;

    /* JADX INFO: renamed from: w */
    public final boolean f165234w;

    /* JADX INFO: renamed from: x */
    public final BillingConfig f165235x;

    /* JADX INFO: renamed from: y */
    public final C24488u3 f165236y;

    /* JADX INFO: renamed from: z */
    public final C24279m2 f165237z;

    public C24246kl(C24220jl c24220jl) {
        this.f165212a = c24220jl.f165121a;
        List list = c24220jl.f165122b;
        this.f165213b = list == null ? null : CollectionUtils.unmodifiableListCopy(list);
        this.f165214c = c24220jl.f165123c;
        this.f165215d = c24220jl.f165124d;
        this.f165216e = c24220jl.f165125e;
        List list2 = c24220jl.f165126f;
        this.f165217f = list2 == null ? null : CollectionUtils.unmodifiableListCopy(list2);
        List list3 = c24220jl.f165127g;
        this.f165218g = list3 == null ? null : CollectionUtils.unmodifiableListCopy(list3);
        List list4 = c24220jl.f165128h;
        this.f165219h = list4 == null ? null : CollectionUtils.unmodifiableListCopy(list4);
        Map map = c24220jl.f165129i;
        this.f165220i = map != null ? CollectionUtils.unmodifiableMapCopy(map) : null;
        this.f165221j = c24220jl.f165130j;
        this.f165222k = c24220jl.f165131k;
        this.f165224m = c24220jl.f165133m;
        this.f165230s = c24220jl.f165134n;
        this.f165225n = c24220jl.f165135o;
        this.f165226o = c24220jl.f165136p;
        this.f165223l = c24220jl.f165132l;
        this.f165227p = c24220jl.f165137q;
        this.f165228q = c24220jl.f165138r;
        this.f165229r = c24220jl.f165139s;
        this.f165232u = c24220jl.f165140t;
        this.f165233v = c24220jl.f165141u;
        this.f165234w = c24220jl.f165142v;
        RetryPolicyConfig retryPolicyConfig = c24220jl.f165143w;
        if (retryPolicyConfig == null) {
            C24610yl c24610yl = new C24610yl();
            this.f165231t = new RetryPolicyConfig(c24610yl.f166035w, c24610yl.f166036x);
        } else {
            this.f165231t = retryPolicyConfig;
        }
        this.f165235x = c24220jl.f165144x;
        this.f165236y = c24220jl.f165145y;
        this.f165237z = c24220jl.f165146z;
        this.f165209A = c24220jl.f165118A == null ? new C23451El(AbstractC23485G7.f163260a.f165920a) : c24220jl.f165118A;
        this.f165210B = c24220jl.f165119B == null ? Collections.emptyMap() : c24220jl.f165119B;
        this.f165211C = c24220jl.f165120C;
    }

    /* JADX INFO: renamed from: a */
    public final C24220jl m145413a(C24619z4 c24619z4) {
        C24220jl c24220jl = new C24220jl(c24619z4);
        c24220jl.f165121a = this.f165212a;
        c24220jl.f165126f = this.f165217f;
        c24220jl.f165127g = this.f165218g;
        c24220jl.f165130j = this.f165221j;
        c24220jl.f165122b = this.f165213b;
        c24220jl.f165123c = this.f165214c;
        c24220jl.f165124d = this.f165215d;
        c24220jl.f165125e = this.f165216e;
        c24220jl.f165128h = this.f165219h;
        c24220jl.f165129i = this.f165220i;
        c24220jl.f165131k = this.f165222k;
        c24220jl.f165132l = this.f165223l;
        c24220jl.f165137q = this.f165227p;
        c24220jl.f165135o = this.f165225n;
        c24220jl.f165136p = this.f165226o;
        c24220jl.f165138r = this.f165228q;
        c24220jl.f165134n = this.f165230s;
        c24220jl.f165140t = this.f165232u;
        c24220jl.f165141u = this.f165233v;
        c24220jl.f165139s = this.f165229r;
        c24220jl.f165142v = this.f165234w;
        c24220jl.f165143w = this.f165231t;
        c24220jl.f165145y = this.f165236y;
        c24220jl.f165144x = this.f165235x;
        c24220jl.f165146z = this.f165237z;
        c24220jl.f165118A = this.f165209A;
        c24220jl.f165119B = this.f165210B;
        c24220jl.f165120C = this.f165211C;
        return c24220jl;
    }

    public final String toString() {
        return "StartupStateModel{uuid='" + this.f165212a + "', reportUrls=" + this.f165213b + ", getAdUrl='" + this.f165214c + "', reportAdUrl='" + this.f165215d + "', certificateUrl='" + this.f165216e + "', hostUrlsFromStartup=" + this.f165217f + ", hostUrlsFromClient=" + this.f165218g + ", diagnosticUrls=" + this.f165219h + ", customSdkHosts=" + this.f165220i + ", encodedClidsFromResponse='" + this.f165221j + "', lastClientClidsForStartupRequest='" + this.f165222k + "', lastChosenForRequestClids='" + this.f165223l + "', collectingFlags=" + this.f165224m + ", obtainTime=" + this.f165225n + ", hadFirstStartup=" + this.f165226o + ", startupDidNotOverrideClids=" + this.f165227p + ", countryInit='" + this.f165228q + "', statSending=" + this.f165229r + ", permissionsCollectingConfig=" + this.f165230s + ", retryPolicyConfig=" + this.f165231t + ", obtainServerTime=" + this.f165232u + ", firstStartupServerTime=" + this.f165233v + ", outdated=" + this.f165234w + ", autoInappCollectingConfig=" + this.f165235x + ", cacheControl=" + this.f165236y + ", attributionConfig=" + this.f165237z + ", startupUpdateConfig=" + this.f165209A + ", modulesRemoteConfigs=" + this.f165210B + ", externalAttributionConfig=" + this.f165211C + '}';
    }
}
