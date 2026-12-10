package com.applovin.impl;

import android.content.Context;
import android.view.ViewGroup;
import androidx.p504lifecycle.Lifecycle;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.p038ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p038ad.C4965c;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.ib */
/* JADX INFO: loaded from: classes5.dex */
public class C4468ib {

    /* JADX INFO: renamed from: b */
    protected final C5018j f55186b;

    /* JADX INFO: renamed from: c */
    protected final AppLovinAdServiceImpl f55187c;

    /* JADX INFO: renamed from: d */
    private AppLovinAd f55188d;

    /* JADX INFO: renamed from: e */
    private String f55189e;

    /* JADX INFO: renamed from: f */
    private SoftReference f55190f;

    /* JADX INFO: renamed from: h */
    private volatile String f55192h;

    /* JADX INFO: renamed from: a */
    public final Map f55185a = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: g */
    private final Object f55191g = new Object();

    /* JADX INFO: renamed from: i */
    private volatile boolean f55193i = false;

    /* JADX INFO: renamed from: com.applovin.impl.ib$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a implements AppLovinAdRewardListener {
        a() {
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userOverQuota(AppLovinAd appLovinAd, Map map) {
            C4468ib.this.f55186b.m52003I();
            if (C5030n.m52216a()) {
                C4468ib.this.f55186b.m52003I().m52230b("IncentivizedAdController", "User over quota: " + map);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userRewardRejected(AppLovinAd appLovinAd, Map map) {
            C4468ib.this.f55186b.m52003I();
            if (C5030n.m52216a()) {
                C4468ib.this.f55186b.m52003I().m52230b("IncentivizedAdController", "Reward rejected: " + map);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userRewardVerified(AppLovinAd appLovinAd, Map map) {
            C4468ib.this.f55186b.m52003I();
            if (C5030n.m52216a()) {
                C4468ib.this.f55186b.m52003I().m52227a("IncentivizedAdController", "Reward validated: " + map);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void validationRequestFailed(AppLovinAd appLovinAd, int i3) {
            C4468ib.this.f55186b.m52003I();
            if (C5030n.m52216a()) {
                C4468ib.this.f55186b.m52003I().m52230b("IncentivizedAdController", "Reward validation failed: " + i3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.ib$b */
    /* JADX INFO: loaded from: classes2.dex */
    class b implements AppLovinAdLoadListener {

        /* JADX INFO: renamed from: a */
        private final AppLovinAdLoadListener f55195a;

        b(AppLovinAdLoadListener appLovinAdLoadListener) {
            this.f55195a = appLovinAdLoadListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m48792a(int i3) {
            try {
                this.f55195a.failedToReceiveAd(i3);
            } catch (Throwable th) {
                C5030n.m52220c("AppLovinIncentivizedInterstitial", "Unable to notify listener about ad load failure", th);
                C4468ib.this.f55186b.m51997D().m49517a("IncentivizedAdController", "adLoadFailed", th);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m48794a(AppLovinAd appLovinAd) {
            try {
                this.f55195a.adReceived(appLovinAd);
            } catch (Throwable th) {
                C5030n.m52220c("AppLovinIncentivizedInterstitial", "Unable to notify ad listener about a newly loaded ad", th);
                C4468ib.this.f55186b.m51997D().m49517a("IncentivizedAdController", "adLoaded", th);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(final int i3) {
            if (this.f55195a != null) {
                AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.jy
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f55603b.m48792a(i3);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.ib$c */
    /* JADX INFO: loaded from: classes4.dex */
    private class c implements InterfaceC4827pb, AppLovinAdVideoPlaybackListener, AppLovinAdRewardListener, AppLovinAdClickListener {

        /* JADX INFO: renamed from: a */
        private final AppLovinAd f55197a;

        /* JADX INFO: renamed from: b */
        private final AppLovinAdDisplayListener f55198b;

        /* JADX INFO: renamed from: c */
        private final AppLovinAdClickListener f55199c;

        /* JADX INFO: renamed from: d */
        private final AppLovinAdVideoPlaybackListener f55200d;

        /* JADX INFO: renamed from: f */
        private final AppLovinAdRewardListener f55201f;

        private c(AppLovinAd appLovinAd, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
            this.f55197a = appLovinAd;
            this.f55198b = appLovinAdDisplayListener;
            this.f55199c = appLovinAdClickListener;
            this.f55200d = appLovinAdVideoPlaybackListener;
            this.f55201f = appLovinAdRewardListener;
        }

        /* synthetic */ c(C4468ib c4468ib, AppLovinAd appLovinAd, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener, a aVar) {
            this(appLovinAd, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
        }

        /* JADX INFO: renamed from: a */
        private void m48796a(AbstractC4963b abstractC4963b) {
            String str;
            int i3;
            C4468ib.this.f55186b.m52003I();
            if (C5030n.m52216a()) {
                C4468ib.this.f55186b.m52003I().m52227a("IncentivizedAdController", "Finishing direct ad...");
            }
            String strM48783b = C4468ib.this.m48783b();
            if (!StringUtils.isValidString(strM48783b) || !C4468ib.this.f55193i) {
                C4468ib.this.f55186b.m52003I();
                if (C5030n.m52216a()) {
                    C4468ib.this.f55186b.m52003I().m52230b("IncentivizedAdController", "Invalid reward state - result: " + strM48783b + " and wasFullyEngaged: " + C4468ib.this.f55193i);
                }
                C4468ib.this.f55186b.m52003I();
                if (C5030n.m52216a()) {
                    C4468ib.this.f55186b.m52003I().m52227a("IncentivizedAdController", "Cancelling any incoming reward requests for this ad");
                }
                abstractC4963b.m51747c();
                if (C4468ib.this.f55193i) {
                    C4468ib.this.f55186b.m52003I();
                    if (C5030n.m52216a()) {
                        C4468ib.this.f55186b.m52003I().m52230b("IncentivizedAdController", "User close the ad after fully watching but reward validation task did not return on time");
                    }
                    str = "network_timeout";
                    i3 = AppLovinErrorCodes.INCENTIVIZED_SERVER_TIMEOUT;
                } else {
                    C4468ib.this.f55186b.m52003I();
                    if (C5030n.m52216a()) {
                        C4468ib.this.f55186b.m52003I().m52230b("IncentivizedAdController", "User close the ad prematurely");
                    }
                    str = "user_closed_video";
                    i3 = AppLovinErrorCodes.INCENTIVIZED_USER_CLOSED_VIDEO;
                }
                abstractC4963b.m51738a(C4326eh.m47630a(str));
                C4468ib.this.f55186b.m52003I();
                if (C5030n.m52216a()) {
                    C4468ib.this.f55186b.m52003I().m52227a("IncentivizedAdController", "Notifying listener of reward validation failure");
                }
                AbstractC4358fc.m47859a(this.f55201f, abstractC4963b, i3);
            }
            if (abstractC4963b.m51703H0().getAndSet(true)) {
                return;
            }
            C4468ib.this.f55186b.m52003I();
            if (C5030n.m52216a()) {
                C4468ib.this.f55186b.m52003I().m52227a("IncentivizedAdController", "Scheduling report rewarded ad...");
            }
            C4468ib.this.f55186b.m52066i0().m52699a((AbstractRunnableC5321yl) new C4332en(abstractC4963b, C4468ib.this.f55186b), C5137tm.b.OTHER);
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public void adClicked(AppLovinAd appLovinAd) {
            AbstractC4358fc.m47856a(this.f55199c, appLovinAd);
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adDisplayed(AppLovinAd appLovinAd) {
            AbstractC4358fc.m47857a(this.f55198b, appLovinAd);
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adHidden(AppLovinAd appLovinAd) {
            String str;
            AppLovinAd appLovinAdM51808f = appLovinAd instanceof C4965c ? ((C4965c) appLovinAd).m51808f() : appLovinAd;
            if (appLovinAdM51808f instanceof AbstractC4963b) {
                m48796a((AbstractC4963b) appLovinAdM51808f);
            } else {
                if (appLovinAdM51808f == null) {
                    str = "null/expired ad";
                } else {
                    str = "invalid ad of type: " + appLovinAdM51808f;
                }
                C4468ib.this.f55186b.m52003I();
                if (C5030n.m52216a()) {
                    C4468ib.this.f55186b.m52003I().m52230b("IncentivizedAdController", "Received `adHidden` callback for " + str);
                }
            }
            C4468ib.this.m48775a(appLovinAdM51808f);
            C4468ib.this.f55186b.m52003I();
            if (C5030n.m52216a()) {
                C4468ib.this.f55186b.m52003I().m52227a("IncentivizedAdController", "Notifying listener of rewarded ad dismissal");
            }
            AbstractC4358fc.m47888b(this.f55198b, appLovinAd);
        }

        @Override // com.applovin.impl.InterfaceC4827pb
        public void onAdDisplayFailed(String str) {
            String str2;
            AppLovinAd appLovinAdM51808f = this.f55197a;
            if (appLovinAdM51808f instanceof C4965c) {
                appLovinAdM51808f = ((C4965c) appLovinAdM51808f).m51808f();
            }
            boolean z2 = this.f55198b instanceof InterfaceC4827pb;
            if (appLovinAdM51808f instanceof AbstractC4963b) {
                m48796a((AbstractC4963b) appLovinAdM51808f);
            } else {
                if (appLovinAdM51808f == null) {
                    str2 = "null/expired ad";
                } else {
                    str2 = "invalid ad of type: " + appLovinAdM51808f;
                }
                C4468ib.this.f55186b.m52003I();
                if (C5030n.m52216a()) {
                    C5030n c5030nM52003I = C4468ib.this.f55186b.m52003I();
                    StringBuilder sb = new StringBuilder();
                    sb.append("Received `");
                    sb.append(z2 ? "adDisplayFailed" : "adHidden");
                    sb.append("` callback for ");
                    sb.append(str2);
                    c5030nM52003I.m52230b("IncentivizedAdController", sb.toString());
                }
            }
            C4468ib.this.m48775a(appLovinAdM51808f);
            if (z2) {
                AbstractC4358fc.m47858a(this.f55198b, str);
            } else {
                AbstractC4358fc.m47888b(this.f55198b, this.f55197a);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userOverQuota(AppLovinAd appLovinAd, Map map) {
            C4468ib.this.m48780a("quota_exceeded");
            AbstractC4358fc.m47891b(this.f55201f, appLovinAd, map);
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userRewardRejected(AppLovinAd appLovinAd, Map map) {
            C4468ib.this.m48780a("rejected");
            AbstractC4358fc.m47860a(this.f55201f, appLovinAd, map);
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void userRewardVerified(AppLovinAd appLovinAd, Map map) {
            C4468ib.this.m48780a("accepted");
            AbstractC4358fc.m47907c(this.f55201f, appLovinAd, map);
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public void validationRequestFailed(AppLovinAd appLovinAd, int i3) {
            C4468ib.this.m48780a("network_timeout");
            AbstractC4358fc.m47859a(this.f55201f, appLovinAd, i3);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackBegan(AppLovinAd appLovinAd) {
            AbstractC4358fc.m47861a(this.f55200d, appLovinAd);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackEnded(AppLovinAd appLovinAd, double d3, boolean z2) {
            AbstractC4358fc.m47862a(this.f55200d, appLovinAd, d3, z2);
            C4468ib.this.f55193i = z2;
        }
    }

    public C4468ib(String str, AppLovinSdk appLovinSdk) {
        this.f55186b = appLovinSdk.m54599a();
        this.f55187c = (AppLovinAdServiceImpl) appLovinSdk.getAdService();
        this.f55189e = str;
    }

    /* JADX INFO: renamed from: a */
    private AppLovinAdRewardListener m48767a() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    private String m48769a(AppLovinAd appLovinAd, AppLovinAd appLovinAd2) {
        if (appLovinAd == null) {
            C5030n.m52223h("IncentivizedAdController", "Unable to retrieve the loaded ad. This can occur when attempting to show an expired ad.: " + appLovinAd2);
            return "Unable to retrieve the loaded ad. This can occur when attempting to show an expired ad.";
        }
        if (appLovinAd2.getType() == AppLovinAdType.INCENTIVIZED || appLovinAd2.getType() == AppLovinAdType.AUTO_INCENTIVIZED) {
            return null;
        }
        C5030n.m52223h("IncentivizedAdController", "Attempting to display ad with invalid ad type: " + appLovinAd2.getType());
        return "Attempting to display ad with invalid ad type";
    }

    /* JADX INFO: renamed from: a */
    private void m48772a(AppLovinAdImpl appLovinAdImpl, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        c cVar = new c(this, appLovinAdImpl, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener, null);
        AppLovinAd appLovinAdM54203a = AbstractC5325yp.m54203a(appLovinAdImpl, this.f55186b);
        String strM48769a = m48769a(appLovinAdM54203a, appLovinAdImpl);
        if (StringUtils.isValidString(strM48769a)) {
            m48778a(appLovinAdImpl, strM48769a, cVar, cVar);
            return;
        }
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialogCreate = AppLovinInterstitialAd.create(this.f55186b.m52080q0(), context);
        for (String str : this.f55185a.keySet()) {
            appLovinInterstitialAdDialogCreate.setExtraInfo(str, this.f55185a.get(str));
        }
        appLovinInterstitialAdDialogCreate.setAdDisplayListener(cVar);
        appLovinInterstitialAdDialogCreate.setAdVideoPlaybackListener(cVar);
        appLovinInterstitialAdDialogCreate.setAdClickListener(cVar);
        appLovinInterstitialAdDialogCreate.showAndRender(appLovinAdM54203a);
        m48774a((AbstractC4963b) appLovinAdM54203a, cVar);
    }

    /* JADX INFO: renamed from: a */
    private void m48773a(AppLovinAdImpl appLovinAdImpl, ViewGroup viewGroup, Lifecycle lifecycle, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        c cVar = new c(this, appLovinAdImpl, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener, null);
        AppLovinAd appLovinAdM54203a = AbstractC5325yp.m54203a(appLovinAdImpl, this.f55186b);
        String strM48769a = m48769a(appLovinAdM54203a, appLovinAdImpl);
        if (StringUtils.isValidString(strM48769a)) {
            m48778a(appLovinAdImpl, strM48769a, cVar, cVar);
            return;
        }
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialogCreate = AppLovinInterstitialAd.create(this.f55186b.m52080q0(), context);
        for (String str : this.f55185a.keySet()) {
            appLovinInterstitialAdDialogCreate.setExtraInfo(str, this.f55185a.get(str));
        }
        appLovinInterstitialAdDialogCreate.setAdDisplayListener(cVar);
        appLovinInterstitialAdDialogCreate.setAdVideoPlaybackListener(cVar);
        appLovinInterstitialAdDialogCreate.setAdClickListener(cVar);
        appLovinInterstitialAdDialogCreate.showAndRender(appLovinAdM54203a, viewGroup, lifecycle);
        m48774a((AbstractC4963b) appLovinAdM54203a, cVar);
    }

    /* JADX INFO: renamed from: a */
    private void m48774a(AbstractC4963b abstractC4963b, AppLovinAdRewardListener appLovinAdRewardListener) {
        this.f55186b.m52066i0().m52699a((AbstractRunnableC5321yl) new C4553kn(abstractC4963b, appLovinAdRewardListener, this.f55186b), C5137tm.b.OTHER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m48775a(AppLovinAd appLovinAd) {
        AppLovinAd appLovinAd2 = this.f55188d;
        if (appLovinAd2 == null) {
            return;
        }
        if (!(appLovinAd2 instanceof C4965c)) {
            if (appLovinAd == appLovinAd2) {
                this.f55188d = null;
            }
        } else {
            C4965c c4965c = (C4965c) appLovinAd2;
            if (c4965c.m51808f() == null || appLovinAd == c4965c.m51808f()) {
                this.f55188d = null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48776a(AppLovinAd appLovinAd, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAdImpl appLovinAdImpl = appLovinAd != null ? (AppLovinAdImpl) appLovinAd : (AppLovinAdImpl) this.f55188d;
        if (appLovinAdImpl != null) {
            m48772a(appLovinAdImpl, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
        } else {
            C5030n.m52223h("IncentivizedAdController", "Skipping incentivized video playback: user attempted to play an incentivized video before one was preloaded.");
            m48785e();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48777a(AppLovinAd appLovinAd, ViewGroup viewGroup, Lifecycle lifecycle, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAdImpl appLovinAdImpl = appLovinAd != null ? (AppLovinAdImpl) appLovinAd : (AppLovinAdImpl) this.f55188d;
        if (appLovinAdImpl != null) {
            m48773a(appLovinAdImpl, viewGroup, lifecycle, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
        } else {
            C5030n.m52223h("IncentivizedAdController", "Skipping incentivized video playback: user attempted to play an incentivized video before one was preloaded.");
            m48785e();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48778a(AppLovinAd appLovinAd, String str, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, InterfaceC4827pb interfaceC4827pb) {
        this.f55186b.m51996C().m46810c(C4207ba.f53312o);
        AbstractC4358fc.m47862a(appLovinAdVideoPlaybackListener, appLovinAd, 0.0d, false);
        AbstractC4358fc.m47858a(interfaceC4827pb, str);
    }

    /* JADX INFO: renamed from: a */
    private void m48779a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.f55187c.loadNextIncentivizedAd(this.f55189e, appLovinAdLoadListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m48780a(String str) {
        synchronized (this.f55191g) {
            this.f55192h = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public String m48783b() {
        String str;
        synchronized (this.f55191g) {
            str = this.f55192h;
        }
        return str;
    }

    /* JADX INFO: renamed from: e */
    private void m48785e() {
        AppLovinAdLoadListener appLovinAdLoadListener;
        SoftReference softReference = this.f55190f;
        if (softReference == null || (appLovinAdLoadListener = (AppLovinAdLoadListener) softReference.get()) == null) {
            return;
        }
        appLovinAdLoadListener.failedToReceiveAd(AppLovinErrorCodes.INCENTIVIZED_NO_AD_PRELOADED);
    }

    /* JADX INFO: renamed from: a */
    public void m48786a(AppLovinAd appLovinAd, Context context, String str, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        if (appLovinAdRewardListener == null) {
            appLovinAdRewardListener = m48767a();
        }
        m48776a(appLovinAd, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
    }

    /* JADX INFO: renamed from: a */
    public void m48787a(String str, Object obj) {
        this.f55185a.put(str, obj);
    }

    /* JADX INFO: renamed from: b */
    public void m48788b(AppLovinAd appLovinAd, ViewGroup viewGroup, Lifecycle lifecycle, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        m48777a(appLovinAd, viewGroup, lifecycle, context, appLovinAdRewardListener == null ? m48767a() : appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
    }

    /* JADX INFO: renamed from: b */
    public void m48789b(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.f55186b.m52003I();
        if (C5030n.m52216a()) {
            this.f55186b.m52003I().m52227a("IncentivizedAdController", "User requested preload of incentivized ad...");
        }
        this.f55190f = new SoftReference(appLovinAdLoadListener);
        if (!m48791d()) {
            m48779a(new b(appLovinAdLoadListener));
            return;
        }
        C5030n.m52223h("IncentivizedAdController", "Attempted to call preloadAndNotify: while an ad was already loaded or currently being played. Do not call preloadAndNotify: again until the last ad has been closed (adHidden).");
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(this.f55188d);
        }
    }

    /* JADX INFO: renamed from: c */
    public String m48790c() {
        return this.f55189e;
    }

    /* JADX INFO: renamed from: d */
    public boolean m48791d() {
        return this.f55188d != null;
    }
}
