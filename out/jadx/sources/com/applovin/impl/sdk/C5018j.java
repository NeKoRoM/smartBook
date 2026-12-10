package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.impl.AbstractC4313e4;
import com.applovin.impl.AbstractC4358fc;
import com.applovin.impl.AbstractC4790ob;
import com.applovin.impl.AbstractC4830pe;
import com.applovin.impl.AbstractC5166ue;
import com.applovin.impl.AbstractC5243wh;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5351ze;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4176ag;
import com.applovin.impl.C4207ba;
import com.applovin.impl.C4238c5;
import com.applovin.impl.C4243ca;
import com.applovin.impl.C4246cd;
import com.applovin.impl.C4276d4;
import com.applovin.impl.C4424h4;
import com.applovin.impl.C4447hr;
import com.applovin.impl.C4515jm;
import com.applovin.impl.C4516jn;
import com.applovin.impl.C4540ka;
import com.applovin.impl.C4577la;
import com.applovin.impl.C4793oe;
import com.applovin.impl.C4798oj;
import com.applovin.impl.C4832pg;
import com.applovin.impl.C4858q;
import com.applovin.impl.C4886qr;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5100sm;
import com.applovin.impl.C5129te;
import com.applovin.impl.C5134tj;
import com.applovin.impl.C5137tm;
import com.applovin.impl.C5152u0;
import com.applovin.impl.C5171uj;
import com.applovin.impl.C5188v;
import com.applovin.impl.C5208vj;
import com.applovin.impl.C5249wn;
import com.applovin.impl.C5251wp;
import com.applovin.impl.C5267x4;
import com.applovin.impl.C5277xe;
import com.applovin.impl.C5314ye;
import com.applovin.impl.SharedPreferencesOnSharedPreferenceChangeListenerC4882qn;
import com.applovin.impl.mediation.C4666d;
import com.applovin.impl.mediation.C4676e;
import com.applovin.impl.mediation.C4678f;
import com.applovin.impl.mediation.MaxSegmentCollectionImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdService;
import com.applovin.impl.sdk.network.C5053b;
import com.applovin.impl.sdk.network.PostbackServiceImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxSegmentCollection;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.j */
/* JADX INFO: loaded from: classes14.dex */
public class C5018j {

    /* JADX INFO: renamed from: u0 */
    public static C5018j f58287u0;

    /* JADX INFO: renamed from: v0 */
    protected static Context f58288v0;

    /* JADX INFO: renamed from: x0 */
    private static final boolean f58290x0;

    /* JADX INFO: renamed from: y0 */
    private static volatile C4858q f58291y0;

    /* JADX INFO: renamed from: a */
    private String f58319a;

    /* JADX INFO: renamed from: b */
    private WeakReference f58321b;

    /* JADX INFO: renamed from: c0 */
    private List f58324c0;

    /* JADX INFO: renamed from: d */
    private long f58325d;

    /* JADX INFO: renamed from: f */
    private AppLovinSdkSettings f58329f;

    /* JADX INFO: renamed from: g */
    private MaxSegmentCollection f58331g;

    /* JADX INFO: renamed from: g0 */
    private boolean f58332g0;

    /* JADX INFO: renamed from: h */
    private String f58333h;

    /* JADX INFO: renamed from: l0 */
    private String f58342l0;

    /* JADX INFO: renamed from: m */
    private volatile AppLovinSdk f58343m;

    /* JADX INFO: renamed from: m0 */
    private AppLovinSdkInitializationConfiguration f58344m0;

    /* JADX INFO: renamed from: p0 */
    private AppLovinSdk.SdkInitializationListener f58350p0;

    /* JADX INFO: renamed from: q0 */
    private AppLovinSdk.SdkInitializationListener f58352q0;

    /* JADX INFO: renamed from: z0 */
    private static final Object f58292z0 = new Object();

    /* JADX INFO: renamed from: w0 */
    private static final long f58289w0 = System.currentTimeMillis();

    /* JADX INFO: renamed from: e */
    private final AtomicBoolean f58327e = new AtomicBoolean();

    /* JADX INFO: renamed from: i */
    private final AtomicReference f58335i = new AtomicReference();

    /* JADX INFO: renamed from: j */
    private final AtomicReference f58337j = new AtomicReference();

    /* JADX INFO: renamed from: k */
    private final AtomicReference f58339k = new AtomicReference();

    /* JADX INFO: renamed from: l */
    private final AtomicReference f58341l = new AtomicReference();

    /* JADX INFO: renamed from: n */
    private final C5030n f58345n = new C5030n(this);

    /* JADX INFO: renamed from: o */
    private final C4577la f58347o = new C4577la(this);

    /* JADX INFO: renamed from: p */
    private final AtomicReference f58349p = new AtomicReference();

    /* JADX INFO: renamed from: q */
    private final AtomicReference f58351q = new AtomicReference();

    /* JADX INFO: renamed from: r */
    private final AtomicReference f58353r = new AtomicReference();

    /* JADX INFO: renamed from: s */
    private final AtomicReference f58355s = new AtomicReference();

    /* JADX INFO: renamed from: t */
    private final AtomicReference f58357t = new AtomicReference();

    /* JADX INFO: renamed from: u */
    private final AtomicReference f58359u = new AtomicReference();

    /* JADX INFO: renamed from: v */
    private final AtomicReference f58360v = new AtomicReference();

    /* JADX INFO: renamed from: w */
    private final AtomicReference f58361w = new AtomicReference();

    /* JADX INFO: renamed from: x */
    private final AtomicReference f58362x = new AtomicReference();

    /* JADX INFO: renamed from: y */
    private final AtomicReference f58363y = new AtomicReference();

    /* JADX INFO: renamed from: z */
    private final AtomicReference f58364z = new AtomicReference();

    /* JADX INFO: renamed from: A */
    private final AtomicReference f58293A = new AtomicReference();

    /* JADX INFO: renamed from: B */
    private final AtomicReference f58294B = new AtomicReference();

    /* JADX INFO: renamed from: C */
    private final AtomicReference f58295C = new AtomicReference();

    /* JADX INFO: renamed from: D */
    private final AtomicReference f58296D = new AtomicReference();

    /* JADX INFO: renamed from: E */
    private final AtomicReference f58297E = new AtomicReference();

    /* JADX INFO: renamed from: F */
    private final AtomicReference f58298F = new AtomicReference();

    /* JADX INFO: renamed from: G */
    private final AtomicReference f58299G = new AtomicReference();

    /* JADX INFO: renamed from: H */
    private final AtomicReference f58300H = new AtomicReference();

    /* JADX INFO: renamed from: I */
    private final AtomicReference f58301I = new AtomicReference();

    /* JADX INFO: renamed from: J */
    private final AtomicReference f58302J = new AtomicReference();

    /* JADX INFO: renamed from: K */
    private final AtomicReference f58303K = new AtomicReference();

    /* JADX INFO: renamed from: L */
    private final AtomicReference f58304L = new AtomicReference();

    /* JADX INFO: renamed from: M */
    private final AtomicReference f58305M = new AtomicReference();

    /* JADX INFO: renamed from: N */
    private final AtomicReference f58306N = new AtomicReference();

    /* JADX INFO: renamed from: O */
    private final AtomicReference f58307O = new AtomicReference();

    /* JADX INFO: renamed from: P */
    private final AtomicReference f58308P = new AtomicReference();

    /* JADX INFO: renamed from: Q */
    private final AtomicReference f58309Q = new AtomicReference();

    /* JADX INFO: renamed from: R */
    private final AtomicReference f58310R = new AtomicReference();

    /* JADX INFO: renamed from: S */
    private final AtomicReference f58311S = new AtomicReference();

    /* JADX INFO: renamed from: T */
    private final AtomicReference f58312T = new AtomicReference();

    /* JADX INFO: renamed from: U */
    private final AtomicReference f58313U = new AtomicReference();

    /* JADX INFO: renamed from: V */
    private final AtomicReference f58314V = new AtomicReference();

    /* JADX INFO: renamed from: W */
    private final AtomicReference f58315W = new AtomicReference();

    /* JADX INFO: renamed from: X */
    private final AtomicReference f58316X = new AtomicReference();

    /* JADX INFO: renamed from: Y */
    private final AtomicReference f58317Y = new AtomicReference();

    /* JADX INFO: renamed from: Z */
    private final AtomicReference f58318Z = new AtomicReference();

    /* JADX INFO: renamed from: a0 */
    private final AtomicReference f58320a0 = new AtomicReference();

    /* JADX INFO: renamed from: b0 */
    private final AtomicReference f58322b0 = new AtomicReference();

    /* JADX INFO: renamed from: d0 */
    private final Object f58326d0 = new Object();

    /* JADX INFO: renamed from: e0 */
    private final AtomicBoolean f58328e0 = new AtomicBoolean(true);

    /* JADX INFO: renamed from: f0 */
    private final AtomicBoolean f58330f0 = new AtomicBoolean();

    /* JADX INFO: renamed from: h0 */
    private boolean f58334h0 = false;

    /* JADX INFO: renamed from: i0 */
    private boolean f58336i0 = false;

    /* JADX INFO: renamed from: j0 */
    private boolean f58338j0 = false;

    /* JADX INFO: renamed from: k0 */
    private int f58340k0 = 0;

    /* JADX INFO: renamed from: n0 */
    private final Object f58346n0 = new Object();

    /* JADX INFO: renamed from: o0 */
    private AppLovinSdkConfiguration f58348o0 = new SdkConfigurationImpl(null, this);

    /* JADX INFO: renamed from: r0 */
    private final AtomicBoolean f58354r0 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s0 */
    private final AbstractRunnableC5321yl f58356s0 = new C4516jn(this, true, "scheduleAdLoadIntegrationError", new Runnable() { // from class: com.applovin.impl.sdk.v0
        @Override // java.lang.Runnable
        public final void run() {
            this.f58626b.m51933C0();
        }
    });

    /* JADX INFO: renamed from: t0 */
    private final AbstractRunnableC5321yl f58358t0 = new C4516jn(this, true, "sdkInit", new Runnable() { // from class: com.applovin.impl.sdk.w0
        @Override // java.lang.Runnable
        public final void run() {
            this.f58629b.m51934D0();
        }
    });

    /* JADX INFO: renamed from: c */
    private final long f58323c = System.currentTimeMillis();

    /* JADX INFO: renamed from: com.applovin.impl.sdk.j$a */
    /* JADX INFO: loaded from: classes6.dex */
    class a implements C4515jm.b {
        a() {
        }

        @Override // com.applovin.impl.C4515jm.b
        /* JADX INFO: renamed from: a */
        public void mo49101a(JSONObject jSONObject) {
            boolean z2 = jSONObject != null && jSONObject.length() > 0;
            C5018j.this.m51969c(jSONObject);
            C5152u0.m52760b(C5018j.this);
            AbstractC4313e4.m47461a(jSONObject, z2, C5018j.this);
            C5018j.this.m52008M().m52644a(JsonUtils.getBoolean(jSONObject, "smd", Boolean.FALSE).booleanValue(), JsonUtils.getInt(jSONObject, "smd_delay_sec", 2));
            C5018j.this.m51997D().m49501a();
            C5018j c5018j = C5018j.this;
            c5018j.f58324c0 = c5018j.m51952a(jSONObject);
            if (z2) {
                List<String> listExplode = CollectionUtils.explode(JsonUtils.getString(jSONObject, "eaaui", ""));
                C5018j c5018j2 = C5018j.this;
                c5018j2.f58348o0 = new SdkConfigurationImpl(listExplode, c5018j2);
            }
            C5018j.this.m52070k0().m53592a(jSONObject);
            C5018j.this.m51964b(jSONObject);
            AbstractC4358fc.m47898b(((Boolean) C5018j.this.m52027a(C5097sj.f58926c6)).booleanValue());
            AbstractC4358fc.m47868a(((Boolean) C5018j.this.m52027a(C5097sj.f58934d6)).booleanValue());
            C5018j.this.m51940K0();
            if (!((Boolean) C5018j.this.m52027a(C5097sj.f58946f3)).booleanValue() || z2 || !AbstractC4313e4.m47463a(C5018j.m51984m())) {
                C5018j.this.m51939J0();
                return;
            }
            C5018j.this.m52003I();
            if (C5030n.m52216a()) {
                C5018j.this.m52003I().m52231d("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
            }
            C5018j.this.m51944P0();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.j$b */
    /* JADX INFO: loaded from: classes5.dex */
    class b implements C4424h4.b {
        b() {
        }

        @Override // com.applovin.impl.C4424h4.b
        /* JADX INFO: renamed from: a */
        public void mo48444a(C4424h4.a aVar) {
            C5018j.this.m52003I();
            if (C5030n.m52216a()) {
                C5018j.this.m52003I().m52227a("AppLovinSdk", "Terms and Privacy Policy flow completed with status: " + aVar);
            }
            if (!aVar.m48443b()) {
                C5018j.this.m51975e("Initializing SDK in MAX environment...");
                return;
            }
            C5018j.this.m52003I();
            if (C5030n.m52216a()) {
                C5018j.this.m52003I().m52227a("AppLovinSdk", "Re-initializing SDK with the updated privacy settings...");
            }
            C5018j.this.m52010O0();
            C5018j.this.m52007L0();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.j$c */
    /* JADX INFO: loaded from: classes9.dex */
    class c implements C4515jm.b {
        c() {
        }

        @Override // com.applovin.impl.C4515jm.b
        /* JADX INFO: renamed from: a */
        public void mo49101a(JSONObject jSONObject) {
            if (jSONObject != null && jSONObject.length() > 0) {
                C5018j.this.m51969c(jSONObject);
            }
            C5018j.this.f58327e.set(false);
            C5018j.this.m51939J0();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.j$d */
    /* JADX INFO: loaded from: classes8.dex */
    class d implements C4176ag.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4176ag f58368a;

        d(C4176ag c4176ag) {
            this.f58368a = c4176ag;
        }

        @Override // com.applovin.impl.C4176ag.a
        /* JADX INFO: renamed from: a */
        public void mo46070a() {
            C5018j.this.m52003I();
            if (C5030n.m52216a()) {
                C5018j.this.m52003I().m52231d("AppLovinSdk", "Connected to internet - re-initializing SDK");
            }
            synchronized (C5018j.this.f58326d0) {
                try {
                    if (!C5018j.this.f58332g0) {
                        C5018j.this.m52010O0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f58368a.m46069b(this);
        }

        @Override // com.applovin.impl.C4176ag.a
        /* JADX INFO: renamed from: b */
        public void mo46071b() {
        }
    }

    static {
        try {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.m0
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC5325yp.m54261c();
                }
            });
            f58290x0 = true;
        } catch (Throwable unused) {
            f58290x0 = false;
        }
    }

    public C5018j(Context context) {
        this.f58332g0 = false;
        this.f58329f = new AppLovinSdkSettings(context);
        this.f58332g0 = true;
        if (!m51993w0()) {
            throw new RuntimeException("As of version 12.0.0, the AppLovin MAX SDK requires Java 8. For more information visit our docs: https://developers.applovin.com/en/android/overview/integration");
        }
        f58288v0 = context.getApplicationContext();
        if (context instanceof Activity) {
            this.f58321b = new WeakReference((Activity) context);
        }
        if (f58287u0 == null) {
            f58287u0 = this;
        } else {
            C5030n.m52223h("AppLovinSdk", "Multiple SDK instances detected");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public /* synthetic */ void m51931A0() {
        if (m52066i0().m52706d()) {
            return;
        }
        m52003I();
        if (C5030n.m52216a()) {
            m52003I().m52227a("AppLovinSdk", "Timing out adapters init...");
        }
        m52066i0().m52707e();
        m52002H0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public /* synthetic */ void m51932B0() {
        C5137tm c5137tmM52066i0 = m52066i0();
        int i3 = this.f58340k0 + 1;
        this.f58340k0 = i3;
        c5137tmM52066i0.m52699a((AbstractRunnableC5321yl) new C4515jm(i3, this, new c()), C5137tm.b.CORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public /* synthetic */ void m51933C0() {
        if (m52095y0()) {
            AbstractC4790ob.m50441b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public /* synthetic */ void m51934D0() {
        synchronized (this.f58326d0) {
            try {
                boolean zM47463a = AbstractC4313e4.m47463a(m51984m());
                if (!m52095y0()) {
                    m52003I();
                    if (C5030n.m52216a()) {
                        m52003I().m52227a("AppLovinSdk", "non-MAX mediation detected, mediation provider is: " + m52009N());
                    }
                }
                if (!((Boolean) m52027a(C5097sj.f58954g3)).booleanValue() || zM47463a) {
                    m52010O0();
                }
                if (((Boolean) m52027a(C5097sj.f58946f3)).booleanValue() && !zM47463a) {
                    m52003I();
                    if (C5030n.m52216a()) {
                        m52003I().m52231d("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
                    }
                    m51944P0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public /* synthetic */ void m51935E0() {
        if (m52088u0()) {
            return;
        }
        this.f58356s0.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public /* synthetic */ void m51936F0() {
        if (m52088u0()) {
            return;
        }
        this.f58354r0.set(true);
        this.f58358t0.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public /* synthetic */ void m51937G0() {
        m52051c(C5171uj.f59640I);
    }

    /* JADX INFO: renamed from: I0 */
    private C5064q m51938I0() {
        if (!AbstractC5243wh.m53506f(f58288v0)) {
            return null;
        }
        try {
            return new C5064q(this);
        } catch (Throwable th) {
            C5030n.m52218b("AppLovinSdk", "Failed to initialize Privacy Sandbox Service", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J0 */
    public void m51939J0() {
        Long l2 = (Long) m52027a(C5097sj.f59018o3);
        if (l2.longValue() >= 0 && this.f58327e.compareAndSet(false, true)) {
            C4447hr.m48604a(l2.longValue(), false, this, new Runnable() { // from class: com.applovin.impl.sdk.s0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58594b.m51932B0();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public void m51940K0() {
        if (!m52095y0()) {
            m51975e("Initializing SDK in non-MAX environment...");
            return;
        }
        if (!this.f58330f0.compareAndSet(false, true)) {
            m51975e("Consent flow is already shown. Initializing SDK in MAX environment...");
        } else {
            if (!m52087u().m48437j()) {
                m51975e("Consent flow is not enabled. Initializing SDK in MAX environment...");
                return;
            }
            m52087u().m48427a();
            m52087u().m48429b(m52072m0(), new b());
        }
    }

    /* JADX INFO: renamed from: M0 */
    private void m51941M0() {
        Context context = f58288v0;
        C5030n c5030nM52003I = m52003I();
        C5208vj c5208vjM52064h0 = m52064h0();
        C4424h4 c4424h4M52087u = m52087u();
        m51945a(context);
        m52055e0();
        m52065i();
        m52073n();
        m52020U();
        m52005K().m49986a(MaxAdapter.InitializationStatus.INITIALIZING);
        NativeCrashReporter.m51593a(this);
        String str = this.f58319a;
        if (str == null || str.length() != 86) {
            C5030n.m52223h("AppLovinSdk", "Please double-check that you entered your SDK key correctly (" + this.f58319a + ") : " + Log.getStackTraceString(new Throwable("")));
        }
        if ("HSrCHRtOan6wp2kwOIGJC1RDtuSrF2mWVbio2aBcMHX9KF3iTJ1lLSzCKP1ZSo5yNolPNw1kCTtWpxELFF4ah1".equalsIgnoreCase(this.f58319a)) {
            C5030n.m52223h("AppLovinSdk", "Cross Promo SDK has been deprecated and is no longer supported");
            if (AbstractC5325yp.m54263c(this)) {
                throw new RuntimeException("Cross Promo SDK has been deprecated and is no longer supported");
            }
            return;
        }
        if (m52058f0().getExtraParameters().containsKey("terms_flow_settings")) {
            String str2 = "Terms flow has been removed. Please migrate to our Terms and Privacy Policy flow. For more information visit our docs: " + m52087u().m48428b();
            if (AbstractC5325yp.m54263c(this)) {
                throw new IllegalStateException(str2);
            }
            C5030n.m52223h("AppLovinSdk", str2);
        }
        if (AbstractC5325yp.m54281i()) {
            C5030n.m52223h("AppLovinSdk", "Failed to find class for name: com.applovin.sdk.AppLovinSdk. Please ensure proguard rules have not been omitted from the build.");
        }
        if (!AbstractC5325yp.m54253b(this)) {
            C5030n.m52223h("AppLovinSdk", "Detected non-Android core JSON library. Please double-check that none of your third party libraries include custom implementation of org.json.JSONObject.");
        }
        if (AbstractC5325yp.m54286k(context)) {
            this.f58329f.setVerboseLogging(true);
        }
        m52061g0().m52658a(C5097sj.f58990l, Boolean.valueOf(this.f58329f.isVerboseLoggingEnabled()));
        if (AbstractC5325yp.m54263c(this)) {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayM54461a = AbstractC5351ze.m54461a(this);
            for (int i3 = 0; i3 < jSONArrayM54461a.length(); i3++) {
                JSONObject jSONObject = JsonUtils.getJSONObject(jSONArrayM54461a, i3, (JSONObject) null);
                if (!JsonUtils.getBoolean(jSONObject, "is_supported", Boolean.TRUE).booleanValue()) {
                    arrayList.add(JsonUtils.getString(jSONObject, "name", "unknown"));
                }
            }
            if (!arrayList.isEmpty()) {
                throw new IllegalArgumentException("Please update to the latest adapter versions. Incompatible adapter(s) found: " + arrayList);
            }
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        C5171uj c5171uj = C5171uj.f59648c;
        if (TextUtils.isEmpty((String) c5208vjM52064h0.m53204a(c5171uj, (Object) null, defaultSharedPreferences))) {
            this.f58336i0 = true;
            c5208vjM52064h0.m53210b(c5171uj, Boolean.toString(true), defaultSharedPreferences);
        } else {
            c5208vjM52064h0.m53210b(c5171uj, Boolean.toString(false), defaultSharedPreferences);
        }
        C5171uj c5171uj2 = C5171uj.f59649d;
        if (((Boolean) c5208vjM52064h0.m53203a(c5171uj2, Boolean.FALSE)).booleanValue()) {
            if (C5030n.m52216a()) {
                c5030nM52003I.m52227a("AppLovinSdk", "Initializing SDK for non-maiden launch");
            }
            this.f58338j0 = true;
        } else {
            if (C5030n.m52216a()) {
                c5030nM52003I.m52227a("AppLovinSdk", "Initializing SDK for maiden launch");
            }
            c5208vjM52064h0.m53209b(c5171uj2, Boolean.TRUE);
            c5208vjM52064h0.m53209b(C5171uj.f59660o, Boolean.valueOf(c4424h4M52087u.m48437j()));
        }
        C5171uj c5171uj3 = C5171uj.f59650e;
        String str3 = (String) c5208vjM52064h0.m53203a(c5171uj3, null);
        if (StringUtils.isValidString(str3)) {
            if (AppLovinSdk.VERSION_CODE > AbstractC5325yp.m54275f(str3)) {
                c5208vjM52064h0.m53209b(c5171uj3, AppLovinSdk.VERSION);
            }
        } else {
            c5208vjM52064h0.m53209b(c5171uj3, AppLovinSdk.VERSION);
        }
        m51997D().m49508a(C4540ka.f55765e, (Object) null, (Map) null, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public void m51942N0() {
        m51941M0();
        if (this.f58329f.isExceptionHandlerEnabled() && ((Boolean) m52027a(C5097sj.f59062u)).booleanValue()) {
            AppLovinExceptionHandler.shared().addSdk(this);
            AppLovinExceptionHandler.shared().enable();
        }
        int i3 = StringUtils.parseInt(this.f58329f.getExtraParameters().get("initialization_delay_ms"), ((Integer) m52027a(C5097sj.f58979j4)).intValue());
        C5137tm c5137tmM52066i0 = m52066i0();
        C4516jn c4516jn = new C4516jn(this, true, "scheduleAdLoadIntegrationErrorAuto", new Runnable() { // from class: com.applovin.impl.sdk.o0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58568b.m51935E0();
            }
        });
        C5137tm.b bVar = C5137tm.b.CORE;
        long j3 = i3;
        c5137tmM52066i0.m52700a(c4516jn, bVar, j3);
        m52066i0().m52700a(new C4516jn(this, true, "scheduleSdkInit", new Runnable() { // from class: com.applovin.impl.sdk.p0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58571b.m51936F0();
            }
        }), bVar, j3);
    }

    /* JADX INFO: renamed from: O */
    private Map m51943O() {
        try {
            return JsonUtils.toStringMap(new JSONObject((String) m52027a(C5097sj.f58987k4)));
        } catch (JSONException unused) {
            return Collections.emptyMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public void m51944P0() {
        C4176ag c4176agM52020U = m52020U();
        c4176agM52020U.m46068a(new d(c4176agM52020U));
    }

    /* JADX INFO: renamed from: a */
    public static C4858q m51945a(Context context) {
        if (f58291y0 == null) {
            synchronized (f58292z0) {
                try {
                    if (f58291y0 == null) {
                        f58291y0 = new C4858q(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f58291y0;
    }

    /* JADX INFO: renamed from: a */
    public static String m51947a(int i3) {
        return m51948a(i3, (List) null);
    }

    /* JADX INFO: renamed from: a */
    public static String m51948a(int i3, List list) {
        String string = m51984m().getResources().getString(i3);
        return list != null ? String.format(string, list.toArray()) : string;
    }

    /* JADX INFO: renamed from: a */
    public static String m51949a(String str) {
        return m51950a(str, (List) null);
    }

    /* JADX INFO: renamed from: a */
    public static String m51950a(String str, List list) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Context contextM51984m = m51984m();
        return m51948a(contextM51984m.getResources().getIdentifier(str, "string", contextM51984m.getPackageName()), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public List m51952a(JSONObject jSONObject) {
        List listAsList = Arrays.asList(JsonUtils.getString(jSONObject, "eaf", "").split(io.appmetrica.analytics.coreutils.internal.StringUtils.COMMA));
        ArrayList arrayList = new ArrayList(listAsList.size());
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            MaxAdFormat fromString = MaxAdFormat.formatFromString((String) it.next());
            if (fromString != null) {
                arrayList.add(fromString);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static void m51959b(Context context) {
        if (context == null) {
            return;
        }
        f58288v0 = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m51961b(AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        sdkInitializationListener.onSdkInitialized(this.f58348o0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void m51955a(AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfiguration) {
        m51941M0();
        this.f58329f.attachAppLovinSdk(this);
        String pluginVersion = appLovinSdkInitializationConfiguration.getPluginVersion();
        if (pluginVersion != null) {
            C5030n.m52222g("AppLovinSdk", "Setting plugin version: " + pluginVersion);
            m52061g0().m52658a(C5097sj.f58797K3, pluginVersion);
        }
        if (appLovinSdkInitializationConfiguration.isExceptionHandlerEnabled() && ((Boolean) m52027a(C5097sj.f59062u)).booleanValue()) {
            AppLovinExceptionHandler.shared().addSdk(this);
            AppLovinExceptionHandler.shared().enable();
        }
        C5137tm c5137tmM52066i0 = m52066i0();
        AbstractRunnableC5321yl abstractRunnableC5321yl = this.f58356s0;
        C5137tm.b bVar = C5137tm.b.CORE;
        c5137tmM52066i0.m52699a(abstractRunnableC5321yl, bVar);
        m52066i0().m52699a(this.f58358t0, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m51963b(String str) {
        m52061g0().m52658a(C5097sj.f58797K3, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m51964b(JSONObject jSONObject) {
        Iterator it = JsonUtils.getList(jSONObject, "error_messages", Collections.emptyList()).iterator();
        while (it.hasNext()) {
            C5030n.m52223h("AppLovinSdk", (String) it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m51967c(AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        sdkInitializationListener.onSdkInitialized(this.f58348o0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m51968c(String str) {
        m52076o0().m53603a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m51969c(JSONObject jSONObject) {
        this.f58325d = System.currentTimeMillis();
        AbstractC4313e4.m47470c(jSONObject, this);
        AbstractC4313e4.m47468b(jSONObject, this);
        AbstractC4313e4.m47460a(jSONObject, this);
        AbstractC4830pe.m50677f(jSONObject, this);
        AbstractC4830pe.m50675d(jSONObject, this);
        AbstractC4830pe.m50676e(jSONObject, this);
        AbstractC4830pe.m50678g(jSONObject, this);
    }

    /* JADX INFO: renamed from: d */
    private void m51970d() {
        C5137tm c5137tmM52066i0 = m52066i0();
        int i3 = this.f58340k0 + 1;
        this.f58340k0 = i3;
        c5137tmM52066i0.m52699a((AbstractRunnableC5321yl) new C4515jm(i3, this, new a()), C5137tm.b.CORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m51972d(AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        m52003I();
        if (C5030n.m52216a()) {
            m52003I().m52227a("AppLovinSdk", "Calling back publisher's initialization completion handler...");
        }
        sdkInitializationListener.onSdkInitialized(this.f58348o0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m51973d(String str) {
        if (AbstractC5325yp.m54263c(this)) {
            throw new IllegalStateException(str);
        }
        HashMap map = new HashMap();
        map.put("details", AppLovinMediationProvider.ADMOB);
        map.put("error_message", str);
        m51997D().m49510a(C4540ka.f55754V, "adapterVersionMismatch", (Map) map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m51975e(String str) {
        m52003I();
        if (C5030n.m52216a()) {
            m52003I().m52227a("AppLovinSdk", str);
        }
        m52066i0().m52697a(new C5100sm(this));
    }

    /* JADX INFO: renamed from: l */
    public static long m51982l() {
        return f58289w0;
    }

    /* JADX INFO: renamed from: m */
    public static Context m51984m() {
        return f58288v0;
    }

    /* JADX INFO: renamed from: w0 */
    public static boolean m51993w0() {
        return f58290x0;
    }

    /* JADX INFO: renamed from: A */
    public C5024l m51994A() {
        Object c5024l = this.f58293A.get();
        if (c5024l == null) {
            synchronized (this.f58293A) {
                try {
                    c5024l = this.f58293A.get();
                    if (c5024l == null) {
                        c5024l = new C5024l(this);
                        this.f58293A.set(c5024l);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5024l == this.f58293A) {
            c5024l = null;
        }
        return (C5024l) c5024l;
    }

    /* JADX INFO: renamed from: B */
    public C5027m m51995B() {
        Object c5027m = this.f58295C.get();
        if (c5027m == null) {
            synchronized (this.f58295C) {
                try {
                    c5027m = this.f58295C.get();
                    if (c5027m == null) {
                        c5027m = new C5027m(this);
                        this.f58295C.set(c5027m);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5027m == this.f58295C) {
            c5027m = null;
        }
        return (C5027m) c5027m;
    }

    /* JADX INFO: renamed from: C */
    public C4243ca m51996C() {
        Object c4243ca = this.f58355s.get();
        if (c4243ca == null) {
            synchronized (this.f58355s) {
                try {
                    c4243ca = this.f58355s.get();
                    if (c4243ca == null) {
                        c4243ca = new C4243ca(this);
                        this.f58355s.set(c4243ca);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c4243ca == this.f58355s) {
            c4243ca = null;
        }
        return (C4243ca) c4243ca;
    }

    /* JADX INFO: renamed from: D */
    public C4577la m51997D() {
        return this.f58347o;
    }

    /* JADX INFO: renamed from: E */
    public C4246cd m51998E() {
        Object c4246cd = this.f58315W.get();
        if (c4246cd == null) {
            synchronized (this.f58315W) {
                try {
                    c4246cd = this.f58315W.get();
                    if (c4246cd == null) {
                        c4246cd = new C4246cd(this);
                        this.f58315W.set(c4246cd);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c4246cd == this.f58315W) {
            c4246cd = null;
        }
        return (C4246cd) c4246cd;
    }

    /* JADX INFO: renamed from: F */
    public Activity m51999F() {
        WeakReference weakReference = this.f58321b;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: G */
    public AppLovinSdkInitializationConfiguration m52000G() {
        return this.f58344m0;
    }

    /* JADX INFO: renamed from: H */
    public long m52001H() {
        return this.f58323c;
    }

    /* JADX INFO: renamed from: H0 */
    public void m52002H0() {
        final AppLovinSdk.SdkInitializationListener sdkInitializationListener;
        if (m52087u().m48436i() || (sdkInitializationListener = this.f58350p0) == null) {
            return;
        }
        if (m52084s0()) {
            this.f58350p0 = null;
            this.f58352q0 = null;
            m52005K().m49986a(MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS);
        } else {
            if (this.f58352q0 == sdkInitializationListener) {
                return;
            }
            m52005K().m49986a(MaxAdapter.InitializationStatus.INITIALIZED_FAILURE);
            if (((Boolean) m52027a(C5097sj.f59038r)).booleanValue()) {
                this.f58350p0 = null;
            } else {
                this.f58352q0 = sdkInitializationListener;
            }
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.t0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58599b.m51972d(sdkInitializationListener);
            }
        }, Math.max(0L, ((Long) m52027a(C5097sj.f59046s)).longValue()));
    }

    /* JADX INFO: renamed from: I */
    public C5030n m52003I() {
        return this.f58345n;
    }

    /* JADX INFO: renamed from: J */
    public C4666d m52004J() {
        Object c4666d = this.f58320a0.get();
        if (c4666d == null) {
            synchronized (this.f58320a0) {
                try {
                    c4666d = this.f58320a0.get();
                    if (c4666d == null) {
                        c4666d = new C4666d(this);
                        this.f58320a0.set(c4666d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c4666d == this.f58320a0) {
            c4666d = null;
        }
        return (C4666d) c4666d;
    }

    /* JADX INFO: renamed from: K */
    public C4676e m52005K() {
        Object c4676e = this.f58313U.get();
        if (c4676e == null) {
            synchronized (this.f58313U) {
                try {
                    c4676e = this.f58313U.get();
                    if (c4676e == null) {
                        c4676e = new C4676e(this);
                        this.f58313U.set(c4676e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c4676e == this.f58313U) {
            c4676e = null;
        }
        return (C4676e) c4676e;
    }

    /* JADX INFO: renamed from: L */
    public C4678f m52006L() {
        Object c4678f = this.f58312T.get();
        if (c4678f == null) {
            synchronized (this.f58312T) {
                try {
                    c4678f = this.f58312T.get();
                    if (c4678f == null) {
                        c4678f = new C4678f(this);
                        this.f58312T.set(c4678f);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c4678f == this.f58312T) {
            c4678f = null;
        }
        return (C4678f) c4678f;
    }

    /* JADX INFO: renamed from: L0 */
    public void m52007L0() {
        m52079q().m51917a();
    }

    /* JADX INFO: renamed from: M */
    public C5129te m52008M() {
        Object c5129te = this.f58317Y.get();
        if (c5129te == null) {
            synchronized (this.f58317Y) {
                try {
                    c5129te = this.f58317Y.get();
                    if (c5129te == null) {
                        c5129te = new C5129te(this);
                        this.f58317Y.set(c5129te);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5129te == this.f58317Y) {
            c5129te = null;
        }
        return (C5129te) c5129te;
    }

    /* JADX INFO: renamed from: N */
    public String m52009N() {
        String str = (String) m52028a(C5171uj.f59640I);
        return StringUtils.isValidString(str) ? str : this.f58333h;
    }

    /* JADX INFO: renamed from: O0 */
    public void m52010O0() {
        synchronized (this.f58326d0) {
            this.f58332g0 = true;
            m52066i0().m52708f();
            m51970d();
        }
    }

    /* JADX INFO: renamed from: P */
    public MediationServiceImpl m52011P() {
        Object mediationServiceImpl = this.f58314V.get();
        if (mediationServiceImpl == null) {
            synchronized (this.f58314V) {
                try {
                    mediationServiceImpl = this.f58314V.get();
                    if (mediationServiceImpl == null) {
                        mediationServiceImpl = new MediationServiceImpl(this);
                        this.f58314V.set(mediationServiceImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (mediationServiceImpl == this.f58314V) {
            mediationServiceImpl = null;
        }
        return (MediationServiceImpl) mediationServiceImpl;
    }

    /* JADX INFO: renamed from: Q */
    public C5277xe m52012Q() {
        Object c5277xe = this.f58357t.get();
        if (c5277xe == null) {
            synchronized (this.f58357t) {
                try {
                    c5277xe = this.f58357t.get();
                    if (c5277xe == null) {
                        c5277xe = new C5277xe(this);
                        this.f58357t.set(c5277xe);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5277xe == this.f58357t) {
            c5277xe = null;
        }
        return (C5277xe) c5277xe;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m52013Q0() {
        C5030n.m52223h("AppLovinSdk", "Resetting SDK state...");
        C4243ca c4243caM51996C = m51996C();
        C4207ba c4207ba = C4207ba.f53309l;
        long jM46807b = c4243caM51996C.m46807b(c4207ba);
        m52061g0().m52657a();
        m52061g0().m52664e();
        m51996C().m46805a();
        m51996C().m46809b(c4207ba, jM46807b + 1);
        if (this.f58328e0.compareAndSet(true, false)) {
            m52010O0();
        } else {
            this.f58328e0.set(true);
        }
    }

    /* JADX INFO: renamed from: R */
    public C5314ye m52014R() {
        Object c5314ye = this.f58316X.get();
        if (c5314ye == null) {
            synchronized (this.f58316X) {
                try {
                    c5314ye = this.f58316X.get();
                    if (c5314ye == null) {
                        c5314ye = new C5314ye();
                        this.f58316X.set(c5314ye);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5314ye == this.f58316X) {
            c5314ye = null;
        }
        return (C5314ye) c5314ye;
    }

    /* JADX INFO: renamed from: R0 */
    public void m52015R0() {
        if (StringUtils.isValidString(this.f58342l0)) {
            return;
        }
        this.f58342l0 = AppLovinMediationProvider.MAX;
        m52003I();
        if (C5030n.m52216a()) {
            m52003I().m52227a("AppLovinSdk", "Detected mediation provider: MAX");
        }
    }

    /* JADX INFO: renamed from: S */
    public C5060o m52016S() {
        Object c5060o = this.f58318Z.get();
        if (c5060o == null) {
            synchronized (this.f58318Z) {
                try {
                    c5060o = this.f58318Z.get();
                    if (c5060o == null) {
                        c5060o = new C5060o(this);
                        this.f58318Z.set(c5060o);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5060o == this.f58318Z) {
            c5060o = null;
        }
        return (C5060o) c5060o;
    }

    /* JADX INFO: renamed from: S0 */
    public void m52017S0() {
        m52089v().m53708n();
    }

    /* JADX INFO: renamed from: T */
    public AppLovinNativeAdService m52018T() {
        Object appLovinNativeAdService = this.f58337j.get();
        if (appLovinNativeAdService == null) {
            synchronized (this.f58337j) {
                try {
                    appLovinNativeAdService = this.f58337j.get();
                    if (appLovinNativeAdService == null) {
                        appLovinNativeAdService = new AppLovinNativeAdService(this);
                        this.f58337j.set(appLovinNativeAdService);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (appLovinNativeAdService == this.f58337j) {
            appLovinNativeAdService = null;
        }
        return (AppLovinNativeAdService) appLovinNativeAdService;
    }

    /* JADX INFO: renamed from: T0 */
    public void m52019T0() {
        m52039a((Map) null);
    }

    /* JADX INFO: renamed from: U */
    public C4176ag m52020U() {
        Object c4176ag = this.f58298F.get();
        if (c4176ag == null) {
            synchronized (this.f58298F) {
                try {
                    c4176ag = this.f58298F.get();
                    if (c4176ag == null) {
                        c4176ag = new C4176ag(m51984m());
                        this.f58298F.set(c4176ag);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c4176ag == this.f58298F) {
            c4176ag = null;
        }
        return (C4176ag) c4176ag;
    }

    /* JADX INFO: renamed from: U0 */
    public void m52021U0() {
        if (AppLovinMediationProvider.ADMOB.equalsIgnoreCase(this.f58333h) && ((Boolean) m52027a(C5097sj.f58804L3)).booleanValue()) {
            String str = (String) m52027a(C5097sj.f58797K3);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            String str2 = AppLovinSdk.VERSION;
            sb.append(str2);
            sb.append(".");
            if (str.startsWith(sb.toString())) {
                return;
            }
            final String str3 = "Mismatched AdMob adapter (" + str + ") and AppLovin SDK (" + str2 + ") versions detected, which may cause compatibility issues.";
            C5030n.m52223h("AppLovinSdk", str3);
            AppLovinSdkUtils.runOnUiThread(true, new Runnable() { // from class: com.applovin.impl.sdk.j0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58370b.m51973d(str3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: V */
    public C4832pg m52022V() {
        Object c4832pg = this.f58305M.get();
        if (c4832pg == null) {
            synchronized (this.f58305M) {
                try {
                    c4832pg = this.f58305M.get();
                    if (c4832pg == null) {
                        c4832pg = new C4832pg(this);
                        this.f58305M.set(c4832pg);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c4832pg == this.f58305M) {
            c4832pg = null;
        }
        return (C4832pg) c4832pg;
    }

    /* JADX INFO: renamed from: W */
    public C5053b m52023W() {
        Object c5053b = this.f58310R.get();
        if (c5053b == null) {
            synchronized (this.f58310R) {
                try {
                    c5053b = this.f58310R.get();
                    if (c5053b == null) {
                        c5053b = new C5053b(this);
                        this.f58310R.set(c5053b);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5053b == this.f58310R) {
            c5053b = null;
        }
        return (C5053b) c5053b;
    }

    /* JADX INFO: renamed from: X */
    public PostbackServiceImpl m52024X() {
        Object postbackServiceImpl = this.f58309Q.get();
        if (postbackServiceImpl == null) {
            synchronized (this.f58309Q) {
                try {
                    postbackServiceImpl = this.f58309Q.get();
                    if (postbackServiceImpl == null) {
                        postbackServiceImpl = new PostbackServiceImpl(this);
                        this.f58309Q.set(postbackServiceImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (postbackServiceImpl == this.f58309Q) {
            postbackServiceImpl = null;
        }
        return (PostbackServiceImpl) postbackServiceImpl;
    }

    /* JADX INFO: renamed from: Y */
    public C5064q m52025Y() {
        Object objM51938I0 = this.f58360v.get();
        if (objM51938I0 == null) {
            synchronized (this.f58360v) {
                try {
                    objM51938I0 = this.f58360v.get();
                    if (objM51938I0 == null) {
                        objM51938I0 = m51938I0();
                        if (objM51938I0 == null) {
                            objM51938I0 = this.f58360v;
                        }
                        this.f58360v.set(objM51938I0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (objM51938I0 == this.f58360v) {
            objM51938I0 = null;
        }
        return (C5064q) objM51938I0;
    }

    /* JADX INFO: renamed from: Z */
    public String m52026Z() {
        return m52076o0().m53602a();
    }

    /* JADX INFO: renamed from: a */
    public Object m52027a(C5097sj c5097sj) {
        return m52061g0().m52656a(c5097sj);
    }

    /* JADX INFO: renamed from: a */
    public Object m52028a(C5171uj c5171uj) {
        return m52029a(c5171uj, (Object) null);
    }

    /* JADX INFO: renamed from: a */
    public Object m52029a(C5171uj c5171uj, Object obj) {
        return m52064h0().m53203a(c5171uj, obj);
    }

    /* JADX INFO: renamed from: a */
    public Object m52030a(String str, Object obj, Class cls, SharedPreferences sharedPreferences) {
        return C5208vj.m53197a(str, obj, cls, sharedPreferences);
    }

    /* JADX INFO: renamed from: a */
    public void m52031a() {
        String str = (String) m52064h0().m53203a(C5171uj.f59650e, null);
        if (StringUtils.isValidString(str)) {
            if (AppLovinSdk.VERSION_CODE < AbstractC5325yp.m54275f(str)) {
                C5030n.m52223h("AppLovinSdk", "Current version (" + AppLovinSdk.VERSION + ") is older than earlier installed version (" + str + "), which may cause compatibility issues.");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52032a(SharedPreferences sharedPreferences) {
        m52064h0().m53205a(sharedPreferences);
    }

    /* JADX INFO: renamed from: a */
    public void m52033a(C4793oe c4793oe) {
        if (m52066i0().m52706d()) {
            return;
        }
        List listM52049c = m52049c(AbstractC5166ue.f59569D6);
        if (listM52049c.size() <= 0 || !m52005K().m49983a().containsAll(listM52049c)) {
            return;
        }
        m52003I();
        if (C5030n.m52216a()) {
            m52003I().m52227a("AppLovinSdk", "All required adapters initialized");
        }
        m52066i0().m52707e();
        m52002H0();
    }

    /* JADX INFO: renamed from: a */
    public void m52034a(final AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        if (!m52084s0()) {
            this.f58350p0 = sdkInitializationListener;
        } else if (sdkInitializationListener != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.q0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58584b.m51967c(sdkInitializationListener);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52035a(AppLovinSdk appLovinSdk) {
        this.f58343m = appLovinSdk;
    }

    /* JADX INFO: renamed from: a */
    public void m52036a(final AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfiguration, final AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        if (this.f58354r0.get()) {
            C5030n.m52223h("AppLovinSdk", "Invalid initialization process: please remove the applovin.sdk.key entry from your AndroidManifest.xml and set your SDK key with the AppLovinSdkInitializationConfiguration object. Then initialize the SDK as soon as possible with \"AppLovinSdk#initialize(AppLovinSdkInitializationConfiguration, AppLovinSdk.SdkInitializationListener)\" before accessing any SDK fields or APIs.");
            m51997D().m49509a(C4540ka.f55754V, "legacy_init_already");
            if (AbstractC5325yp.m54263c(this)) {
                throw new IllegalStateException("Invalid initialization process: please remove the applovin.sdk.key entry from your AndroidManifest.xml and set your SDK key with the AppLovinSdkInitializationConfiguration object. Then initialize the SDK as soon as possible with \"AppLovinSdk#initialize(AppLovinSdkInitializationConfiguration, AppLovinSdk.SdkInitializationListener)\" before accessing any SDK fields or APIs.");
            }
            return;
        }
        synchronized (this.f58346n0) {
            try {
                if (this.f58344m0 == null) {
                    this.f58344m0 = appLovinSdkInitializationConfiguration;
                    this.f58350p0 = sdkInitializationListener;
                    this.f58319a = appLovinSdkInitializationConfiguration.getSdkKey();
                    this.f58333h = appLovinSdkInitializationConfiguration.getMediationProvider();
                    this.f58331g = appLovinSdkInitializationConfiguration.getSegmentCollection();
                    AbstractC5325yp.m54224a(new Runnable() { // from class: com.applovin.impl.sdk.k0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f58391b.m51955a(appLovinSdkInitializationConfiguration);
                        }
                    });
                    return;
                }
                C5030n.m52223h("AppLovinSdk", "AppLovin SDK already initialized with configuration: " + this.f58344m0 + ". Ignoring the provided initialization configuration.");
                if (!m52084s0() || sdkInitializationListener == null) {
                    return;
                }
                AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.y0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58638b.m51961b(sdkInitializationListener);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52037a(String str, AppLovinSdkSettings appLovinSdkSettings) {
        m52093x0().set(true);
        this.f58319a = str;
        this.f58329f = appLovinSdkSettings;
        if (TextUtils.isEmpty(str)) {
            C5030n.m52223h("AppLovinSdk", "Unable to find AppLovin SDK key. Please add  meta-data android:name=\"applovin.sdk.key\" android:value=\"YOUR_SDK_KEY_HERE\" into AndroidManifest.xml.");
            C5030n.m52223h("AppLovinSdk", "Called with an invalid SDK key from: " + Log.getStackTraceString(new Throwable("")));
        }
        AbstractC5325yp.m54224a(new Runnable() { // from class: com.applovin.impl.sdk.u0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58604b.m51942N0();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m52038a(String str, Object obj, SharedPreferences.Editor editor) {
        m52064h0().m53206a(str, obj, editor);
    }

    /* JADX INFO: renamed from: a */
    public void m52039a(Map map) {
        m52008M().m52643a(map);
    }

    /* JADX INFO: renamed from: a */
    public void m52040a(boolean z2) {
        synchronized (this.f58326d0) {
            this.f58332g0 = false;
            this.f58334h0 = z2;
        }
        if (z2) {
            List listM52049c = m52049c(AbstractC5166ue.f59569D6);
            if (listM52049c.isEmpty()) {
                m52066i0().m52707e();
                m52002H0();
                return;
            }
            Long l2 = (Long) m52027a(AbstractC5166ue.f59571E6);
            C4516jn c4516jn = new C4516jn(this, true, "timeoutInitAdapters", new Runnable() { // from class: com.applovin.impl.sdk.l0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58401b.m51931A0();
                }
            });
            m52003I();
            if (C5030n.m52216a()) {
                m52003I().m52227a("AppLovinSdk", "Waiting for required adapters to init: " + listM52049c + " - timing out in " + l2 + "ms...");
            }
            m52066i0().m52701a(c4516jn, C5137tm.b.TIMEOUT, l2.longValue(), true);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m52041a(C5097sj c5097sj, MaxAdFormat maxAdFormat) {
        return m52046b(c5097sj).contains(maxAdFormat);
    }

    /* JADX INFO: renamed from: a */
    public boolean m52042a(MaxAdFormat maxAdFormat) {
        List list = this.f58324c0;
        return (list == null || list.size() <= 0 || this.f58324c0.contains(maxAdFormat)) ? false : true;
    }

    /* JADX INFO: renamed from: a0 */
    public String m52043a0() {
        return this.f58319a;
    }

    /* JADX INFO: renamed from: b */
    public Object m52044b(C5171uj c5171uj) {
        return m52064h0().m53202a(c5171uj);
    }

    /* JADX INFO: renamed from: b */
    public String m52045b() {
        if (StringUtils.isValidString(this.f58342l0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Map mapM51943O = m51943O();
        List listM52049c = m52049c(C5097sj.f59003m4);
        Boolean bool = (Boolean) m52027a(C5097sj.f59011n4);
        if (mapM51943O.isEmpty() && !bool.booleanValue()) {
            return null;
        }
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            Integer numValueOf = (Integer) m52027a(C5097sj.f58995l4);
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (numValueOf.intValue() <= 0) {
                    break;
                }
                String className = stackTraceElement.getClassName();
                Iterator it = listM52049c.iterator();
                do {
                    if (!it.hasNext()) {
                        for (Map.Entry entry : mapM51943O.entrySet()) {
                            if (className.startsWith((String) entry.getKey())) {
                                this.f58342l0 = (String) entry.getValue();
                                m52003I();
                                if (C5030n.m52216a()) {
                                    m52003I().m52227a("AppLovinSdk", "Detected mediation provider: " + this.f58342l0);
                                }
                                return null;
                            }
                        }
                        if (bool.booleanValue()) {
                            arrayList.add(className);
                        }
                        numValueOf = Integer.valueOf(numValueOf.intValue() - 1);
                        break;
                    }
                } while (!className.startsWith((String) it.next()));
            }
        } catch (Throwable th) {
            m51997D().m49517a("AppLovinSdk", "detectMediationProvider", th);
        }
        this.f58342l0 = "unknown";
        m52003I();
        if (C5030n.m52216a()) {
            m52003I().m52234k("AppLovinSdk", "Unable to detect mediation provider");
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        String strJoin = StringUtils.join(io.appmetrica.analytics.coreutils.internal.StringUtils.COMMA, arrayList);
        if (!((Boolean) m52027a(C5097sj.f59019o4)).booleanValue()) {
            return strJoin;
        }
        m51997D().m49510a(C4540ka.f55763d, "detectMediationProvider", (Map) CollectionUtils.hashMap("details", strJoin));
        return null;
    }

    /* JADX INFO: renamed from: b */
    public List m52046b(C5097sj c5097sj) {
        return m52061g0().m52660b(c5097sj);
    }

    /* JADX INFO: renamed from: b */
    public void m52047b(C5171uj c5171uj, Object obj) {
        m52064h0().m53209b(c5171uj, obj);
    }

    /* JADX INFO: renamed from: b0 */
    public MaxSegmentCollectionImpl m52048b0() {
        return (MaxSegmentCollectionImpl) this.f58331g;
    }

    /* JADX INFO: renamed from: c */
    public List m52049c(C5097sj c5097sj) {
        return m52061g0().m52661c(c5097sj);
    }

    /* JADX INFO: renamed from: c */
    public void m52050c() {
        synchronized (this.f58326d0) {
            try {
                if (!this.f58332g0 && !this.f58334h0) {
                    m52010O0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m52051c(C5171uj c5171uj) {
        m52064h0().m53208b(c5171uj);
    }

    /* JADX INFO: renamed from: c0 */
    public Map m52052c0() {
        MaxSegmentCollectionImpl maxSegmentCollectionImplM52048b0 = m52048b0();
        if (maxSegmentCollectionImplM52048b0 == null) {
            return null;
        }
        return maxSegmentCollectionImplM52048b0.getJsonData();
    }

    /* JADX INFO: renamed from: d0 */
    public C4798oj m52053d0() {
        Object c4798oj = this.f58300H.get();
        if (c4798oj == null) {
            synchronized (this.f58300H) {
                try {
                    c4798oj = this.f58300H.get();
                    if (c4798oj == null) {
                        c4798oj = new C4798oj(this);
                        this.f58300H.set(c4798oj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c4798oj == this.f58300H) {
            c4798oj = null;
        }
        return (C4798oj) c4798oj;
    }

    /* JADX INFO: renamed from: e */
    public C4858q m52054e() {
        return m51945a(f58288v0);
    }

    /* JADX INFO: renamed from: e0 */
    public SessionTracker m52055e0() {
        Object sessionTracker = this.f58294B.get();
        if (sessionTracker == null) {
            synchronized (this.f58294B) {
                try {
                    sessionTracker = this.f58294B.get();
                    if (sessionTracker == null) {
                        sessionTracker = new SessionTracker(this);
                        this.f58294B.set(sessionTracker);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (sessionTracker == this.f58294B) {
            sessionTracker = null;
        }
        return (SessionTracker) sessionTracker;
    }

    /* JADX INFO: renamed from: f */
    public C4958a m52056f() {
        Object c4958a = this.f58364z.get();
        if (c4958a == null) {
            synchronized (this.f58364z) {
                try {
                    c4958a = this.f58364z.get();
                    if (c4958a == null) {
                        c4958a = new C4958a(this);
                        this.f58364z.set(c4958a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c4958a == this.f58364z) {
            c4958a = null;
        }
        return (C4958a) c4958a;
    }

    /* JADX INFO: renamed from: f */
    public void m52057f(String str) {
        m52003I();
        if (C5030n.m52216a()) {
            m52003I().m52227a("AppLovinSdk", "setMediationProvider(mediationProvider=" + str + ")");
        }
        if (str == null || (!str.isEmpty() && str.length() <= 64 && StringUtils.isAlphaNumeric(str))) {
            this.f58333h = str;
            if (AbstractC5325yp.m54279h()) {
                AbstractC5325yp.m54224a(new Runnable() { // from class: com.applovin.impl.sdk.n0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58421b.m51937G0();
                    }
                });
                return;
            } else {
                m52051c(C5171uj.f59640I);
                return;
            }
        }
        C5030n.m52223h("AppLovinSdk", "Mediation provider set to invalid value: " + str + ". Please use a valid mediation provider (e.g., AppLovinMediationProvider.MAX)");
    }

    /* JADX INFO: renamed from: f0 */
    public AppLovinSdkSettings m52058f0() {
        return this.f58329f;
    }

    /* JADX INFO: renamed from: g */
    public C5000d m52059g() {
        Object c5000d = this.f58308P.get();
        if (c5000d == null) {
            synchronized (this.f58308P) {
                try {
                    c5000d = this.f58308P.get();
                    if (c5000d == null) {
                        c5000d = new C5000d(this);
                        this.f58308P.set(c5000d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5000d == this.f58308P) {
            c5000d = null;
        }
        return (C5000d) c5000d;
    }

    /* JADX INFO: renamed from: g */
    public void m52060g(final String str) {
        C5030n.m52222g("AppLovinSdk", "Setting plugin version: " + str);
        if (AbstractC5325yp.m54279h()) {
            AbstractC5325yp.m54224a(new Runnable() { // from class: com.applovin.impl.sdk.r0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58589b.m51963b(str);
                }
            });
        } else {
            m52061g0().m52658a(C5097sj.f58797K3, str);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public C5134tj m52061g0() {
        Object c5134tj = this.f58351q.get();
        if (c5134tj == null) {
            synchronized (this.f58351q) {
                try {
                    c5134tj = this.f58351q.get();
                    if (c5134tj == null) {
                        c5134tj = new C5134tj(this);
                        this.f58351q.set(c5134tj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5134tj == this.f58351q) {
            c5134tj = null;
        }
        return (C5134tj) c5134tj;
    }

    /* JADX INFO: renamed from: h */
    public C5003e m52062h() {
        Object c5003e = this.f58363y.get();
        if (c5003e == null) {
            synchronized (this.f58363y) {
                try {
                    c5003e = this.f58363y.get();
                    if (c5003e == null) {
                        c5003e = new C5003e(this);
                        this.f58363y.set(c5003e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5003e == this.f58363y) {
            c5003e = null;
        }
        return (C5003e) c5003e;
    }

    /* JADX INFO: renamed from: h */
    public void m52063h(final String str) {
        m52003I();
        if (C5030n.m52216a()) {
            m52003I().m52227a("AppLovinSdk", "Setting user id: " + str);
        }
        if (StringUtils.isValidString(str) && str.length() > AbstractC5325yp.m54244b(8)) {
            C5030n.m52223h("AppLovinSdk", "Provided user id longer than supported (" + str.length() + " bytes, " + AbstractC5325yp.m54244b(8) + " maximum)");
        }
        if (AbstractC5325yp.m54279h()) {
            AbstractC5325yp.m54224a(new Runnable() { // from class: com.applovin.impl.sdk.x0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58632b.m51968c(str);
                }
            });
        } else {
            m52076o0().m53603a(str);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public C5208vj m52064h0() {
        Object c5208vj = this.f58361w.get();
        if (c5208vj == null) {
            synchronized (this.f58361w) {
                try {
                    c5208vj = this.f58361w.get();
                    if (c5208vj == null) {
                        c5208vj = new C5208vj(this);
                        this.f58361w.set(c5208vj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5208vj == this.f58361w) {
            c5208vj = null;
        }
        return (C5208vj) c5208vj;
    }

    /* JADX INFO: renamed from: i */
    public C5188v m52065i() {
        Object c5188v = this.f58311S.get();
        if (c5188v == null) {
            synchronized (this.f58311S) {
                try {
                    c5188v = this.f58311S.get();
                    if (c5188v == null) {
                        c5188v = new C5188v(this);
                        this.f58311S.set(c5188v);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5188v == this.f58311S) {
            c5188v = null;
        }
        return (C5188v) c5188v;
    }

    /* JADX INFO: renamed from: i0 */
    public C5137tm m52066i0() {
        Object c5137tm = this.f58349p.get();
        if (c5137tm == null) {
            synchronized (this.f58349p) {
                try {
                    c5137tm = this.f58349p.get();
                    if (c5137tm == null) {
                        c5137tm = new C5137tm(this);
                        this.f58349p.set(c5137tm);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5137tm == this.f58349p) {
            c5137tm = null;
        }
        return (C5137tm) c5137tm;
    }

    /* JADX INFO: renamed from: j */
    public AppLovinAdServiceImpl m52067j() {
        Object appLovinAdServiceImpl = this.f58335i.get();
        if (appLovinAdServiceImpl == null) {
            synchronized (this.f58335i) {
                try {
                    appLovinAdServiceImpl = this.f58335i.get();
                    if (appLovinAdServiceImpl == null) {
                        appLovinAdServiceImpl = new AppLovinAdServiceImpl(this);
                        this.f58335i.set(appLovinAdServiceImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (appLovinAdServiceImpl == this.f58335i) {
            appLovinAdServiceImpl = null;
        }
        return (AppLovinAdServiceImpl) appLovinAdServiceImpl;
    }

    /* JADX INFO: renamed from: j0 */
    public SharedPreferencesOnSharedPreferenceChangeListenerC4882qn m52068j0() {
        Object sharedPreferencesOnSharedPreferenceChangeListenerC4882qn = this.f58303K.get();
        if (sharedPreferencesOnSharedPreferenceChangeListenerC4882qn == null) {
            synchronized (this.f58303K) {
                try {
                    sharedPreferencesOnSharedPreferenceChangeListenerC4882qn = this.f58303K.get();
                    if (sharedPreferencesOnSharedPreferenceChangeListenerC4882qn == null) {
                        sharedPreferencesOnSharedPreferenceChangeListenerC4882qn = new SharedPreferencesOnSharedPreferenceChangeListenerC4882qn(this);
                        this.f58303K.set(sharedPreferencesOnSharedPreferenceChangeListenerC4882qn);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (sharedPreferencesOnSharedPreferenceChangeListenerC4882qn == this.f58303K) {
            sharedPreferencesOnSharedPreferenceChangeListenerC4882qn = null;
        }
        return (SharedPreferencesOnSharedPreferenceChangeListenerC4882qn) sharedPreferencesOnSharedPreferenceChangeListenerC4882qn;
    }

    /* JADX INFO: renamed from: k */
    public C5009g m52069k() {
        Object c5009g = this.f58296D.get();
        if (c5009g == null) {
            synchronized (this.f58296D) {
                try {
                    c5009g = this.f58296D.get();
                    if (c5009g == null) {
                        c5009g = new C5009g(this);
                        this.f58296D.set(c5009g);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5009g == this.f58296D) {
            c5009g = null;
        }
        return (C5009g) c5009g;
    }

    /* JADX INFO: renamed from: k0 */
    public C5249wn m52070k0() {
        Object c5249wn = this.f58322b0.get();
        if (c5249wn == null) {
            synchronized (this.f58322b0) {
                try {
                    c5249wn = this.f58322b0.get();
                    if (c5249wn == null) {
                        c5249wn = new C5249wn(this);
                        this.f58322b0.set(c5249wn);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5249wn == this.f58322b0) {
            c5249wn = null;
        }
        return (C5249wn) c5249wn;
    }

    /* JADX INFO: renamed from: l0 */
    public long m52071l0() {
        if (this.f58325d == 0) {
            return -1L;
        }
        return System.currentTimeMillis() - this.f58325d;
    }

    /* JADX INFO: renamed from: m0 */
    public Activity m52072m0() {
        Activity activityM50754b = m51945a(m51984m()).m50754b();
        return activityM50754b != null ? activityM50754b : m51999F();
    }

    /* JADX INFO: renamed from: n */
    public ArrayService m52073n() {
        Object arrayService = this.f58306N.get();
        if (arrayService == null) {
            synchronized (this.f58306N) {
                try {
                    arrayService = this.f58306N.get();
                    if (arrayService == null) {
                        arrayService = new ArrayService(this);
                        this.f58306N.set(arrayService);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (arrayService == this.f58306N) {
            arrayService = null;
        }
        return (ArrayService) arrayService;
    }

    /* JADX INFO: renamed from: n0 */
    public String m52074n0() {
        return m52076o0().m53605c();
    }

    /* JADX INFO: renamed from: o */
    public C5012h m52075o() {
        Object c5012h = this.f58301I.get();
        if (c5012h == null) {
            synchronized (this.f58301I) {
                try {
                    c5012h = this.f58301I.get();
                    if (c5012h == null) {
                        c5012h = new C5012h(this);
                        this.f58301I.set(c5012h);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5012h == this.f58301I) {
            c5012h = null;
        }
        return (C5012h) c5012h;
    }

    /* JADX INFO: renamed from: o0 */
    public C5251wp m52076o0() {
        Object c5251wp = this.f58362x.get();
        if (c5251wp == null) {
            synchronized (this.f58362x) {
                try {
                    c5251wp = this.f58362x.get();
                    if (c5251wp == null) {
                        c5251wp = new C5251wp(this);
                        this.f58362x.set(c5251wp);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5251wp == this.f58362x) {
            c5251wp = null;
        }
        return (C5251wp) c5251wp;
    }

    /* JADX INFO: renamed from: p */
    public CmpServiceImpl m52077p() {
        Object cmpServiceImpl = this.f58341l.get();
        if (cmpServiceImpl == null) {
            synchronized (this.f58341l) {
                try {
                    cmpServiceImpl = this.f58341l.get();
                    if (cmpServiceImpl == null) {
                        cmpServiceImpl = new CmpServiceImpl(this);
                        this.f58341l.set(cmpServiceImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (cmpServiceImpl == this.f58341l) {
            cmpServiceImpl = null;
        }
        return (CmpServiceImpl) cmpServiceImpl;
    }

    /* JADX INFO: renamed from: p0 */
    public C4886qr m52078p0() {
        Object c4886qr = this.f58297E.get();
        if (c4886qr == null) {
            synchronized (this.f58297E) {
                try {
                    c4886qr = this.f58297E.get();
                    if (c4886qr == null) {
                        c4886qr = new C4886qr(this);
                        this.f58297E.set(c4886qr);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c4886qr == this.f58297E) {
            c4886qr = null;
        }
        return (C4886qr) c4886qr;
    }

    /* JADX INFO: renamed from: q */
    public C5015i m52079q() {
        Object c5015i = this.f58299G.get();
        if (c5015i == null) {
            synchronized (this.f58299G) {
                try {
                    c5015i = this.f58299G.get();
                    if (c5015i == null) {
                        c5015i = new C5015i(this);
                        this.f58299G.set(c5015i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5015i == this.f58299G) {
            c5015i = null;
        }
        return (C5015i) c5015i;
    }

    /* JADX INFO: renamed from: q0 */
    public AppLovinSdk m52080q0() {
        return this.f58343m;
    }

    /* JADX INFO: renamed from: r */
    public String m52081r() {
        return m52076o0().m53604b();
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m52082r0() {
        return this.f58338j0;
    }

    /* JADX INFO: renamed from: s */
    public AppLovinSdkConfiguration m52083s() {
        return this.f58348o0;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m52084s0() {
        boolean z2;
        synchronized (this.f58326d0) {
            z2 = this.f58334h0;
        }
        return z2;
    }

    /* JADX INFO: renamed from: t */
    public C4276d4 m52085t() {
        Object c4276d4 = this.f58353r.get();
        if (c4276d4 == null) {
            synchronized (this.f58353r) {
                try {
                    c4276d4 = this.f58353r.get();
                    if (c4276d4 == null) {
                        c4276d4 = new C4276d4(this);
                        this.f58353r.set(c4276d4);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c4276d4 == this.f58353r) {
            c4276d4 = null;
        }
        return (C4276d4) c4276d4;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m52086t0() {
        return this.f58336i0;
    }

    public String toString() {
        return "CoreSdk{sdkKey='" + this.f58319a + "', enabled=" + this.f58334h0 + ", isFirstSession=" + this.f58336i0 + '}';
    }

    /* JADX INFO: renamed from: u */
    public C4424h4 m52087u() {
        Object c4424h4 = this.f58302J.get();
        if (c4424h4 == null) {
            synchronized (this.f58302J) {
                try {
                    c4424h4 = this.f58302J.get();
                    if (c4424h4 == null) {
                        c4424h4 = new C4424h4(this);
                        this.f58302J.set(c4424h4);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c4424h4 == this.f58302J) {
            c4424h4 = null;
        }
        return (C4424h4) c4424h4;
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m52088u0() {
        boolean z2;
        synchronized (this.f58346n0) {
            z2 = this.f58344m0 != null;
        }
        return z2;
    }

    /* JADX INFO: renamed from: v */
    public C5267x4 m52089v() {
        Object c5267x4 = this.f58304L.get();
        if (c5267x4 == null) {
            synchronized (this.f58304L) {
                try {
                    c5267x4 = this.f58304L.get();
                    if (c5267x4 == null) {
                        c5267x4 = new C5267x4(this);
                        this.f58304L.set(c5267x4);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5267x4 == this.f58304L) {
            c5267x4 = null;
        }
        return (C5267x4) c5267x4;
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m52090v0() {
        boolean z2;
        synchronized (this.f58326d0) {
            z2 = this.f58332g0;
        }
        return z2;
    }

    /* JADX INFO: renamed from: w */
    public C4238c5 m52091w() {
        Object c4238c5 = this.f58307O.get();
        if (c4238c5 == null) {
            synchronized (this.f58307O) {
                try {
                    c4238c5 = this.f58307O.get();
                    if (c4238c5 == null) {
                        c4238c5 = new C4238c5(this);
                        this.f58307O.set(c4238c5);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c4238c5 == this.f58307O) {
            c4238c5 = null;
        }
        return (C4238c5) c4238c5;
    }

    /* JADX INFO: renamed from: x */
    public C5021k m52092x() {
        Object c5021k = this.f58359u.get();
        if (c5021k == null) {
            synchronized (this.f58359u) {
                try {
                    c5021k = this.f58359u.get();
                    if (c5021k == null) {
                        c5021k = new C5021k(this);
                        this.f58359u.set(c5021k);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c5021k == this.f58359u) {
            c5021k = null;
        }
        return (C5021k) c5021k;
    }

    /* JADX INFO: renamed from: x0 */
    public AtomicBoolean m52093x0() {
        return this.f58354r0;
    }

    /* JADX INFO: renamed from: y */
    public String m52094y() {
        return this.f58342l0;
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m52095y0() {
        return StringUtils.containsIgnoreCase(m52009N(), AppLovinMediationProvider.MAX);
    }

    /* JADX INFO: renamed from: z */
    public EventServiceImpl m52096z() {
        Object eventServiceImpl = this.f58339k.get();
        if (eventServiceImpl == null) {
            synchronized (this.f58339k) {
                try {
                    eventServiceImpl = this.f58339k.get();
                    if (eventServiceImpl == null) {
                        eventServiceImpl = new EventServiceImpl(this);
                        this.f58339k.set(eventServiceImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (eventServiceImpl == this.f58339k) {
            eventServiceImpl = null;
        }
        return (EventServiceImpl) eventServiceImpl;
    }

    /* JADX INFO: renamed from: z0 */
    public boolean m52097z0() {
        return AbstractC5325yp.m54238a("com.unity3d.player.UnityPlayerActivity");
    }
}
