package com.p346my.target.ads;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.AbstractC17795f9;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.C17807g4;
import com.p346my.target.C17904m;
import com.p346my.target.C18024s5;
import com.p346my.target.C18071v3;
import com.p346my.target.InterfaceC17805g2;
import com.p346my.target.common.BaseAd;
import com.p346my.target.common.models.IAdLoadingError;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseInterstitialAd extends BaseAd {

    @NonNull
    final Context context;

    @Nullable
    InterfaceC17805g2 engine;

    @Nullable
    private C18024s5 renderMetricsMessage;
    boolean useExoPlayer;

    public BaseInterstitialAd(int i3, @NonNull String str, @NonNull Context context) {
        super(i3, str);
        this.useExoPlayer = true;
        this.context = context;
    }

    public void destroy() {
        InterfaceC17805g2 interfaceC17805g2 = this.engine;
        if (interfaceC17805g2 != null) {
            interfaceC17805g2.destroy();
            this.engine = null;
        }
    }

    public void dismiss() {
        InterfaceC17805g2 interfaceC17805g2 = this.engine;
        if (interfaceC17805g2 != null) {
            interfaceC17805g2.dismiss();
        }
    }

    public void finishRenderMetrics() {
        C18024s5 c18024s5 = this.renderMetricsMessage;
        if (c18024s5 == null) {
            return;
        }
        c18024s5.m117901b();
        this.renderMetricsMessage.m117903b(this.context);
    }

    @Nullable
    public String getAdSource() {
        InterfaceC17805g2 interfaceC17805g2 = this.engine;
        if (interfaceC17805g2 != null) {
            return interfaceC17805g2.mo116826b();
        }
        return null;
    }

    public float getAdSourcePriority() {
        InterfaceC17805g2 interfaceC17805g2 = this.engine;
        if (interfaceC17805g2 != null) {
            return interfaceC17805g2.mo116827c();
        }
        return 0.0f;
    }

    public abstract void handleResult(@Nullable C17807g4 c17807g4, @Nullable IAdLoadingError iAdLoadingError);

    public final void handleSection(@NonNull C17807g4 c17807g4) {
        C18071v3.m118064a(c17807g4, this.adConfig, this.metricFactory).m117189a(new C17708a(this)).mo117190a(this.metricFactory.m117904a(), this.context);
    }

    public boolean isMediationEnabled() {
        return this.adConfig.isMediationEnabled();
    }

    public boolean isUseExoPlayer() {
        return this.useExoPlayer;
    }

    public final void load() {
        if (isLoadCalled()) {
            AbstractC17864ja.m117087a("BaseInterstitialAd: Interstitial/Rewarded doesn't support multiple load");
            handleResult(null, C17904m.f128509t);
        } else {
            C18071v3.m118065a(this.adConfig, this.metricFactory).m117189a(new C17708a(this)).mo117190a(this.metricFactory.m117904a(), this.context);
        }
    }

    public void loadFromBid(@NonNull String str) {
        this.adConfig.setBidId(str);
        load();
    }

    public void setMediationEnabled(boolean z2) {
        this.adConfig.setMediationEnabled(z2);
    }

    public void show() {
        show(null);
    }

    public void show(@Nullable Context context) {
        InterfaceC17805g2 interfaceC17805g2 = this.engine;
        if (interfaceC17805g2 == null) {
            AbstractC17864ja.m117090c("Base interstitial ad show - no ad");
            return;
        }
        if (context == null) {
            context = this.context;
        }
        interfaceC17805g2.mo116824a(context);
    }

    public void startRenderMetrics() {
        this.renderMetricsMessage = this.metricFactory.m117907b();
    }

    public void useExoPlayer(boolean z2) {
        this.useExoPlayer = z2;
        if (z2) {
            return;
        }
        AbstractC17795f9.m116801g();
    }
}
