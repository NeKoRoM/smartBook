package com.json.mediationsdk;

import com.json.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.sdk.RewardedVideoSmashListener;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.z */
/* JADX INFO: loaded from: classes5.dex */
public class C13798z extends AbstractC13743a<RewardedVideoAdListener> implements RewardedVideoSmashListener {
    public C13798z(AbstractAdapter abstractAdapter, NetworkSettings networkSettings) {
        super(abstractAdapter, networkSettings, IronSource.AD_UNIT.REWARDED_VIDEO, null);
    }

    /* JADX INFO: renamed from: a */
    private boolean m96930a(IronSourceError ironSourceError) {
        return ironSourceError.getErrorCode() == 1057;
    }

    @Override // com.json.mediationsdk.AbstractC13743a
    /* JADX INFO: renamed from: a */
    protected void mo96182a(JSONObject jSONObject, JSONObject jSONObject2, AdData adData) {
        Integer num = adData.getInt("instanceType");
        if (num == null || num.intValue() != 1) {
            this.f101383a.loadRewardedVideoForBidding(jSONObject, jSONObject2, adData.getServerData(), this);
        } else {
            this.f101383a.loadRewardedVideo(jSONObject, jSONObject2, this);
        }
    }

    @Override // com.json.mediationsdk.AbstractC13743a
    /* JADX INFO: renamed from: b */
    protected IronSource.AD_UNIT mo96183b() {
        return IronSource.AD_UNIT.REWARDED_VIDEO;
    }

    /* JADX INFO: renamed from: b */
    protected boolean m96931b(IronSourceError ironSourceError) {
        return ironSourceError.getErrorCode() == 1058;
    }

    @Override // com.json.mediationsdk.AbstractC13743a
    /* JADX INFO: renamed from: b */
    protected boolean mo96184b(JSONObject jSONObject) {
        return this.f101383a.isRewardedVideoAvailable(jSONObject);
    }

    @Override // com.json.mediationsdk.AbstractC13743a
    /* JADX INFO: renamed from: e */
    protected void mo96187e(JSONObject jSONObject) {
        this.f101383a.showRewardedVideo(jSONObject, this);
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClicked() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((RewardedVideoAdListener) this.f101384b.get()).onAdClicked();
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClosed() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((RewardedVideoAdListener) this.f101384b.get()).onAdClosed();
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdEnded() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((RewardedVideoAdListener) this.f101384b.get()).onAdEnded();
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdOpened() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((RewardedVideoAdListener) this.f101384b.get()).onAdOpened();
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdRewarded() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((RewardedVideoAdListener) this.f101384b.get()).onAdRewarded();
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose(m96180a("error = " + ironSourceError));
        if (this.f101384b.get() != null) {
            ((RewardedVideoAdListener) this.f101384b.get()).onAdShowFailed(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdStarted() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((RewardedVideoAdListener) this.f101384b.get()).onAdStarted();
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdVisible() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((RewardedVideoAdListener) this.f101384b.get()).onAdVisible();
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAvailabilityChanged(boolean z2) {
        IronLog.INTERNAL.verbose(m96180a("available = " + z2));
        if (this.f101384b.get() != null) {
            if (z2) {
                ((RewardedVideoAdListener) this.f101384b.get()).onAdLoadSuccess();
            } else {
                ((RewardedVideoAdListener) this.f101384b.get()).onAdLoadFailed(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, "");
            }
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitFailed(IronSourceError ironSourceError) {
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitSuccess() {
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadFailed(IronSourceError ironSourceError) {
        AdapterErrorType adapterErrorType;
        IronLog.ADAPTER_CALLBACK.verbose(m96180a("error = " + ironSourceError));
        if (this.f101384b.get() != null) {
            if (m96931b(ironSourceError)) {
                adapterErrorType = AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL;
            } else {
                adapterErrorType = m96930a(ironSourceError) ? AdapterErrorType.ADAPTER_ERROR_TYPE_AD_EXPIRED : AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL;
            }
            ((RewardedVideoAdListener) this.f101384b.get()).onAdLoadFailed(adapterErrorType, ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
        }
    }

    @Override // com.json.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadSuccess() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((RewardedVideoAdListener) this.f101384b.get()).onAdLoadSuccess();
        }
    }
}
