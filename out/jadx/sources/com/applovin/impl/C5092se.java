package com.applovin.impl;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C5388R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.applovin.impl.se */
/* JADX INFO: loaded from: classes7.dex */
public class C5092se extends AbstractViewOnClickListenerC4284dc implements AppLovinCommunicatorSubscriber, C5300y0.a {

    /* JADX INFO: renamed from: A */
    private List f58642A;

    /* JADX INFO: renamed from: B */
    private List f58643B;

    /* JADX INFO: renamed from: C */
    private List f58644C;

    /* JADX INFO: renamed from: D */
    private List f58645D;

    /* JADX INFO: renamed from: E */
    private List f58646E;

    /* JADX INFO: renamed from: F */
    private List f58647F;

    /* JADX INFO: renamed from: f */
    private C5018j f58648f;

    /* JADX INFO: renamed from: g */
    private List f58649g;

    /* JADX INFO: renamed from: h */
    private List f58650h;

    /* JADX INFO: renamed from: i */
    private List f58651i;

    /* JADX INFO: renamed from: j */
    private String f58652j;

    /* JADX INFO: renamed from: k */
    private String f58653k;

    /* JADX INFO: renamed from: l */
    private String f58654l;

    /* JADX INFO: renamed from: m */
    private Boolean f58655m;

    /* JADX INFO: renamed from: n */
    private boolean f58656n;

    /* JADX INFO: renamed from: o */
    private final StringBuilder f58657o;

    /* JADX INFO: renamed from: p */
    private final AtomicBoolean f58658p;

    /* JADX INFO: renamed from: q */
    private boolean f58659q;

    /* JADX INFO: renamed from: r */
    private List f58660r;

    /* JADX INFO: renamed from: s */
    private List f58661s;

    /* JADX INFO: renamed from: t */
    private List f58662t;

    /* JADX INFO: renamed from: u */
    private List f58663u;

    /* JADX INFO: renamed from: v */
    private List f58664v;

    /* JADX INFO: renamed from: w */
    private List f58665w;

    /* JADX INFO: renamed from: x */
    private List f58666x;

    /* JADX INFO: renamed from: y */
    private List f58667y;

    /* JADX INFO: renamed from: z */
    private List f58668z;

    /* JADX INFO: renamed from: com.applovin.impl.se$a */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f58669a;

        static {
            int[] iArr = new int[C5300y0.b.values().length];
            f58669a = iArr;
            try {
                iArr[C5300y0.b.APP_DETAILS_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58669a[C5300y0.b.INVALID_DEVELOPER_URI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58669a[C5300y0.b.APPADSTXT_NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f58669a[C5300y0.b.MISSING_APPLOVIN_ENTRIES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f58669a[C5300y0.b.MISSING_NON_APPLOVIN_ENTRIES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.se$b */
    /* JADX INFO: loaded from: classes11.dex */
    public enum b {
        AD_UNITS,
        SELECT_LIVE_NETWORKS,
        SELECT_TEST_MODE_NETWORKS,
        INITIALIZATION_AD_UNITS,
        COUNT
    }

    /* JADX INFO: renamed from: com.applovin.impl.se$c */
    /* JADX INFO: loaded from: classes12.dex */
    private enum c {
        SUCCESS,
        WARNING,
        ERROR
    }

    /* JADX INFO: renamed from: com.applovin.impl.se$d */
    public enum d {
        CMP,
        NETWORK_CONSENT_STATUSES,
        DO_NOT_SELL,
        COUNT
    }

    /* JADX INFO: renamed from: com.applovin.impl.se$e */
    /* JADX INFO: loaded from: classes3.dex */
    public enum e {
        APP_INFO,
        MAX,
        PRIVACY,
        ADS,
        INCOMPLETE_NETWORKS,
        MICRO_SDK_PARTNER_NETWORKS,
        COMPLETED_NETWORKS,
        MISSING_NETWORKS,
        COUNT
    }

    public C5092se(Context context) {
        super(context);
        this.f58657o = new StringBuilder("");
        this.f58658p = new AtomicBoolean();
        this.f58659q = false;
        this.f58660r = new ArrayList();
        this.f58661s = new ArrayList();
        this.f58662t = new ArrayList();
        this.f58663u = new ArrayList();
        this.f58664v = new ArrayList();
        this.f58665w = new ArrayList();
        this.f58666x = new ArrayList();
        this.f58667y = new ArrayList();
        this.f58668z = new ArrayList();
        this.f58642A = new ArrayList();
        this.f58643B = new ArrayList();
        this.f58644C = new ArrayList();
        this.f58645D = new ArrayList();
        this.f58646E = new ArrayList();
        this.f58647F = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    private C4245cc m52454a(String str) {
        C4245cc.b bVarM46813a = C4245cc.m46813a();
        if (!this.f58648f.m52070k0().m53594c()) {
            bVarM46813a.m46827a(this.f53947a);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(StringUtils.isValidString(str) ? "" : "Select ");
        sb.append("Live Network");
        C4245cc.b bVarM46839d = bVarM46813a.m46839d(sb.toString());
        if (this.f58648f.m52070k0().m53594c()) {
            str = "Enable";
        }
        return bVarM46839d.m46837c(str).m46836c(-16776961).m46829a("Ad loads are not supported while Test Mode is enabled. Please restart the app and make sure your GAID has not been enabled for test mode and that you are not on an emulator.").m46830a(true).m46831a();
    }

    /* JADX INFO: renamed from: a */
    private C4245cc m52455a(String str, c cVar) {
        int i3;
        int iM52562a;
        if (cVar == c.SUCCESS) {
            i3 = C5388R.drawable.applovin_ic_check_mark_bordered;
            iM52562a = AbstractC5118t3.m52562a(C5388R.color.applovin_sdk_checkmarkColor, this.f53947a);
        } else if (cVar == c.WARNING) {
            i3 = C5388R.drawable.applovin_ic_warning;
            iM52562a = AbstractC5118t3.m52562a(C5388R.color.applovin_sdk_warningColor, this.f53947a);
        } else {
            i3 = C5388R.drawable.applovin_ic_x_mark;
            iM52562a = AbstractC5118t3.m52562a(C5388R.color.applovin_sdk_xmarkColor, this.f53947a);
        }
        return C4245cc.m46813a().m46839d("app-ads.txt").m46826a(i3).m46832b(iM52562a).m46834b("app-ads.txt").m46829a(str).m46830a(true).m46831a();
    }

    /* JADX INFO: renamed from: a */
    private C4245cc m52456a(boolean z2) {
        return C4245cc.m46813a().m46839d("Java 8").m46826a(z2 ? C5388R.drawable.applovin_ic_check_mark_bordered : C5388R.drawable.applovin_ic_x_mark).m46832b(AbstractC5118t3.m52562a(z2 ? C5388R.color.applovin_sdk_checkmarkColor : C5388R.color.applovin_sdk_xmarkColor, this.f53947a)).m46834b("Upgrade to Java 8").m46829a("For optimal performance, please enable Java 8 support. This will be required in a future SDK release. See: https://developers.applovin.com/en/android/overview/integration").m46830a(!z2).m46831a();
    }

    /* JADX INFO: renamed from: a */
    private c m52457a(C5300y0.b bVar) {
        int i3 = a.f58669a[bVar.ordinal()];
        if (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) {
            return c.ERROR;
        }
        return i3 != 5 ? c.ERROR : c.WARNING;
    }

    /* JADX INFO: renamed from: a */
    private String m52458a(C5300y0.b bVar, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "app-ads.txt URL";
        }
        int i3 = a.f58669a[bVar.ordinal()];
        if (i3 == 1) {
            return "Could not retrieve app details from the Play Store for this package name. Check back once this app has been published on the Play Store.";
        }
        if (i3 == 2) {
            return "Unable to find a valid developer URL from the Play Store listing.";
        }
        if (i3 == 3) {
            return "Unable to find app-ads.txt file or parse entries of the file at " + str + ".\n\nFor more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt";
        }
        if (i3 != 4) {
            if (i3 != 5) {
                return "";
            }
            return "Text file at " + str + " is missing some of the suggested lines.\n\nFor more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt";
        }
        return "Text file at " + str + " is missing the required AppLovin line:\n\n" + str2 + "\n\nFor more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt";
    }

    /* JADX INFO: renamed from: a */
    private String m52459a(List list, boolean z2) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (z2) {
            for (C4469ic c4469ic : this.f58664v) {
                if (list.equals(c4469ic.m48799b())) {
                    return c4469ic.m48798a();
                }
            }
            for (C4469ic c4469ic2 : this.f58665w) {
                if (list.equals(c4469ic2.m48799b())) {
                    return c4469ic2.m48798a();
                }
            }
        } else {
            for (C4507je c4507je : this.f58666x) {
                if (list.equals(c4507je.m49045u())) {
                    return c4507je.m49031g();
                }
            }
        }
        return AbstractC5187uz.m53070a(io.appmetrica.analytics.coreutils.internal.StringUtils.COMMA, list);
    }

    /* JADX INFO: renamed from: a */
    private List m52460a(String str, String str2) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(C4245cc.m46813a().m46839d("View Ad Units (" + this.f58649g.size() + ")").m46827a(this.f53947a).m46830a(true).m46831a());
        arrayList.add(m52454a(str));
        arrayList.add(m52464b(str2));
        if (!this.f58650h.isEmpty()) {
            arrayList.add(C4245cc.m46813a().m46839d("Selective Init Ad Units (" + this.f58650h.size() + ")").m46827a(this.f53947a).m46830a(true).m46831a());
        }
        arrayList.add(C4245cc.m46813a().m46839d("Test Mode Enabled").m46837c(String.valueOf(this.f58648f.m52070k0().m53594c())).m46831a());
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private List m52461a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C4213bg((C4507je) it.next(), this.f53947a));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m52462a(C4245cc.b bVar, String str) {
        bVar.m46834b("MAX Ad Review").m46829a(str).m46826a(C5388R.drawable.applovin_ic_x_mark).m46832b(AbstractC5118t3.m52562a(C5388R.color.applovin_sdk_xmarkColor, this.f53947a)).m46830a(true);
    }

    /* JADX INFO: renamed from: a */
    private void m52463a(StringBuilder sb, String str) {
        String string = sb.toString();
        if (string.length() + str.length() >= ((Integer) this.f58648f.m52027a(C5097sj.f59054t)).intValue()) {
            C5030n.m52222g("MediationDebuggerListAdapter", string);
            this.f58657o.append(string);
            sb.setLength(1);
        }
        sb.append(str);
    }

    /* JADX INFO: renamed from: b */
    private C4245cc m52464b(String str) {
        C4245cc.b bVarM46813a = C4245cc.m46813a();
        if (this.f58648f.m52070k0().m53594c()) {
            bVarM46813a.m46827a(this.f53947a);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(StringUtils.isValidString(str) ? "" : "Select ");
        sb.append("Test Mode Network");
        C4245cc.b bVarM46839d = bVarM46813a.m46839d(sb.toString());
        if (!this.f58648f.m52070k0().m53594c()) {
            str = "Enable";
        }
        return bVarM46839d.m46837c(str).m46836c(-16776961).m46829a("Please re-launch the app to enable test mode. This will allow the selection of test mode networks.").m46830a(true).m46831a();
    }

    /* JADX INFO: renamed from: b */
    private C4245cc m52465b(String str, String str2) {
        C4245cc.b bVarM46839d = C4245cc.m46813a().m46839d(str);
        if (StringUtils.isValidString(str2)) {
            bVarM46839d.m46837c(str2);
        } else {
            bVarM46839d.m46826a(C5388R.drawable.applovin_ic_x_mark);
            bVarM46839d.m46832b(AbstractC5118t3.m52562a(C5388R.color.applovin_sdk_xmarkColor, this.f53947a));
        }
        return bVarM46839d.m46831a();
    }

    /* JADX INFO: renamed from: b */
    private void m52466b(List list) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4119a0 c4119a0M54298f = ((C5336z) it.next()).m54298f();
            Iterator it2 = c4119a0M54298f.m45724a().iterator();
            while (it2.hasNext()) {
                hashSet.add(((C4484ir) it2.next()).m48876b());
            }
            Iterator it3 = c4119a0M54298f.m45728e().iterator();
            while (it3.hasNext()) {
                hashSet2.add(((C4484ir) it3.next()).m48876b());
            }
        }
        this.f58664v = new ArrayList(hashSet);
        this.f58665w = new ArrayList(hashSet2);
        Collections.sort(this.f58664v);
        Collections.sort(this.f58665w);
    }

    /* JADX INFO: renamed from: c */
    private void m52467c(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4507je c4507je = (C4507je) it.next();
            if (!c4507je.m49021F()) {
                if (c4507je.m49041q() == C4507je.a.INCOMPLETE_INTEGRATION || c4507je.m49041q() == C4507je.a.INVALID_INTEGRATION) {
                    if (c4507je.m49050z()) {
                        this.f58661s.add(c4507je);
                    } else {
                        this.f58660r.add(c4507je);
                    }
                } else if (c4507je.m49041q() == C4507je.a.COMPLETE) {
                    if (c4507je.m49050z()) {
                        this.f58661s.add(c4507je);
                    } else {
                        this.f58662t.add(c4507je);
                    }
                } else if (c4507je.m49041q() == C4507je.a.MISSING) {
                    this.f58663u.add(c4507je);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m52468d(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4507je c4507je = (C4507je) it.next();
            if (c4507je.m49049y() == C4507je.b.READY) {
                this.f58666x.add(c4507je);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private List m52469f() {
        boolean zM53594c = this.f58648f.m52070k0().m53594c();
        List listM53593b = this.f58648f.m52070k0().m53593b();
        return zM53594c ? m52460a((String) null, m52459a(listM53593b, false)) : m52460a(m52459a(listM53593b, true), (String) null);
    }

    /* JADX INFO: renamed from: i */
    private List m52470i() {
        String str;
        ArrayList arrayList = new ArrayList(7);
        try {
            str = this.f53947a.getPackageManager().getPackageInfo(this.f53947a.getPackageName(), 0).versionName;
        } catch (Throwable unused) {
            str = null;
        }
        arrayList.add(C4245cc.m46813a().m46839d("Package Name").m46837c(this.f53947a.getPackageName()).m46831a());
        C4245cc.b bVarM46839d = C4245cc.m46813a().m46839d("App Version");
        if (!StringUtils.isValidString(str)) {
            str = "None";
        }
        arrayList.add(bVarM46839d.m46837c(str).m46831a());
        arrayList.add(C4245cc.m46813a().m46839d("OS").m46837c(AbstractC5325yp.m54267d()).m46831a());
        arrayList.add(C4245cc.m46813a().m46839d("Account").m46837c(StringUtils.isValidString(this.f58654l) ? this.f58654l : "None").m46831a());
        arrayList.add(C4245cc.m46813a().m46839d("Mediation Provider").m46837c(StringUtils.isValidString(this.f58648f.m52009N()) ? this.f58648f.m52009N() : "None").m46831a());
        arrayList.add(C4245cc.m46813a().m46839d("OM SDK Version").m46837c(this.f58648f.m52022V().m50690c()).m46831a());
        arrayList.add(m52456a(C5018j.m51993w0()));
        if (this.f58655m != null) {
            arrayList.add(C4245cc.m46813a().m46839d("Google Families Policy").m46837c(String.valueOf(this.f58655m)).m46831a());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    private C4245cc m52471k() {
        String strM50896d = this.f58648f.m52068j0().m50896d();
        boolean zIsValidString = StringUtils.isValidString(strM50896d);
        boolean zIsValidString2 = StringUtils.isValidString(this.f58648f.m52068j0().m50902k());
        C4245cc.b bVarM46839d = C4245cc.m46814a(C4245cc.c.DETAIL).m46839d("CMP (Consent Management Platform)");
        if (!zIsValidString) {
            strM50896d = zIsValidString2 ? "Unknown" : "None";
        }
        C4245cc.b bVarM46837c = bVarM46839d.m46837c(strM50896d);
        if (this.f58656n) {
            bVarM46837c.m46830a(true);
            if (zIsValidString2) {
                bVarM46837c.m46827a(this.f53947a);
            } else {
                bVarM46837c.m46834b("TC Data Not Found");
                bVarM46837c.m46829a("By January 16, 2024, if you use Google AdMob or Google Ad Manager, you must also use a Google-certified CMP. Test your app in EEA and UK regions to ensure that this warning doesn't appear in those regions.\n\nFor more details, see:\nhttps://support.google.com/admob/answer/13554116");
                boolean z2 = this.f58648f.m52083s().getConsentFlowUserGeography() == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
                bVarM46837c.m46826a(z2 ? C5388R.drawable.applovin_ic_x_mark : C5388R.drawable.applovin_ic_warning);
                bVarM46837c.m46832b(AbstractC5118t3.m52562a(z2 ? C5388R.color.applovin_sdk_xmarkColor : C5388R.color.applovin_sdk_warningColor, this.f53947a));
            }
        }
        return bVarM46837c.m46831a();
    }

    /* JADX INFO: renamed from: l */
    private C4245cc m52472l() {
        return C4245cc.m46813a().m46839d("MAX Terms and Privacy Policy Flow").m46827a(this.f53947a).m46830a(true).m46831a();
    }

    /* JADX INFO: renamed from: m */
    private C4245cc m52473m() {
        boolean zHasSupportedCmp = this.f58648f.m52077p().hasSupportedCmp();
        return C4245cc.m46813a().m46839d("Google UMP SDK").m46826a(zHasSupportedCmp ? C5388R.drawable.applovin_ic_check_mark_bordered : C5388R.drawable.applovin_ic_x_mark).m46832b(AbstractC5118t3.m52562a(zHasSupportedCmp ? C5388R.color.applovin_sdk_checkmarkColor : C5388R.color.applovin_sdk_xmarkColor, this.f53947a)).m46834b("Google UMP SDK").m46829a("In order to use MAX Terms and Privacy Policy Flow, you must add the Google User Messaging Platform SDK as a dependency.\n\nFor more details, see:\nhttps://developers.applovin.com/en/android/overview/terms-and-privacy-policy-flow").m46830a(!zHasSupportedCmp).m46831a();
    }

    /* JADX INFO: renamed from: p */
    private List m52474p() {
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(C4245cc.m46813a().m46839d("SDK Version").m46837c(AppLovinSdk.VERSION).m46831a());
        String str = (String) this.f58648f.m52027a(C5097sj.f58797K3);
        C4245cc.b bVarM46839d = C4245cc.m46813a().m46839d("Plugin Version");
        if (!StringUtils.isValidString(str)) {
            str = "None";
        }
        arrayList.add(bVarM46839d.m46837c(str).m46831a());
        C4245cc.b bVarM46839d2 = C4245cc.m46813a().m46839d("Ad Review Version");
        String strM53074b = C5188v.m53074b();
        if (StringUtils.isValidString(strM53074b)) {
            String strM53071a = C5188v.m53071a();
            if (!StringUtils.isValidString(strM53071a) || strM53071a.equals(this.f58648f.m52043a0())) {
                bVarM46839d2.m46837c(strM53074b);
            } else {
                StringBuilder sb = new StringBuilder("MAX Ad Review integrated with wrong SDK key. Please check that your ");
                sb.append(this.f58648f.m52097z0() ? "SDK key is downloaded" : "Gradle plugin snippet is integrated");
                sb.append(" from the correct account.");
                m52462a(bVarM46839d2, sb.toString());
            }
        } else {
            m52462a(bVarM46839d2, "Integrating MAX Ad review is OPTIONAL. This feature gives developers unprecedented transparency into the creatives the users see in their apps.");
        }
        arrayList.add(bVarM46839d2.m46831a());
        if (this.f58648f.m52097z0()) {
            String strM54208a = AbstractC5325yp.m54208a(this.f58648f.m52058f0());
            arrayList.add(m52465b("Unity Version", StringUtils.isValidString(strM54208a) ? strM54208a : "None"));
        }
        if (this.f58648f.m52087u().m48437j()) {
            arrayList.add(m52472l());
            arrayList.add(m52473m());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    private C4245cc m52475q() {
        return C4245cc.m46813a().m46839d("Network Consent Statuses").m46827a(this.f53947a).m46830a(true).m46831a();
    }

    /* JADX INFO: renamed from: r */
    private List m52476r() {
        ArrayList arrayList = new ArrayList(d.COUNT.ordinal());
        arrayList.add(m52471k());
        if (StringUtils.isValidString(this.f58648f.m52068j0().m50902k())) {
            arrayList.add(m52475q());
        } else {
            arrayList.add(new C5280xh(AbstractC4123a4.m45764b(), false, this.f53947a));
        }
        arrayList.add(new C5280xh(AbstractC4123a4.m45759a(), true, this.f53947a));
        return arrayList;
    }

    /* JADX INFO: renamed from: w */
    private void m52477w() {
        StringBuilder sb = new StringBuilder("\n========== MEDIATION DEBUGGER ==========");
        sb.append("\n========== APP INFO ==========");
        sb.append("\nDev Build - " + AbstractC5325yp.m54263c(this.f58648f));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nTest Mode - ");
        sb2.append(this.f58648f.m52070k0().m53594c() ? "enabled" : "disabled");
        sb.append(sb2.toString());
        sb.append("\nTarget SDK - " + this.f58648f.m52092x().m52139B().get("target_sdk"));
        sb.append("\n========== MAX ==========");
        String str = AppLovinSdk.VERSION;
        String str2 = (String) this.f58648f.m52027a(C5097sj.f58797K3);
        String strM53074b = C5188v.m53074b();
        sb.append("\nSDK Version - " + str);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("\nPlugin Version - ");
        if (!StringUtils.isValidString(str2)) {
            str2 = "None";
        }
        sb3.append(str2);
        sb.append(sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append("\nAd Review Version - ");
        if (!StringUtils.isValidString(strM53074b)) {
            strM53074b = "Disabled";
        }
        sb4.append(strM53074b);
        sb.append(sb4.toString());
        if (this.f58648f.m52097z0()) {
            String strM54208a = AbstractC5325yp.m54208a(this.f58648f.m52058f0());
            StringBuilder sb5 = new StringBuilder();
            sb5.append("\nUnity Version - ");
            sb5.append(StringUtils.isValidString(strM54208a) ? strM54208a : "None");
            sb.append(sb5.toString());
        }
        sb.append("\n========== PRIVACY ==========");
        sb.append(AbstractC4123a4.m45760a(this.f53947a));
        sb.append(this.f58648f.m52087u().m48433f());
        sb.append("\n========== CMP (CONSENT MANAGEMENT PLATFORM) ==========");
        sb.append(this.f58648f.m52068j0().m50901j());
        sb.append("\n========== NETWORK CONSENT STATUSES ==========");
        Iterator it = this.f58648f.m52068j0().m50900i().iterator();
        while (it.hasNext()) {
            sb.append(((C4919rn) it.next()).m51307e());
        }
        sb.append("\n========== NETWORKS ==========");
        Iterator it2 = this.f58661s.iterator();
        while (it2.hasNext()) {
            m52463a(sb, ((C4507je) it2.next()).m49034j());
        }
        Iterator it3 = this.f58662t.iterator();
        while (it3.hasNext()) {
            m52463a(sb, ((C4507je) it3.next()).m49034j());
        }
        Iterator it4 = this.f58660r.iterator();
        while (it4.hasNext()) {
            m52463a(sb, ((C4507je) it4.next()).m49034j());
        }
        sb.append("\n========== AD UNITS ==========");
        Iterator it5 = this.f58649g.iterator();
        while (it5.hasNext()) {
            m52463a(sb, ((C5336z) it5.next()).m54297e());
        }
        sb.append("\n========== END ==========");
        C5030n.m52222g("MediationDebuggerListAdapter", sb.toString());
        this.f58657o.append(sb.toString());
    }

    @Override // com.applovin.impl.C5300y0.a
    /* JADX INFO: renamed from: a */
    public void mo52478a(C5226w0 c5226w0, String str) {
        C5263x0 c5263x0;
        String strM52458a;
        c cVarM52457a;
        c cVar;
        String str2;
        ArrayList arrayList = new ArrayList();
        for (C5263x0 c5263x1 : this.f58651i) {
            List list = (List) c5226w0.m53293a().get(c5263x1.m53656b());
            if (list == null || !list.contains(c5263x1)) {
                this.f58648f.m52003I();
                if (C5030n.m52216a()) {
                    this.f58648f.m52003I().m52230b("MediationDebuggerListAdapter", str + " is missing a required entry: " + c5263x1.m53658d());
                }
                arrayList.add(c5263x1);
            }
        }
        if (arrayList.isEmpty()) {
            str2 = "All required entries found at " + str + ".";
            cVar = c.SUCCESS;
        } else {
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    c5263x0 = null;
                    break;
                }
                c5263x0 = (C5263x0) it.next();
            } while (!c5263x0.m53661g());
            if (c5263x0 != null) {
                C5300y0.b bVar = C5300y0.b.MISSING_APPLOVIN_ENTRIES;
                strM52458a = m52458a(bVar, str, c5263x0.m53658d());
                cVarM52457a = m52457a(bVar);
            } else {
                C5300y0.b bVar2 = C5300y0.b.MISSING_NON_APPLOVIN_ENTRIES;
                strM52458a = m52458a(bVar2, str, null);
                cVarM52457a = m52457a(bVar2);
            }
            String str3 = strM52458a;
            cVar = cVarM52457a;
            str2 = str3;
        }
        this.f58668z.add(m52455a(str2, cVar));
        m47283c();
    }

    @Override // com.applovin.impl.C5300y0.a
    /* JADX INFO: renamed from: a */
    public void mo52479a(C5300y0.b bVar, String str) {
        if (bVar != C5300y0.b.APP_DETAILS_NOT_FOUND) {
            this.f58668z.add(m52455a(m52458a(bVar, str, null), m52457a(bVar)));
            m47283c();
        } else {
            this.f58648f.m52003I();
            if (C5030n.m52216a()) {
                this.f58648f.m52003I().m52227a("MediationDebuggerListAdapter", "Could not retrieve app details for this package name; app-ads.txt row will not show on the mediation debugger.");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52480a(List list, List list2, List list3, List list4, String str, String str2, String str3, Boolean bool, boolean z2, C5018j c5018j) {
        this.f58648f = c5018j;
        this.f58649g = list2;
        this.f58650h = list3;
        this.f58651i = list4;
        this.f58652j = str;
        this.f58653k = str2;
        this.f58654l = str3;
        this.f58655m = bool;
        this.f58656n = z2;
        if (list != null && this.f58658p.compareAndSet(false, true)) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52227a("MediationDebuggerListAdapter", "Populating networks...");
            }
            c5018j.m52068j0().m50890a(list);
            m52467c(list);
            m52466b(list2);
            m52468d(this.f58662t);
            this.f58667y.addAll(m52470i());
            this.f58668z.addAll(m52474p());
            this.f58642A.addAll(m52476r());
            this.f58643B.addAll(m52469f());
            this.f58644C = m52461a(this.f58660r);
            this.f58645D = m52461a(this.f58661s);
            this.f58646E = m52461a(this.f58662t);
            this.f58647F = m52461a(this.f58663u);
            ArrayList arrayList = new ArrayList(3);
            arrayList.add("privacy_setting_updated");
            arrayList.add("network_sdk_version_updated");
            arrayList.add("live_networks_updated");
            arrayList.add("test_mode_networks_updated");
            AppLovinCommunicator.getInstance(this.f53947a).subscribe(this, arrayList);
            m52477w();
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.s50
            @Override // java.lang.Runnable
            public final void run() {
                this.f57963b.notifyDataSetChanged();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public boolean m52481a(C4245cc c4245cc) {
        if (c4245cc.mo46822k() == null) {
            return false;
        }
        return "MAX Terms and Privacy Policy Flow".equals(c4245cc.mo46822k().toString());
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: b */
    protected int mo46357b() {
        return e.COUNT.ordinal();
    }

    /* JADX INFO: renamed from: b */
    public void m52482b(boolean z2) {
        this.f58659q = z2;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: c */
    protected List mo46358c(int i3) {
        if (i3 == e.APP_INFO.ordinal()) {
            return this.f58667y;
        }
        if (i3 == e.MAX.ordinal()) {
            return this.f58668z;
        }
        if (i3 == e.PRIVACY.ordinal()) {
            return this.f58642A;
        }
        if (i3 == e.ADS.ordinal()) {
            return this.f58643B;
        }
        if (i3 == e.INCOMPLETE_NETWORKS.ordinal()) {
            return this.f58644C;
        }
        if (i3 == e.MICRO_SDK_PARTNER_NETWORKS.ordinal()) {
            return this.f58645D;
        }
        return i3 == e.COMPLETED_NETWORKS.ordinal() ? this.f58646E : this.f58647F;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: d */
    protected int mo46359d(int i3) {
        if (i3 == e.APP_INFO.ordinal()) {
            return this.f58667y.size();
        }
        if (i3 == e.MAX.ordinal()) {
            return this.f58668z.size();
        }
        if (i3 == e.PRIVACY.ordinal()) {
            return this.f58642A.size();
        }
        if (i3 == e.ADS.ordinal()) {
            return this.f58643B.size();
        }
        if (i3 == e.INCOMPLETE_NETWORKS.ordinal()) {
            return this.f58644C.size();
        }
        if (i3 == e.MICRO_SDK_PARTNER_NETWORKS.ordinal()) {
            return this.f58645D.size();
        }
        return i3 == e.COMPLETED_NETWORKS.ordinal() ? this.f58646E.size() : this.f58647F.size();
    }

    /* JADX INFO: renamed from: d */
    public boolean m52483d() {
        return this.f58659q;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc
    /* JADX INFO: renamed from: e */
    protected C4245cc mo46360e(int i3) {
        if (i3 == e.APP_INFO.ordinal()) {
            return new C4365fj("APP INFO");
        }
        if (i3 == e.MAX.ordinal()) {
            return new C4365fj("MAX");
        }
        if (i3 == e.PRIVACY.ordinal()) {
            return new C4365fj("PRIVACY");
        }
        if (i3 == e.ADS.ordinal()) {
            return new C4365fj("ADS");
        }
        if (i3 == e.INCOMPLETE_NETWORKS.ordinal()) {
            return new C4365fj("INCOMPLETE SDK INTEGRATIONS");
        }
        if (i3 == e.MICRO_SDK_PARTNER_NETWORKS.ordinal()) {
            return new C4365fj("APPLOVIN MICRO SDK PARTNERS");
        }
        return i3 == e.COMPLETED_NETWORKS.ordinal() ? new C4365fj("COMPLETED SDK INTEGRATIONS") : new C4365fj("MISSING SDK INTEGRATIONS");
    }

    /* JADX INFO: renamed from: e */
    public List m52484e() {
        return this.f58649g;
    }

    /* JADX INFO: renamed from: g */
    public String m52485g() {
        return this.f58653k;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "MediationDebuggerListAdapter";
    }

    /* JADX INFO: renamed from: h */
    public String m52486h() {
        return this.f58652j;
    }

    /* JADX INFO: renamed from: j */
    public List m52487j() {
        return this.f58664v;
    }

    /* JADX INFO: renamed from: n */
    public List m52488n() {
        return this.f58650h;
    }

    /* JADX INFO: renamed from: o */
    public String m52489o() {
        return this.f58657o.toString();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("privacy_setting_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.f58642A = m52476r();
            m47283c();
            return;
        }
        if ("network_sdk_version_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.f58644C = m52461a(this.f58660r);
            this.f58645D = m52461a(this.f58661s);
            this.f58646E = m52461a(this.f58662t);
            m47283c();
            return;
        }
        if ("live_networks_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.f58643B = m52460a(m52459a((List) appLovinCommunicatorMessage.getMessageData().getStringArrayList("live_networks"), true), (String) null);
            m47283c();
        } else if ("test_mode_networks_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.f58643B = m52460a((String) null, m52459a((List) appLovinCommunicatorMessage.getMessageData().getStringArrayList("test_mode_networks"), false));
            m47283c();
        }
    }

    /* JADX INFO: renamed from: s */
    public C5018j m52490s() {
        return this.f58648f;
    }

    /* JADX INFO: renamed from: t */
    public List m52491t() {
        return this.f58666x;
    }

    public String toString() {
        return "MediationDebuggerListAdapter{isInitialized=" + this.f58658p.get() + "}";
    }

    /* JADX INFO: renamed from: u */
    public List m52492u() {
        return this.f58665w;
    }

    /* JADX INFO: renamed from: v */
    public boolean m52493v() {
        return this.f58658p.get();
    }
}
