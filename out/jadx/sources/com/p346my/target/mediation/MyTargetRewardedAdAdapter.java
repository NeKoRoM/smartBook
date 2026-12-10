package com.p346my.target.mediation;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.C17807g4;
import com.p346my.target.C17904m;
import com.p346my.target.ads.Reward;
import com.p346my.target.ads.RewardedAd;
import com.p346my.target.common.CustomParams;
import com.p346my.target.common.models.IAdLoadingError;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class MyTargetRewardedAdAdapter implements MediationRewardedAdAdapter {

    /* JADX INFO: renamed from: ad */
    @Nullable
    private RewardedAd f128557ad;

    @Nullable
    private C17807g4 section;

    /* JADX INFO: loaded from: classes.dex */
    public class AdListener implements RewardedAd.RewardedAdListener {

        @NonNull
        private final MediationRewardedAdAdapter.MediationRewardedAdListener mediationListener;

        public AdListener(MediationRewardedAdAdapter.MediationRewardedAdListener mediationRewardedAdListener) {
            this.mediationListener = mediationRewardedAdListener;
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onClick(@NonNull RewardedAd rewardedAd) {
            AbstractC17864ja.m117087a("MyTargetRewardedAdAdapter$AdListener: Ad clicked");
            this.mediationListener.onClick(MyTargetRewardedAdAdapter.this);
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onDismiss(@NonNull RewardedAd rewardedAd) {
            AbstractC17864ja.m117087a("MyTargetRewardedAdAdapter$AdListener: Ad dismissed");
            this.mediationListener.onDismiss(MyTargetRewardedAdAdapter.this);
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onDisplay(@NonNull RewardedAd rewardedAd) {
            AbstractC17864ja.m117087a("MyTargetRewardedAdAdapter$AdListener: Ad displayed");
            this.mediationListener.onDisplay(MyTargetRewardedAdAdapter.this);
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onLoad(@NonNull RewardedAd rewardedAd) {
            AbstractC17864ja.m117087a("MyTargetRewardedAdAdapter$AdListener: Ad loaded");
            this.mediationListener.onLoad(MyTargetRewardedAdAdapter.this);
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onNoAd(@NonNull IAdLoadingError iAdLoadingError, @NonNull RewardedAd rewardedAd) {
            AbstractC17864ja.m117087a("MyTargetRewardedAdAdapter$AdListener: No ad (" + iAdLoadingError.getMessage() + ")");
            this.mediationListener.onNoAd(iAdLoadingError, MyTargetRewardedAdAdapter.this);
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onReward(@NonNull Reward reward, @NonNull RewardedAd rewardedAd) {
        }
    }

    @Override // com.p346my.target.mediation.MediationAdapter
    public void destroy() {
        RewardedAd rewardedAd = this.f128557ad;
        if (rewardedAd == null) {
            return;
        }
        rewardedAd.setListener(null);
        this.f128557ad.destroy();
        this.f128557ad = null;
    }

    @Override // com.p346my.target.mediation.MediationRewardedAdAdapter
    public void dismiss() {
        RewardedAd rewardedAd = this.f128557ad;
        if (rewardedAd == null) {
            return;
        }
        rewardedAd.dismiss();
    }

    @Override // com.p346my.target.mediation.MediationRewardedAdAdapter
    public void load(@NonNull MediationAdConfig mediationAdConfig, @NonNull MediationRewardedAdAdapter.MediationRewardedAdListener mediationRewardedAdListener, @NonNull Context context) {
        String placementId = mediationAdConfig.getPlacementId();
        try {
            int i3 = Integer.parseInt(placementId);
            RewardedAd rewardedAd = new RewardedAd(i3, context);
            this.f128557ad = rewardedAd;
            rewardedAd.setMediationEnabled(false);
            this.f128557ad.setListener(new AdListener(mediationRewardedAdListener));
            CustomParams customParams = this.f128557ad.getCustomParams();
            customParams.setAge(mediationAdConfig.getAge());
            customParams.setGender(mediationAdConfig.getGender());
            for (Map.Entry<String, String> entry : mediationAdConfig.getServerParams().entrySet()) {
                customParams.setCustomParam(entry.getKey(), entry.getValue());
            }
            String payload = mediationAdConfig.getPayload();
            if (this.section != null) {
                AbstractC17864ja.m117087a("MyTargetRewardedAdAdapter: Got banner from mediation response");
                this.f128557ad.handleSection(this.section);
                return;
            }
            if (TextUtils.isEmpty(payload)) {
                AbstractC17864ja.m117087a("MyTargetRewardedAdAdapter: Load id " + i3);
                this.f128557ad.load();
                return;
            }
            AbstractC17864ja.m117087a("MyTargetRewardedAdAdapter: Load id " + i3 + " from BID " + payload);
            this.f128557ad.loadFromBid(payload);
        } catch (Throwable unused) {
            AbstractC17864ja.m117088b("MyTargetRewardedAdAdapter: Error - failed to request ad, unable to convert slotId " + placementId + " to int");
            mediationRewardedAdListener.onNoAd(C17904m.f128504o, this);
        }
    }

    public void setSection(@Nullable C17807g4 c17807g4) {
        this.section = c17807g4;
    }

    @Override // com.p346my.target.mediation.MediationRewardedAdAdapter
    public void show(@NonNull Context context) {
        RewardedAd rewardedAd = this.f128557ad;
        if (rewardedAd == null) {
            return;
        }
        rewardedAd.show();
    }
}
