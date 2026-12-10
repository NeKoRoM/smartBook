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
import com.p346my.target.nativeads.NativeAd;
import com.p346my.target.nativeads.banners.NativePromoBanner;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class MyTargetNativeAdAdapter implements MediationNativeAdAdapter, AdChoicesClickHandler {

    /* JADX INFO: renamed from: ad */
    @Nullable
    private NativeAd f128555ad;

    @Nullable
    private C18074v6 section;

    /* JADX INFO: loaded from: classes7.dex */
    public class AdListener implements NativeAd.NativeAdListener, NativeAd.NativeAdChoicesListener, NativeAd.NativeAdChoicesOptionListener {

        @NonNull
        private final MediationNativeAdAdapter.MediationNativeAdListener mediationListener;

        public AdListener(MediationNativeAdAdapter.MediationNativeAdListener mediationNativeAdListener) {
            this.mediationListener = mediationNativeAdListener;
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdChoicesOptionListener
        public void closeIfAutomaticallyDisabled(@NonNull NativeAd nativeAd) {
            AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: the ad [" + nativeAd + "] should close manually");
            this.mediationListener.closeIfAutomaticallyDisabled(MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdChoicesListener
        public void onAdChoicesIconLoad(@Nullable ImageData imageData, boolean z2, @NonNull NativeAd nativeAd) {
            AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: AdChoices icon downloading successfully");
            this.mediationListener.onAdChoicesIconLoad(imageData, z2, MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdListener
        public void onClick(@NonNull NativeAd nativeAd) {
            AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: Ad clicked");
            this.mediationListener.onClick(MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdChoicesOptionListener
        public void onCloseAutomatically(@NonNull NativeAd nativeAd) {
            AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: the ad [" + nativeAd + "] should close automatically");
            this.mediationListener.onCloseAutomatically(MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdListener
        public void onLoad(@NonNull NativePromoBanner nativePromoBanner, @NonNull NativeAd nativeAd) {
            AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: Ad loaded");
            this.mediationListener.onLoad(nativePromoBanner, MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdListener
        public void onNoAd(@NonNull IAdLoadingError iAdLoadingError, @NonNull NativeAd nativeAd) {
            AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: No ad (" + iAdLoadingError.getMessage() + ")");
            this.mediationListener.onNoAd(iAdLoadingError, MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdListener
        public void onShow(@NonNull NativeAd nativeAd) {
            AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: Ad shown");
            this.mediationListener.onShow(MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdListener
        public void onVideoComplete(@NonNull NativeAd nativeAd) {
            AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: Video completed");
            this.mediationListener.onVideoComplete(MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdListener
        public void onVideoPause(@NonNull NativeAd nativeAd) {
            AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: Video paused");
            this.mediationListener.onVideoPause(MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdListener
        public void onVideoPlay(@NonNull NativeAd nativeAd) {
            AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: Video playing");
            this.mediationListener.onVideoPlay(MyTargetNativeAdAdapter.this);
        }

        @Override // com.my.target.nativeads.NativeAd.NativeAdChoicesOptionListener
        public boolean shouldCloseAutomatically() {
            AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: call 'shouldCloseAutomatically' for the ad");
            return this.mediationListener.shouldCloseAutomatically();
        }
    }

    @Override // com.p346my.target.mediation.MediationAdapter
    public void destroy() {
        NativeAd nativeAd = this.f128555ad;
        if (nativeAd == null) {
            return;
        }
        nativeAd.unregisterView();
        this.f128555ad.setListener(null);
        this.f128555ad = null;
    }

    @Override // com.p346my.target.mediation.MediationNativeAdAdapter
    @Nullable
    public View getMediaView(@NonNull Context context) {
        return null;
    }

    @Override // com.p346my.target.mediation.AdChoicesClickHandler
    public void handleAdChoicesClick(@NonNull Context context) {
        NativeAd nativeAd = this.f128555ad;
        if (nativeAd == null) {
            return;
        }
        nativeAd.handleAdChoicesClick(context);
    }

    @Override // com.p346my.target.mediation.MediationNativeAdAdapter
    public void load(@NonNull MediationNativeAdConfig mediationNativeAdConfig, @NonNull MediationNativeAdAdapter.MediationNativeAdListener mediationNativeAdListener, @NonNull Context context) {
        String placementId = mediationNativeAdConfig.getPlacementId();
        try {
            int i3 = Integer.parseInt(placementId);
            NativeAd nativeAd = new NativeAd(i3, mediationNativeAdConfig.getMenuFactory(), context);
            this.f128555ad = nativeAd;
            nativeAd.setMediationEnabled(false);
            this.f128555ad.setCachePolicy(mediationNativeAdConfig.getCachePolicy());
            AdListener adListener = new AdListener(mediationNativeAdListener);
            this.f128555ad.setListener(adListener);
            this.f128555ad.setAdChoicesListener(adListener);
            this.f128555ad.setAdChoicesOptionListener(adListener);
            CustomParams customParams = this.f128555ad.getCustomParams();
            customParams.setAge(mediationNativeAdConfig.getAge());
            customParams.setGender(mediationNativeAdConfig.getGender());
            for (Map.Entry<String, String> entry : mediationNativeAdConfig.getServerParams().entrySet()) {
                customParams.setCustomParam(entry.getKey(), entry.getValue());
            }
            String payload = mediationNativeAdConfig.getPayload();
            if (this.section != null) {
                AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: Got banner from mediation response");
                this.f128555ad.handleSection(this.section);
                return;
            }
            if (TextUtils.isEmpty(payload)) {
                AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: Load id " + i3);
                this.f128555ad.load();
                return;
            }
            AbstractC17864ja.m117087a("MyTargetNativeAdAdapter: Load id " + i3 + " from BID " + payload);
            this.f128555ad.loadFromBid(payload);
        } catch (Throwable unused) {
            AbstractC17864ja.m117088b("MyTargetNativeAdAdapter error: " + ("failed to request ad, unable to convert slotId " + placementId + " to int"));
            mediationNativeAdListener.onNoAd(C17904m.f128504o, this);
        }
    }

    @Override // com.p346my.target.mediation.MediationNativeAdAdapter
    public void registerView(@NonNull View view, @Nullable List<View> list, int i3) {
        NativeAd nativeAd = this.f128555ad;
        if (nativeAd == null) {
            return;
        }
        nativeAd.setAdChoicesPlacement(i3);
        this.f128555ad.registerView(view, list);
    }

    public void setSection(@Nullable C18074v6 c18074v6) {
        this.section = c18074v6;
    }

    @Override // com.p346my.target.mediation.MediationNativeAdAdapter
    public void unregisterView() {
        NativeAd nativeAd = this.f128555ad;
        if (nativeAd == null) {
            return;
        }
        nativeAd.unregisterView();
    }
}
