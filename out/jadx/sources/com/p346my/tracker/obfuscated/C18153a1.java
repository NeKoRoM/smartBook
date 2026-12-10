package com.p346my.tracker.obfuscated;

import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import com.p346my.tracker.MyTracker;
import com.p346my.tracker.MyTrackerConfig;
import com.p346my.tracker.MyTrackerParams;
import com.p346my.tracker.config.AntiFraudConfig;
import com.unity3d.services.core.network.model.HttpRequest;
import java.net.URI;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.a1 */
/* JADX INFO: loaded from: classes7.dex */
public final class C18153a1 {

    /* JADX INFO: renamed from: a */
    private final MyTrackerParams f129727a = new MyTrackerParams();

    /* JADX INFO: renamed from: b */
    private String f129728b = "";

    /* JADX INFO: renamed from: c */
    private AntiFraudConfig f129729c = AntiFraudConfig.newBuilder().build();

    /* JADX INFO: renamed from: d */
    private volatile boolean f129730d = true;

    /* JADX INFO: renamed from: e */
    private volatile boolean f129731e = false;

    /* JADX INFO: renamed from: f */
    private volatile boolean f129732f = true;

    /* JADX INFO: renamed from: g */
    private volatile boolean f129733g = true;

    /* JADX INFO: renamed from: h */
    private volatile boolean f129734h = true;

    /* JADX INFO: renamed from: i */
    private volatile boolean f129735i = true;

    /* JADX INFO: renamed from: j */
    private volatile int f129736j = 30;

    /* JADX INFO: renamed from: k */
    private volatile int f129737k = 0;

    /* JADX INFO: renamed from: l */
    private volatile int f129738l = 900;

    /* JADX INFO: renamed from: m */
    private volatile String f129739m = null;

    /* JADX INFO: renamed from: n */
    private volatile String f129740n = null;

    /* JADX INFO: renamed from: o */
    private volatile MyTrackerConfig.InstalledPackagesProvider f129741o = null;

    /* JADX INFO: renamed from: p */
    private volatile MyTrackerConfig.OkHttpClientProvider f129742p = null;

    /* JADX INFO: renamed from: q */
    private volatile String f129743q = m118443a(HttpRequest.DEFAULT_SCHEME, "tracker-api.my.com", null);

    /* JADX INFO: renamed from: r */
    private volatile MyTracker.AttributionListener f129744r = null;

    /* JADX INFO: renamed from: s */
    private volatile Handler f129745s = null;

    private C18153a1() {
    }

    /* JADX INFO: renamed from: a */
    private static String m118443a(String str, String str2, String str3) {
        Uri.Builder builder = new Uri.Builder();
        if (TextUtils.isEmpty(str)) {
            str = HttpRequest.DEFAULT_SCHEME;
        }
        Uri.Builder builderEncodedAuthority = builder.scheme(str).encodedAuthority(str2);
        if (!TextUtils.isEmpty(str3)) {
            builderEncodedAuthority = builderEncodedAuthority.encodedPath(str3);
        }
        return builderEncodedAuthority.appendEncodedPath("v3/").toString();
    }

    /* JADX INFO: renamed from: t */
    public static C18153a1 m118444t() {
        return new C18153a1();
    }

    /* JADX INFO: renamed from: a */
    public AntiFraudConfig m118445a() {
        return this.f129729c;
    }

    /* JADX INFO: renamed from: a */
    public void m118446a(int i3) {
        if (i3 > 86400) {
            C18276z0.m119114a("Invalid bufferingPeriod value " + i3 + ", bufferingPeriod set to max 86400");
            i3 = 86400;
        } else if (i3 < 1) {
            C18276z0.m119114a("Invalid bufferingPeriod value " + i3 + ", bufferingPeriod set to min 1");
            i3 = 1;
        }
        this.f129738l = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m118447a(MyTracker.AttributionListener attributionListener, Handler handler) {
        this.f129744r = attributionListener;
        this.f129745s = handler;
    }

    /* JADX INFO: renamed from: a */
    public void m118448a(MyTrackerConfig.InstalledPackagesProvider installedPackagesProvider) {
        this.f129741o = installedPackagesProvider;
    }

    /* JADX INFO: renamed from: a */
    public void m118449a(MyTrackerConfig.OkHttpClientProvider okHttpClientProvider) {
        this.f129742p = okHttpClientProvider;
    }

    /* JADX INFO: renamed from: a */
    public void m118450a(AntiFraudConfig antiFraudConfig) {
        this.f129729c = antiFraudConfig;
    }

    /* JADX INFO: renamed from: a */
    public void m118451a(C18242s0 c18242s0) {
        c18242s0.m118958c(this.f129728b);
        this.f129727a.putDataToBuilder(c18242s0);
        int i3 = this.f129736j;
        if (i3 != 30) {
            c18242s0.m118956c(i3);
        }
        int i4 = this.f129738l;
        if (i4 != 900) {
            c18242s0.m118926a(i4);
        }
        int i5 = this.f129737k;
        if (i5 != 0) {
            c18242s0.m118946b(i5);
        }
        if (!this.f129731e) {
            c18242s0.m118989l();
        }
        if (!this.f129730d) {
            c18242s0.m118986k();
        }
        if (!this.f129732f) {
            c18242s0.m118983j();
        }
        if (!this.f129733g) {
            c18242s0.m118944b();
        }
        if (!this.f129734h) {
            c18242s0.m118969f();
        }
        if (!this.f129735i) {
            c18242s0.m118973g();
        }
        if (!this.f129729c.useLightSensor) {
            c18242s0.m118960d();
        }
        if (!this.f129729c.useMagneticFieldSensor) {
            c18242s0.m118965e();
        }
        if (!this.f129729c.useGyroscope) {
            c18242s0.m118954c();
        }
        if (!this.f129729c.usePressureSensor) {
            c18242s0.m118977h();
        }
        if (this.f129729c.useProximitySensor) {
            return;
        }
        c18242s0.m118980i();
    }

    /* JADX INFO: renamed from: a */
    public void m118452a(String str) {
        this.f129739m = str;
    }

    /* JADX INFO: renamed from: a */
    public void m118453a(boolean z2) {
        this.f129733g = z2;
    }

    /* JADX INFO: renamed from: b */
    public String m118454b() {
        return this.f129739m;
    }

    /* JADX INFO: renamed from: b */
    public void m118455b(int i3) {
        if (i3 > 432000) {
            C18276z0.m119114a("Invalid forcingPeriod value " + i3 + ", forcingPeriod set to max 432000");
            this.f129737k = 432000;
            return;
        }
        if (i3 < 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Invalid forcingPeriod value ");
            sb.append(i3);
            sb.append(", forcingPeriod set to min ");
            i3 = 0;
            sb.append(0);
            C18276z0.m119114a(sb.toString());
        }
        this.f129737k = i3;
    }

    /* JADX INFO: renamed from: b */
    void m118456b(String str) {
        this.f129728b = str;
    }

    /* JADX INFO: renamed from: b */
    public void m118457b(boolean z2) {
        this.f129732f = z2;
    }

    /* JADX INFO: renamed from: c */
    public Handler m118458c() {
        return this.f129745s;
    }

    /* JADX INFO: renamed from: c */
    public void m118459c(int i3) {
        if (i3 > 7200) {
            C18276z0.m119114a("Invalid launchTimeout value " + i3 + ", timeout set to max 7200");
            i3 = 7200;
        } else if (i3 < 30) {
            C18276z0.m119114a("Invalid launchTimeout value " + i3 + ", timeout set to min 30");
            i3 = 30;
        }
        this.f129736j = i3;
    }

    /* JADX INFO: renamed from: c */
    public void m118460c(String str) {
        URI uri;
        try {
            if (TextUtils.isEmpty(str)) {
                this.f129743q = m118443a(HttpRequest.DEFAULT_SCHEME, "tracker-api.my.com", null);
                return;
            }
            if (str.contains("://")) {
                uri = new URI(str);
            } else {
                uri = new URI("https://" + str);
            }
            this.f129743q = m118443a(uri.getScheme(), uri.getAuthority(), uri.getPath());
            C18276z0.m119114a("set tracker url to " + this.f129743q);
        } catch (Throwable unused) {
            this.f129743q = m118443a(HttpRequest.DEFAULT_SCHEME, "tracker-api.my.com", null);
            C18276z0.m119118b("unable to set invalid url " + this.f129743q + ", using default");
        }
    }

    /* JADX INFO: renamed from: c */
    public void m118461c(boolean z2) {
        this.f129730d = z2;
    }

    /* JADX INFO: renamed from: d */
    public MyTracker.AttributionListener m118462d() {
        return this.f129744r;
    }

    /* JADX INFO: renamed from: d */
    public void m118463d(int i3) {
        String str;
        if (i3 != 0) {
            str = i3 != 1 ? null : "eu.tracker-api.my.com";
        } else {
            str = "ru.tracker-api.my.com";
        }
        m118460c(str);
    }

    /* JADX INFO: renamed from: d */
    public void m118464d(String str) {
        this.f129740n = str;
    }

    /* JADX INFO: renamed from: d */
    public void m118465d(boolean z2) {
        this.f129731e = z2;
    }

    /* JADX INFO: renamed from: e */
    public int m118466e() {
        return this.f129738l;
    }

    /* JADX INFO: renamed from: e */
    public void m118467e(boolean z2) {
        this.f129734h = z2;
    }

    /* JADX INFO: renamed from: f */
    public int m118468f() {
        return this.f129737k;
    }

    /* JADX INFO: renamed from: f */
    public void m118469f(boolean z2) {
        this.f129735i = z2;
    }

    /* JADX INFO: renamed from: g */
    public String m118470g() {
        return this.f129728b;
    }

    /* JADX INFO: renamed from: h */
    public MyTrackerConfig.InstalledPackagesProvider m118471h() {
        return this.f129741o;
    }

    /* JADX INFO: renamed from: i */
    public int m118472i() {
        return this.f129736j;
    }

    /* JADX INFO: renamed from: j */
    public MyTrackerParams m118473j() {
        return this.f129727a;
    }

    /* JADX INFO: renamed from: k */
    public MyTrackerConfig.OkHttpClientProvider m118474k() {
        return this.f129742p;
    }

    /* JADX INFO: renamed from: l */
    public String m118475l() {
        return this.f129743q;
    }

    /* JADX INFO: renamed from: m */
    public String m118476m() {
        return this.f129740n;
    }

    /* JADX INFO: renamed from: n */
    public boolean m118477n() {
        return this.f129733g;
    }

    /* JADX INFO: renamed from: o */
    public boolean m118478o() {
        return this.f129732f;
    }

    /* JADX INFO: renamed from: p */
    public boolean m118479p() {
        return this.f129730d;
    }

    /* JADX INFO: renamed from: q */
    public boolean m118480q() {
        return this.f129731e;
    }

    /* JADX INFO: renamed from: r */
    public boolean m118481r() {
        return this.f129734h;
    }

    /* JADX INFO: renamed from: s */
    public boolean m118482s() {
        return this.f129735i;
    }

    /* JADX INFO: renamed from: u */
    public void m118483u() {
        this.f129740n = "com.my.games.vendorapp";
    }
}
