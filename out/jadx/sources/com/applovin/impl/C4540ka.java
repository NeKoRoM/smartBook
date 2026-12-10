package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.android.gms.measurement.AppMeasurement;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.ka */
/* JADX INFO: loaded from: classes14.dex */
public class C4540ka {

    /* JADX INFO: renamed from: A */
    public static final C4540ka f55733A;

    /* JADX INFO: renamed from: B */
    public static final C4540ka f55734B;

    /* JADX INFO: renamed from: C */
    public static final C4540ka f55735C;

    /* JADX INFO: renamed from: D */
    public static final C4540ka f55736D;

    /* JADX INFO: renamed from: E */
    public static final C4540ka f55737E;

    /* JADX INFO: renamed from: F */
    public static final C4540ka f55738F;

    /* JADX INFO: renamed from: G */
    public static final C4540ka f55739G;

    /* JADX INFO: renamed from: H */
    public static final C4540ka f55740H;

    /* JADX INFO: renamed from: I */
    public static final C4540ka f55741I;

    /* JADX INFO: renamed from: J */
    public static final C4540ka f55742J;

    /* JADX INFO: renamed from: K */
    public static final C4540ka f55743K;

    /* JADX INFO: renamed from: L */
    public static final C4540ka f55744L;

    /* JADX INFO: renamed from: M */
    public static final C4540ka f55745M;

    /* JADX INFO: renamed from: N */
    public static final C4540ka f55746N;

    /* JADX INFO: renamed from: O */
    public static final C4540ka f55747O;

    /* JADX INFO: renamed from: P */
    public static final C4540ka f55748P;

    /* JADX INFO: renamed from: Q */
    public static final C4540ka f55749Q;

    /* JADX INFO: renamed from: R */
    public static final C4540ka f55750R;

    /* JADX INFO: renamed from: S */
    public static final C4540ka f55751S;

    /* JADX INFO: renamed from: T */
    public static final C4540ka f55752T;

    /* JADX INFO: renamed from: U */
    public static final C4540ka f55753U;

    /* JADX INFO: renamed from: V */
    public static final C4540ka f55754V;

    /* JADX INFO: renamed from: W */
    public static final C4540ka f55755W;

    /* JADX INFO: renamed from: X */
    public static final C4540ka f55756X;

    /* JADX INFO: renamed from: Y */
    public static final C4540ka f55757Y;

    /* JADX INFO: renamed from: Z */
    public static final C4540ka f55758Z;

    /* JADX INFO: renamed from: a0 */
    public static final C4540ka f55759a0;

    /* JADX INFO: renamed from: b0 */
    public static final C4540ka f55760b0;

    /* JADX INFO: renamed from: c */
    private static JSONObject f55761c;

    /* JADX INFO: renamed from: c0 */
    public static final C4540ka f55762c0;

    /* JADX INFO: renamed from: d */
    public static final C4540ka f55763d;

    /* JADX INFO: renamed from: d0 */
    public static final C4540ka f55764d0;

    /* JADX INFO: renamed from: e */
    public static final C4540ka f55765e;

    /* JADX INFO: renamed from: f */
    public static final C4540ka f55766f;

    /* JADX INFO: renamed from: g */
    public static final C4540ka f55767g;

    /* JADX INFO: renamed from: h */
    public static final C4540ka f55768h;

    /* JADX INFO: renamed from: i */
    public static final C4540ka f55769i;

    /* JADX INFO: renamed from: j */
    public static final C4540ka f55770j;

    /* JADX INFO: renamed from: k */
    public static final C4540ka f55771k;

    /* JADX INFO: renamed from: l */
    public static final C4540ka f55772l;

    /* JADX INFO: renamed from: m */
    public static final C4540ka f55773m;

    /* JADX INFO: renamed from: n */
    public static final C4540ka f55774n;

    /* JADX INFO: renamed from: o */
    public static final C4540ka f55775o;

    /* JADX INFO: renamed from: p */
    public static final C4540ka f55776p;

    /* JADX INFO: renamed from: q */
    public static final C4540ka f55777q;

    /* JADX INFO: renamed from: r */
    public static final C4540ka f55778r;

    /* JADX INFO: renamed from: s */
    public static final C4540ka f55779s;

    /* JADX INFO: renamed from: t */
    public static final C4540ka f55780t;

    /* JADX INFO: renamed from: u */
    public static final C4540ka f55781u;

    /* JADX INFO: renamed from: v */
    public static final C4540ka f55782v;

    /* JADX INFO: renamed from: w */
    public static final C4540ka f55783w;

    /* JADX INFO: renamed from: x */
    public static final C4540ka f55784x;

    /* JADX INFO: renamed from: y */
    public static final C4540ka f55785y;

    /* JADX INFO: renamed from: z */
    public static final C4540ka f55786z;

    /* JADX INFO: renamed from: a */
    private final String f55787a;

    /* JADX INFO: renamed from: b */
    private final b f55788b;

    /* JADX INFO: renamed from: com.applovin.impl.ka$a */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f55789a;

        static {
            int[] iArr = new int[b.values().length];
            f55789a = iArr;
            try {
                iArr[b.AD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55789a[b.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55789a[b.USER_SESSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.ka$b */
    /* JADX INFO: loaded from: classes4.dex */
    public enum b {
        AD,
        ERROR,
        USER_SESSION
    }

    static {
        b bVar = b.ERROR;
        f55763d = new C4540ka("generic", bVar);
        f55765e = new C4540ka("sdk_init", b.USER_SESSION);
        b bVar2 = b.AD;
        f55766f = new C4540ka("ad_requested", bVar2);
        f55767g = new C4540ka("ad_request_success", bVar2);
        f55768h = new C4540ka("ad_request_failure", bVar2);
        f55769i = new C4540ka("ad_load_success", bVar2);
        f55770j = new C4540ka("ad_load_failure", bVar2);
        f55771k = new C4540ka("ad_displayed", bVar2);
        f55772l = new C4540ka("ad_hidden", bVar2);
        f55773m = new C4540ka("resource_load_started", bVar2);
        f55774n = new C4540ka("resource_load_success", bVar2);
        f55775o = new C4540ka("resource_load_failure", bVar2);
        f55776p = new C4540ka("ad_persist_request", bVar2);
        f55777q = new C4540ka("ad_persist_success", bVar2);
        f55778r = new C4540ka("ad_persist_failure", bVar2);
        f55779s = new C4540ka("persisted_ad_requested", bVar2);
        f55780t = new C4540ka("persisted_ad_load_success", bVar2);
        f55781u = new C4540ka("persisted_ad_load_failure", bVar2);
        f55782v = new C4540ka("persisted_ad_expired", bVar2);
        f55783w = new C4540ka("adapter_init_started", bVar2);
        f55784x = new C4540ka("adapter_init_success", bVar2);
        f55785y = new C4540ka("adapter_init_failure", bVar2);
        f55786z = new C4540ka("signal_collection_success", bVar2);
        f55733A = new C4540ka("signal_collection_failure", bVar2);
        f55734B = new C4540ka("mediated_ad_requested", bVar2);
        f55735C = new C4540ka("mediated_ad_request_success", bVar2);
        f55736D = new C4540ka("mediated_ad_request_failure", bVar2);
        f55737E = new C4540ka("mediated_ad_load_started", bVar2);
        f55738F = new C4540ka("mediated_ad_load_success", bVar2);
        f55739G = new C4540ka("mediated_ad_load_failure", bVar2);
        f55740H = new C4540ka("waterfall_processing_complete", bVar2);
        f55741I = new C4540ka("mediated_ad_displayed", bVar2);
        f55742J = new C4540ka("mediated_ad_display_failure", bVar2);
        f55743K = new C4540ka("mediated_ad_hidden", bVar2);
        f55744L = new C4540ka("mediated_ad_hidden_callback_not_called", bVar2);
        f55745M = new C4540ka("anr", bVar);
        f55746N = new C4540ka("app_killed_during_ad", bVar);
        f55747O = new C4540ka("auto_redirect", bVar);
        f55748P = new C4540ka("black_view", bVar);
        f55749Q = new C4540ka("cache_error", bVar);
        f55750R = new C4540ka("caught_exception", bVar);
        f55751S = new C4540ka("consent_flow_error", bVar);
        f55752T = new C4540ka(AppMeasurement.CRASH_ORIGIN, bVar);
        f55753U = new C4540ka("file_error", bVar);
        f55754V = new C4540ka("integration_error", bVar);
        f55755W = new C4540ka("media_error", bVar);
        f55756X = new C4540ka("native_error", bVar);
        f55757Y = new C4540ka("network_error", bVar);
        f55758Z = new C4540ka("task_exception", bVar);
        f55759a0 = new C4540ka("task_latency_alert", bVar);
        f55760b0 = new C4540ka("template_error", bVar);
        f55762c0 = new C4540ka("unexpected_state", bVar);
        f55764d0 = new C4540ka("web_view_error", bVar);
    }

    public C4540ka(String str, b bVar) {
        this.f55787a = str;
        this.f55788b = bVar;
    }

    /* JADX INFO: renamed from: a */
    private double m49236a(b bVar, C5018j c5018j) {
        float fFloatValue;
        int i3 = a.f55789a[bVar.ordinal()];
        if (i3 == 1) {
            fFloatValue = ((Float) c5018j.m52027a(C5097sj.f58765G)).floatValue();
        } else if (i3 == 2) {
            fFloatValue = ((Float) c5018j.m52027a(C5097sj.f58772H)).floatValue();
        } else {
            if (i3 != 3) {
                return -1.0d;
            }
            fFloatValue = ((Float) c5018j.m52027a(C5097sj.f58779I)).floatValue();
        }
        return fFloatValue;
    }

    /* JADX INFO: renamed from: a */
    private double m49237a(String str, C5018j c5018j) {
        if (f55761c == null) {
            f55761c = JsonUtils.deserialize((String) c5018j.m52027a(C5097sj.f58758F));
        }
        Double d3 = JsonUtils.getDouble(f55761c, str, (Double) null);
        if (d3 != null) {
            return d3.doubleValue();
        }
        return -1.0d;
    }

    /* JADX INFO: renamed from: a */
    public double m49238a(C5018j c5018j) {
        if (AbstractC5325yp.m54282i(C5018j.m51984m())) {
            return 100.0d;
        }
        double dM49237a = m49237a(this.f55787a, c5018j);
        if (dM49237a >= 0.0d) {
            return dM49237a;
        }
        double dM49236a = m49236a(this.f55788b, c5018j);
        return dM49236a >= 0.0d ? dM49236a : ((Float) c5018j.m52027a(C5097sj.f58786J)).floatValue();
    }

    /* JADX INFO: renamed from: a */
    public b m49239a() {
        return this.f55788b;
    }

    /* JADX INFO: renamed from: b */
    public String m49240b() {
        return this.f55787a;
    }
}
