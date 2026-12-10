package com.p346my.target.ads;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.AbstractC18005r3;
import com.p346my.target.AbstractC18055u3;
import com.p346my.target.C17807g4;
import com.p346my.target.C17842i5;
import com.p346my.target.C17893l5;
import com.p346my.target.C17904m;
import com.p346my.target.InterfaceC17805g2;
import com.p346my.target.common.models.IAdLoadingError;

/* JADX INFO: loaded from: classes10.dex */
public final class InterstitialAd extends BaseInterstitialAd {

    @Nullable
    protected InterstitialAdListener listener;

    /* JADX INFO: loaded from: classes3.dex */
    public class EngineListener implements InterfaceC17805g2.a {
        private EngineListener() {
        }

        @Override // com.p346my.target.InterfaceC17805g2.a
        public void onClick() {
            InterstitialAd interstitialAd = InterstitialAd.this;
            InterstitialAdListener interstitialAdListener = interstitialAd.listener;
            if (interstitialAdListener != null) {
                interstitialAdListener.onClick(interstitialAd);
            }
        }

        @Override // com.p346my.target.InterfaceC17805g2.a
        public void onDismiss() {
            InterstitialAd interstitialAd = InterstitialAd.this;
            InterstitialAdListener interstitialAdListener = interstitialAd.listener;
            if (interstitialAdListener != null) {
                interstitialAdListener.onDismiss(interstitialAd);
            }
        }

        @Override // com.p346my.target.InterfaceC17805g2.a
        public void onDisplay() {
            InterstitialAd.this.finishRenderMetrics();
            InterstitialAd interstitialAd = InterstitialAd.this;
            InterstitialAdListener interstitialAdListener = interstitialAd.listener;
            if (interstitialAdListener != null) {
                interstitialAdListener.onDisplay(interstitialAd);
            }
        }

        @Override // com.p346my.target.InterfaceC17805g2.a
        public void onLoad() {
            InterstitialAd interstitialAd = InterstitialAd.this;
            InterstitialAdListener interstitialAdListener = interstitialAd.listener;
            if (interstitialAdListener != null) {
                interstitialAdListener.onLoad(interstitialAd);
            }
        }

        @Override // com.p346my.target.InterfaceC17805g2.a
        public void onNoAd(@NonNull IAdLoadingError iAdLoadingError) {
            InterstitialAd interstitialAd = InterstitialAd.this;
            InterstitialAdListener interstitialAdListener = interstitialAd.listener;
            if (interstitialAdListener != null) {
                interstitialAdListener.onNoAd(iAdLoadingError, interstitialAd);
            }
        }

        @Override // com.p346my.target.InterfaceC17805g2.a
        public void onStartDisplaying() {
            InterstitialAd.this.startRenderMetrics();
        }

        @Override // com.p346my.target.InterfaceC17805g2.a
        public void onVideoCompleted() {
            InterstitialAd interstitialAd = InterstitialAd.this;
            InterstitialAdListener interstitialAdListener = interstitialAd.listener;
            if (interstitialAdListener != null) {
                interstitialAdListener.onVideoCompleted(interstitialAd);
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface InterstitialAdListener {
        void onClick(@NonNull InterstitialAd interstitialAd);

        void onDismiss(@NonNull InterstitialAd interstitialAd);

        void onDisplay(@NonNull InterstitialAd interstitialAd);

        void onLoad(@NonNull InterstitialAd interstitialAd);

        void onNoAd(@NonNull IAdLoadingError iAdLoadingError, @NonNull InterstitialAd interstitialAd);

        void onVideoCompleted(@NonNull InterstitialAd interstitialAd);
    }

    public InterstitialAd(int i3, @NonNull Context context) {
        super(i3, "fullscreen", context);
        AbstractC17864ja.m117090c("Interstitial ad created. Version - 5.22.1");
    }

    @Override // com.p346my.target.ads.BaseInterstitialAd
    public void destroy() {
        super.destroy();
        this.listener = null;
    }

    @Nullable
    public InterstitialAdListener getListener() {
        return this.listener;
    }

    @Override // com.p346my.target.ads.BaseInterstitialAd
    public void handleResult(@Nullable C17807g4 c17807g4, @Nullable IAdLoadingError iAdLoadingError) {
        InterstitialAdListener interstitialAdListener;
        InterstitialAdListener interstitialAdListener2 = this.listener;
        if (interstitialAdListener2 == null) {
            return;
        }
        if (c17807g4 == null) {
            if (iAdLoadingError == null) {
                iAdLoadingError = C17904m.f128504o;
            }
            interstitialAdListener2.onNoAd(iAdLoadingError, this);
            return;
        }
        AbstractC18005r3 abstractC18005r3M116832c = c17807g4.m116832c();
        C17842i5 c17842i5M117614b = c17807g4.m117614b();
        if (abstractC18005r3M116832c != null) {
            AbstractC18055u3 abstractC18055u3M118001a = AbstractC18055u3.m118001a(abstractC18005r3M116832c, c17807g4, this.useExoPlayer, new EngineListener());
            this.engine = abstractC18055u3M118001a;
            if (abstractC18055u3M118001a != null) {
                this.listener.onLoad(this);
                return;
            } else {
                interstitialAdListener = this.listener;
                iAdLoadingError = C17904m.f128504o;
            }
        } else if (c17842i5M117614b != null) {
            C17893l5 c17893l5M117245a = C17893l5.m117245a(c17842i5M117614b, this.adConfig, this.metricFactory, new EngineListener());
            this.engine = c17893l5M117245a;
            c17893l5M117245a.m117123b(this.context);
            return;
        } else {
            interstitialAdListener = this.listener;
            if (iAdLoadingError == null) {
                iAdLoadingError = C17904m.f128510u;
            }
        }
        interstitialAdListener.onNoAd(iAdLoadingError, this);
    }

    public void setListener(@Nullable InterstitialAdListener interstitialAdListener) {
        this.listener = interstitialAdListener;
    }
}
