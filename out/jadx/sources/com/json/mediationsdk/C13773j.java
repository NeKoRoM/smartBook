package com.json.mediationsdk;

import android.view.View;
import android.widget.FrameLayout;
import com.json.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.sdk.BannerSmashListener;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.j */
/* JADX INFO: loaded from: classes6.dex */
public class C13773j extends AbstractC13743a<BannerAdListener> implements BannerSmashListener {
    public C13773j(AbstractAdapter abstractAdapter, NetworkSettings networkSettings) {
        super(abstractAdapter, networkSettings, IronSource.AD_UNIT.BANNER, null);
    }

    @Override // com.json.mediationsdk.AbstractC13743a
    /* JADX INFO: renamed from: a */
    protected void mo96181a(JSONObject jSONObject) {
        this.f101383a.destroyBanner(jSONObject);
    }

    @Override // com.json.mediationsdk.AbstractC13743a
    /* JADX INFO: renamed from: a */
    protected void mo96182a(JSONObject jSONObject, JSONObject jSONObject2, AdData adData) {
        Integer num = adData.getInt("instanceType");
        IronSourceBannerLayout ironSourceBannerLayout = (IronSourceBannerLayout) adData.getAdUnitData().get("bannerLayout");
        if (num == null || num.intValue() != 1) {
            this.f101383a.loadBannerForBidding(jSONObject, jSONObject2, adData.getServerData(), ironSourceBannerLayout, this);
        } else {
            this.f101383a.loadBanner(jSONObject, jSONObject2, ironSourceBannerLayout, this);
        }
    }

    /* JADX INFO: renamed from: a */
    protected boolean m96450a(IronSourceError ironSourceError) {
        return ironSourceError.getErrorCode() == 606;
    }

    @Override // com.json.mediationsdk.AbstractC13743a
    /* JADX INFO: renamed from: b */
    protected IronSource.AD_UNIT mo96183b() {
        return IronSource.AD_UNIT.BANNER;
    }

    @Override // com.json.mediationsdk.AbstractC13743a
    /* JADX INFO: renamed from: c */
    public void mo96185c(@NotNull JSONObject jSONObject) {
        this.f101383a.onBannerViewBound(jSONObject);
    }

    @Override // com.json.mediationsdk.AbstractC13743a
    /* JADX INFO: renamed from: d */
    public void mo96186d(@NotNull JSONObject jSONObject) {
        this.f101383a.onBannerViewWillBind(jSONObject);
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdClicked() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((BannerAdListener) this.f101384b.get()).onAdClicked();
        }
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLeftApplication() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((BannerAdListener) this.f101384b.get()).onAdLeftApplication();
        }
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose(m96180a("error = " + ironSourceError));
        if (this.f101384b.get() != null) {
            ((BannerAdListener) this.f101384b.get()).onAdLoadFailed(m96450a(ironSourceError) ? AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL : AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
        }
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams) {
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenDismissed() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((BannerAdListener) this.f101384b.get()).onAdScreenDismissed();
        }
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenPresented() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((BannerAdListener) this.f101384b.get()).onAdScreenPresented();
        }
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdShown() {
        IronLog.ADAPTER_CALLBACK.verbose(m96179a());
        if (this.f101384b.get() != null) {
            ((BannerAdListener) this.f101384b.get()).onAdOpened();
        }
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitFailed(IronSourceError ironSourceError) {
    }

    @Override // com.json.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitSuccess() {
    }
}
