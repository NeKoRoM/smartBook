package com.google.firebase.perf.metrics.validator;

import android.content.Context;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.p201v1.NetworkRequestMetric;
import com.google.firebase.perf.util.URLAllowlist;
import com.unity3d.services.core.network.model.HttpRequest;
import java.net.URI;

/* JADX INFO: loaded from: classes9.dex */
final class FirebasePerfNetworkValidator extends PerfMetricValidator {

    /* JADX INFO: renamed from: c */
    private static final AndroidLogger f91552c = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: a */
    private final NetworkRequestMetric f91553a;

    /* JADX INFO: renamed from: b */
    private final Context f91554b;

    FirebasePerfNetworkValidator(NetworkRequestMetric networkRequestMetric, Context context) {
        this.f91554b = context;
        this.f91553a = networkRequestMetric;
    }

    /* JADX INFO: renamed from: g */
    private URI m85862g(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URI.create(str);
        } catch (IllegalArgumentException | IllegalStateException e3) {
            f91552c.m85780k("getResultUrl throws exception %s", e3.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m85863h(URI uri, Context context) {
        if (uri == null) {
            return false;
        }
        return URLAllowlist.m86093a(uri, context);
    }

    /* JADX INFO: renamed from: i */
    private boolean m85864i(String str) {
        if (str == null) {
            return true;
        }
        return str.trim().isEmpty();
    }

    /* JADX INFO: renamed from: j */
    private boolean m85865j(String str) {
        return m85864i(str);
    }

    /* JADX INFO: renamed from: k */
    private boolean m85866k(String str) {
        return (str == null || m85864i(str) || str.length() > 255) ? false : true;
    }

    /* JADX INFO: renamed from: m */
    private boolean m85867m(int i3) {
        return i3 > 0;
    }

    /* JADX INFO: renamed from: n */
    private boolean m85868n(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: renamed from: o */
    private boolean m85869o(int i3) {
        return i3 == -1 || i3 > 0;
    }

    /* JADX INFO: renamed from: p */
    private boolean m85870p(String str) {
        if (str == null) {
            return false;
        }
        return "http".equalsIgnoreCase(str) || HttpRequest.DEFAULT_SCHEME.equalsIgnoreCase(str);
    }

    /* JADX INFO: renamed from: q */
    private boolean m85871q(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: renamed from: r */
    private boolean m85872r(String str) {
        return str == null;
    }

    @Override // com.google.firebase.perf.metrics.validator.PerfMetricValidator
    /* JADX INFO: renamed from: c */
    public boolean mo85861c() {
        if (m85865j(this.f91553a.m86243I())) {
            f91552c.m85779j("URL is missing:" + this.f91553a.m86243I());
            return false;
        }
        URI uriM85862g = m85862g(this.f91553a.m86243I());
        if (uriM85862g == null) {
            f91552c.m85779j("URL cannot be parsed");
            return false;
        }
        if (!m85863h(uriM85862g, this.f91554b)) {
            f91552c.m85779j("URL fails allowlist rule: " + uriM85862g);
            return false;
        }
        if (!m85866k(uriM85862g.getHost())) {
            f91552c.m85779j("URL host is null or invalid");
            return false;
        }
        if (!m85870p(uriM85862g.getScheme())) {
            f91552c.m85779j("URL scheme is null or invalid");
            return false;
        }
        if (!m85872r(uriM85862g.getUserInfo())) {
            f91552c.m85779j("URL user info is null");
            return false;
        }
        if (!m85869o(uriM85862g.getPort())) {
            f91552c.m85779j("URL port is less than or equal to 0");
            return false;
        }
        if (!m85873l(this.f91553a.m86245K() ? this.f91553a.m86253z() : null)) {
            f91552c.m85779j("HTTP Method is null or invalid: " + this.f91553a.m86253z());
            return false;
        }
        if (this.f91553a.m86246L() && !m85867m(this.f91553a.m86235A())) {
            f91552c.m85779j("HTTP ResponseCode is a negative value:" + this.f91553a.m86235A());
            return false;
        }
        if (this.f91553a.m86247M() && !m85868n(this.f91553a.m86237C())) {
            f91552c.m85779j("Request Payload is a negative value:" + this.f91553a.m86237C());
            return false;
        }
        if (this.f91553a.m86248N() && !m85868n(this.f91553a.m86239E())) {
            f91552c.m85779j("Response Payload is a negative value:" + this.f91553a.m86239E());
            return false;
        }
        if (!this.f91553a.m86244J() || this.f91553a.m86252x() <= 0) {
            f91552c.m85779j("Start time of the request is null, or zero, or a negative value:" + this.f91553a.m86252x());
            return false;
        }
        if (this.f91553a.m86249O() && !m85871q(this.f91553a.m86240F())) {
            f91552c.m85779j("Time to complete the request is a negative value:" + this.f91553a.m86240F());
            return false;
        }
        if (this.f91553a.m86251Q() && !m85871q(this.f91553a.m86242H())) {
            f91552c.m85779j("Time from the start of the request to the start of the response is null or a negative value:" + this.f91553a.m86242H());
            return false;
        }
        if (this.f91553a.m86250P() && this.f91553a.m86241G() > 0) {
            if (this.f91553a.m86246L()) {
                return true;
            }
            f91552c.m85779j("Did not receive a HTTP Response Code");
            return false;
        }
        f91552c.m85779j("Time from the start of the request to the end of the response is null, negative or zero:" + this.f91553a.m86241G());
        return false;
    }

    /* JADX INFO: renamed from: l */
    boolean m85873l(NetworkRequestMetric.HttpMethod httpMethod) {
        return (httpMethod == null || httpMethod == NetworkRequestMetric.HttpMethod.HTTP_METHOD_UNKNOWN) ? false : true;
    }
}
