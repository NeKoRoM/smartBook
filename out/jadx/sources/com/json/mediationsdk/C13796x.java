package com.json.mediationsdk;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.json.C13315b7;
import com.json.C13527gs;
import com.json.C13555hj;
import com.json.C13582i9;
import com.json.C13627ji;
import com.json.C13657kb;
import com.json.C14098ta;
import com.json.C14164v2;
import com.json.InterfaceC13808mo;
import com.json.InterfaceC14013s7;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.bidding.BiddingDataCallback;
import com.json.mediationsdk.config.ConfigFile;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.sdk.BannerSmashListener;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.x */
/* JADX INFO: loaded from: classes8.dex */
public class C13796x extends AbstractC13797y implements BannerSmashListener, C13527gs.a, InterfaceC14013s7 {

    /* JADX INFO: renamed from: h */
    private C13774k f102114h;

    /* JADX INFO: renamed from: i */
    private C13527gs f102115i;

    /* JADX INFO: renamed from: j */
    private a f102116j;

    /* JADX INFO: renamed from: k */
    private InterfaceC13808mo f102117k;

    /* JADX INFO: renamed from: l */
    private IronSourceBannerLayout f102118l;

    /* JADX INFO: renamed from: m */
    private String f102119m;

    /* JADX INFO: renamed from: n */
    private JSONObject f102120n;

    /* JADX INFO: renamed from: o */
    private int f102121o;

    /* JADX INFO: renamed from: p */
    private String f102122p;

    /* JADX INFO: renamed from: q */
    private C13315b7 f102123q;

    /* JADX INFO: renamed from: r */
    private final Object f102124r;

    /* JADX INFO: renamed from: s */
    private C14098ta f102125s;

    /* JADX INFO: renamed from: t */
    private boolean f102126t;

    /* JADX INFO: renamed from: u */
    private boolean f102127u;

    /* JADX INFO: renamed from: v */
    private JSONObject f102128v;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.x$a */
    /* JADX INFO: loaded from: classes5.dex */
    protected enum a {
        NONE,
        INIT_IN_PROGRESS,
        READY_TO_LOAD,
        LOADING,
        LOADED,
        LOAD_FAILED,
        DESTROYED
    }

    C13796x(C13774k c13774k, InterfaceC13808mo interfaceC13808mo, NetworkSettings networkSettings, AbstractAdapter abstractAdapter, int i3, String str, JSONObject jSONObject, int i4, String str2, boolean z2) {
        super(new C14164v2(networkSettings, networkSettings.getBannerSettings(), IronSource.AD_UNIT.BANNER), abstractAdapter);
        this.f102124r = new Object();
        this.f102116j = a.NONE;
        this.f102114h = c13774k;
        this.f102115i = new C13527gs(c13774k.m96455e());
        this.f102117k = interfaceC13808mo;
        this.f102142f = i3;
        this.f102119m = str;
        this.f102121o = i4;
        this.f102122p = str2;
        this.f102120n = jSONObject;
        this.f102126t = z2;
        this.f102128v = null;
        if (m96928r()) {
            m96900u();
        }
    }

    C13796x(C13774k c13774k, InterfaceC13808mo interfaceC13808mo, NetworkSettings networkSettings, AbstractAdapter abstractAdapter, int i3, boolean z2) {
        this(c13774k, interfaceC13808mo, networkSettings, abstractAdapter, i3, "", null, 0, "", z2);
    }

    /* JADX INFO: renamed from: A */
    private void m96891A() {
        IronLog.INTERNAL.verbose();
        m96896a(a.INIT_IN_PROGRESS);
        m96894F();
        try {
            if (this.f102137a != null) {
                if (m96927p()) {
                    this.f102137a.initBannerForBidding(this.f102114h.m96451a(), this.f102114h.m96460j(), this.f102140d, this);
                } else {
                    this.f102137a.initBanners(this.f102114h.m96451a(), this.f102114h.m96460j(), this.f102140d, this);
                }
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            IronLog.INTERNAL.error("Exception while trying to init banner from " + this.f102137a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
            onBannerInitFailed(new IronSourceError(IronSourceError.ERROR_BN_INSTANCE_INIT_EXCEPTION, th.getLocalizedMessage()));
            m96904a(IronSourceConstants.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceConstants.errorCode_initFailed)}, new Object[]{"reason", th.getLocalizedMessage()}});
        }
    }

    /* JADX INFO: renamed from: B */
    private boolean m96892B() {
        boolean z2;
        synchronized (this.f102124r) {
            z2 = this.f102116j == a.DESTROYED;
        }
        return z2;
    }

    /* JADX INFO: renamed from: C */
    private boolean m96893C() {
        boolean z2;
        synchronized (this.f102124r) {
            z2 = this.f102116j == a.LOADED;
        }
        return z2;
    }

    /* JADX INFO: renamed from: F */
    private void m96894F() {
        if (this.f102137a == null) {
            return;
        }
        try {
            String pluginType = ConfigFile.getConfigFile().getPluginType();
            if (TextUtils.isEmpty(pluginType)) {
                return;
            }
            this.f102137a.setPluginData(pluginType);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            IronLog.INTERNAL.error("Exception while trying to set custom params from " + this.f102137a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
            m96904a(IronSourceConstants.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceConstants.errorCode_internal)}, new Object[]{"reason", th.getLocalizedMessage()}});
        }
    }

    /* JADX INFO: renamed from: a */
    private void m96895a(IronSourceError ironSourceError) {
        boolean z2 = ironSourceError.getErrorCode() == 606;
        boolean z3 = this.f102126t;
        if (z2) {
            m96904a(z3 ? IronSourceConstants.BN_INSTANCE_RELOAD_NO_FILL : 3306, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C14098ta.m98377a(this.f102125s))}});
        } else {
            m96904a(z3 ? IronSourceConstants.BN_INSTANCE_RELOAD_ERROR : 3300, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C14098ta.m98377a(this.f102125s))}});
        }
        InterfaceC13808mo interfaceC13808mo = this.f102117k;
        if (interfaceC13808mo != null) {
            interfaceC13808mo.mo96881a(ironSourceError, this, z2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m96896a(a aVar) {
        IronLog.INTERNAL.verbose(m96911y() + "state = " + aVar.name());
        synchronized (this.f102124r) {
            this.f102116j = aVar;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m96897a(String str, JSONObject jSONObject) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m96919f());
        if (!m96898a(a.READY_TO_LOAD, a.LOADING)) {
            ironLog.error("wrong state - state = " + this.f102116j);
            return;
        }
        this.f102125s = new C14098ta();
        m96903a(this.f102126t ? IronSourceConstants.BN_INSTANCE_RELOAD : 3002);
        if (this.f102137a != null) {
            try {
                if (m96927p()) {
                    this.f102137a.loadBannerForBidding(this.f102140d, this.f102128v, str, this.f102118l, this);
                } else {
                    this.f102137a.loadBanner(this.f102140d, this.f102128v, this.f102118l, this);
                }
            } catch (Throwable th) {
                C13582i9.m95343d().m95345a(th);
                IronLog.INTERNAL.error("Exception while trying to load banner from " + this.f102137a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
                onBannerAdLoadFailed(new IronSourceError(IronSourceError.ERROR_BN_LOAD_EXCEPTION, th.getLocalizedMessage()));
                m96904a(IronSourceConstants.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceConstants.errorCode_loadException)}, new Object[]{"reason", th.getLocalizedMessage()}});
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m96898a(a aVar, a aVar2) {
        boolean z2;
        synchronized (this.f102124r) {
            try {
                if (this.f102116j == aVar) {
                    IronLog.INTERNAL.verbose(m96911y() + "set state from '" + this.f102116j + "' to '" + aVar2 + "'");
                    this.f102116j = aVar2;
                    z2 = true;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    private boolean m96899b(int i3) {
        return i3 == 3005 || i3 == 3002 || i3 == 3012 || i3 == 3015 || i3 == 3008 || i3 == 3305 || i3 == 3300 || i3 == 3306 || i3 == 3307 || i3 == 3302 || i3 == 3303 || i3 == 3304 || i3 == 3009;
    }

    /* JADX INFO: renamed from: u */
    private void m96900u() {
        IronLog.INTERNAL.verbose("isBidder = " + m96927p() + ", shouldEarlyInit = " + m96929s());
        this.f102127u = true;
        m96891A();
    }

    /* JADX INFO: renamed from: D */
    public void m96901D() {
        this.f102137a.onBannerViewBound(this.f102138b.m98609h().getBannerSettings());
    }

    /* JADX INFO: renamed from: E */
    public void m96902E() {
        this.f102137a.onBannerViewWillBind(this.f102138b.m98609h().getBannerSettings());
    }

    @Override // com.json.InterfaceC14013s7
    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo96737a(AdData adData) {
        AbstractAdapter abstractAdapter;
        JSONObject jSONObjectM95198a = adData != null ? C13555hj.m95198a(adData.getAdUnitData()) : null;
        if (!m96927p() || (abstractAdapter = this.f102137a) == null) {
            return null;
        }
        return abstractAdapter.getBannerBiddingData(this.f102140d, jSONObjectM95198a);
    }

    @Override // com.json.C13527gs.a
    /* JADX INFO: renamed from: a */
    public void mo94950a() {
        IronSourceError ironSourceError;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m96919f());
        a aVar = a.INIT_IN_PROGRESS;
        a aVar2 = a.LOAD_FAILED;
        if (m96898a(aVar, aVar2)) {
            ironLog.verbose("init timed out");
            ironSourceError = new IronSourceError(IronSourceError.ERROR_BN_INSTANCE_INIT_TIMEOUT, "Timed out");
        } else {
            if (!m96898a(a.LOADING, aVar2)) {
                ironLog.error("unexpected state - " + this.f102116j);
                return;
            }
            ironLog.verbose("load timed out");
            ironSourceError = new IronSourceError(608, "Timed out");
        }
        m96895a(ironSourceError);
    }

    /* JADX INFO: renamed from: a */
    public void m96903a(int i3) {
        m96904a(i3, (Object[][]) null);
    }

    /* JADX INFO: renamed from: a */
    public void m96904a(int i3, Object[][] objArr) {
        Map<String, Object> mapM96924m = m96924m();
        if (m96892B()) {
            mapM96924m.put("reason", "banner is destroyed");
        } else {
            IronSourceBannerLayout ironSourceBannerLayout = this.f102118l;
            if (ironSourceBannerLayout != null) {
                C13775l.m96475a(mapM96924m, ironSourceBannerLayout.getSize());
            }
        }
        if (!TextUtils.isEmpty(this.f102119m)) {
            mapM96924m.put("auctionId", this.f102119m);
        }
        JSONObject jSONObject = this.f102120n;
        if (jSONObject != null && jSONObject.length() > 0) {
            mapM96924m.put("genericParams", this.f102120n);
        }
        C13315b7 c13315b7 = this.f102123q;
        if (c13315b7 != null) {
            mapM96924m.put("placement", c13315b7.getPlacementName());
        }
        if (m96899b(i3)) {
            C13627ji.m95518i().m96096a(mapM96924m, this.f102121o, this.f102122p);
        }
        mapM96924m.put("sessionDepth", Integer.valueOf(this.f102142f));
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    mapM96924m.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(mo94947c() + " smash: BN sendMediationEvent " + Log.getStackTraceString(e3));
            }
        }
        C13627ji.m95518i().mo94818a(new C13657kb(i3, new JSONObject(mapM96924m)));
    }

    /* JADX INFO: renamed from: a */
    public void m96905a(IronSourceBannerLayout ironSourceBannerLayout, C13315b7 c13315b7, String str, JSONObject jSONObject) {
        InterfaceC13808mo interfaceC13808mo;
        IronSourceError ironSourceError;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m96919f());
        this.f102123q = c13315b7;
        this.f102128v = jSONObject;
        if (!C13775l.m96481c(ironSourceBannerLayout)) {
            String str2 = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
            ironLog.verbose(str2);
            interfaceC13808mo = this.f102117k;
            ironSourceError = new IronSourceError(610, str2);
        } else {
            if (this.f102137a != null) {
                this.f102118l = ironSourceBannerLayout;
                this.f102115i.m94948a((C13527gs.a) this);
                try {
                    if (m96927p()) {
                        m96897a(str, this.f102128v);
                    } else {
                        m96891A();
                    }
                    return;
                } catch (Throwable th) {
                    C13582i9.m95343d().m95345a(th);
                    IronLog.INTERNAL.error("exception = " + th.getLocalizedMessage());
                    onBannerAdLoadFailed(new IronSourceError(IronSourceError.ERROR_BN_LOAD_EXCEPTION, th.getLocalizedMessage()));
                    return;
                }
            }
            ironLog.verbose("mAdapter is null");
            interfaceC13808mo = this.f102117k;
            ironSourceError = new IronSourceError(IronSourceError.ERROR_BN_INSTANCE_LOAD_EMPTY_ADAPTER, "mAdapter is null");
        }
        interfaceC13808mo.mo96881a(ironSourceError, this, false);
    }

    @Override // com.json.InterfaceC14013s7
    /* JADX INFO: renamed from: a */
    public void mo96740a(AdData adData, @NotNull BiddingDataCallback biddingDataCallback) {
        m96903a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN);
        try {
            this.f102137a.collectBannerBiddingData(this.f102140d, adData != null ? C13555hj.m95198a(adData.getAdUnitData()) : null, biddingDataCallback);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            IronLog.INTERNAL.error("Exception while trying to collectBannerBiddingData from " + this.f102137a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
        }
    }

    @Override // com.json.mediationsdk.AbstractC13797y
    /* JADX INFO: renamed from: d */
    public IronSource.AD_UNIT mo96745d() {
        return IronSource.AD_UNIT.BANNER;
    }

    @Override // com.json.mediationsdk.AbstractC13797y
    /* JADX INFO: renamed from: k */
    public String mo96746k() {
        return "ProgBannerSmash";
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdClicked() {
        IronLog.INTERNAL.verbose(m96919f());
        m96903a(3008);
        InterfaceC13808mo interfaceC13808mo = this.f102117k;
        if (interfaceC13808mo != null) {
            interfaceC13808mo.mo96884b(this);
        }
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLeftApplication() {
        IronLog.INTERNAL.verbose(m96919f());
        m96903a(3304);
        InterfaceC13808mo interfaceC13808mo = this.f102117k;
        if (interfaceC13808mo != null) {
            interfaceC13808mo.mo96885c(this);
        }
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose(m96911y() + "error = " + ironSourceError);
        this.f102115i.m94949e();
        if (m96898a(a.LOADING, a.LOAD_FAILED)) {
            m96895a(ironSourceError);
        }
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams) {
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenDismissed() {
        IronLog.INTERNAL.verbose(m96919f());
        m96903a(IronSourceConstants.BN_INSTANCE_DISMISS_SCREEN);
        InterfaceC13808mo interfaceC13808mo = this.f102117k;
        if (interfaceC13808mo != null) {
            interfaceC13808mo.mo96887e(this);
        }
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenPresented() {
        IronLog.INTERNAL.verbose(m96919f());
        m96903a(IronSourceConstants.BN_INSTANCE_PRESENT_SCREEN);
        InterfaceC13808mo interfaceC13808mo = this.f102117k;
        if (interfaceC13808mo != null) {
            interfaceC13808mo.mo96886d(this);
        }
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdShown() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m96919f());
        if (m96893C()) {
            m96903a(3009);
            InterfaceC13808mo interfaceC13808mo = this.f102117k;
            if (interfaceC13808mo != null) {
                interfaceC13808mo.mo96882a(this);
                return;
            }
            return;
        }
        ironLog.warning("wrong state - mState = " + this.f102116j);
        m96904a(IronSourceConstants.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", 1}, new Object[]{"reason", "Wrong State - " + this.f102116j}, new Object[]{IronSourceConstants.EVENTS_EXT1, mo94947c()}});
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m96911y() + "error = " + ironSourceError);
        this.f102115i.m94949e();
        if (m96898a(a.INIT_IN_PROGRESS, a.NONE)) {
            InterfaceC13808mo interfaceC13808mo = this.f102117k;
            if (interfaceC13808mo != null) {
                interfaceC13808mo.mo96881a(ironSourceError, this, false);
                return;
            }
            return;
        }
        ironLog.warning("wrong state - mState = " + this.f102116j);
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitSuccess() {
        IronLog.INTERNAL.verbose(m96919f());
        if (m96898a(a.INIT_IN_PROGRESS, a.READY_TO_LOAD)) {
            if (this.f102127u) {
                this.f102127u = false;
            } else {
                if (m96927p()) {
                    return;
                }
                if (C13775l.m96481c(this.f102118l)) {
                    m96897a((String) null, this.f102128v);
                } else {
                    this.f102117k.mo96881a(new IronSourceError(IronSourceError.ERROR_BN_LOAD_EXCEPTION, this.f102118l == null ? "banner is null" : "banner is destroyed"), this, false);
                }
            }
        }
    }

    @Override // com.json.mediationsdk.AbstractC13797y
    /* JADX INFO: renamed from: q */
    public void mo96906q() {
        this.f102115i.m94508d();
        super.mo96906q();
    }

    /* JADX INFO: renamed from: t */
    public void m96907t() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m96919f());
        m96903a(3305);
        m96896a(a.DESTROYED);
        AbstractAdapter abstractAdapter = this.f102137a;
        if (abstractAdapter == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            abstractAdapter.destroyBanner(this.f102138b.m98609h().getBannerSettings());
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            IronLog.INTERNAL.error("Exception while trying to destroy banner from " + this.f102137a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
            m96904a(IronSourceConstants.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceConstants.errorCode_destroy)}, new Object[]{"reason", th.getLocalizedMessage()}});
        }
    }

    /* JADX INFO: renamed from: v */
    public String m96908v() {
        return !TextUtils.isEmpty(this.f102138b.m98609h().getAdSourceNameForEvents()) ? this.f102138b.m98609h().getAdSourceNameForEvents() : m96922i();
    }

    /* JADX INFO: renamed from: w */
    public AbstractAdapter m96909w() {
        return this.f102137a;
    }

    /* JADX INFO: renamed from: x */
    public String m96910x() {
        return this.f102119m;
    }

    /* JADX INFO: renamed from: y */
    public String m96911y() {
        return String.format("%s - ", m96919f());
    }

    /* JADX INFO: renamed from: z */
    public String m96912z() {
        return this.f102138b.m98610i();
    }
}
