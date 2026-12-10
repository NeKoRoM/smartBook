package com.json.mediationsdk;

import android.text.TextUtils;
import android.util.Log;
import com.json.C13439el;
import com.json.C13555hj;
import com.json.C13582i9;
import com.json.C13657kb;
import com.json.C13994rp;
import com.json.C14164v2;
import com.json.InterfaceC13800mg;
import com.json.InterfaceC14013s7;
import com.json.InterfaceC14144uj;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.bidding.BiddingDataCallback;
import com.json.mediationsdk.config.ConfigFile;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.sdk.RewardedVideoSmashListener;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import java.util.Date;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.r */
/* JADX INFO: loaded from: classes11.dex */
public class C13786r extends AbstractC13797y implements RewardedVideoSmashListener, InterfaceC14013s7 {

    /* JADX INFO: renamed from: h */
    private b f101964h;

    /* JADX INFO: renamed from: i */
    private InterfaceC14144uj f101965i;

    /* JADX INFO: renamed from: j */
    private Timer f101966j;

    /* JADX INFO: renamed from: k */
    private int f101967k;

    /* JADX INFO: renamed from: l */
    private String f101968l;

    /* JADX INFO: renamed from: m */
    private String f101969m;

    /* JADX INFO: renamed from: n */
    private Placement f101970n;

    /* JADX INFO: renamed from: o */
    private long f101971o;

    /* JADX INFO: renamed from: p */
    private String f101972p;

    /* JADX INFO: renamed from: q */
    private JSONObject f101973q;

    /* JADX INFO: renamed from: r */
    private int f101974r;

    /* JADX INFO: renamed from: s */
    private String f101975s;

    /* JADX INFO: renamed from: t */
    private final Object f101976t;

    /* JADX INFO: renamed from: u */
    private final Object f101977u;

    /* JADX INFO: renamed from: v */
    private long f101978v;

    /* JADX INFO: renamed from: w */
    private final InterfaceC13800mg.a f101979w;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.r$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int i3;
            boolean z2;
            b bVar = C13786r.this.f101964h;
            b bVar2 = b.LOAD_IN_PROGRESS;
            String str = "Rewarded Video - load instance time out";
            if (bVar == bVar2 || C13786r.this.f101964h == b.INIT_IN_PROGRESS) {
                if (C13786r.this.f101964h == bVar2) {
                    i3 = IronSourceError.ERROR_LOAD_FAILED_TIMEOUT;
                } else {
                    i3 = IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT;
                    str = "Rewarded Video - init instance time out";
                }
                C13786r.this.m96727a(b.NOT_LOADED);
                z2 = true;
            } else {
                i3 = 510;
                z2 = false;
            }
            C13786r.this.m96914a(str);
            if (!z2) {
                C13786r.this.m96739a(IronSourceConstants.RV_INSTANCE_AVAILABILITY_FALSE, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceError.ERROR_LOAD_FAILED_TIMEOUT)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C13786r.this.m96734v())}, new Object[]{IronSourceConstants.EVENTS_EXT1, C13786r.this.f101964h.name()}});
                return;
            }
            C13786r.this.m96739a(1200, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i3)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C13786r.this.m96734v())}});
            C13786r.this.m96739a(IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{"errorCode", Integer.valueOf(i3)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C13786r.this.m96734v())}});
            C13786r.this.f101965i.mo96717c(C13786r.this);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.r$b */
    /* JADX INFO: loaded from: classes4.dex */
    protected enum b {
        NO_INIT,
        INIT_IN_PROGRESS,
        NOT_LOADED,
        LOAD_IN_PROGRESS,
        LOADED,
        SHOW_IN_PROGRESS,
        ENDED
    }

    public C13786r(C13786r c13786r, InterfaceC14144uj interfaceC14144uj, AbstractAdapter abstractAdapter, int i3, String str, JSONObject jSONObject, int i4, String str2) {
        this(c13786r.f101968l, c13786r.f101969m, c13786r.f102138b.m98609h(), interfaceC14144uj, c13786r.f101967k, abstractAdapter, i3);
        this.f101972p = str;
        this.f101973q = jSONObject;
        this.f101974r = i4;
        this.f101975s = str2;
    }

    public C13786r(String str, String str2, NetworkSettings networkSettings, InterfaceC14144uj interfaceC14144uj, int i3, AbstractAdapter abstractAdapter, int i4) {
        super(new C14164v2(networkSettings, networkSettings.getRewardedVideoSettings(), IronSource.AD_UNIT.REWARDED_VIDEO), abstractAdapter);
        this.f101976t = new Object();
        this.f101977u = new Object();
        this.f101979w = C13439el.m94402I().mo94421e();
        this.f101968l = str;
        this.f101969m = str2;
        this.f101965i = interfaceC14144uj;
        this.f101966j = null;
        this.f101967k = i3;
        this.f102142f = i4;
        this.f101964h = b.NO_INIT;
        this.f101978v = 0L;
        if (m96928r()) {
            m96733t();
        }
    }

    /* JADX INFO: renamed from: C */
    private void m96722C() {
        try {
            String pluginType = ConfigFile.getConfigFile().getPluginType();
            if (TextUtils.isEmpty(pluginType)) {
                return;
            }
            this.f102137a.setPluginData(pluginType);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            m96914a("setCustomParams() " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: D */
    private void m96723D() {
        synchronized (this.f101977u) {
            Timer timer = new Timer();
            this.f101966j = timer;
            timer.schedule(new a(), this.f101967k * 1000);
        }
    }

    /* JADX INFO: renamed from: E */
    private void m96724E() {
        synchronized (this.f101977u) {
            try {
                Timer timer = this.f101966j;
                if (timer != null) {
                    timer.cancel();
                    this.f101966j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m96726a(int i3, Object[][] objArr, boolean z2) {
        Placement placement;
        Map<String, Object> mapM96924m = m96924m();
        if (!TextUtils.isEmpty(this.f101972p)) {
            mapM96924m.put("auctionId", this.f101972p);
        }
        JSONObject jSONObject = this.f101973q;
        if (jSONObject != null && jSONObject.length() > 0) {
            mapM96924m.put("genericParams", this.f101973q);
        }
        if (z2 && (placement = this.f101970n) != null && !TextUtils.isEmpty(placement.getPlacementName())) {
            mapM96924m.put("placement", this.f101970n.getPlacementName());
        }
        if (m96732c(i3)) {
            C13994rp.m97779i().m96096a(mapM96924m, this.f101974r, this.f101975s);
        }
        mapM96924m.put("sessionDepth", Integer.valueOf(this.f102142f));
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    mapM96924m.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, mo94947c() + " smash: RV sendProviderEvent " + Log.getStackTraceString(e3), 3);
            }
        }
        C13994rp.m97779i().mo94818a(new C13657kb(i3, new JSONObject(mapM96924m)));
        if (i3 == 1203) {
            this.f101979w.mo95406b(IronSource.AD_UNIT.REWARDED_VIDEO);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m96727a(b bVar) {
        m96914a("current state=" + this.f101964h + ", new state=" + bVar);
        synchronized (this.f101976t) {
            this.f101964h = bVar;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m96730b(int i3) {
        m96743b(i3, null);
    }

    /* JADX INFO: renamed from: c */
    private boolean m96732c(int i3) {
        return i3 == 1001 || i3 == 1002 || i3 == 1200 || i3 == 1212 || i3 == 1213 || i3 == 1005 || i3 == 1203 || i3 == 1201 || i3 == 1202 || i3 == 1006 || i3 == 1010;
    }

    /* JADX INFO: renamed from: t */
    private void m96733t() {
        m96914a("isBidder = " + m96927p() + ", shouldEarlyInit = " + m96929s());
        m96727a(b.INIT_IN_PROGRESS);
        m96722C();
        try {
            this.f102137a.initRewardedVideoWithCallback(this.f101968l, this.f101969m, this.f102140d, this);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            m96916b("initForBidding exception: " + th.getLocalizedMessage());
            onRewardedVideoInitFailed(new IronSourceError(IronSourceError.ERROR_RV_INSTANCE_INIT_EXCEPTION, th.getLocalizedMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public long m96734v() {
        return new Date().getTime() - this.f101971o;
    }

    /* JADX INFO: renamed from: A */
    public boolean m96735A() {
        if (this.f101964h != b.LOADED) {
            return false;
        }
        try {
            return this.f102137a.isRewardedVideoAvailable(this.f102140d);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            m96916b("isReadyToShow exception: " + th.getLocalizedMessage());
            m96739a(IronSourceConstants.TROUBLESHOOTING_RV_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceConstants.errorCode_isReadyException)}, new Object[]{"reason", th.getLocalizedMessage()}});
            return false;
        }
    }

    /* JADX INFO: renamed from: B */
    public void m96736B() {
        m96738a(IronSourceConstants.RV_CAP_SESSION);
    }

    @Override // com.json.InterfaceC14013s7
    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo96737a(AdData adData) {
        JSONObject jSONObjectM95198a = adData != null ? C13555hj.m95198a(adData.getAdUnitData()) : null;
        if (m96927p()) {
            return this.f102137a.getRewardedVideoBiddingData(this.f102140d, jSONObjectM95198a);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m96738a(int i3) {
        m96726a(i3, null, false);
    }

    /* JADX INFO: renamed from: a */
    public void m96739a(int i3, Object[][] objArr) {
        m96726a(i3, objArr, false);
    }

    @Override // com.json.InterfaceC14013s7
    /* JADX INFO: renamed from: a */
    public void mo96740a(AdData adData, @NotNull BiddingDataCallback biddingDataCallback) {
        m96738a(1020);
        try {
            this.f102137a.collectRewardedVideoBiddingData(this.f102140d, adData != null ? C13555hj.m95198a(adData.getAdUnitData()) : null, biddingDataCallback);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            m96916b("collectBiddingData exception: " + th.getLocalizedMessage());
            IronLog.INTERNAL.error(th.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96741a(Placement placement) {
        m96724E();
        m96914a("showVideo()");
        this.f101970n = placement;
        m96727a(b.SHOW_IN_PROGRESS);
        m96730b(1201);
        try {
            this.f102137a.showRewardedVideo(this.f102140d, this);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            m96916b("showVideo exception: " + th.getLocalizedMessage());
            onRewardedVideoAdShowFailed(new IronSourceError(IronSourceError.ERROR_RV_SHOW_EXCEPTION, th.getLocalizedMessage()));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m96742a(String str, JSONObject jSONObject) {
        b bVar;
        b bVar2;
        m96914a("loadVideo() auctionId: " + this.f101972p + " state: " + this.f101964h);
        this.f102143g = null;
        m96915a(false);
        synchronized (this.f101976t) {
            try {
                bVar = this.f101964h;
                bVar2 = b.LOAD_IN_PROGRESS;
                if (bVar != bVar2 && bVar != b.SHOW_IN_PROGRESS) {
                    m96727a(bVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bVar == bVar2) {
            m96739a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceConstants.errorCode_loadInProgress)}, new Object[]{"reason", "load during load"}});
            return;
        }
        if (bVar == b.SHOW_IN_PROGRESS) {
            m96739a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceConstants.errorCode_showInProgress)}, new Object[]{"reason", "load during show"}});
            return;
        }
        m96723D();
        this.f101971o = new Date().getTime();
        m96738a(1001);
        try {
            if (m96927p()) {
                this.f102137a.loadRewardedVideoForBidding(this.f102140d, jSONObject, str, this);
            } else {
                m96722C();
                this.f102137a.initAndLoadRewardedVideo(this.f101968l, this.f101969m, this.f102140d, jSONObject, this);
            }
        } catch (Throwable th2) {
            C13582i9.m95343d().m95345a(th2);
            m96916b("loadVideo exception: " + th2.getLocalizedMessage());
            m96739a(IronSourceConstants.TROUBLESHOOTING_RV_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{"errorCode", Integer.valueOf(m96927p() ? IronSourceConstants.errorCode_loadException : IronSourceConstants.errorCode_initFailed)}, new Object[]{"reason", th2.getLocalizedMessage()}});
        }
    }

    /* JADX INFO: renamed from: b */
    public void m96743b(int i3, Object[][] objArr) {
        m96726a(i3, objArr, true);
    }

    /* JADX INFO: renamed from: b */
    public void m96744b(boolean z2) {
        m96743b(IronSourceConstants.RV_INSTANCE_SHOW_CHANCE, new Object[][]{new Object[]{"status", z2 ? C13781a.f101796g : "false"}});
    }

    @Override // com.json.mediationsdk.AbstractC13797y
    /* JADX INFO: renamed from: d */
    public IronSource.AD_UNIT mo96745d() {
        return IronSource.AD_UNIT.REWARDED_VIDEO;
    }

    @Override // com.json.mediationsdk.AbstractC13797y
    /* JADX INFO: renamed from: k */
    public String mo96746k() {
        return "LWSProgRvSmash";
    }

    @Override // com.json.mediationsdk.AbstractC13797y
    /* JADX INFO: renamed from: l */
    public int mo96747l() {
        return 2;
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClicked() {
        m96914a("onRewardedVideoAdClicked");
        this.f101965i.mo96716b(this, this.f101970n);
        m96730b(1006);
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClosed() {
        m96914a("onRewardedVideoAdClosed");
        synchronized (this.f101976t) {
            try {
                if (this.f101964h == b.SHOW_IN_PROGRESS) {
                    m96727a(b.ENDED);
                    this.f101978v = new Date().getTime();
                    this.f101965i.mo96715b(this);
                } else {
                    m96730b(1203);
                    m96739a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceConstants.errorCode_adClosed)}, new Object[]{"reason", "adClosed: " + this.f101964h}});
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdEnded() {
        m96914a("onRewardedVideoAdEnded");
        this.f101965i.mo96721f(this);
        m96730b(IronSourceConstants.RV_INSTANCE_ENDED);
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdOpened() {
        m96914a("onRewardedVideoAdOpened");
        this.f101965i.mo96718d(this);
        m96730b(1005);
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdRewarded() {
        m96914a("onRewardedVideoAdRewarded");
        long time = new Date().getTime();
        this.f101965i.mo96714a(this, this.f101970n);
        Map<String, Object> mapM96924m = m96924m();
        Placement placement = this.f101970n;
        if (placement != null) {
            mapM96924m.put("placement", placement.getPlacementName());
            mapM96924m.put(IronSourceConstants.EVENTS_REWARD_NAME, this.f101970n.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_REWARD_NAME java.lang.String());
            mapM96924m.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(this.f101970n.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_REWARD_AMOUNT java.lang.String()));
        }
        if (!TextUtils.isEmpty(C13784p.m96581m().m96654l())) {
            mapM96924m.put(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, C13784p.m96581m().m96654l());
        }
        if (C13784p.m96581m().m96662s() != null) {
            for (String str : C13784p.m96581m().m96662s().keySet()) {
                mapM96924m.put("custom_" + str, C13784p.m96581m().m96662s().get(str));
            }
        }
        if (!TextUtils.isEmpty(this.f101972p)) {
            mapM96924m.put("auctionId", this.f101972p);
        }
        JSONObject jSONObject = this.f101973q;
        if (jSONObject != null && jSONObject.length() > 0) {
            mapM96924m.put("genericParams", this.f101973q);
        }
        if (m96732c(1010)) {
            C13994rp.m97779i().m96096a(mapM96924m, this.f101974r, this.f101975s);
        }
        mapM96924m.put("sessionDepth", Integer.valueOf(this.f102142f));
        C13657kb c13657kb = new C13657kb(1010, new JSONObject(mapM96924m));
        c13657kb.m95695a(IronSourceConstants.EVENTS_TRANS_ID, IronSourceUtils.getTransId(c13657kb.m95698d(), mo94947c()));
        long j3 = this.f101978v;
        if (j3 != 0) {
            long j4 = time - j3;
            m96914a("onRewardedVideoAdRewarded timeAfterClosed=" + j4);
            c13657kb.m95695a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j4));
        }
        C13994rp.m97779i().mo94818a(c13657kb);
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
        m96914a("onRewardedVideoAdShowFailed error=" + ironSourceError.getErrorMessage());
        m96743b(1202, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        synchronized (this.f101976t) {
            try {
                if (this.f101964h == b.SHOW_IN_PROGRESS) {
                    m96727a(b.ENDED);
                    this.f101965i.mo96712a(ironSourceError, this);
                    return;
                }
                m96739a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceConstants.errorCode_showFailed)}, new Object[]{"reason", "showFailed: " + this.f101964h}});
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdStarted() {
        m96914a("onRewardedVideoAdStarted");
        this.f101965i.mo96713a(this);
        m96730b(IronSourceConstants.RV_INSTANCE_STARTED);
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdVisible() {
        m96914a("onRewardedVideoAdVisible");
        m96730b(1206);
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAvailabilityChanged(boolean z2) {
        boolean z3;
        m96914a("onRewardedVideoAvailabilityChanged available=" + z2 + " state=" + this.f101964h.name());
        synchronized (this.f101976t) {
            try {
                if (this.f101964h == b.LOAD_IN_PROGRESS) {
                    m96727a(z2 ? b.LOADED : b.NOT_LOADED);
                    z3 = false;
                } else {
                    z3 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z3) {
            if (z2) {
                m96739a(IronSourceConstants.RV_INSTANCE_AVAILABILITY_TRUE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, this.f101964h.name()}});
                return;
            } else {
                m96739a(IronSourceConstants.RV_INSTANCE_AVAILABILITY_FALSE, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceError.ERROR_RV_LOAD_UNEXPECTED_CALLBACK)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(m96734v())}, new Object[]{IronSourceConstants.EVENTS_EXT1, this.f101964h.name()}});
                return;
            }
        }
        m96724E();
        m96739a(z2 ? 1002 : 1200, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(m96734v())}});
        if (z2) {
            this.f101965i.mo96720e(this);
        } else {
            this.f101965i.mo96717c(this);
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitFailed(IronSourceError ironSourceError) {
        m96914a("onRewardedVideoInitFailed error=" + ironSourceError.getErrorMessage());
        m96724E();
        m96739a(1200, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(m96734v())}});
        m96739a(IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(m96734v())}});
        synchronized (this.f101976t) {
            try {
                if (this.f101964h == b.INIT_IN_PROGRESS) {
                    m96727a(b.NO_INIT);
                    this.f101965i.mo96717c(this);
                    return;
                }
                m96739a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceConstants.errorCode_initFailed)}, new Object[]{"reason", "initFailed: " + this.f101964h}});
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitSuccess() {
        m96914a("onRewardedVideoInitSuccess");
        synchronized (this.f101976t) {
            try {
                if (this.f101964h == b.INIT_IN_PROGRESS) {
                    m96727a(b.NOT_LOADED);
                    return;
                }
                m96739a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{"errorCode", Integer.valueOf(IronSourceConstants.errorCode_initSuccess)}, new Object[]{"reason", "initSuccess: " + this.f101964h}});
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadFailed(IronSourceError ironSourceError) {
        if (ironSourceError.getErrorCode() == 1058) {
            m96739a(1213, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(m96734v())}});
            return;
        }
        if (ironSourceError.getErrorCode() == 1057) {
            this.f102143g = Long.valueOf(System.currentTimeMillis());
        }
        m96739a(IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(m96734v())}});
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadSuccess() {
    }

    /* JADX INFO: renamed from: u */
    public String m96748u() {
        return this.f101972p;
    }

    /* JADX INFO: renamed from: w */
    public LoadWhileShowSupportState m96749w() {
        try {
            return this.f102137a.getLoadWhileShowSupportState(this.f102140d);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            m96916b("Exception while calling adapter.getLoadWhileShowSupportState() - " + th.getLocalizedMessage());
            return LoadWhileShowSupportState.NONE;
        }
    }

    /* JADX INFO: renamed from: x */
    public Placement m96750x() {
        return this.f101970n;
    }

    /* JADX INFO: renamed from: y */
    public boolean m96751y() {
        return this.f101964h == b.LOADED;
    }

    /* JADX INFO: renamed from: z */
    public boolean m96752z() {
        b bVar = this.f101964h;
        return bVar == b.INIT_IN_PROGRESS || bVar == b.LOAD_IN_PROGRESS;
    }
}
