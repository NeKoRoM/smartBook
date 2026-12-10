package com.json.mediationsdk.demandOnly;

import android.text.TextUtils;
import android.util.Log;
import com.json.AuctionRequestInstanceInfo;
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
import com.json.mediationsdk.AbstractAdapter;
import com.json.mediationsdk.AuctionRequestParams;
import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.C13767e;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.sdk.InterstitialSmashListener;
import com.json.mediationsdk.utils.ErrorBuilder;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.g */
/* JADX INFO: loaded from: classes7.dex */
public class C13756g extends C13762m implements InterfaceC13763n.a, InterstitialSmashListener, InterfaceC14092t4 {

    /* JADX INFO: renamed from: n */
    private C14098ta f101564n;

    /* JADX INFO: renamed from: o */
    private C14098ta f101565o;

    /* JADX INFO: renamed from: p */
    private ISDemandOnlyInterstitialListener f101566p;

    /* JADX INFO: renamed from: q */
    private C14166v4 f101567q;

    /* JADX INFO: renamed from: r */
    private C13767e f101568r;

    /* JADX INFO: renamed from: s */
    private InterfaceC13765p f101569s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC13800mg f101570t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC13800mg.a f101571u;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.g$a */
    /* JADX INFO: loaded from: classes4.dex */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("load timed out state=" + C13756g.this.m96370k());
            C13756g.this.m96316a(new IronSourceError(1052, "load timed out"));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.g$b */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("load timed out state=" + C13756g.this.m96370k());
            C13756g.this.m96316a(new IronSourceError(1052, "load timed out"));
        }
    }

    public C13756g(String str, String str2, NetworkSettings networkSettings, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener, long j3, AbstractAdapter abstractAdapter, C13767e c13767e) {
        super(new C14164v2(networkSettings, networkSettings.getInterstitialSettings(), IronSource.AD_UNIT.INTERSTITIAL), abstractAdapter);
        this.f101569s = new InterfaceC13765p.b();
        this.f101570t = C13439el.m94407N().mo94427k();
        this.f101571u = C13439el.m94402I().mo94421e();
        this.f101566p = iSDemandOnlyInterstitialListener;
        this.f101643f = j3;
        this.f101568r = c13767e;
        this.f101638a.initInterstitial(str, str2, this.f101640c, this);
    }

    /* JADX INFO: renamed from: a */
    private void m96305a(int i3, Object[][] objArr) {
        Map<String, Object> mapMo96297j = mo96297j();
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    mapMo96297j.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error("Exception: " + Log.getStackTraceString(e3));
            }
        }
        C13627ji.m95518i().mo94818a(new C13657kb(i3, new JSONObject(mapMo96297j)));
    }

    /* JADX INFO: renamed from: a */
    private void m96306a(IronSourceError ironSourceError, long j3) {
        int errorCode = ironSourceError.getErrorCode();
        Long lValueOf = Long.valueOf(j3);
        Object[] objArr = new Object[2];
        if (errorCode == 1158) {
            objArr[0] = IronSourceConstants.EVENTS_DURATION;
            objArr[1] = lValueOf;
            m96305a(2213, new Object[][]{objArr, new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}});
        } else {
            objArr[0] = IronSourceConstants.EVENTS_DURATION;
            objArr[1] = lValueOf;
            m96305a(2200, new Object[][]{objArr, new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        }
    }

    /* JADX INFO: renamed from: a */
    private void m96307a(List<String> list, String str) {
        m96358a(list, m96368h(), m96369i(), this.f101647j, str);
    }

    /* JADX INFO: renamed from: c */
    private void m96308c(InterfaceC13764o interfaceC13764o) {
        this.f101564n = new C14098ta();
        m96359a(new a());
        if (!m96373n()) {
            m96316a(new IronSourceError(2303, "loadInterstitialWithAdm: must be called by bidder instance"));
            return;
        }
        try {
            C13748d.a aVar = (C13748d.a) interfaceC13764o.mo96376a(new C14283ya());
            C13467f5 c13467f5Mo96276a = new InterfaceC13750a.a(aVar.m96272h()).mo96276a(m96368h());
            if (c13467f5Mo96276a == null) {
                IronSourceError ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadInterstitialWithAdm invalid enriched adm");
                m96305a(2303, (Object[][]) null);
                m96316a(ironSourceErrorBuildLoadFailedError);
                return;
            }
            String strM94612j = c13467f5Mo96276a.m94612j();
            if (strM94612j == null) {
                IronLog.INTERNAL.error("serverData is null");
                m96316a(new IronSourceError(InterfaceC13754e.a.ERROR_INSTANCE_LOAD_EMPTY_SERVER_DATA, "No available ad to load"));
                return;
            }
            m96365b(strM94612j);
            m96357a(aVar.m96265a());
            m96360a(aVar.m96270f());
            m96305a(82002, (Object[][]) null);
            this.f101567q.m98628a(c13467f5Mo96276a.m94604b());
            this.f101565o = new C14098ta();
            this.f101638a.loadInterstitialForBidding(this.f101640c, null, strM94612j, this);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            m96316a(ErrorBuilder.buildLoadFailedError("loadInterstitialWithAdm: Exception= " + e3.getMessage()));
        }
    }

    /* JADX INFO: renamed from: c */
    private void m96309c(String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (m96362a(C13762m.a.LOAD_IN_PROGRESS)) {
            if (str == null) {
                ironLog.verbose("serverData is null");
                m96316a(new IronSourceError(InterfaceC13754e.a.ERROR_INSTANCE_LOAD_EMPTY_SERVER_DATA, "No available ad to load"));
            } else {
                m96305a(82002, (Object[][]) null);
                this.f101638a.loadInterstitialForBidding(this.f101640c, null, str, this);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private AuctionRequestParams m96310q() {
        String str = m96369i() + m96368h();
        AuctionRequestParams auctionRequestParams = new AuctionRequestParams(this.f101650m);
        auctionRequestParams.m96421b(IronSourceUtils.isEncryptedResponse());
        auctionRequestParams.m96418a(true);
        auctionRequestParams.m96424c(true);
        auctionRequestParams.m96426d(str);
        auctionRequestParams.m96423c(m96371l());
        auctionRequestParams.m96409a(this.f101570t.mo95405a(this.f101650m));
        AuctionRequestInstanceInfo auctionRequestInstanceInfo = new AuctionRequestInstanceInfo(m96368h(), false);
        auctionRequestInstanceInfo.m99012a(this.f101569s.getPlumbus());
        Map<String, Object> interstitialBiddingData = this.f101638a.getInterstitialBiddingData(this.f101640c, new JSONObject());
        if (interstitialBiddingData != null) {
            auctionRequestInstanceInfo.m99015b(interstitialBiddingData);
        }
        auctionRequestParams.m96413a(auctionRequestInstanceInfo);
        return auctionRequestParams;
    }

    /* JADX INFO: renamed from: r */
    private void m96311r() {
        this.f101565o = new C14098ta();
        this.f101638a.loadInterstitial(this.f101640c, null, this);
    }

    /* JADX INFO: renamed from: s */
    private void m96312s() {
        if (!this.f101568r.m96389a()) {
            IronLog.INTERNAL.verbose("can't load the interstitial the auction isn't enabled");
            m96316a(new IronSourceError(1063, "Missing server configuration"));
            return;
        }
        m96305a(82500, (Object[][]) null);
        AuctionRequestParams auctionRequestParamsM96310q = m96310q();
        IronLog.INTERNAL.verbose("auction waterfallString = " + auctionRequestParamsM96310q.getWaterfallString());
        m96305a(82510, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, auctionRequestParamsM96310q.getWaterfallString()}});
        this.f101568r.m96382a(ContextProvider.getInstance().getApplicationContext(), auctionRequestParamsM96310q, this);
    }

    /* JADX INFO: renamed from: t */
    private void m96313t() {
        this.f101644g = null;
        this.f101645h = null;
        this.f101647j = null;
        this.f101567q = new C14166v4();
    }

    /* JADX INFO: renamed from: u */
    private void m96314u() {
        this.f101564n = new C14098ta();
        m96359a(new b());
        if (m96373n()) {
            IronSourceError ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadInterstitial must be called by non bidder instances");
            m96305a(2303, (Object[][]) null);
            m96316a(ironSourceErrorBuildLoadFailedError);
        } else if (m96374o()) {
            m96312s();
        } else {
            m96311r();
        }
    }

    @Override // com.json.InterfaceC13687l4
    /* JADX INFO: renamed from: a */
    public void mo95044a(int i3, String str, int i4, String str2, long j3) {
        IronLog.INTERNAL.verbose("error " + i3 + " - " + str);
        this.f101644g = null;
        this.f101645h = null;
        m96305a(82300, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i3)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}, new Object[]{IronSourceConstants.EVENTS_EXT1, m96370k()}});
        if (m96362a(C13762m.a.LOAD_IN_PROGRESS)) {
            m96316a(new IronSourceError(InterfaceC13754e.a.ERROR_INSTANCE_LOAD_AUCTION_FAILED, "No available ad to load"));
        }
    }

    @Override // com.json.InterfaceC14092t4
    /* JADX INFO: renamed from: a */
    public void mo96294a(C13748d.a aVar, int i3, long j3, int i4, String str) {
        String strM94612j;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        this.f101644g = aVar.m96265a();
        this.f101645h = aVar.m96270f();
        this.f101569s = aVar.m96264a(m96371l());
        InterfaceC13750a.a aVar2 = new InterfaceC13750a.a(aVar.m96272h());
        if (aVar2.isEmpty()) {
            strM94612j = "";
        } else {
            C13467f5 c13467f5 = aVar2.get(0);
            this.f101567q.m98628a(c13467f5.m94604b());
            this.f101567q.m98632c(c13467f5.m94609g());
            this.f101567q.m98630b(c13467f5.m94608f());
            strM94612j = c13467f5.m94612j();
            m96365b(strM94612j);
        }
        if (!TextUtils.isEmpty(str)) {
            m96305a(88002, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i4)}, new Object[]{"reason", str}});
        }
        m96305a(82301, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}});
        m96305a(82302, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, aVar2.mo96278b()}});
        if (m96362a(C13762m.a.LOAD_IN_PROGRESS)) {
            if (!aVar2.isEmpty()) {
                m96309c(strM94612j);
                return;
            }
            IronSourceError ironSourceError = new IronSourceError(1158, "There is no available ad to load");
            ironLog.error("interstitial - empty waterfall");
            m96316a(ironSourceError);
        }
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13763n.a
    /* JADX INFO: renamed from: a */
    public void mo96315a(InterfaceC13764o interfaceC13764o) {
        IronLog.INTERNAL.verbose("state=" + m96370k());
        C13762m.a aVar = C13762m.a.NOT_LOADED;
        C13762m.a aVar2 = C13762m.a.LOADED;
        C13762m.a aVar3 = C13762m.a.LOAD_IN_PROGRESS;
        C13762m.a aVarM96356a = m96356a(new C13762m.a[]{aVar, aVar2}, aVar3);
        if (aVarM96356a != aVar && aVarM96356a != aVar2) {
            m96316a(new IronSourceError(1050, aVarM96356a == aVar3 ? "load already in progress" : "cannot load because show is in progress"));
            return;
        }
        m96313t();
        m96305a(2002, (Object[][]) null);
        m96308c(interfaceC13764o);
    }

    /* JADX INFO: renamed from: a */
    void m96316a(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose("instanceName = " + m96368h() + ", error = " + ironSourceError.getErrorMessage());
        m96375p();
        if (m96363a(C13762m.a.LOAD_IN_PROGRESS, C13762m.a.NOT_LOADED)) {
            m96306a(ironSourceError, C14098ta.m98377a(this.f101564n));
            m96307a(this.f101567q.m98629b(), IronSourceUtils.getCurrentMethodName());
            this.f101566p.onInterstitialAdLoadFailed(m96371l(), ironSourceError);
        }
    }

    @Override // com.json.InterfaceC13687l4
    /* JADX INFO: renamed from: a */
    public void mo95058a(List<C13467f5> list, String str, C13467f5 c13467f5, JSONObject jSONObject, JSONObject jSONObject2, int i3, long j3, int i4, String str2) {
        IronLog.INTERNAL.error("Deprecated: Please use onAuctionSuccess(AuctionDataUtils.AuctionData auctionData, int auctionTrial, long elapsedTime, int troubleshootingErrorCode, String troubleshootingErrorMessage)");
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13763n.a
    /* JADX INFO: renamed from: a */
    public boolean mo96317a() {
        boolean zIsInterstitialReady = false;
        if (!m96362a(C13762m.a.LOADED)) {
            m96305a(2212, (Object[][]) null);
            return false;
        }
        try {
            zIsInterstitialReady = this.f101638a.isInterstitialReady(this.f101640c);
            m96305a(zIsInterstitialReady ? 2211 : 2212, (Object[][]) null);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("exception=" + e3.getMessage());
        }
        return zIsInterstitialReady;
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13763n.a
    /* JADX INFO: renamed from: b */
    public void mo96318b() {
        IronSourceError ironSourceError;
        IronLog.INTERNAL.verbose("instanceName = " + m96368h() + ", state=" + m96370k());
        m96305a(2201, (Object[][]) null);
        C13762m.a aVar = C13762m.a.LOADED;
        C13762m.a aVar2 = C13762m.a.SHOW_IN_PROGRESS;
        if (m96363a(aVar, aVar2)) {
            this.f101638a.showInterstitial(this.f101640c, this);
            return;
        }
        if (m96362a(aVar2)) {
            ironSourceError = new IronSourceError(1064, "showInterstitial error: can't show ad while an ad is already showing");
        } else {
            ironSourceError = m96362a(C13762m.a.LOAD_IN_PROGRESS) ? new IronSourceError(1065, "showInterstitial error: can't show ad while an ad is loading") : new IronSourceError(1066, "showInterstitial error: no available ads to show");
        }
        onInterstitialAdShowFailed(ironSourceError);
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13763n.a
    /* JADX INFO: renamed from: c */
    public void mo96319c() {
        IronLog.INTERNAL.verbose("state=" + m96370k());
        C13762m.a aVar = C13762m.a.NOT_LOADED;
        C13762m.a aVar2 = C13762m.a.LOADED;
        C13762m.a aVar3 = C13762m.a.LOAD_IN_PROGRESS;
        C13762m.a aVarM96356a = m96356a(new C13762m.a[]{aVar, aVar2}, aVar3);
        if (aVarM96356a != aVar && aVarM96356a != aVar2) {
            this.f101566p.onInterstitialAdLoadFailed(m96371l(), new IronSourceError(1050, aVarM96356a == aVar3 ? "load already in progress" : "cannot load because show is in progress"));
            return;
        }
        m96313t();
        m96305a(2002, (Object[][]) null);
        m96314u();
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdClicked() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m96368h());
        m96305a(2006, new Object[0][]);
        this.f101566p.onInterstitialAdClicked(m96371l());
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdClosed() {
        m96364b(C13762m.a.NOT_LOADED);
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m96368h());
        m96305a(2204, new Object[][]{new Object[]{"sessionDepth", Integer.valueOf(this.f101570t.mo95405a(this.f101650m))}});
        this.f101571u.mo95406b(this.f101650m);
        this.f101566p.onInterstitialAdClosed(m96371l());
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdLoadFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose("error=" + ironSourceError.getErrorMessage() + " instance name= " + m96368h() + " state=" + m96370k());
        m96305a(InterfaceC13754e.c.TROUBLESHOOTING_INSTANCE_LOAD_FAILED, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C14098ta.m98377a(this.f101565o))}});
        m96316a(ironSourceError);
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdOpened() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m96368h());
        m96305a(2005, new Object[0][]);
        m96307a(this.f101567q.m98627a(), IronSourceUtils.getCurrentMethodName());
        this.f101566p.onInterstitialAdOpened(m96371l());
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdReady() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m96368h() + " state=" + m96370k());
        m96375p();
        m96305a(InterfaceC13754e.c.TROUBLESHOOTING_INSTANCE_LOAD_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C14098ta.m98377a(this.f101565o))}});
        if (m96363a(C13762m.a.LOAD_IN_PROGRESS, C13762m.a.LOADED)) {
            m96305a(2003, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C14098ta.m98377a(this.f101564n))}});
            m96307a(this.f101567q.m98631c(), IronSourceUtils.getCurrentMethodName());
            this.f101566p.onInterstitialAdReady(m96371l());
        }
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdShowFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose("error=" + ironSourceError.toString() + " instance name= " + m96368h() + " state=" + m96370k());
        m96364b(C13762m.a.NOT_LOADED);
        m96305a(2203, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        this.f101566p.onInterstitialAdShowFailed(m96371l(), ironSourceError);
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdShowSucceeded() {
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdVisible() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m96368h());
        m96305a(2210, new Object[0][]);
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialInitFailed(IronSourceError ironSourceError) {
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialInitSuccess() {
    }
}
