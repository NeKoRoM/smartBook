package com.p346my.target.mediation;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.C17807g4;
import com.p346my.target.C17904m;
import com.p346my.target.ads.InterstitialAd;
import com.p346my.target.common.CustomParams;
import com.p346my.target.common.models.IAdLoadingError;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class MyTargetInterstitialAdAdapter implements MediationInterstitialAdAdapter {

    /* JADX INFO: renamed from: ad */
    @Nullable
    private InterstitialAd f128554ad;

    @Nullable
    private C17807g4 section;

    /* JADX INFO: loaded from: classes4.dex */
    public class AdListener implements InterstitialAd.InterstitialAdListener {

        @NonNull
        private final MediationInterstitialAdAdapter.MediationInterstitialAdListener mediationListener;

        public AdListener(MediationInterstitialAdAdapter.MediationInterstitialAdListener mediationInterstitialAdListener) {
            this.mediationListener = mediationInterstitialAdListener;
        }

        @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
        public void onClick(@NonNull InterstitialAd interstitialAd) {
            AbstractC17864ja.m117087a("MyTargetInterstitialAdAdapter: Ad clicked");
            this.mediationListener.onClick(MyTargetInterstitialAdAdapter.this);
        }

        @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
        public void onDismiss(@NonNull InterstitialAd interstitialAd) {
            AbstractC17864ja.m117087a("MyTargetInterstitialAdAdapter: Ad dismissed");
            this.mediationListener.onDismiss(MyTargetInterstitialAdAdapter.this);
        }

        @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
        public void onDisplay(@NonNull InterstitialAd interstitialAd) {
            AbstractC17864ja.m117087a("MyTargetInterstitialAdAdapter: Ad displayed");
            this.mediationListener.onDisplay(MyTargetInterstitialAdAdapter.this);
        }

        @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
        public void onLoad(@NonNull InterstitialAd interstitialAd) {
            AbstractC17864ja.m117087a("MyTargetInterstitialAdAdapter: Ad loaded");
            this.mediationListener.onLoad(MyTargetInterstitialAdAdapter.this);
        }

        @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
        public void onNoAd(@NonNull IAdLoadingError iAdLoadingError, @NonNull InterstitialAd interstitialAd) {
            AbstractC17864ja.m117087a("MyTargetInterstitialAdAdapter: No ad (" + iAdLoadingError.getMessage() + ")");
            this.mediationListener.onNoAd(iAdLoadingError, MyTargetInterstitialAdAdapter.this);
        }

        @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
        public void onVideoCompleted(@NonNull InterstitialAd interstitialAd) {
            AbstractC17864ja.m117087a("MyTargetInterstitialAdAdapter: Video completed");
            this.mediationListener.onVideoCompleted(MyTargetInterstitialAdAdapter.this);
        }
    }

    @Override // com.p346my.target.mediation.MediationAdapter
    public void destroy() {
        InterstitialAd interstitialAd = this.f128554ad;
        if (interstitialAd == null) {
            return;
        }
        interstitialAd.setListener(null);
        this.f128554ad.destroy();
        this.f128554ad = null;
    }

    @Override // com.p346my.target.mediation.MediationInterstitialAdAdapter
    public void dismiss() {
        InterstitialAd interstitialAd = this.f128554ad;
        if (interstitialAd == null) {
            return;
        }
        interstitialAd.dismiss();
    }

    @Override // com.p346my.target.mediation.MediationInterstitialAdAdapter
    public void load(@NonNull MediationAdConfig mediationAdConfig, @NonNull MediationInterstitialAdAdapter.MediationInterstitialAdListener mediationInterstitialAdListener, @NonNull Context context) {
        String placementId = mediationAdConfig.getPlacementId();
        try {
            int i3 = Integer.parseInt(placementId);
            InterstitialAd interstitialAd = new InterstitialAd(i3, context);
            this.f128554ad = interstitialAd;
            interstitialAd.setMediationEnabled(false);
            this.f128554ad.setListener(new AdListener(mediationInterstitialAdListener));
            CustomParams customParams = this.f128554ad.getCustomParams();
            customParams.setAge(mediationAdConfig.getAge());
            customParams.setGender(mediationAdConfig.getGender());
            for (Map.Entry<String, String> entry : mediationAdConfig.getServerParams().entrySet()) {
                customParams.setCustomParam(entry.getKey(), entry.getValue());
            }
            String payload = mediationAdConfig.getPayload();
            if (this.section != null) {
                AbstractC17864ja.m117087a("MyTargetInterstitialAdAdapter: Got banner from mediation response");
                this.f128554ad.handleSection(this.section);
                return;
            }
            if (TextUtils.isEmpty(payload)) {
                AbstractC17864ja.m117087a("MyTargetInterstitialAdAdapter: Load id " + i3);
                this.f128554ad.load();
                return;
            }
            AbstractC17864ja.m117087a("MyTargetInterstitialAdAdapter: Load id " + i3 + " from BID " + payload);
            this.f128554ad.loadFromBid(payload);
        } catch (Throwable unused) {
            AbstractC17864ja.m117088b("MyTargetInterstitialAdAdapter: Error - failed to request ad, unable to convert slotId " + placementId + " to int");
            mediationInterstitialAdListener.onNoAd(C17904m.f128504o, this);
        }
    }

    public void setSection(@Nullable C17807g4 c17807g4) {
        this.section = c17807g4;
    }

    @Override // com.p346my.target.mediation.MediationInterstitialAdAdapter
    public void show(@NonNull Context context) {
        InterstitialAd interstitialAd = this.f128554ad;
        if (interstitialAd == null) {
            return;
        }
        interstitialAd.show();
    }
}
