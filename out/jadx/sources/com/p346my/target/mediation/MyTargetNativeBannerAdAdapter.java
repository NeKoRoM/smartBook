package com.p346my.target.mediation;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.C17904m;
import com.p346my.target.C18074v6;
import com.p346my.target.common.CustomParams;
import com.p346my.target.common.models.IAdLoadingError;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.nativeads.NativeBannerAd;
import com.p346my.target.nativeads.banners.NativeBanner;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class MyTargetNativeBannerAdAdapter implements MediationNativeBannerAdAdapter, AdChoicesClickHandler {

    /* JADX INFO: renamed from: ad */
    @Nullable
    private NativeBannerAd f128556ad;

    @Nullable
    private C18074v6 section;

    /* JADX INFO: loaded from: classes12.dex */
    public class AdListener implements NativeBannerAd.NativeBannerAdListener, NativeBannerAd.NativeBannerAdChoicesOptionListener, NativeBannerAd.NativeBannerAdChoicesListener {

        @NonNull
        private final MediationNativeBannerAdAdapter.MediationNativeBannerAdListener mediationListener;

        public AdListener(MediationNativeBannerAdAdapter.MediationNativeBannerAdListener mediationNativeBannerAdListener) {
            this.mediationListener = mediationNativeBannerAdListener;
        }

        @Override // com.my.target.nativeads.NativeBannerAd.NativeBannerAdChoicesOptionListener
        public void closeIfAutomaticallyDisabled(@NonNull NativeBannerAd nativeBannerAd) {
            AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: the ad [" + nativeBannerAd + "] should close manually");
            this.mediationListener.closeIfAutomaticallyDisabled(MyTargetNativeBannerAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeBannerAd.NativeBannerAdChoicesListener
        public void onAdChoicesIconLoad(@Nullable ImageData imageData, boolean z2, @NonNull NativeBannerAd nativeBannerAd) {
            AbstractC17864ja.m117087a("MyTargetNativeBannerAdAdapter$AdListener: AdChoices icon downloading successfully");
            this.mediationListener.onAdChoicesIconLoad(imageData, z2, MyTargetNativeBannerAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeBannerAd.NativeBannerAdListener
        public void onClick(@NonNull NativeBannerAd nativeBannerAd) {
            AbstractC17864ja.m117087a("MyTargetNativeBannerAdAdapter$AdListener: Ad clicked");
            this.mediationListener.onClick(MyTargetNativeBannerAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeBannerAd.NativeBannerAdChoicesOptionListener
        public void onCloseAutomatically(@NonNull NativeBannerAd nativeBannerAd) {
            AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: the ad [" + nativeBannerAd + "] should close automatically");
            this.mediationListener.onCloseAutomatically(MyTargetNativeBannerAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeBannerAd.NativeBannerAdListener
        public void onLoad(@NonNull NativeBanner nativeBanner, @NonNull NativeBannerAd nativeBannerAd) {
            AbstractC17864ja.m117087a("MyTargetNativeBannerAdAdapter$AdListener: Ad loaded");
            this.mediationListener.onLoad(nativeBanner, MyTargetNativeBannerAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeBannerAd.NativeBannerAdListener
        public void onNoAd(@NonNull IAdLoadingError iAdLoadingError, @NonNull NativeBannerAd nativeBannerAd) {
            AbstractC17864ja.m117087a("MyTargetNativeBannerAdAdapter$AdListener: No ad (" + iAdLoadingError.getMessage() + ")");
            this.mediationListener.onNoAd(iAdLoadingError, MyTargetNativeBannerAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeBannerAd.NativeBannerAdListener
        public void onShow(@NonNull NativeBannerAd nativeBannerAd) {
            AbstractC17864ja.m117087a("MyTargetNativeBannerAdAdapter$AdListener: Ad shown");
            this.mediationListener.onShow(MyTargetNativeBannerAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeBannerAd.NativeBannerAdChoicesOptionListener
        public boolean shouldCloseAutomatically() {
            AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: call 'shouldCloseAutomatically' for the ad");
            return this.mediationListener.shouldCloseAutomatically();
        }
    }

    @Override // com.p346my.target.mediation.MediationAdapter
    public void destroy() {
        NativeBannerAd nativeBannerAd = this.f128556ad;
        if (nativeBannerAd == null) {
            return;
        }
        nativeBannerAd.unregisterView();
        this.f128556ad.setListener(null);
        this.f128556ad = null;
    }

    @Override // com.p346my.target.mediation.MediationNativeBannerAdAdapter
    @Nullable
    public View getIconView(@NonNull Context context) {
        return null;
    }

    @Override // com.p346my.target.mediation.AdChoicesClickHandler
    public void handleAdChoicesClick(@NonNull Context context) {
        NativeBannerAd nativeBannerAd = this.f128556ad;
        if (nativeBannerAd == null) {
            return;
        }
        nativeBannerAd.handleAdChoicesClick(context);
    }

    @Override // com.p346my.target.mediation.MediationNativeBannerAdAdapter
    public void load(@NonNull MediationNativeBannerAdConfig mediationNativeBannerAdConfig, @NonNull MediationNativeBannerAdAdapter.MediationNativeBannerAdListener mediationNativeBannerAdListener, @NonNull Context context) {
        String placementId = mediationNativeBannerAdConfig.getPlacementId();
        try {
            int i3 = Integer.parseInt(placementId);
            NativeBannerAd nativeBannerAd = new NativeBannerAd(i3, mediationNativeBannerAdConfig.getMenuFactory(), context);
            this.f128556ad = nativeBannerAd;
            nativeBannerAd.setMediationEnabled(false);
            this.f128556ad.setCachePolicy(mediationNativeBannerAdConfig.getCachePolicy());
            AdListener adListener = new AdListener(mediationNativeBannerAdListener);
            this.f128556ad.setListener(adListener);
            this.f128556ad.setAdChoicesListener(adListener);
            this.f128556ad.setAdChoicesOptionListener(adListener);
            CustomParams customParams = this.f128556ad.getCustomParams();
            customParams.setAge(mediationNativeBannerAdConfig.getAge());
            customParams.setGender(mediationNativeBannerAdConfig.getGender());
            for (Map.Entry<String, String> entry : mediationNativeBannerAdConfig.getServerParams().entrySet()) {
                customParams.setCustomParam(entry.getKey(), entry.getValue());
            }
            String payload = mediationNativeBannerAdConfig.getPayload();
            if (this.section != null) {
                AbstractC17864ja.m117087a("MyTargetNativeBannerAdAdapter: Got banner from mediation response");
                this.f128556ad.handleSection(this.section);
                return;
            }
            if (TextUtils.isEmpty(payload)) {
                AbstractC17864ja.m117087a("MyTargetNativeBannerAdAdapter: Load id " + i3);
                this.f128556ad.load();
                return;
            }
            AbstractC17864ja.m117087a("MyTargetNativeBannerAdAdapter: Load id " + i3 + " from BID " + payload);
            this.f128556ad.loadFromBid(payload);
        } catch (Throwable unused) {
            AbstractC17864ja.m117088b("MyTargetNativeBannerAdAdapter: Error - " + ("failed to request ad, unable to convert slotId " + placementId + " to int"));
            mediationNativeBannerAdListener.onNoAd(C17904m.f128504o, this);
        }
    }

    @Override // com.p346my.target.mediation.MediationNativeBannerAdAdapter
    public void registerView(@NonNull View view, @Nullable List<View> list, int i3) {
        NativeBannerAd nativeBannerAd = this.f128556ad;
        if (nativeBannerAd == null) {
            return;
        }
        nativeBannerAd.setAdChoicesPlacement(i3);
        this.f128556ad.registerView(view, list);
    }

    public void setSection(@Nullable C18074v6 c18074v6) {
        this.section = c18074v6;
    }

    @Override // com.p346my.target.mediation.MediationNativeBannerAdAdapter
    public void unregisterView() {
        NativeBannerAd nativeBannerAd = this.f128556ad;
        if (nativeBannerAd == null) {
            return;
        }
        nativeBannerAd.unregisterView();
    }
}
