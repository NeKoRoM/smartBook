package com.applovin.impl;

import android.app.Activity;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.applovin.impl.sm */
/* JADX INFO: loaded from: classes11.dex */
public class C5100sm extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final C5018j f59114h;

    public C5100sm(C5018j c5018j) {
        super("TaskInitializeSdk", c5018j, true);
        this.f59114h = c5018j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m52521e() {
        this.f59114h.m52005K().m49984a(this.f59114h.m52054e().m50754b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void m52523f() {
        AbstractC5105sr.m52538f(this.f59114h);
    }

    /* JADX INFO: renamed from: g */
    private void m52525g() {
        if (this.f59114h.m52005K().m49990c()) {
            return;
        }
        Activity activityM52072m0 = this.f59114h.m52072m0();
        if (activityM52072m0 != null) {
            this.f59114h.m52005K().m49984a(activityM52072m0);
        } else {
            this.f59114h.m52066i0().m52700a(new C4516jn(this.f59114h, true, "initializeAdapters", new Runnable() { // from class: com.applovin.impl.u50
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59416b.m52521e();
                }
            }), C5137tm.b.CORE, TimeUnit.SECONDS.toMillis(1L));
        }
    }

    /* JADX INFO: renamed from: h */
    private void m52526h() {
        String str;
        String str2;
        boolean zM52662c = this.f59114h.m52061g0().m52662c();
        Map mapM52154m = this.f59114h.m52092x().m52154m();
        Map mapM52143G = this.f59114h.m52092x().m52143G();
        String strM49347a = zM52662c ? this.f59114h.m52092x().m52152f().m49347a() : "<Enable verbose logging to see the GAID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        if (zM52662c) {
            str = mapM52154m.get("idfv") + " (use this for test devices)";
        } else {
            str = "<Enable verbose logging to see the App Set ID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        }
        C4828pc c4828pc = new C4828pc();
        c4828pc.m50660a().m50666a("=====AppLovin SDK=====");
        c4828pc.m50666a("===SDK Versions===").m50667a("Version", AppLovinSdk.VERSION).m50667a("Plugin Version", this.f59114h.m52027a(C5097sj.f58797K3)).m50667a("Ad Review Version", C5188v.m53074b()).m50667a("OM SDK Version", this.f59114h.m52022V().m50690c());
        c4828pc.m50666a("===Device Info===").m50667a("OS", AbstractC5325yp.m54267d()).m50667a(IronSourceConstants.TYPE_GAID, strM49347a).m50667a("App Set ID", str).m50667a("Model", mapM52154m.get("model")).m50667a("Locale", mapM52154m.get(CommonUrlParts.LOCALE)).m50667a("Emulator", mapM52154m.get("sim")).m50667a("Tablet", mapM52154m.get("is_tablet"));
        c4828pc.m50666a("===App Info===").m50667a("Application ID", mapM52143G.get("package_name")).m50667a("Target SDK", mapM52143G.get("target_sdk")).m50667a("ExoPlayer Version", Integer.valueOf(AbstractC5325yp.m54274f()));
        c4828pc.m50666a("===SDK Settings===").m50667a("SDK Key", this.f59114h.m52043a0()).m50667a("Mediation Provider", this.f59114h.m52009N()).m50667a("TG", C5251wp.m53599a(this.f59114h)).m50667a("MD", this.f59114h.m52027a(C5097sj.f59070v)).m50667a("Test Mode On", Boolean.valueOf(this.f59114h.m52070k0().m53594c())).m50667a("Verbose Logging On", Boolean.valueOf(zM52662c));
        c4828pc.m50666a("===Privacy States===\nPlease review AppLovin MAX documentation to be compliant with regional privacy policies.").m50666a(AbstractC4123a4.m45760a(m54183a()));
        c4828pc.m50666a("===MAX Terms and Privcay Policy Flow===");
        C4424h4 c4424h4M52087u = this.f59114h.m52087u();
        boolean zM48437j = c4424h4M52087u.m48437j();
        c4828pc.m50667a("Enabled", Boolean.valueOf(zM48437j));
        if (zM48437j) {
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography = this.f59114h.m52083s().getConsentFlowUserGeography();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeographyM48432e = c4424h4M52087u.m48432e();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography2 = AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
            String str3 = "Other";
            if (consentFlowUserGeography == consentFlowUserGeography2) {
                str2 = "GDPR";
            } else {
                str2 = consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER ? "Other" : "Unknown";
            }
            c4828pc.m50667a("Consent Flow Geography", str2);
            if (AbstractC5325yp.m54263c(this.f59114h)) {
                if (consentFlowUserGeographyM48432e == consentFlowUserGeography2) {
                    str3 = "GDPR";
                } else if (consentFlowUserGeography != AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER) {
                    str3 = "None";
                }
                c4828pc.m50667a("Debug User Geography", str3);
            }
        }
        c4828pc.m50667a("Privacy Policy URI", c4424h4M52087u.m48434g()).m50667a("Terms of Service URI", c4424h4M52087u.m48435h());
        c4828pc.m50666a("===CMP (CONSENT MANAGEMENT PLATFORM)===").m50666a(this.f59114h.m52068j0().m50901j());
        c4828pc.m50660a();
        C5030n.m52222g("AppLovinSdk", c4828pc.toString());
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0242 A[PHI: r8 r9 r10
      0x0242: PHI (r8v23 com.applovin.impl.sdk.n) = (r8v16 com.applovin.impl.sdk.n), (r8v81 com.applovin.impl.sdk.n) binds: [B:51:0x0240, B:35:0x01b7] A[DONT_GENERATE, DONT_INLINE]
      0x0242: PHI (r9v17 java.lang.String) = (r9v13 java.lang.String), (r9v28 java.lang.String) binds: [B:51:0x0240, B:35:0x01b7] A[DONT_GENERATE, DONT_INLINE]
      0x0242: PHI (r10v7 java.lang.StringBuilder) = (r10v6 java.lang.StringBuilder), (r10v11 java.lang.StringBuilder) binds: [B:51:0x0240, B:35:0x01b7] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    public void run() {
        C5030n c5030n;
        String str;
        StringBuilder sb;
        String str2 = C14170v8.h.f104200t;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Initializing AppLovin SDK v" + AppLovinSdk.VERSION + "...");
        }
        try {
            this.f59114h.m51996C().m46812e();
            this.f59114h.m51996C().m46806a(C4207ba.f53305h);
            this.f59114h.m51996C().m46806a(C4207ba.f53306i);
            this.f59114h.m51994A().m52187b(m54183a());
            this.f59114h.m51994A().m52194e(m54183a());
            this.f59114h.m52066i0().m52699a((AbstractRunnableC5321yl) new C5358zl(this.f59114h), C5137tm.b.OTHER);
            this.f59114h.m52092x().m52147P();
            this.f59114h.m52053d0().m50577c();
            this.f59114h.m52089v().m53707l();
            if (AbstractC5325yp.m54263c(this.f59114h)) {
                this.f59114h.m52031a();
            }
            this.f59114h.m52021U0();
            this.f59114h.m52073n().collectAppHubData();
            m52526h();
            if (((Boolean) this.f59114h.m52027a(C5097sj.f58971i4)).booleanValue()) {
                AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.t50
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f59176b.m52523f();
                    }
                });
            }
            m52525g();
            this.f59114h.m52040a(true);
            this.f59114h.m52023W().m52320b();
            this.f59114h.m52067j().maybeFireAppKilledWhilePlayingAdPostback();
            this.f59114h.m52096z().maybeTrackAppOpenEvent();
            this.f59114h.m52091w().m46778a();
            if (((Boolean) this.f59114h.m52027a(C5097sj.f58852S2)).booleanValue()) {
                this.f59114h.m52078p0().m50931c();
            }
            if (((Boolean) this.f59114h.m52027a(C5097sj.f58892Y0)).booleanValue()) {
                this.f59114h.m52059g().m51861b();
            } else {
                this.f59114h.m52059g().m51863g();
            }
            if (this.f59114h.m52008M().m52646g() || (((Boolean) this.f59114h.m52027a(AbstractC5166ue.f59583K6)).booleanValue() && AbstractC5325yp.m54263c(this.f59114h) && this.f59114h.m52095y0())) {
                this.f59114h.m52008M().m52645e();
            }
            if (this.f59114h.m52025Y() != null) {
                this.f59114h.m52025Y().m52427b((String) this.f59114h.m52027a(C5097sj.f59078w));
            }
            this.f59114h.m52022V().m50693i();
            if (C5030n.m52216a()) {
                c5030n = this.f60698c;
                str = this.f60697b;
                sb = new StringBuilder();
                sb.append("AppLovin SDK ");
                sb.append(AppLovinSdk.VERSION);
                sb.append(" initialization ");
                if (this.f59114h.m52084s0()) {
                    str2 = "succeeded";
                }
                sb.append(str2);
                sb.append(" in ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("ms");
                c5030n.m52227a(str, sb.toString());
            }
        } catch (Throwable th) {
            try {
                C5030n.m52220c("AppLovinSdk", "Failed to initialize SDK!", th);
                this.f59114h.m52040a(false);
                m54185a(th);
                if (((Boolean) this.f59114h.m52027a(C5097sj.f58974j)).booleanValue()) {
                    this.f59114h.m52023W().m52317a();
                }
                if (((Boolean) this.f59114h.m52027a(C5097sj.f58966i)).booleanValue()) {
                    this.f59114h.m52013Q0();
                }
                if (this.f59114h.m52025Y() != null) {
                    this.f59114h.m52025Y().m52427b((String) this.f59114h.m52027a(C5097sj.f59078w));
                }
                this.f59114h.m52022V().m50693i();
                if (!C5030n.m52216a()) {
                    return;
                }
                c5030n = this.f60698c;
                str = this.f60697b;
                sb = new StringBuilder();
                sb.append("AppLovin SDK ");
                sb.append(AppLovinSdk.VERSION);
                sb.append(" initialization ");
                if (this.f59114h.m52084s0()) {
                    str2 = "succeeded";
                }
            } catch (Throwable th2) {
                if (this.f59114h.m52025Y() != null) {
                    this.f59114h.m52025Y().m52427b((String) this.f59114h.m52027a(C5097sj.f59078w));
                }
                this.f59114h.m52022V().m50693i();
                if (C5030n.m52216a()) {
                    C5030n c5030n2 = this.f60698c;
                    String str3 = this.f60697b;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("AppLovin SDK ");
                    sb2.append(AppLovinSdk.VERSION);
                    sb2.append(" initialization ");
                    if (this.f59114h.m52084s0()) {
                        str2 = "succeeded";
                    }
                    sb2.append(str2);
                    sb2.append(" in ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb2.append("ms");
                    c5030n2.m52227a(str3, sb2.toString());
                }
                throw th2;
            }
        }
    }
}
