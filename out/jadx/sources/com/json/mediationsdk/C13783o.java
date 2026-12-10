package com.json.mediationsdk;

import com.json.mediationsdk.adunit.adapter.listener.InterstitialAdListener;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.sdk.InterstitialSmashListener;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.o */
/* JADX INFO: loaded from: classes6.dex */
public class C13783o extends AbstractC13743a<InterstitialAdListener> implements InterstitialSmashListener {
    public C13783o(AbstractAdapter abstractAdapter, NetworkSettings networkSettings) {
        super(abstractAdapter, networkSettings, IronSource.AD_UNIT.INTERSTITIAL, null);
    }

    @Override // com.json.mediationsdk.AbstractC13743a
    /* JADX INFO: renamed from: a */
    protected void mo96182a(JSONObject jSONObject, JSONObject jSONObject2, @NotNull AdData adData) {
        Integer num = adData.getInt("instanceType");
        if (num == null || num.intValue() != 1) {
            this.f101383a.loadInterstitialForBidding(jSONObject, jSONObject2, adData.getServerData(), this);
        } else {
            this.f101383a.loadInterstitial(jSONObject, jSONObject2, this);
        }
    }

    /* JADX INFO: renamed from: a */
    protected boolean m96515a(IronSourceError ironSourceError) {
        return ironSourceError.getErrorCode() == 1158;
    }

    @Override // com.json.mediationsdk.AbstractC13743a
    /* JADX INFO: renamed from: b */
    protected IronSource.AD_UNIT mo96183b() {
        return IronSource.AD_UNIT.INTERSTITIAL;
    }

    @Override // com.json.mediationsdk.AbstractC13743a
    /* JADX INFO: renamed from: b */
    protected boolean mo96184b(JSONObject jSONObject) {
        return this.f101383a.isInterstitialReady(jSONObject);
    }

    @Override // com.json.mediationsdk.AbstractC13743a
    /* JADX INFO: renamed from: e */
    protected void mo96187e(JSONObject jSONObject) {
        this.f101383a.showInterstitial(jSONObject, this);
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdClicked() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((InterstitialAdListener) this.f101384b.get()).onAdClicked();
        }
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdClosed() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((InterstitialAdListener) this.f101384b.get()).onAdClosed();
        }
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdLoadFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose(m96180a("error = " + ironSourceError));
        if (this.f101384b.get() != null) {
            ((InterstitialAdListener) this.f101384b.get()).onAdLoadFailed(m96515a(ironSourceError) ? AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL : AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
        }
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdOpened() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((InterstitialAdListener) this.f101384b.get()).onAdOpened();
        }
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdReady() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((InterstitialAdListener) this.f101384b.get()).onAdLoadSuccess();
        }
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdShowFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose(m96180a("error = " + ironSourceError));
        if (this.f101384b.get() != null) {
            ((InterstitialAdListener) this.f101384b.get()).onAdShowFailed(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
        }
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdShowSucceeded() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((InterstitialAdListener) this.f101384b.get()).onAdShowSuccess();
        }
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdVisible() {
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialInitFailed(IronSourceError ironSourceError) {
    }

    @Override // com.json.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialInitSuccess() {
    }
}
