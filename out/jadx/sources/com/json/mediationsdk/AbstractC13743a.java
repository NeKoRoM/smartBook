package com.json.mediationsdk;

import android.app.Activity;
import android.text.TextUtils;
import com.json.C13555hj;
import com.json.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBindAdViewInterface;
import com.json.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.model.NetworkSettings;
import java.lang.ref.WeakReference;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC13743a<Listener extends AdapterAdListener> extends BaseAdAdapter<C13792u, Listener> implements AdapterAdFullScreenInterface<Listener>, AdapterBannerInterface<Listener>, AdapterNativeAdInterface<Listener>, AdapterBindAdViewInterface {

    /* JADX INFO: renamed from: a */
    protected AbstractAdapter f101383a;

    /* JADX INFO: renamed from: b */
    protected WeakReference<Listener> f101384b;

    public AbstractC13743a(AbstractAdapter abstractAdapter, NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        super(ad_unit, networkSettings, uuid);
        this.f101384b = new WeakReference<>(null);
        this.f101383a = abstractAdapter;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC13743a<?> m96176a(AbstractAdapter abstractAdapter, NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit, UUID uuid) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return new C13798z(abstractAdapter, networkSettings);
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            return new C13783o(abstractAdapter, networkSettings);
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            return new C13773j(abstractAdapter, networkSettings);
        }
        if (ad_unit == IronSource.AD_UNIT.NATIVE_AD) {
            return new C13789t(abstractAdapter, networkSettings, uuid);
        }
        IronLog.INTERNAL.error("ad unit not supported - " + ad_unit);
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m96177a(@NotNull AdData adData, @NotNull Listener listener) {
        this.f101384b = new WeakReference<>(listener);
        mo96182a(C13555hj.m95198a(adData.getConfiguration()), C13555hj.m95198a(adData.getAdUnitData()), adData);
    }

    /* JADX INFO: renamed from: b */
    private void m96178b(String str) {
        IronLog.INTERNAL.error(m96180a("Method '" + str + "' is not supported for " + getClass().getName()));
    }

    /* JADX INFO: renamed from: a */
    protected String m96179a() {
        return m96180a((String) null);
    }

    /* JADX INFO: renamed from: a */
    protected String m96180a(String str) {
        String string = mo96183b().toString();
        if (TextUtils.isEmpty(str)) {
            return string;
        }
        return string + " - " + str;
    }

    /* JADX INFO: renamed from: a */
    protected void mo96181a(JSONObject jSONObject) {
        m96178b("destroyAd");
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo96182a(JSONObject jSONObject, JSONObject jSONObject2, AdData adData);

    /* JADX INFO: renamed from: b */
    protected abstract IronSource.AD_UNIT mo96183b();

    /* JADX INFO: renamed from: b */
    protected boolean mo96184b(JSONObject jSONObject) {
        m96178b("isAdAvailable");
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void mo96185c(JSONObject jSONObject) {
        m96178b("onAdViewWillBind");
    }

    /* JADX INFO: renamed from: d */
    public void mo96186d(JSONObject jSONObject) {
        m96178b("onAdViewWillBind");
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.AdapterBannerInterface, com.json.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface
    public void destroyAd(@NotNull AdData adData) {
        mo96181a(C13555hj.m95198a(adData.getConfiguration()));
    }

    /* JADX INFO: renamed from: e */
    protected void mo96187e(JSONObject jSONObject) {
        m96178b("showAd");
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface
    public boolean isAdAvailable(@NotNull AdData adData) {
        return mo96184b(C13555hj.m95198a(adData.getConfiguration()));
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.AdapterBannerInterface
    public void loadAd(@NotNull AdData adData, @NotNull Activity activity, @NotNull ISBannerSize iSBannerSize, @NotNull Listener listener) {
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface, com.json.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface
    public void loadAd(@NotNull AdData adData, @NotNull Activity activity, @NotNull Listener listener) {
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.AdapterBindAdViewInterface
    public void onAdViewBound(@NotNull AdData adData) {
        mo96185c(C13555hj.m95198a(adData.getConfiguration()));
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.AdapterBindAdViewInterface
    public void onAdViewWillBind(@NotNull AdData adData) {
        mo96186d(C13555hj.m95198a(adData.getConfiguration()));
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter
    public void releaseMemory() {
        IronLog.INTERNAL.verbose(m96179a());
        AbstractAdapter abstractAdapter = this.f101383a;
        if (abstractAdapter != null) {
            abstractAdapter.releaseMemory(mo96183b(), new JSONObject());
            this.f101383a = null;
        }
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface
    public void showAd(@NotNull AdData adData, @NotNull Listener listener) {
    }
}
