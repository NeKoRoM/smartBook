package com.p346my.target.nativeads;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.AbstractC17795f9;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.AbstractC18008r6;
import com.p346my.target.C17842i5;
import com.p346my.target.C17843i6;
import com.p346my.target.C17904m;
import com.p346my.target.C17910m5;
import com.p346my.target.C17958o6;
import com.p346my.target.C17975p6;
import com.p346my.target.C18074v6;
import com.p346my.target.InterfaceC17822h2;
import com.p346my.target.common.BaseAd;
import com.p346my.target.common.menu.MenuFactory;
import com.p346my.target.common.models.IAdLoadingError;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.nativeads.banners.NativePromoBanner;
import com.p346my.target.nativeads.views.MediaAdView;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public final class NativeAd extends BaseAd implements INativeAd {

    @Nullable
    private NativeAdChoicesListener adChoicesListener;

    @Nullable
    private NativeAdChoicesOptionListener adChoicesOptionListener;
    private int adChoicesPlacement;

    @NonNull
    private final Context appContext;

    @Nullable
    private InterfaceC17822h2 engine;

    @Nullable
    private NativeAdListener listener;

    @Nullable
    private NativeAdMediaListener mediaListener;

    @Nullable
    private MenuFactory menuFactory;

    @NonNull
    private final C17975p6.a nativeAdStrategy;
    private boolean useExoPlayer;

    /* JADX INFO: loaded from: classes2.dex */
    public interface NativeAdChoicesListener {
        void onAdChoicesIconLoad(@Nullable ImageData imageData, boolean z2, @NonNull NativeAd nativeAd);
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface NativeAdChoicesOptionListener {
        void closeIfAutomaticallyDisabled(@NonNull NativeAd nativeAd);

        void onCloseAutomatically(@NonNull NativeAd nativeAd);

        boolean shouldCloseAutomatically();
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface NativeAdListener {
        void onClick(@NonNull NativeAd nativeAd);

        void onLoad(@NonNull NativePromoBanner nativePromoBanner, @NonNull NativeAd nativeAd);

        void onNoAd(@NonNull IAdLoadingError iAdLoadingError, @NonNull NativeAd nativeAd);

        void onShow(@NonNull NativeAd nativeAd);

        void onVideoComplete(@NonNull NativeAd nativeAd);

        void onVideoPause(@NonNull NativeAd nativeAd);

        void onVideoPlay(@NonNull NativeAd nativeAd);
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface NativeAdMediaListener {
        void onIconLoad(@NonNull NativeAd nativeAd);

        void onImageLoad(@NonNull NativeAd nativeAd);
    }

    public NativeAd(int i3, @NonNull Context context) {
        super(i3, "nativeads");
        this.nativeAdStrategy = new C17975p6.a();
        this.adChoicesPlacement = 0;
        this.useExoPlayer = true;
        this.appContext = context.getApplicationContext();
        this.menuFactory = null;
        AbstractC17864ja.m117090c("Native ad created. Version - 5.22.1");
    }

    public NativeAd(int i3, @Nullable MenuFactory menuFactory, @NonNull Context context) {
        this(i3, context);
        this.menuFactory = menuFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(@Nullable C18074v6 c18074v6, @Nullable IAdLoadingError iAdLoadingError) {
        NativeAdListener nativeAdListener = this.listener;
        if (nativeAdListener == null) {
            return;
        }
        if (c18074v6 == null) {
            if (iAdLoadingError == null) {
                iAdLoadingError = C17904m.f128504o;
            }
            nativeAdListener.onNoAd(iAdLoadingError, this);
            return;
        }
        C17843i6 c17843i6M118070e = c18074v6.m118070e();
        C17842i5 c17842i5M117614b = c18074v6.m117614b();
        if (c17843i6M118070e != null) {
            C17958o6 c17958o6M117530a = C17958o6.m117530a(this, c17843i6M118070e, this.menuFactory, this.appContext);
            this.engine = c17958o6M117530a;
            c17958o6M117530a.mo116906a(this.mediaListener);
            if (this.engine.mo116909e() != null) {
                this.listener.onLoad(this.engine.mo116909e(), this);
                return;
            }
            return;
        }
        if (c17842i5M117614b != null) {
            C17910m5 c17910m5M117313a = C17910m5.m117313a(this, c17842i5M117614b, this.adConfig, this.metricFactory, this.menuFactory);
            this.engine = c17910m5M117313a;
            c17910m5M117313a.m117123b(this.appContext);
        } else {
            NativeAdListener nativeAdListener2 = this.listener;
            if (iAdLoadingError == null) {
                iAdLoadingError = C17904m.f128510u;
            }
            nativeAdListener2.onNoAd(iAdLoadingError, this);
        }
    }

    @Nullable
    public NativeAdChoicesListener getAdChoicesListener() {
        return this.adChoicesListener;
    }

    @Nullable
    public NativeAdChoicesOptionListener getAdChoicesOptionListener() {
        return this.adChoicesOptionListener;
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public int getAdChoicesPlacement() {
        return this.adChoicesPlacement;
    }

    @Nullable
    public String getAdSource() {
        InterfaceC17822h2 interfaceC17822h2 = this.engine;
        if (interfaceC17822h2 != null) {
            return interfaceC17822h2.mo116907b();
        }
        return null;
    }

    public float getAdSourcePriority() {
        InterfaceC17822h2 interfaceC17822h2 = this.engine;
        if (interfaceC17822h2 != null) {
            return interfaceC17822h2.mo116908c();
        }
        return 0.0f;
    }

    @Nullable
    public NativePromoBanner getBanner() {
        InterfaceC17822h2 interfaceC17822h2 = this.engine;
        if (interfaceC17822h2 == null) {
            return null;
        }
        return interfaceC17822h2.mo116909e();
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public int getCachePolicy() {
        return this.adConfig.getCachePolicy();
    }

    @Nullable
    public NativeAdListener getListener() {
        return this.listener;
    }

    @Nullable
    public NativeAdMediaListener getMediaListener() {
        return this.mediaListener;
    }

    public void handleAdChoicesClick(@NonNull Context context) {
        InterfaceC17822h2 interfaceC17822h2 = this.engine;
        if (interfaceC17822h2 == null) {
            return;
        }
        interfaceC17822h2.handleAdChoicesClick(context);
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public void handleData(@NonNull String str) {
        C17975p6.m117603a(this.nativeAdStrategy, str, this.adConfig, this.metricFactory).m117189a(new C17934a(this)).mo117190a(this.metricFactory.m117904a(), this.appContext);
    }

    public void handleSection(@NonNull C18074v6 c18074v6) {
        C17975p6.m117602a(this.nativeAdStrategy, c18074v6, this.adConfig, this.metricFactory).m117189a(new C17934a(this)).mo117190a(this.metricFactory.m117904a(), this.appContext);
    }

    public boolean isMediationEnabled() {
        return this.adConfig.isMediationEnabled();
    }

    public boolean isUseExoPlayer() {
        return this.useExoPlayer;
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public void load() {
        if (isLoadCalled()) {
            AbstractC17864ja.m117087a("NativeAd: Doesn't support multiple load");
            handleResult(null, C17904m.f128509t);
        } else {
            C17975p6.m117601a(this.nativeAdStrategy, this.adConfig, this.metricFactory).m117189a(new C17934a(this)).mo117190a(this.metricFactory.m117904a(), this.appContext);
        }
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public void loadFromBid(@NonNull String str) {
        this.adConfig.setBidId(str);
        load();
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public void registerView(@NonNull View view) {
        registerView(view, null);
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public void registerView(@NonNull View view, @Nullable List<View> list) {
        AbstractC18008r6.m117743a(view, this);
        InterfaceC17822h2 interfaceC17822h2 = this.engine;
        if (interfaceC17822h2 != null) {
            interfaceC17822h2.mo116905a(view, list, this.adChoicesPlacement, null);
        }
    }

    public void registerView(@NonNull View view, @Nullable List<View> list, @Nullable MediaAdView mediaAdView) {
        AbstractC18008r6.m117743a(view, this);
        InterfaceC17822h2 interfaceC17822h2 = this.engine;
        if (interfaceC17822h2 != null) {
            interfaceC17822h2.mo116905a(view, list, this.adChoicesPlacement, mediaAdView);
        }
    }

    public void setAdChoicesListener(@Nullable NativeAdChoicesListener nativeAdChoicesListener) {
        this.adChoicesListener = nativeAdChoicesListener;
    }

    public void setAdChoicesOptionListener(@Nullable NativeAdChoicesOptionListener nativeAdChoicesOptionListener) {
        this.adChoicesOptionListener = nativeAdChoicesOptionListener;
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public void setAdChoicesPlacement(int i3) {
        this.adChoicesPlacement = i3;
    }

    public void setBanner(@NonNull C17843i6 c17843i6) {
        this.engine = C17958o6.m117530a(this, c17843i6, this.menuFactory, this.appContext);
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public void setCachePolicy(int i3) {
        this.adConfig.setCachePolicy(i3);
    }

    public void setListener(@Nullable NativeAdListener nativeAdListener) {
        this.listener = nativeAdListener;
    }

    public void setMediaListener(@Nullable NativeAdMediaListener nativeAdMediaListener) {
        this.mediaListener = nativeAdMediaListener;
        InterfaceC17822h2 interfaceC17822h2 = this.engine;
        if (interfaceC17822h2 != null) {
            interfaceC17822h2.mo116906a(nativeAdMediaListener);
        }
    }

    public void setMediationEnabled(boolean z2) {
        this.adConfig.setMediationEnabled(z2);
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public void unregisterView() {
        AbstractC18008r6.m117744a(this);
        InterfaceC17822h2 interfaceC17822h2 = this.engine;
        if (interfaceC17822h2 != null) {
            interfaceC17822h2.unregisterView();
        }
    }

    public void useExoPlayer(boolean z2) {
        this.useExoPlayer = z2;
        if (z2) {
            return;
        }
        AbstractC17795f9.m116801g();
    }
}
