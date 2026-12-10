package com.json;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.controller.C14038e;
import com.json.sdk.controller.FeaturesManager;
import com.json.sdk.utils.IronSourceStorageUtils;
import com.json.sdk.utils.Logger;
import com.json.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.qi */
/* JADX INFO: loaded from: classes6.dex */
public final class C13950qi implements InterfaceC14261xp, InterfaceC13904p9, InterfaceC13867o9, InterfaceC13736m9, InterfaceC13830n9, InterfaceC14217wi, InterfaceC13522gn {

    /* JADX INFO: renamed from: l */
    private static final String f102668l = "IronSourceAdsPublisherAgent";

    /* JADX INFO: renamed from: m */
    private static C13950qi f102669m;

    /* JADX INFO: renamed from: a */
    private C14038e f102670a;

    /* JADX INFO: renamed from: b */
    private String f102671b;

    /* JADX INFO: renamed from: c */
    private String f102672c;

    /* JADX INFO: renamed from: d */
    private C13583ia f102673d;

    /* JADX INFO: renamed from: e */
    private C13558hm f102674e;

    /* JADX INFO: renamed from: g */
    private C14281y8 f102676g;

    /* JADX INFO: renamed from: f */
    private boolean f102675f = false;

    /* JADX INFO: renamed from: h */
    private FeaturesManager f102677h = FeaturesManager.getInstance();

    /* JADX INFO: renamed from: i */
    private InterfaceC13837ng.a f102678i = C13439el.m94402I().mo94423g();

    /* JADX INFO: renamed from: j */
    private InterfaceC13683l0.a f102679j = C13439el.m94402I().mo94415A();

    /* JADX INFO: renamed from: k */
    private InterfaceC13683l0 f102680k = C13439el.m94407N().mo94416B();

    /* JADX INFO: renamed from: com.ironsource.qi$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f102681a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f102682b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C13546ha f102683c;

        a(String str, String str2, C13546ha c13546ha) {
            this.f102681a = str;
            this.f102682b = str2;
            this.f102683c = c13546ha;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13950qi.this.f102670a.mo97952a(this.f102681a, this.f102682b, this.f102683c, (InterfaceC13904p9) C13950qi.this);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.qi$b */
    /* JADX INFO: loaded from: classes7.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ JSONObject f102685a;

        b(JSONObject jSONObject) {
            this.f102685a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13950qi.this.f102670a.mo97956a(this.f102685a, (InterfaceC13904p9) C13950qi.this);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.qi$c */
    /* JADX INFO: loaded from: classes8.dex */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f102687a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f102688b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C13546ha f102689c;

        c(String str, String str2, C13546ha c13546ha) {
            this.f102687a = str;
            this.f102688b = str2;
            this.f102689c = c13546ha;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13950qi.this.f102670a.mo97951a(this.f102687a, this.f102688b, this.f102689c, (InterfaceC13867o9) C13950qi.this);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.qi$d */
    /* JADX INFO: loaded from: classes12.dex */
    class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f102691a;

        d(String str) {
            this.f102691a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13950qi.this.f102670a.mo97948a(this.f102691a, C13950qi.this);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.qi$e */
    /* JADX INFO: loaded from: classes14.dex */
    class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ JSONObject f102693a;

        e(JSONObject jSONObject) {
            this.f102693a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13950qi.this.f102670a.mo97955a(this.f102693a, (InterfaceC13867o9) C13950qi.this);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.qi$f */
    /* JADX INFO: loaded from: classes3.dex */
    class f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13802mi f102695a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f102696b;

        f(C13802mi c13802mi, Map map) {
            this.f102695a = c13802mi;
            this.f102696b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13947qf.e eVar = this.f102695a.m96970i() ? C13947qf.e.Banner : C13947qf.e.Interstitial;
            C13546ha c13546haM95351a = C13950qi.this.f102673d.m95351a(eVar, this.f102695a);
            C14066sf c14066sf = new C14066sf();
            c14066sf.m98233a(C13832nb.f102303x, Boolean.valueOf(this.f102695a.m96971j())).m98233a(C13832nb.f102265G, Boolean.valueOf(this.f102695a.m96974m())).m98233a(C13832nb.f102301v, this.f102695a.m96968g()).m98233a(C13832nb.f102302w, C14254xi.m98945a(this.f102695a)).m98233a(C13832nb.f102267I, Long.valueOf(C13573i0.f100608a.m95276b(this.f102695a.m96966e())));
            C14251xf.m98941a(C14187vp.f104351h, c14066sf.m98234a());
            if (eVar == C13947qf.e.Banner) {
                C13950qi.this.f102670a.mo97950a(C13950qi.this.f102671b, C13950qi.this.f102672c, c13546haM95351a, (InterfaceC13830n9) C13950qi.this);
                C13950qi.this.f102670a.mo97944a(c13546haM95351a, this.f102696b, (InterfaceC13830n9) C13950qi.this);
            } else {
                C13950qi.this.f102670a.mo97951a(C13950qi.this.f102671b, C13950qi.this.f102672c, c13546haM95351a, (InterfaceC13867o9) C13950qi.this);
                C13950qi.this.f102670a.mo97960b(c13546haM95351a, this.f102696b, C13950qi.this);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.qi$g */
    /* JADX INFO: loaded from: classes7.dex */
    class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13546ha f102698a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f102699b;

        g(C13546ha c13546ha, Map map) {
            this.f102698a = c13546ha;
            this.f102699b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13950qi.this.f102670a.mo97945a(this.f102698a, this.f102699b, (InterfaceC13867o9) C13950qi.this);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.qi$h */
    class h implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13802mi f102701a;

        h(C13802mi c13802mi) {
            this.f102701a = c13802mi;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13947qf.e eVar = this.f102701a.m96970i() ? C13947qf.e.Banner : C13947qf.e.Interstitial;
            C13546ha c13546haM95351a = C13950qi.this.f102673d.m95351a(eVar, this.f102701a);
            C14066sf c14066sf = new C14066sf();
            c14066sf.m98233a(C13832nb.f102303x, Boolean.valueOf(this.f102701a.m96971j())).m98233a(C13832nb.f102301v, this.f102701a.m96968g()).m98233a(C13832nb.f102302w, C14254xi.m98945a(this.f102701a)).m98233a("isMultipleAdObjects", Boolean.valueOf(this.f102701a.m96973l()));
            C14251xf.m98941a(C14187vp.f104356m, c14066sf.m98234a());
            if (eVar == C13947qf.e.Banner) {
                C13950qi.this.f102670a.mo97943a(c13546haM95351a);
            } else {
                c13546haM95351a.m95097a(false);
                C13950qi.this.f102670a.mo97959b(c13546haM95351a);
            }
        }
    }

    private C13950qi(Context context, int i3) {
        m97609b(context);
    }

    C13950qi(String str, String str2, Context context) {
        this.f102671b = str;
        this.f102672c = str2;
        m97609b(context);
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC13331bn m97600a(C13546ha c13546ha) {
        if (c13546ha == null) {
            return null;
        }
        return (InterfaceC13331bn) c13546ha.m95108i();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C13950qi m97601a(Context context) throws Exception {
        return m97602a(context, 0);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C13950qi m97602a(Context context, int i3) throws Exception {
        try {
            Logger.m98226i(f102668l, "getInstance()");
            if (f102669m == null) {
                f102669m = new C13950qi(context, i3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f102669m;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC14217wi m97604a(Context context, String str, String str2) {
        return m97605a(str, str2, context);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized InterfaceC14217wi m97605a(String str, String str2, Context context) {
        try {
            if (f102669m == null) {
                C14251xf.m98940a(C14187vp.f104344a);
                f102669m = new C13950qi(str, str2, context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f102669m;
    }

    /* JADX INFO: renamed from: a */
    private Map<String, String> m97606a(Map<String, String> map) {
        map.put("adm", SDKUtils.decodeString(map.get("adm")));
        return map;
    }

    /* JADX INFO: renamed from: b */
    private InterfaceC13404dn m97607b(C13546ha c13546ha) {
        if (c13546ha == null) {
            return null;
        }
        return (InterfaceC13404dn) c13546ha.m95108i();
    }

    /* JADX INFO: renamed from: b */
    private void m97609b(Context context) {
        try {
            JSONObject networkConfiguration = SDKUtils.getNetworkConfiguration();
            C13400dj.m94286a(context);
            IronSourceStorageUtils.initializeCacheDirectory(context, new C13564hs(SDKUtils.getNetworkConfiguration().optJSONObject(C14170v8.a.f103995j)));
            C13400dj.m94288e().m94297d(SDKUtils.getSDKVersion());
            this.f102673d = new C13583ia();
            C14281y8 c14281y8 = new C14281y8();
            this.f102676g = c14281y8;
            if (context instanceof Activity) {
                c14281y8.m99035a((Activity) context);
            }
            int debugMode = this.f102677h.getDebugMode();
            this.f102674e = new C13558hm();
            this.f102670a = new C14038e(context, this.f102676g, this.f102673d, C14176ve.f104298a, debugMode, this.f102677h.getDataManagerConfig(), this.f102671b, this.f102672c, this.f102674e);
            Logger.enableLogging(debugMode);
            Logger.m98226i(f102668l, "C'tor");
            m97619a(context, networkConfiguration);
            this.f102674e.m95249d();
            this.f102674e.m95250e();
            this.f102674e.m95240a(context);
            this.f102674e.m95246b();
            this.f102674e.m95239a();
            this.f102674e.m95247b(context);
            this.f102674e.m95248c();
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m97610b(C13802mi c13802mi, Map<String, String> map) {
        Logger.m98222d(f102668l, "loadOnNewInstance " + c13802mi.m96966e());
        this.f102670a.m97947a(new f(c13802mi, map));
    }

    /* JADX INFO: renamed from: c */
    private InterfaceC13596in m97611c(C13546ha c13546ha) {
        if (c13546ha == null) {
            return null;
        }
        return (InterfaceC13596in) c13546ha.m95108i();
    }

    /* JADX INFO: renamed from: c */
    private void m97613c(C13802mi c13802mi, Map<String, String> map) {
        try {
            map = m97606a(map);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            C14066sf c14066sfM98233a = new C14066sf().m98233a(C13832nb.f102259A, e3.getMessage()).m98233a(C13832nb.f102303x, Boolean.valueOf(c13802mi.m96971j())).m98233a(C13832nb.f102265G, Boolean.valueOf(c13802mi.m96974m())).m98233a(C13832nb.f102301v, c13802mi.m96968g()).m98233a(C13832nb.f102302w, C14254xi.m98945a(c13802mi)).m98233a(C13832nb.f102267I, Long.valueOf(C13573i0.f100608a.m95276b(c13802mi.m96966e())));
            C13573i0.f100608a.m95274a(c13802mi.m96966e());
            C14251xf.m98941a(C14187vp.f104354k, c14066sfM98233a.m98234a());
            IronLog.INTERNAL.error(e3.toString());
            Logger.m98222d(f102668l, "loadInAppBiddingAd failed decoding  ADM " + e3.getMessage());
        }
        m97610b(c13802mi, map);
    }

    /* JADX INFO: renamed from: d */
    private C13546ha m97614d(C13947qf.e eVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f102673d.m95352a(eVar, str);
    }

    @Override // com.json.InterfaceC14217wi
    /* JADX INFO: renamed from: a */
    public C14038e mo97616a() {
        return this.f102670a;
    }

    @Override // com.json.InterfaceC14261xp, com.json.InterfaceC14217wi
    /* JADX INFO: renamed from: a */
    public void mo97617a(Activity activity) {
        try {
            Logger.m98226i(f102668l, "release()");
            C13693la.m95851g();
            this.f102676g.m99036b();
            this.f102670a.mo97942a((Context) activity);
            this.f102670a.destroy();
            this.f102670a = null;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
        }
        f102669m = null;
    }

    @Override // com.json.InterfaceC14291yi
    /* JADX INFO: renamed from: a */
    public void mo97618a(Activity activity, C13802mi c13802mi, Map<String, String> map) {
        this.f102676g.m99035a(activity);
        Logger.m98226i(f102668l, "showAd " + c13802mi.m96966e());
        C13546ha c13546haM95352a = this.f102673d.m95352a(C13947qf.e.Interstitial, c13802mi.m96966e());
        if (c13546haM95352a == null) {
            return;
        }
        this.f102670a.m97947a(new g(c13546haM95352a, map));
    }

    /* JADX INFO: renamed from: a */
    public void m97619a(Context context, JSONObject jSONObject) {
        boolean zOptBoolean = jSONObject.optBoolean(C14170v8.a.f103991f, false);
        this.f102675f = zOptBoolean;
        if (zOptBoolean) {
            try {
                ((Application) context).registerActivityLifecycleCallbacks(new C13572i(this));
            } catch (Throwable th) {
                C13582i9.m95343d().m95345a(th);
                C14066sf c14066sf = new C14066sf();
                c14066sf.m98233a(C13832nb.f102304y, th.getMessage());
                C14251xf.m98941a(C14187vp.f104364u, c14066sf.m98234a());
            }
        }
    }

    @Override // com.json.InterfaceC14291yi
    /* JADX INFO: renamed from: a */
    public void mo97620a(C13802mi c13802mi, Map<String, String> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        map.put(C14170v8.h.f104211y0, String.valueOf(jCurrentTimeMillis));
        C13573i0.f100608a.m95275a(c13802mi.m96966e(), jCurrentTimeMillis);
        C14066sf c14066sf = new C14066sf();
        c14066sf.m98233a(C13832nb.f102303x, Boolean.valueOf(c13802mi.m96971j())).m98233a(C13832nb.f102265G, Boolean.valueOf(c13802mi.m96974m())).m98233a(C13832nb.f102301v, c13802mi.m96968g()).m98233a(C13832nb.f102302w, C14254xi.m98945a(c13802mi)).m98233a(C13832nb.f102267I, Long.valueOf(jCurrentTimeMillis));
        C14251xf.m98941a(C14187vp.f104349f, c14066sf.m98234a());
        Logger.m98222d(f102668l, "loadAd " + c13802mi.m96966e());
        C13646k0 c13646k0 = new C13646k0(c13802mi);
        this.f102679j.mo95787a(c13646k0);
        this.f102679j.mo95788a(new JSONObject(map), EnumC13610j1.LOAD_REQUEST, c13646k0.m95585c());
        if (m97631c(c13802mi)) {
            this.f102678i.mo95967a(new C13885or(c13646k0));
        }
        if (c13802mi.m96972k()) {
            m97613c(c13802mi, map);
        } else {
            m97610b(c13802mi, map);
        }
    }

    @Override // com.json.InterfaceC13736m9
    /* JADX INFO: renamed from: a */
    public void mo96148a(C13947qf.e eVar, String str) {
        InterfaceC13404dn interfaceC13404dnM97607b;
        C13546ha c13546haM97614d = m97614d(eVar, str);
        if (c13546haM97614d != null) {
            if (eVar == C13947qf.e.RewardedVideo) {
                InterfaceC13596in interfaceC13596inM97611c = m97611c(c13546haM97614d);
                if (interfaceC13596inM97611c != null) {
                    interfaceC13596inM97611c.m95384c();
                    return;
                }
                return;
            }
            if (eVar != C13947qf.e.Interstitial || (interfaceC13404dnM97607b = m97607b(c13546haM97614d)) == null) {
                return;
            }
            interfaceC13404dnM97607b.onInterstitialClose();
        }
    }

    @Override // com.json.InterfaceC13736m9
    /* JADX INFO: renamed from: a */
    public void mo96149a(C13947qf.e eVar, String str, C14008s2 c14008s2) {
        InterfaceC13331bn interfaceC13331bnM97600a;
        C13546ha c13546haM97614d = m97614d(eVar, str);
        if (c13546haM97614d != null) {
            c13546haM97614d.m95100b(2);
            if (eVar == C13947qf.e.RewardedVideo) {
                InterfaceC13596in interfaceC13596inM97611c = m97611c(c13546haM97614d);
                if (interfaceC13596inM97611c != null) {
                    interfaceC13596inM97611c.m95379a(c14008s2);
                    return;
                }
                return;
            }
            if (eVar == C13947qf.e.Interstitial) {
                InterfaceC13404dn interfaceC13404dnM97607b = m97607b(c13546haM97614d);
                if (interfaceC13404dnM97607b != null) {
                    interfaceC13404dnM97607b.onInterstitialInitSuccess();
                    return;
                }
                return;
            }
            if (eVar != C13947qf.e.Banner || (interfaceC13331bnM97600a = m97600a(c13546haM97614d)) == null) {
                return;
            }
            interfaceC13331bnM97600a.onBannerInitSuccess();
        }
    }

    @Override // com.json.InterfaceC13736m9
    /* JADX INFO: renamed from: a */
    public void mo96150a(C13947qf.e eVar, String str, String str2) {
        InterfaceC13331bn interfaceC13331bnM97600a;
        C13546ha c13546haM97614d = m97614d(eVar, str);
        C14066sf c14066sfM98233a = new C14066sf().m98233a(C13832nb.f102301v, str).m98233a(C13832nb.f102302w, eVar).m98233a(C13832nb.f102259A, str2);
        if (c13546haM97614d != null) {
            C13573i0 c13573i0 = C13573i0.f100608a;
            c14066sfM98233a.m98233a(C13832nb.f102267I, Long.valueOf(c13573i0.m95276b(c13546haM97614d.m95107h())));
            c14066sfM98233a.m98233a(C13832nb.f102303x, Boolean.valueOf(C14288yf.m99067a(c13546haM97614d)));
            c13573i0.m95274a(c13546haM97614d.m95107h());
            c13546haM97614d.m95100b(3);
            if (eVar == C13947qf.e.RewardedVideo) {
                InterfaceC13596in interfaceC13596inM97611c = m97611c(c13546haM97614d);
                if (interfaceC13596inM97611c != null) {
                    interfaceC13596inM97611c.m95383b(str2);
                }
            } else if (eVar == C13947qf.e.Interstitial) {
                InterfaceC13404dn interfaceC13404dnM97607b = m97607b(c13546haM97614d);
                if (interfaceC13404dnM97607b != null) {
                    interfaceC13404dnM97607b.onInterstitialInitFailed(str2);
                }
            } else if (eVar == C13947qf.e.Banner && (interfaceC13331bnM97600a = m97600a(c13546haM97614d)) != null) {
                interfaceC13331bnM97600a.onBannerLoadFail(str2);
            }
        }
        C14251xf.m98941a(C14187vp.f104352i, c14066sfM98233a.m98234a());
    }

    @Override // com.json.InterfaceC13736m9
    /* JADX INFO: renamed from: a */
    public void mo96151a(C13947qf.e eVar, String str, String str2, JSONObject jSONObject) {
        InterfaceC13331bn interfaceC13331bnM97600a;
        C13546ha c13546haM97614d = m97614d(eVar, str);
        if (c13546haM97614d == null || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            Logger.m98226i(f102668l, "Received Event Notification: " + str2 + " for demand source: " + c13546haM97614d.m95105f());
            if (eVar == C13947qf.e.Interstitial) {
                InterfaceC13404dn interfaceC13404dnM97607b = m97607b(c13546haM97614d);
                if (interfaceC13404dnM97607b != null) {
                    jSONObject.put("demandSourceName", str);
                    interfaceC13404dnM97607b.onInterstitialEventNotificationReceived(str2, jSONObject);
                }
            } else if (eVar == C13947qf.e.RewardedVideo) {
                InterfaceC13596in interfaceC13596inM97611c = m97611c(c13546haM97614d);
                if (interfaceC13596inM97611c != null) {
                    jSONObject.put("demandSourceName", str);
                    interfaceC13596inM97611c.m95381a(str2, jSONObject);
                }
            } else if (eVar == C13947qf.e.Banner && (interfaceC13331bnM97600a = m97600a(c13546haM97614d)) != null) {
                jSONObject.put("demandSourceName", str);
                if (str2.equalsIgnoreCase("impressions")) {
                    interfaceC13331bnM97600a.onBannerShowSuccess();
                }
            }
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    @Override // com.json.InterfaceC13904p9
    /* JADX INFO: renamed from: a */
    public void mo97390a(String str, int i3) {
        InterfaceC13596in interfaceC13596inM97611c;
        C13546ha c13546haM97614d = m97614d(C13947qf.e.RewardedVideo, str);
        if (c13546haM97614d == null || (interfaceC13596inM97611c = m97611c(c13546haM97614d)) == null) {
            return;
        }
        interfaceC13596inM97611c.m95378a(i3);
    }

    @Override // com.json.InterfaceC13830n9
    /* JADX INFO: renamed from: a */
    public void mo97092a(String str, C13624jf c13624jf) {
        InterfaceC13331bn interfaceC13331bnM97600a;
        C13546ha c13546haM97614d = m97614d(C13947qf.e.Banner, str);
        if (c13546haM97614d == null || (interfaceC13331bnM97600a = m97600a(c13546haM97614d)) == null) {
            return;
        }
        interfaceC13331bnM97600a.onBannerLoadSuccess(c13546haM97614d.m95101c(), c13624jf);
    }

    @Override // com.json.InterfaceC13830n9
    /* JADX INFO: renamed from: a */
    public void mo97093a(String str, String str2) {
        InterfaceC13331bn interfaceC13331bnM97600a;
        C13546ha c13546haM97614d = m97614d(C13947qf.e.Banner, str);
        if (c13546haM97614d == null || (interfaceC13331bnM97600a = m97600a(c13546haM97614d)) == null) {
            return;
        }
        interfaceC13331bnM97600a.onBannerLoadFail(str2);
    }

    @Override // com.json.InterfaceC14261xp
    /* JADX INFO: renamed from: a */
    public void mo97621a(String str, String str2, int i3) {
        C13947qf.e productType;
        C13546ha c13546haM95352a;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (productType = SDKUtils.getProductType(str)) == null || (c13546haM95352a = this.f102673d.m95352a(productType, str2)) == null) {
            return;
        }
        c13546haM95352a.m95102c(i3);
    }

    @Override // com.json.InterfaceC14261xp
    /* JADX INFO: renamed from: a */
    public void mo97622a(String str, String str2, String str3, Map<String, String> map, InterfaceC13404dn interfaceC13404dn) {
        this.f102671b = str;
        this.f102672c = str2;
        this.f102670a.m97947a(new c(str, str2, this.f102673d.m95353a(C13947qf.e.Interstitial, str3, map, interfaceC13404dn)));
    }

    @Override // com.json.InterfaceC14261xp
    /* JADX INFO: renamed from: a */
    public void mo97623a(String str, String str2, String str3, Map<String, String> map, InterfaceC13596in interfaceC13596in) {
        this.f102671b = str;
        this.f102672c = str2;
        this.f102670a.m97947a(new a(str, str2, this.f102673d.m95353a(C13947qf.e.RewardedVideo, str3, map, interfaceC13596in)));
    }

    @Override // com.json.InterfaceC13867o9
    /* JADX INFO: renamed from: a */
    public void mo97206a(String str, JSONObject jSONObject) {
        C13947qf.e eVar = C13947qf.e.Interstitial;
        C13546ha c13546haM97614d = m97614d(eVar, str);
        C14066sf c14066sfM98233a = new C14066sf().m98233a(C13832nb.f102301v, str);
        if (c13546haM97614d != null) {
            C13802mi c13802miM95101c = c13546haM97614d.m95101c();
            this.f102679j.mo95788a(jSONObject, EnumC13610j1.LOAD_SUCCESS, c13802miM95101c.m96966e());
            if (m97631c(c13802miM95101c)) {
                this.f102678i.mo95967a(new C13922pr(this.f102680k.mo95784a(c13802miM95101c.m96966e())));
            }
            C14066sf c14066sfM98233a2 = c14066sfM98233a.m98233a(C13832nb.f102302w, C14288yf.m99064a(c13546haM97614d, eVar)).m98233a(C13832nb.f102303x, Boolean.valueOf(C14288yf.m99067a(c13546haM97614d)));
            C13573i0 c13573i0 = C13573i0.f100608a;
            c14066sfM98233a2.m98233a(C13832nb.f102267I, Long.valueOf(c13573i0.m95276b(c13546haM97614d.m95107h())));
            c13573i0.m95274a(c13546haM97614d.m95107h());
            InterfaceC13404dn interfaceC13404dnM97607b = m97607b(c13546haM97614d);
            if (interfaceC13404dnM97607b != null) {
                interfaceC13404dnM97607b.onInterstitialLoadSuccess(c13546haM97614d.m95101c());
            }
        }
        C14251xf.m98941a(C14187vp.f104355l, c14066sfM98233a.m98234a());
    }

    @Override // com.json.InterfaceC14261xp
    /* JADX INFO: renamed from: a */
    public void mo97624a(JSONObject jSONObject) {
        this.f102670a.m97947a(new b(jSONObject));
    }

    @Override // com.json.InterfaceC14291yi
    /* JADX INFO: renamed from: a */
    public boolean mo97625a(C13802mi c13802mi) {
        Logger.m98222d(f102668l, "isAdAvailable " + c13802mi.m96966e());
        C13546ha c13546haM95352a = this.f102673d.m95352a(C13947qf.e.Interstitial, c13802mi.m96966e());
        if (c13546haM95352a == null) {
            return false;
        }
        return c13546haM95352a.m95103d();
    }

    @Override // com.json.InterfaceC14261xp
    /* JADX INFO: renamed from: a */
    public boolean mo97626a(String str) {
        return this.f102670a.mo97957a(str);
    }

    @Override // com.json.InterfaceC13522gn
    /* JADX INFO: renamed from: b */
    public void mo94929b(Activity activity) {
        try {
            this.f102670a.mo97962d();
            this.f102670a.mo97942a((Context) activity);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    @Override // com.json.InterfaceC14291yi
    /* JADX INFO: renamed from: b */
    public void mo97627b(Activity activity, C13802mi c13802mi, Map<String, String> map) {
        this.f102676g.m99035a(activity);
        mo97620a(c13802mi, map);
    }

    @Override // com.json.InterfaceC14291yi
    /* JADX INFO: renamed from: b */
    public void mo97628b(C13802mi c13802mi) {
        Logger.m98222d(f102668l, "destroyInstance " + c13802mi.m96966e());
        if (m97631c(c13802mi)) {
            this.f102679j.mo95786a(EnumC13610j1.DESTROYED, c13802mi.m96966e());
            this.f102678i.mo95967a(new C13848nr(this.f102680k.mo95784a(c13802mi.m96966e())));
        }
        this.f102670a.m97947a(new h(c13802mi));
    }

    @Override // com.json.InterfaceC13736m9
    /* JADX INFO: renamed from: b */
    public void mo96152b(C13947qf.e eVar, String str) {
        InterfaceC13596in interfaceC13596inM97611c;
        C13546ha c13546haM97614d = m97614d(eVar, str);
        if (c13546haM97614d != null) {
            if (eVar == C13947qf.e.Interstitial) {
                InterfaceC13404dn interfaceC13404dnM97607b = m97607b(c13546haM97614d);
                if (interfaceC13404dnM97607b != null) {
                    interfaceC13404dnM97607b.onInterstitialOpen();
                    return;
                }
                return;
            }
            if (eVar != C13947qf.e.RewardedVideo || (interfaceC13596inM97611c = m97611c(c13546haM97614d)) == null) {
                return;
            }
            interfaceC13596inM97611c.m95377a();
        }
    }

    @Override // com.json.InterfaceC13867o9
    /* JADX INFO: renamed from: b */
    public void mo97207b(String str) {
        C13546ha c13546haM97614d = m97614d(C13947qf.e.Interstitial, str);
        if (c13546haM97614d != null) {
            C13802mi c13802miM95101c = c13546haM97614d.m95101c();
            this.f102679j.mo95786a(EnumC13610j1.SHOW_SUCCESS, c13802miM95101c.m96966e());
            if (m97631c(c13802miM95101c)) {
                this.f102678i.mo95967a(new C13996rr(this.f102680k.mo95784a(c13802miM95101c.m96966e())));
            }
            InterfaceC13404dn interfaceC13404dnM97607b = m97607b(c13546haM97614d);
            if (interfaceC13404dnM97607b != null) {
                interfaceC13404dnM97607b.onInterstitialShowSuccess();
            }
        }
    }

    @Override // com.json.InterfaceC13867o9
    /* JADX INFO: renamed from: b */
    public void mo97208b(String str, String str2) {
        C13546ha c13546haM97614d = m97614d(C13947qf.e.Interstitial, str);
        if (c13546haM97614d != null) {
            C13802mi c13802miM95101c = c13546haM97614d.m95101c();
            this.f102679j.mo95786a(EnumC13610j1.SHOW_FAIL, c13802miM95101c.m96966e());
            if (m97631c(c13802miM95101c)) {
                this.f102678i.mo95967a(new C13959qr(this.f102680k.mo95784a(c13802miM95101c.m96966e())));
            }
            InterfaceC13404dn interfaceC13404dnM97607b = m97607b(c13546haM97614d);
            if (interfaceC13404dnM97607b != null) {
                interfaceC13404dnM97607b.onInterstitialShowFailed(str2);
            }
        }
    }

    @Override // com.json.InterfaceC14261xp
    /* JADX INFO: renamed from: b */
    public void mo97629b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("demandSourceName");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        this.f102670a.m97947a(new d(strOptString));
    }

    @Override // com.json.InterfaceC13522gn
    /* JADX INFO: renamed from: c */
    public void mo94930c(Activity activity) {
        this.f102676g.m99035a(activity);
        this.f102670a.mo97964f();
        this.f102670a.mo97958b(activity);
    }

    @Override // com.json.InterfaceC13736m9
    /* JADX INFO: renamed from: c */
    public void mo96153c(C13947qf.e eVar, String str) {
        InterfaceC13331bn interfaceC13331bnM97600a;
        C13546ha c13546haM97614d = m97614d(eVar, str);
        if (c13546haM97614d != null) {
            if (eVar == C13947qf.e.RewardedVideo) {
                InterfaceC13596in interfaceC13596inM97611c = m97611c(c13546haM97614d);
                if (interfaceC13596inM97611c != null) {
                    interfaceC13596inM97611c.m95385d();
                    return;
                }
                return;
            }
            if (eVar == C13947qf.e.Interstitial) {
                InterfaceC13404dn interfaceC13404dnM97607b = m97607b(c13546haM97614d);
                if (interfaceC13404dnM97607b != null) {
                    interfaceC13404dnM97607b.onInterstitialClick();
                    return;
                }
                return;
            }
            if (eVar != C13947qf.e.Banner || (interfaceC13331bnM97600a = m97600a(c13546haM97614d)) == null) {
                return;
            }
            interfaceC13331bnM97600a.onBannerClick();
        }
    }

    @Override // com.json.InterfaceC13904p9
    /* JADX INFO: renamed from: c */
    public void mo97391c(String str) {
        InterfaceC13596in interfaceC13596inM97611c;
        C13546ha c13546haM97614d = m97614d(C13947qf.e.RewardedVideo, str);
        if (c13546haM97614d == null || (interfaceC13596inM97611c = m97611c(c13546haM97614d)) == null) {
            return;
        }
        interfaceC13596inM97611c.m95382b();
    }

    @Override // com.json.InterfaceC13867o9
    /* JADX INFO: renamed from: c */
    public void mo97209c(String str, String str2) {
        C13947qf.e eVar = C13947qf.e.Interstitial;
        C13546ha c13546haM97614d = m97614d(eVar, str);
        C14066sf c14066sf = new C14066sf();
        c14066sf.m98233a(C13832nb.f102259A, str2).m98233a(C13832nb.f102301v, str);
        if (c13546haM97614d != null) {
            C14066sf c14066sfM98233a = c14066sf.m98233a(C13832nb.f102302w, C14288yf.m99064a(c13546haM97614d, eVar)).m98233a(C13832nb.f102304y, c13546haM97614d.m95104e() == 2 ? C13832nb.f102263E : C13832nb.f102264F).m98233a(C13832nb.f102303x, Boolean.valueOf(C14288yf.m99067a(c13546haM97614d)));
            C13573i0 c13573i0 = C13573i0.f100608a;
            c14066sfM98233a.m98233a(C13832nb.f102267I, Long.valueOf(c13573i0.m95276b(c13546haM97614d.m95107h())));
            c13573i0.m95274a(c13546haM97614d.m95107h());
            InterfaceC13404dn interfaceC13404dnM97607b = m97607b(c13546haM97614d);
            if (interfaceC13404dnM97607b != null) {
                interfaceC13404dnM97607b.onInterstitialLoadFailed(str2);
            }
        }
        C14251xf.m98941a(C14187vp.f104350g, c14066sf.m98234a());
    }

    @Override // com.json.InterfaceC14261xp
    /* JADX INFO: renamed from: c */
    public void mo97630c(JSONObject jSONObject) {
        this.f102670a.m97947a(new e(jSONObject));
    }

    /* JADX INFO: renamed from: c */
    public boolean m97631c(C13802mi c13802mi) {
        return c13802mi.m96973l() && !c13802mi.m96970i() && mo97625a(c13802mi);
    }

    @Override // com.json.InterfaceC13904p9
    /* JADX INFO: renamed from: d */
    public void mo97392d(String str, String str2) {
        InterfaceC13596in interfaceC13596inM97611c;
        C13546ha c13546haM97614d = m97614d(C13947qf.e.RewardedVideo, str);
        if (c13546haM97614d == null || (interfaceC13596inM97611c = m97611c(c13546haM97614d)) == null) {
            return;
        }
        interfaceC13596inM97611c.m95380a(str2);
    }

    @Override // com.json.InterfaceC13867o9
    public void onInterstitialAdRewarded(String str, int i3) {
        C13546ha c13546haM97614d = m97614d(C13947qf.e.Interstitial, str);
        InterfaceC13404dn interfaceC13404dnM97607b = m97607b(c13546haM97614d);
        if (c13546haM97614d == null || interfaceC13404dnM97607b == null) {
            return;
        }
        interfaceC13404dnM97607b.onInterstitialAdRewarded(str, i3);
    }

    @Override // com.json.InterfaceC14261xp, com.json.InterfaceC14217wi
    public void onPause(Activity activity) {
        if (this.f102675f) {
            return;
        }
        mo94929b(activity);
    }

    @Override // com.json.InterfaceC14261xp, com.json.InterfaceC14217wi
    public void onResume(Activity activity) {
        if (this.f102675f) {
            return;
        }
        mo94930c(activity);
    }
}
