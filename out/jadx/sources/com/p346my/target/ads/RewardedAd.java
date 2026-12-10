package com.p346my.target.ads;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.AbstractC18005r3;
import com.p346my.target.AbstractC18055u3;
import com.p346my.target.C17807g4;
import com.p346my.target.C17842i5;
import com.p346my.target.C17904m;
import com.p346my.target.C17991q5;
import com.p346my.target.InterfaceC17805g2;
import com.p346my.target.common.models.IAdLoadingError;

/* JADX INFO: loaded from: classes10.dex */
public final class RewardedAd extends BaseInterstitialAd {

    @Nullable
    protected RewardedAdListener listener;

    /* JADX INFO: loaded from: classes14.dex */
    public class EngineListener implements InterfaceC17805g2.a {
        private EngineListener() {
        }

        @Override // com.p346my.target.InterfaceC17805g2.a
        public void onClick() {
            RewardedAd rewardedAd = RewardedAd.this;
            RewardedAdListener rewardedAdListener = rewardedAd.listener;
            if (rewardedAdListener != null) {
                rewardedAdListener.onClick(rewardedAd);
            }
        }

        @Override // com.p346my.target.InterfaceC17805g2.a
        public void onDismiss() {
            RewardedAd rewardedAd = RewardedAd.this;
            RewardedAdListener rewardedAdListener = rewardedAd.listener;
            if (rewardedAdListener != null) {
                rewardedAdListener.onDismiss(rewardedAd);
            }
        }

        @Override // com.p346my.target.InterfaceC17805g2.a
        public void onDisplay() {
            RewardedAd.this.finishRenderMetrics();
            RewardedAd rewardedAd = RewardedAd.this;
            RewardedAdListener rewardedAdListener = rewardedAd.listener;
            if (rewardedAdListener != null) {
                rewardedAdListener.onDisplay(rewardedAd);
            }
        }

        @Override // com.p346my.target.InterfaceC17805g2.a
        public void onLoad() {
            RewardedAd rewardedAd = RewardedAd.this;
            RewardedAdListener rewardedAdListener = rewardedAd.listener;
            if (rewardedAdListener != null) {
                rewardedAdListener.onLoad(rewardedAd);
            }
        }

        @Override // com.p346my.target.InterfaceC17805g2.a
        public void onNoAd(@NonNull IAdLoadingError iAdLoadingError) {
            RewardedAd rewardedAd = RewardedAd.this;
            RewardedAdListener rewardedAdListener = rewardedAd.listener;
            if (rewardedAdListener != null) {
                rewardedAdListener.onNoAd(iAdLoadingError, rewardedAd);
            }
        }

        @Override // com.p346my.target.InterfaceC17805g2.a
        public void onStartDisplaying() {
            RewardedAd.this.startRenderMetrics();
        }

        @Override // com.p346my.target.InterfaceC17805g2.a
        public void onVideoCompleted() {
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface RewardedAdListener {
        void onClick(@NonNull RewardedAd rewardedAd);

        void onDismiss(@NonNull RewardedAd rewardedAd);

        void onDisplay(@NonNull RewardedAd rewardedAd);

        void onLoad(@NonNull RewardedAd rewardedAd);

        void onNoAd(@NonNull IAdLoadingError iAdLoadingError, @NonNull RewardedAd rewardedAd);

        void onReward(@NonNull Reward reward, @NonNull RewardedAd rewardedAd);
    }

    /* JADX INFO: loaded from: classes7.dex */
    public class RewardedListener implements InterfaceC17805g2.b {
        private RewardedListener() {
        }

        @Override // com.p346my.target.InterfaceC17805g2.b
        public void onReward(@NonNull Reward reward) {
        }
    }

    public RewardedAd(int i3, @NonNull Context context) {
        super(i3, "rewarded", context);
        AbstractC17864ja.m117090c("Rewarded ad created. Version - 5.22.1");
    }

    @Override // com.p346my.target.ads.BaseInterstitialAd
    public void destroy() {
        super.destroy();
        this.listener = null;
    }

    @Nullable
    public RewardedAdListener getListener() {
        return this.listener;
    }

    @Override // com.p346my.target.ads.BaseInterstitialAd
    public void handleResult(@Nullable C17807g4 c17807g4, @Nullable IAdLoadingError iAdLoadingError) {
        RewardedAdListener rewardedAdListener;
        RewardedAdListener rewardedAdListener2 = this.listener;
        if (rewardedAdListener2 == null) {
            return;
        }
        if (c17807g4 == null) {
            if (iAdLoadingError == null) {
                iAdLoadingError = C17904m.f128504o;
            }
            rewardedAdListener2.onNoAd(iAdLoadingError, this);
            return;
        }
        AbstractC18005r3 abstractC18005r3M116832c = c17807g4.m116832c();
        C17842i5 c17842i5M117614b = c17807g4.m117614b();
        if (abstractC18005r3M116832c != null) {
            AbstractC18055u3 abstractC18055u3M118001a = AbstractC18055u3.m118001a(abstractC18005r3M116832c, c17807g4, this.useExoPlayer, new EngineListener());
            this.engine = abstractC18055u3M118001a;
            if (abstractC18055u3M118001a != null) {
                abstractC18055u3M118001a.mo116825a(new RewardedListener());
                this.listener.onLoad(this);
                return;
            } else {
                rewardedAdListener = this.listener;
                iAdLoadingError = C17904m.f128504o;
            }
        } else {
            if (c17842i5M117614b != null) {
                C17991q5 c17991q5M117668a = C17991q5.m117668a(c17842i5M117614b, this.adConfig, this.metricFactory, new EngineListener());
                c17991q5M117668a.mo116825a(new RewardedListener());
                this.engine = c17991q5M117668a;
                c17991q5M117668a.m117123b(this.context);
                return;
            }
            rewardedAdListener = this.listener;
            if (iAdLoadingError == null) {
                iAdLoadingError = C17904m.f128510u;
            }
        }
        rewardedAdListener.onNoAd(iAdLoadingError, this);
    }

    public void setListener(@Nullable RewardedAdListener rewardedAdListener) {
        this.listener = rewardedAdListener;
    }
}
