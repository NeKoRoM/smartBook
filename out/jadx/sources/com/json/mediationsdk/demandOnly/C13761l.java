package com.json.mediationsdk.demandOnly;

import android.text.TextUtils;
import android.util.Log;
import com.json.AuctionRequestInstanceInfo;
import com.json.C13439el;
import com.json.C13467f5;
import com.json.C13582i9;
import com.json.C13657kb;
import com.json.C13994rp;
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
import com.json.mediationsdk.C13784p;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.sdk.RewardedVideoSmashListener;
import com.json.mediationsdk.utils.ErrorBuilder;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.l */
/* JADX INFO: loaded from: classes8.dex */
public class C13761l extends C13762m implements InterfaceC13763n.b, RewardedVideoSmashListener, InterfaceC14092t4 {

    /* JADX INFO: renamed from: n */
    private C14098ta f101629n;

    /* JADX INFO: renamed from: o */
    private C14098ta f101630o;

    /* JADX INFO: renamed from: p */
    private ISDemandOnlyRewardedVideoListener f101631p;

    /* JADX INFO: renamed from: q */
    private C14166v4 f101632q;

    /* JADX INFO: renamed from: r */
    private C13767e f101633r;

    /* JADX INFO: renamed from: s */
    private InterfaceC13765p f101634s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC13800mg f101635t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC13800mg.a f101636u;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.l$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("load timed out state=" + C13761l.this.m96370k());
            C13761l.this.m96351a(new IronSourceError(1055, "load timed out"));
        }
    }

    C13761l(String str, String str2, NetworkSettings networkSettings, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener, long j3, AbstractAdapter abstractAdapter, C13767e c13767e) {
        super(new C14164v2(networkSettings, networkSettings.getRewardedVideoSettings(), IronSource.AD_UNIT.REWARDED_VIDEO), abstractAdapter);
        this.f101634s = new InterfaceC13765p.b();
        this.f101635t = C13439el.m94407N().mo94427k();
        this.f101636u = C13439el.m94402I().mo94421e();
        this.f101631p = iSDemandOnlyRewardedVideoListener;
        this.f101643f = j3;
        this.f101633r = c13767e;
        this.f101638a.initRewardedVideoForDemandOnly(str, str2, this.f101640c, this);
    }

    /* JADX INFO: renamed from: a */
    private void m96339a(int i3, Object[][] objArr) {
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
        C13994rp.m97779i().mo94818a(new C13657kb(i3, new JSONObject(mapMo96297j)));
    }

    /* JADX INFO: renamed from: a */
    private void m96340a(IronSourceError ironSourceError, long j3) {
        int errorCode = ironSourceError.getErrorCode();
        Long lValueOf = Long.valueOf(j3);
        Object[] objArr = new Object[2];
        if (errorCode == 1058) {
            objArr[0] = IronSourceConstants.EVENTS_DURATION;
            objArr[1] = lValueOf;
            m96339a(1213, new Object[][]{objArr, new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}});
        } else {
            objArr[0] = IronSourceConstants.EVENTS_DURATION;
            objArr[1] = lValueOf;
            m96339a(1200, new Object[][]{objArr, new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        }
    }

    /* JADX INFO: renamed from: a */
    private void m96341a(List<String> list, String str) {
        m96358a(list, m96368h(), m96369i(), this.f101647j, str);
    }

    /* JADX INFO: renamed from: c */
    private void m96342c(InterfaceC13764o interfaceC13764o) {
        this.f101629n = new C14098ta();
        m96359a(m96346s());
        if (!m96373n()) {
            m96351a(new IronSourceError(InterfaceC13759j.a.LOAD_ERROR, "loadRewardedVideoWithAdm: must be called by bidder instance"));
            return;
        }
        try {
            C13748d.a aVar = (C13748d.a) interfaceC13764o.mo96376a(new C14283ya());
            C13467f5 c13467f5Mo96276a = new InterfaceC13750a.a(aVar.m96272h()).mo96276a(m96368h());
            if (c13467f5Mo96276a == null) {
                IronSourceError ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadRewardedVideoWithAdm invalid enriched adm");
                m96339a(InterfaceC13759j.a.LOAD_ERROR, (Object[][]) null);
                m96351a(ironSourceErrorBuildLoadFailedError);
                return;
            }
            String strM94612j = c13467f5Mo96276a.m94612j();
            if (strM94612j == null) {
                IronLog.INTERNAL.error("serverData is null");
                m96351a(new IronSourceError(1062, "No available ad to load"));
                return;
            }
            m96365b(strM94612j);
            m96357a(aVar.m96265a());
            m96360a(aVar.m96270f());
            m96339a(81002, (Object[][]) null);
            this.f101632q.m98628a(c13467f5Mo96276a.m94604b());
            this.f101630o = new C14098ta();
            this.f101638a.loadRewardedVideoForBidding(this.f101640c, null, strM94612j, this);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            m96351a(ErrorBuilder.buildLoadFailedError("loadRewardedVideoWithAdm: Exception= " + e3.getMessage()));
        }
    }

    /* JADX INFO: renamed from: c */
    private void m96343c(String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (m96362a(C13762m.a.LOAD_IN_PROGRESS)) {
            if (str == null) {
                ironLog.verbose("serverData is null");
                m96351a(new IronSourceError(1062, "No available ad to load"));
            } else {
                m96339a(81002, (Object[][]) null);
                this.f101638a.loadRewardedVideoForBidding(this.f101640c, null, str, this);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private IronSourceError m96344q() {
        if (m96362a(C13762m.a.SHOW_IN_PROGRESS)) {
            return new IronSourceError(1067, "showRewardedVideo error: can't show ad while an ad is already showing");
        }
        return m96362a(C13762m.a.LOAD_IN_PROGRESS) ? new IronSourceError(1068, "showRewardedVideo error: can't show ad while an ad is loading") : new IronSourceError(1069, "showRewardedVideo error: no available ads to show");
    }

    /* JADX INFO: renamed from: r */
    private AuctionRequestParams m96345r() {
        String str = m96369i() + m96368h();
        AuctionRequestParams auctionRequestParams = new AuctionRequestParams(this.f101650m);
        auctionRequestParams.m96421b(IronSourceUtils.isEncryptedResponse());
        auctionRequestParams.m96418a(true);
        auctionRequestParams.m96424c(true);
        auctionRequestParams.m96426d(str);
        auctionRequestParams.m96423c(m96371l());
        auctionRequestParams.m96409a(this.f101635t.mo95405a(this.f101650m));
        AuctionRequestInstanceInfo auctionRequestInstanceInfo = new AuctionRequestInstanceInfo(m96368h(), false);
        auctionRequestInstanceInfo.m99012a(this.f101634s.getPlumbus());
        Map<String, Object> rewardedVideoBiddingData = this.f101638a.getRewardedVideoBiddingData(this.f101640c, new JSONObject());
        if (rewardedVideoBiddingData != null) {
            auctionRequestInstanceInfo.m99015b(rewardedVideoBiddingData);
        }
        auctionRequestParams.m96413a(auctionRequestInstanceInfo);
        return auctionRequestParams;
    }

    /* JADX INFO: renamed from: s */
    private TimerTask m96346s() {
        return new a();
    }

    /* JADX INFO: renamed from: t */
    private void m96347t() {
        this.f101630o = new C14098ta();
        this.f101638a.loadRewardedVideo(this.f101640c, null, this);
    }

    /* JADX INFO: renamed from: u */
    private void m96348u() {
        if (!this.f101633r.m96389a()) {
            IronLog.INTERNAL.verbose("can't load the rewarded video the auction isn't enabled");
            m96351a(new IronSourceError(1063, "Missing server configuration"));
            return;
        }
        m96339a(81500, (Object[][]) null);
        AuctionRequestParams auctionRequestParamsM96345r = m96345r();
        IronLog.INTERNAL.verbose("auction waterfallString = " + auctionRequestParamsM96345r.getWaterfallString());
        m96339a(81510, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, auctionRequestParamsM96345r.getWaterfallString()}});
        this.f101633r.m96382a(ContextProvider.getInstance().getApplicationContext(), auctionRequestParamsM96345r, this);
    }

    /* JADX INFO: renamed from: v */
    private void m96349v() {
        this.f101644g = null;
        this.f101645h = null;
        this.f101647j = null;
        this.f101632q = new C14166v4();
    }

    /* JADX INFO: renamed from: w */
    private void m96350w() {
        this.f101629n = new C14098ta();
        m96359a(m96346s());
        if (m96373n()) {
            IronSourceError ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadRewardedVideo must be called by non bidder instances");
            m96339a(InterfaceC13759j.a.LOAD_ERROR, (Object[][]) null);
            m96351a(ironSourceErrorBuildLoadFailedError);
        } else if (m96374o()) {
            m96348u();
        } else {
            m96347t();
        }
    }

    @Override // com.json.InterfaceC13687l4
    /* JADX INFO: renamed from: a */
    public void mo95044a(int i3, String str, int i4, String str2, long j3) {
        IronLog.INTERNAL.verbose("Auction failed. error " + i3 + " - " + str);
        this.f101644g = null;
        this.f101645h = null;
        m96339a(81300, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i3)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}, new Object[]{IronSourceConstants.EVENTS_EXT1, m96370k()}});
        if (m96362a(C13762m.a.LOAD_IN_PROGRESS)) {
            m96351a(new IronSourceError(InterfaceC13759j.a.INSTANCE_LOAD_AUCTION_FAILED, "No available ad to load"));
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
        this.f101634s = aVar.m96264a(m96371l());
        InterfaceC13750a.a aVar2 = new InterfaceC13750a.a(aVar.m96272h());
        if (aVar2.isEmpty()) {
            strM94612j = "";
        } else {
            C13467f5 c13467f5 = aVar2.get(0);
            this.f101632q.m98628a(c13467f5.m94604b());
            this.f101632q.m98632c(c13467f5.m94609g());
            this.f101632q.m98630b(c13467f5.m94608f());
            strM94612j = c13467f5.m94612j();
            m96365b(strM94612j);
        }
        if (!TextUtils.isEmpty(str)) {
            m96339a(88002, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i4)}, new Object[]{"reason", str}});
        }
        m96339a(81301, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)}});
        m96339a(81302, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, aVar2.mo96278b()}});
        if (m96362a(C13762m.a.LOAD_IN_PROGRESS)) {
            if (!aVar2.isEmpty()) {
                m96343c(strM94612j);
                return;
            }
            IronSourceError ironSourceError = new IronSourceError(1058, "There is no available ad to load");
            ironLog.error("rewardedVideo - empty waterfall");
            m96351a(ironSourceError);
        }
    }

    /* JADX INFO: renamed from: a */
    void m96351a(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose("instanceName = " + m96368h() + ", error = " + ironSourceError.getErrorMessage());
        m96375p();
        if (m96363a(C13762m.a.LOAD_IN_PROGRESS, C13762m.a.NOT_LOADED)) {
            m96340a(ironSourceError, C14098ta.m98377a(this.f101629n));
            m96341a(this.f101632q.m98629b(), IronSourceUtils.getCurrentMethodName());
            this.f101631p.onRewardedVideoAdLoadFailed(m96371l(), ironSourceError);
        }
    }

    @Override // com.json.InterfaceC13687l4
    /* JADX INFO: renamed from: a */
    public void mo95058a(List<C13467f5> list, String str, C13467f5 c13467f5, JSONObject jSONObject, JSONObject jSONObject2, int i3, long j3, int i4, String str2) {
        IronLog.INTERNAL.error("Deprecated: Please use onAuctionSuccess(AuctionDataUtils.AuctionData auctionData, int auctionTrial, long elapsedTime, int troubleshootingErrorCode, String troubleshootingErrorMessage)");
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13763n.b
    /* JADX INFO: renamed from: a */
    public boolean mo96352a() {
        boolean zIsRewardedVideoAvailable = false;
        if (!m96362a(C13762m.a.LOADED)) {
            m96339a(1211, (Object[][]) null);
            return false;
        }
        try {
            zIsRewardedVideoAvailable = this.f101638a.isRewardedVideoAvailable(this.f101640c);
            m96339a(zIsRewardedVideoAvailable ? 1210 : 1211, (Object[][]) null);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("exception=" + e3.getMessage());
        }
        return zIsRewardedVideoAvailable;
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13763n.b
    /* JADX INFO: renamed from: b */
    public void mo96353b(InterfaceC13764o interfaceC13764o) {
        IronLog.INTERNAL.verbose("state=" + m96370k());
        C13762m.a aVar = C13762m.a.NOT_LOADED;
        C13762m.a aVar2 = C13762m.a.LOADED;
        C13762m.a aVar3 = C13762m.a.LOAD_IN_PROGRESS;
        C13762m.a aVarM96356a = m96356a(new C13762m.a[]{aVar, aVar2}, aVar3);
        if (aVarM96356a != aVar && aVarM96356a != aVar2) {
            m96351a(new IronSourceError(1053, aVarM96356a == aVar3 ? "load already in progress" : "cannot load because show is in progress"));
            return;
        }
        m96349v();
        m96339a(1001, (Object[][]) null);
        m96342c(interfaceC13764o);
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13763n.b
    /* JADX INFO: renamed from: d */
    public void mo96354d() {
        IronLog.INTERNAL.verbose("state=" + m96370k());
        C13762m.a aVar = C13762m.a.NOT_LOADED;
        C13762m.a aVar2 = C13762m.a.LOADED;
        C13762m.a aVar3 = C13762m.a.LOAD_IN_PROGRESS;
        C13762m.a aVarM96356a = m96356a(new C13762m.a[]{aVar, aVar2}, aVar3);
        if (aVarM96356a != aVar && aVarM96356a != aVar2) {
            this.f101631p.onRewardedVideoAdLoadFailed(m96371l(), new IronSourceError(1053, aVarM96356a == aVar3 ? "load already in progress" : "cannot load because show is in progress"));
            return;
        }
        m96349v();
        m96339a(1001, (Object[][]) null);
        m96350w();
    }

    @Override // com.json.mediationsdk.demandOnly.InterfaceC13763n.b
    /* JADX INFO: renamed from: e */
    public void mo96355e() {
        IronLog.INTERNAL.verbose("instanceName = " + m96368h() + ", state=" + m96370k());
        m96339a(1201, (Object[][]) null);
        if (m96363a(C13762m.a.LOADED, C13762m.a.SHOW_IN_PROGRESS)) {
            this.f101638a.showRewardedVideo(this.f101640c, this);
        } else {
            onRewardedVideoAdShowFailed(m96344q());
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClicked() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m96368h());
        m96339a(1006, new Object[0][]);
        this.f101631p.onRewardedVideoAdClicked(m96371l());
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClosed() {
        m96364b(C13762m.a.NOT_LOADED);
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m96368h());
        m96339a(1203, new Object[][]{new Object[]{"sessionDepth", Integer.valueOf(this.f101635t.mo95405a(this.f101650m))}});
        this.f101636u.mo95406b(this.f101650m);
        this.f101631p.onRewardedVideoAdClosed(m96371l());
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdEnded() {
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdOpened() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m96368h());
        m96339a(1005, new Object[0][]);
        m96341a(this.f101632q.m98627a(), IronSourceUtils.getCurrentMethodName());
        this.f101631p.onRewardedVideoAdOpened(m96371l());
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdRewarded() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m96368h());
        Map<String, Object> mapMo96297j = mo96297j();
        if (!TextUtils.isEmpty(C13784p.m96581m().m96654l())) {
            mapMo96297j.put(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, C13784p.m96581m().m96654l());
        }
        if (C13784p.m96581m().m96662s() != null) {
            for (String str : C13784p.m96581m().m96662s().keySet()) {
                mapMo96297j.put("custom_" + str, C13784p.m96581m().m96662s().get(str));
            }
        }
        Placement placementM97490a = C13784p.m96581m().m96651h().m94103c().getRewardedVideoConfigurations().m97490a();
        if (placementM97490a != null) {
            mapMo96297j.put("placement", placementM97490a.getPlacementName());
            mapMo96297j.put(IronSourceConstants.EVENTS_REWARD_NAME, placementM97490a.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_REWARD_NAME java.lang.String());
            mapMo96297j.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(placementM97490a.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_REWARD_AMOUNT java.lang.String()));
        } else {
            IronLog.INTERNAL.error("defaultPlacement is null");
        }
        C13657kb c13657kb = new C13657kb(1010, new JSONObject(mapMo96297j));
        c13657kb.m95695a(IronSourceConstants.EVENTS_TRANS_ID, IronSourceUtils.getTransId(c13657kb.m95698d(), m96368h()));
        C13994rp.m97779i().mo94818a(c13657kb);
        this.f101631p.onRewardedVideoAdRewarded(m96371l());
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose("error=" + ironSourceError.toString() + " instance name= " + m96368h() + " state=" + m96370k());
        m96364b(C13762m.a.NOT_LOADED);
        m96339a(1202, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        this.f101631p.onRewardedVideoAdShowFailed(m96371l(), ironSourceError);
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdStarted() {
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdVisible() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m96368h());
        m96339a(1206, new Object[0][]);
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAvailabilityChanged(boolean z2) {
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitFailed(IronSourceError ironSourceError) {
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitSuccess() {
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose("error=" + ironSourceError.getErrorMessage() + "instance name= " + m96368h() + " state=" + m96370k());
        m96339a(InterfaceC13759j.c.INSTANCE_LOAD_FAILED, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C14098ta.m98377a(this.f101630o))}});
        m96351a(ironSourceError);
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadSuccess() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m96368h() + " state=" + m96370k());
        m96375p();
        m96339a(InterfaceC13759j.c.INSTANCE_LOAD_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C14098ta.m98377a(this.f101630o))}});
        if (m96363a(C13762m.a.LOAD_IN_PROGRESS, C13762m.a.LOADED)) {
            m96339a(1002, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C14098ta.m98377a(this.f101629n))}});
            m96341a(this.f101632q.m98631c(), IronSourceUtils.getCurrentMethodName());
            this.f101631p.onRewardedVideoAdLoadSuccess(m96371l());
        }
    }
}
