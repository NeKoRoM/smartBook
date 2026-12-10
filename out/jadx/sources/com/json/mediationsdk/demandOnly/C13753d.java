package com.json.mediationsdk.demandOnly;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.json.C13439el;
import com.json.C13467f5;
import com.json.C13582i9;
import com.json.C13627ji;
import com.json.C13657kb;
import com.json.C14098ta;
import com.json.C14164v2;
import com.json.C14166v4;
import com.json.C14283ya;
import com.json.InterfaceC13800mg;
import com.json.InterfaceC14092t4;
import com.json.environment.ContextProvider;
import com.json.environment.thread.IronSourceThreadManager;
import com.json.mediationsdk.AbstractAdapter;
import com.json.mediationsdk.AuctionRequestParams;
import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.C13767e;
import com.json.mediationsdk.C13775l;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.sdk.BannerSmashListener;
import com.json.mediationsdk.utils.ErrorBuilder;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.d */
/* JADX INFO: loaded from: classes14.dex */
public class C13753d extends C13762m implements BannerSmashListener, InterfaceC14092t4 {

    /* JADX INFO: renamed from: n */
    private C14098ta f101511n;

    /* JADX INFO: renamed from: o */
    private C14098ta f101512o;

    /* JADX INFO: renamed from: p */
    private String f101513p;

    /* JADX INFO: renamed from: q */
    private String f101514q;

    /* JADX INFO: renamed from: r */
    private C14166v4 f101515r;

    /* JADX INFO: renamed from: s */
    private C13767e f101516s;

    /* JADX INFO: renamed from: t */
    private ISDemandOnlyBannerLayout f101517t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC13800mg f101518u;

    /* JADX INFO: renamed from: v */
    private final InterfaceC13800mg.a f101519v;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.d$a */
    /* JADX INFO: loaded from: classes4.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AuctionRequestParams f101520a;

        a(AuctionRequestParams auctionRequestParams) {
            this.f101520a = auctionRequestParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13753d.this.m96283a(83500, (Object[][]) null);
            IronLog.INTERNAL.verbose("auction waterfallString = " + this.f101520a.getWaterfallString());
            C13753d.this.m96283a(83510, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, this.f101520a.getWaterfallString()}});
            C13753d.this.f101516s.m96382a(ContextProvider.getInstance().getApplicationContext(), this.f101520a, C13753d.this);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.d$b */
    /* JADX INFO: loaded from: classes13.dex */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("load timed out state=" + C13753d.this.m96370k());
            C13753d.this.m96286a(new IronSourceError(608, "load timed out"));
        }
    }

    public C13753d(String str, String str2, NetworkSettings networkSettings, long j3, AbstractAdapter abstractAdapter, C13767e c13767e) {
        super(new C14164v2(networkSettings, networkSettings.getBannerSettings(), IronSource.AD_UNIT.BANNER), abstractAdapter);
        this.f101518u = C13439el.m94407N().mo94427k();
        this.f101519v = C13439el.m94402I().mo94421e();
        this.f101643f = j3;
        this.f101513p = str;
        this.f101514q = str2;
        this.f101515r = new C14166v4();
        this.f101638a.initBannerForBidding(str, str2, this.f101640c, this);
        this.f101516s = c13767e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96283a(int i3, Object[][] objArr) {
        Map<String, Object> mapMo96297j = mo96297j();
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    if (objArr2[1] != null) {
                        mapMo96297j.put(objArr2[0].toString(), objArr2[1]);
                    }
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }
        C13627ji.m95518i().mo94818a(new C13657kb(i3, new JSONObject(mapMo96297j)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96286a(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose("error = " + ironSourceError.getErrorMessage() + " smash - " + m96300s());
        if (m96363a(C13762m.a.LOAD_IN_PROGRESS, C13762m.a.NOT_LOADED)) {
            m96375p();
            m96287a(ironSourceError, C14098ta.m98377a(this.f101511n));
            m96288a(this.f101515r.m98629b(), IronSourceUtils.getCurrentMethodName());
            if (m96290t()) {
                return;
            }
            this.f101517t.getListener().m95830a(m96371l(), ironSourceError);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m96287a(IronSourceError ironSourceError, long j3) {
        if (ironSourceError.getErrorCode() == 606) {
            m96283a(3306, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}});
        } else {
            m96283a(3300, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}});
        }
    }

    /* JADX INFO: renamed from: a */
    private void m96288a(List<String> list, String str) {
        m96358a(list, m96368h(), m96369i(), this.f101647j, str);
    }

    /* JADX INFO: renamed from: c */
    private void m96289c(String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (m96362a(C13762m.a.LOAD_IN_PROGRESS)) {
            if (str == null) {
                ironLog.verbose("serverData is null");
                m96286a(new IronSourceError(618, "No available ad to load"));
            } else {
                m96283a(83302, (Object[][]) null);
                this.f101512o = new C14098ta();
                this.f101638a.initBannerForBidding(this.f101513p, this.f101514q, this.f101640c, this);
                this.f101638a.loadBannerForDemandOnlyForBidding(this.f101640c, str, this.f101517t, this);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private boolean m96290t() {
        ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout = this.f101517t;
        return iSDemandOnlyBannerLayout == null || iSDemandOnlyBannerLayout.isDestroyed();
    }

    /* JADX INFO: renamed from: u */
    private void m96291u() {
        IronLog.INTERNAL.verbose();
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(m96298q()));
    }

    /* JADX INFO: renamed from: v */
    private void m96292v() {
        this.f101644g = null;
        this.f101645h = null;
        this.f101515r = new C14166v4();
    }

    /* JADX INFO: renamed from: w */
    private void m96293w() {
        IronLog.INTERNAL.verbose();
        m96359a(new b());
    }

    @Override // com.json.InterfaceC13687l4
    /* JADX INFO: renamed from: a */
    public void mo95044a(int i3, String str, int i4, String str2, long j3) {
        IronLog.INTERNAL.verbose("Auction failed. error " + i3 + " - " + str);
        this.f101644g = null;
        this.f101645h = null;
        m96283a(InterfaceC13751b.c.TROUBLESHOOTING_INSTANCE_AUCTION_FAILED, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i3)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}, new Object[]{IronSourceConstants.EVENTS_EXT1, m96370k()}});
        if (m96362a(C13762m.a.LOAD_IN_PROGRESS)) {
            m96286a(new IronSourceError(621, "No available ad to load"));
        }
    }

    @Override // com.json.InterfaceC14092t4
    /* JADX INFO: renamed from: a */
    public void mo96294a(@Nullable C13748d.a aVar, int i3, long j3, int i4, @Nullable String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        this.f101644g = aVar.m96265a();
        this.f101645h = aVar.m96270f();
        InterfaceC13750a.a aVar2 = new InterfaceC13750a.a(aVar.m96272h());
        if (!TextUtils.isEmpty(str)) {
            m96283a(88002, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i4)}, new Object[]{"reason", str}});
        }
        m96283a(InterfaceC13751b.c.TROUBLESHOOTING_INSTANCE_AUCTION_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}});
        m96283a(InterfaceC13751b.c.TROUBLESHOOTING_INSTANCE_AUCTION_RESPONSE_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, aVar2.mo96278b()}});
        if (m96362a(C13762m.a.LOAD_IN_PROGRESS)) {
            if (aVar2.isEmpty()) {
                IronSourceError ironSourceError = new IronSourceError(3306, "There is no available ad to load");
                ironLog.error("loadBanner - empty waterfall");
                m96286a(ironSourceError);
                return;
            }
            C13467f5 c13467f5 = aVar2.get(0);
            this.f101515r.m98628a(c13467f5.m94604b());
            this.f101515r.m98632c(c13467f5.m94609g());
            this.f101515r.m98630b(c13467f5.m94608f());
            String strM94612j = c13467f5.m94612j();
            m96365b(strM94612j);
            m96289c(strM94612j);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96295a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("state=" + m96370k());
        if (iSDemandOnlyBannerLayout == null) {
            m96283a(InterfaceC13751b.c.TROUBLESHOOTING_INSTANCE_UNABLE_TO_START_LOADING, new Object[][]{new Object[]{"reason", "bannerLayout is null | state: " + m96370k()}});
            return;
        }
        C13762m.a[] aVarArr = {C13762m.a.NOT_LOADED, C13762m.a.LOADED};
        C13762m.a aVar = C13762m.a.LOAD_IN_PROGRESS;
        C13762m.a aVarM96356a = m96356a(aVarArr, aVar);
        if (aVarM96356a == aVar || aVarM96356a == C13762m.a.SHOW_IN_PROGRESS) {
            if (iSDemandOnlyBannerLayout.isDestroyed()) {
                m96283a(InterfaceC13751b.c.TROUBLESHOOTING_INSTANCE_UNABLE_TO_START_LOADING, new Object[][]{new Object[]{"reason", "bannerLayout is destroyed | state: " + m96370k()}});
                return;
            }
            String str = "banner layout in blocking state | state: " + m96370k();
            iSDemandOnlyBannerLayout.getListener().m95830a(m96371l(), new IronSourceError(619, str));
            m96283a(InterfaceC13751b.c.TROUBLESHOOTING_INSTANCE_UNABLE_TO_START_LOADING, new Object[][]{new Object[]{"reason", str}});
            return;
        }
        m96292v();
        m96283a(3002, (Object[][]) null);
        if (!m96374o()) {
            ironLog.verbose("can't load banner when isOneFlow = false");
            m96286a(new IronSourceError(1063, "Missing configuration settings"));
            return;
        }
        this.f101517t = iSDemandOnlyBannerLayout;
        this.f101511n = new C14098ta();
        m96293w();
        if (this.f101516s.m96389a()) {
            m96291u();
        } else {
            ironLog.verbose("can't load the banner the auction isn't enabled");
            m96286a(new IronSourceError(1063, "Missing server configuration"));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96296a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, InterfaceC13764o interfaceC13764o) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("state=" + m96370k());
        if (iSDemandOnlyBannerLayout == null) {
            m96283a(InterfaceC13751b.c.TROUBLESHOOTING_INSTANCE_UNABLE_TO_START_LOADING, new Object[][]{new Object[]{"reason", "bannerLayout is null | state: " + m96370k()}});
            return;
        }
        C13762m.a[] aVarArr = {C13762m.a.NOT_LOADED, C13762m.a.LOADED};
        C13762m.a aVar = C13762m.a.LOAD_IN_PROGRESS;
        C13762m.a aVarM96356a = m96356a(aVarArr, aVar);
        if (aVarM96356a == aVar || aVarM96356a == C13762m.a.SHOW_IN_PROGRESS) {
            if (iSDemandOnlyBannerLayout.isDestroyed()) {
                m96283a(InterfaceC13751b.c.TROUBLESHOOTING_INSTANCE_UNABLE_TO_START_LOADING, new Object[][]{new Object[]{"reason", "bannerLayout is destroyed | state: " + m96370k()}});
                return;
            }
            String str = "banner layout in blocking state | state: " + m96370k();
            iSDemandOnlyBannerLayout.getListener().m95830a(m96371l(), new IronSourceError(619, str));
            m96283a(InterfaceC13751b.c.TROUBLESHOOTING_INSTANCE_UNABLE_TO_START_LOADING, new Object[][]{new Object[]{"reason", str}});
            return;
        }
        m96292v();
        m96283a(3002, (Object[][]) null);
        if (iSDemandOnlyBannerLayout.isDestroyed()) {
            m96286a(new IronSourceError(610, "bannerLayout is destroyed"));
            return;
        }
        this.f101517t = iSDemandOnlyBannerLayout;
        if (!m96373n()) {
            IronSourceError ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadBannerForBidder in IAB flow must be called by bidder instances");
            m96283a(3300, (Object[][]) null);
            m96286a(ironSourceErrorBuildLoadFailedError);
            return;
        }
        try {
            C13748d.a aVar2 = (C13748d.a) interfaceC13764o.mo96376a(new C14283ya());
            C13467f5 c13467f5Mo96276a = new InterfaceC13750a.a(aVar2.m96272h()).mo96276a(m96368h());
            if (c13467f5Mo96276a == null) {
                IronSourceError ironSourceErrorBuildLoadFailedError2 = ErrorBuilder.buildLoadFailedError("loadBannerForBidder invalid enriched ADM");
                m96283a(3300, (Object[][]) null);
                m96286a(ironSourceErrorBuildLoadFailedError2);
                return;
            }
            String strM94612j = c13467f5Mo96276a.m94612j();
            if (strM94612j == null) {
                ironLog.error("serverData is null");
                m96286a(new IronSourceError(618, "No available ad to load"));
                return;
            }
            m96365b(strM94612j);
            m96357a(aVar2.m96265a());
            m96360a(aVar2.m96270f());
            m96283a(83302, (Object[][]) null);
            this.f101515r.m98628a(c13467f5Mo96276a.m94604b());
            this.f101511n = new C14098ta();
            m96293w();
            this.f101638a.initBannerForBidding(this.f101513p, this.f101514q, this.f101640c, this);
            this.f101638a.loadBannerForDemandOnlyForBidding(this.f101640c, strM94612j, iSDemandOnlyBannerLayout, this);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            m96286a(ErrorBuilder.buildLoadFailedError("loadBannerForBidder: Exception= " + e3.getMessage()));
        }
    }

    @Override // com.json.InterfaceC13687l4
    /* JADX INFO: renamed from: a */
    public void mo95058a(List<C13467f5> list, String str, C13467f5 c13467f5, JSONObject jSONObject, JSONObject jSONObject2, int i3, long j3, int i4, String str2) {
        IronLog.INTERNAL.error("onAuctionSuccess - Deprecated: Please use onAuctionSuccess(AuctionDataUtils.AuctionData auctionData, int auctionTrial, long elapsedTime, int troubleshootingErrorCode, String troubleshootingErrorMessage)");
    }

    @Override // com.json.mediationsdk.demandOnly.C13762m
    /* JADX INFO: renamed from: j */
    public Map<String, Object> mo96297j() {
        HashMap map = new HashMap();
        try {
            if (m96290t()) {
                map.put("reason", "banner is destroyed");
            } else {
                C13775l.m96475a(map, this.f101517t.getSize());
            }
            AbstractAdapter abstractAdapter = this.f101638a;
            map.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, abstractAdapter != null ? abstractAdapter.getVersion() : "");
            AbstractAdapter abstractAdapter2 = this.f101638a;
            map.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, abstractAdapter2 != null ? abstractAdapter2.getCoreSDKVersion() : "");
            map.put("spId", this.f101639b.m98610i());
            map.put(IronSourceConstants.EVENTS_PROVIDER, this.f101639b.m98602a());
            map.put(IronSourceConstants.EVENTS_DEMAND_ONLY, 1);
            if (m96374o()) {
                map.put("isOneFlow", 1);
            }
            map.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
            map.put("instanceType", Integer.valueOf(this.f101639b.m98605d()));
            if (!TextUtils.isEmpty(this.f101644g)) {
                map.put("auctionId", this.f101644g);
            }
            JSONObject jSONObject = this.f101645h;
            if (jSONObject != null && jSONObject.length() > 0) {
                map.put("genericParams", this.f101645h);
            }
            if (!TextUtils.isEmpty(this.f101647j)) {
                map.put("dynamicDemandSource", this.f101647j);
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("Instance: " + m96368h() + " " + e3.getMessage());
        }
        return map;
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdClicked() {
        IronLog.INTERNAL.verbose("smash - " + m96300s());
        m96283a(3008, (Object[][]) null);
        if (m96290t()) {
            return;
        }
        this.f101517t.getListener().m95829a(m96371l());
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLeftApplication() {
        IronLog.INTERNAL.verbose("smash - " + m96300s());
        m96283a(3304, (Object[][]) null);
        if (m96290t()) {
            return;
        }
        this.f101517t.getListener().m95831b(m96371l());
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose("smash - " + m96300s());
        m96283a(83300, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C14098ta.m98377a(this.f101512o))}});
        m96286a(ironSourceError);
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams) {
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenDismissed() {
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenPresented() {
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdShown() {
        if (m96363a(C13762m.a.LOADED, C13762m.a.SHOW_IN_PROGRESS)) {
            IronLog.INTERNAL.verbose("smash - " + m96300s());
            m96283a(3009, (Object[][]) null);
            m96288a(this.f101515r.m98627a(), IronSourceUtils.getCurrentMethodName());
            if (m96290t()) {
                return;
            }
            this.f101517t.getListener().m95833d(m96371l());
        }
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitFailed(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose("smash - " + m96300s() + " " + ironSourceError.toString());
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitSuccess() {
        IronLog.INTERNAL.verbose("smash - " + m96300s());
    }

    /* JADX INFO: renamed from: q */
    AuctionRequestParams m96298q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m96368h());
        String str = "" + m96369i() + m96368h();
        AuctionRequestParams auctionRequestParams = new AuctionRequestParams(IronSource.AD_UNIT.BANNER);
        auctionRequestParams.m96416a(arrayList);
        auctionRequestParams.m96426d(str);
        auctionRequestParams.m96423c(m96371l());
        auctionRequestParams.m96421b(IronSourceUtils.isEncryptedResponse());
        auctionRequestParams.m96418a(true);
        auctionRequestParams.m96424c(true);
        auctionRequestParams.m96410a(this.f101517t.getSize());
        return auctionRequestParams;
    }

    /* JADX INFO: renamed from: r */
    public void m96299r() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        m96356a(new C13762m.a[]{C13762m.a.LOADED, C13762m.a.LOAD_IN_PROGRESS, C13762m.a.SHOW_IN_PROGRESS}, C13762m.a.NOT_LOADED);
        if (m96290t()) {
            ironLog.error("Banner is null or already destroyed and can't be used anymore");
            return;
        }
        m96375p();
        ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout = this.f101517t;
        if (iSDemandOnlyBannerLayout != null) {
            iSDemandOnlyBannerLayout.m96274a();
        }
        this.f101517t = null;
        AbstractAdapter abstractAdapter = this.f101638a;
        if (abstractAdapter == null) {
            ironLog.error("can't destroy adapter. mAdapter == null");
        } else {
            abstractAdapter.destroyBanner(this.f101640c);
        }
        m96283a(3305, (Object[][]) null);
        ironLog.verbose("banner layout was destroyed. bannerId: " + m96371l());
    }

    /* JADX INFO: renamed from: s */
    public String m96300s() {
        return this.f101639b.m98609h().isMultipleInstances() ? this.f101639b.m98609h().getProviderTypeForReflection() : this.f101639b.m98609h().getProviderName();
    }
}
