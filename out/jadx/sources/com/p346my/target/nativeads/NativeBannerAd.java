package com.p346my.target.nativeads;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.AbstractC18008r6;
import com.p346my.target.C17827h7;
import com.p346my.target.C17842i5;
import com.p346my.target.C17843i6;
import com.p346my.target.C17904m;
import com.p346my.target.C17927n5;
import com.p346my.target.C17975p6;
import com.p346my.target.C18024s5;
import com.p346my.target.C18074v6;
import com.p346my.target.InterfaceC17839i2;
import com.p346my.target.common.BaseAd;
import com.p346my.target.common.menu.MenuFactory;
import com.p346my.target.common.models.IAdLoadingError;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.nativeads.banners.NativeBanner;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class NativeBannerAd extends BaseAd implements INativeAd {

    @Nullable
    private NativeBannerAdChoicesListener adChoicesListener;

    @Nullable
    private NativeBannerAdChoicesOptionListener adChoicesOptionListener;
    private int adChoicesPlacement;

    @NonNull
    private final Context appContext;

    @Nullable
    private InterfaceC17839i2 engine;

    @Nullable
    private NativeBannerAdListener listener;

    @Nullable
    private NativeBannerAdMediaListener mediaListener;

    @Nullable
    private MenuFactory menuFactory;

    @NonNull
    private final C17975p6.b nativeBannerAdStrategy;

    /* JADX INFO: loaded from: classes12.dex */
    public interface NativeBannerAdChoicesListener {
        void onAdChoicesIconLoad(@Nullable ImageData imageData, boolean z2, @Nullable NativeBannerAd nativeBannerAd);
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface NativeBannerAdChoicesOptionListener {
        void closeIfAutomaticallyDisabled(@NonNull NativeBannerAd nativeBannerAd);

        void onCloseAutomatically(@NonNull NativeBannerAd nativeBannerAd);

        boolean shouldCloseAutomatically();
    }

    /* JADX INFO: loaded from: classes14.dex */
    public interface NativeBannerAdListener {
        void onClick(@NonNull NativeBannerAd nativeBannerAd);

        void onLoad(@NonNull NativeBanner nativeBanner, @NonNull NativeBannerAd nativeBannerAd);

        void onNoAd(@NonNull IAdLoadingError iAdLoadingError, @NonNull NativeBannerAd nativeBannerAd);

        void onShow(@NonNull NativeBannerAd nativeBannerAd);
    }

    public interface NativeBannerAdMediaListener {
        void onIconLoad(@NonNull NativeBannerAd nativeBannerAd);
    }

    public NativeBannerAd(int i3, @NonNull Context context) {
        super(i3, "nativebanner");
        this.nativeBannerAdStrategy = new C17975p6.b();
        this.adChoicesPlacement = 0;
        this.appContext = context.getApplicationContext();
        AbstractC17864ja.m117090c("Native banner ad created. Version - 5.22.1");
    }

    public NativeBannerAd(int i3, @Nullable MenuFactory menuFactory, @NonNull Context context) {
        this(i3, context);
        this.menuFactory = menuFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(@Nullable C18074v6 c18074v6, @Nullable IAdLoadingError iAdLoadingError) {
        NativeBannerAdListener nativeBannerAdListener = this.listener;
        if (nativeBannerAdListener == null) {
            return;
        }
        if (c18074v6 == null) {
            if (iAdLoadingError == null) {
                iAdLoadingError = C17904m.f128504o;
            }
            nativeBannerAdListener.onNoAd(iAdLoadingError, this);
            return;
        }
        C17843i6 c17843i6M118070e = c18074v6.m118070e();
        C17842i5 c17842i5M117614b = c18074v6.m117614b();
        if (c17843i6M118070e != null) {
            C17827h7 c17827h7M116928a = C17827h7.m116928a(this, c17843i6M118070e, this.menuFactory, this.appContext);
            this.engine = c17827h7M116928a;
            c17827h7M116928a.mo116933a(this.mediaListener);
            NativeBanner nativeBannerMo116936d = this.engine.mo116936d();
            if (nativeBannerMo116936d != null) {
                this.listener.onLoad(nativeBannerMo116936d, this);
                return;
            }
            return;
        }
        if (c17842i5M117614b != null) {
            C17927n5 c17927n5M117398a = C17927n5.m117398a(this, c17842i5M117614b, this.adConfig, this.metricFactory, this.menuFactory);
            this.engine = c17927n5M117398a;
            c17927n5M117398a.m117123b(this.appContext);
        } else {
            NativeBannerAdListener nativeBannerAdListener2 = this.listener;
            if (iAdLoadingError == null) {
                iAdLoadingError = C17904m.f128510u;
            }
            nativeBannerAdListener2.onNoAd(iAdLoadingError, this);
        }
    }

    @Nullable
    public NativeBannerAdChoicesListener getAdChoicesListener() {
        return this.adChoicesListener;
    }

    @Nullable
    public NativeBannerAdChoicesOptionListener getAdChoicesOptionListener() {
        return this.adChoicesOptionListener;
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public int getAdChoicesPlacement() {
        return this.adChoicesPlacement;
    }

    @Nullable
    public String getAdSource() {
        InterfaceC17839i2 interfaceC17839i2 = this.engine;
        if (interfaceC17839i2 != null) {
            return interfaceC17839i2.mo116934b();
        }
        return null;
    }

    public float getAdSourcePriority() {
        InterfaceC17839i2 interfaceC17839i2 = this.engine;
        if (interfaceC17839i2 != null) {
            return interfaceC17839i2.mo116935c();
        }
        return 0.0f;
    }

    @Nullable
    public NativeBanner getBanner() {
        InterfaceC17839i2 interfaceC17839i2 = this.engine;
        if (interfaceC17839i2 == null) {
            return null;
        }
        return interfaceC17839i2.mo116936d();
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public int getCachePolicy() {
        return this.adConfig.getCachePolicy();
    }

    @Nullable
    public NativeBannerAdListener getListener() {
        return this.listener;
    }

    @Nullable
    public NativeBannerAdMediaListener getMediaListener() {
        return this.mediaListener;
    }

    public void handleAdChoicesClick(@NonNull Context context) {
        InterfaceC17839i2 interfaceC17839i2 = this.engine;
        if (interfaceC17839i2 == null) {
            return;
        }
        interfaceC17839i2.handleAdChoicesClick(context);
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public void handleData(@NonNull String str) {
        C17975p6.m117603a(this.nativeBannerAdStrategy, str, this.adConfig, this.metricFactory).m117189a(new C17937d(this)).mo117190a(this.metricFactory.m117904a(), this.appContext);
    }

    public void handleSection(@NonNull C18074v6 c18074v6) {
        C18024s5.a aVarM117896a = C18024s5.m117896a(this.adConfig.getSlotId());
        C17975p6.m117602a(this.nativeBannerAdStrategy, c18074v6, this.adConfig, aVarM117896a).m117189a(new C17937d(this)).mo117190a(aVarM117896a.m117904a(), this.appContext);
    }

    public boolean isMediationEnabled() {
        return this.adConfig.isMediationEnabled();
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public void load() {
        if (isLoadCalled()) {
            AbstractC17864ja.m117087a("NativeBannerAd: Doesn't support multiple load");
            handleResult(null, C17904m.f128509t);
        } else {
            C17975p6.m117601a(this.nativeBannerAdStrategy, this.adConfig, this.metricFactory).m117189a(new C17937d(this)).mo117190a(this.metricFactory.m117904a(), this.appContext);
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
        InterfaceC17839i2 interfaceC17839i2 = this.engine;
        if (interfaceC17839i2 != null) {
            interfaceC17839i2.registerView(view, list, this.adChoicesPlacement);
        }
    }

    public void setAdChoicesListener(@Nullable NativeBannerAdChoicesListener nativeBannerAdChoicesListener) {
        this.adChoicesListener = nativeBannerAdChoicesListener;
    }

    public void setAdChoicesOptionListener(@Nullable NativeBannerAdChoicesOptionListener nativeBannerAdChoicesOptionListener) {
        this.adChoicesOptionListener = nativeBannerAdChoicesOptionListener;
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public void setAdChoicesPlacement(int i3) {
        this.adChoicesPlacement = i3;
    }

    public void setBanner(@NonNull C17843i6 c17843i6) {
        this.engine = C17827h7.m116928a(this, c17843i6, this.menuFactory, this.appContext);
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public void setCachePolicy(int i3) {
        this.adConfig.setCachePolicy(i3);
    }

    public void setListener(@Nullable NativeBannerAdListener nativeBannerAdListener) {
        this.listener = nativeBannerAdListener;
    }

    public void setMediaListener(@Nullable NativeBannerAdMediaListener nativeBannerAdMediaListener) {
        this.mediaListener = nativeBannerAdMediaListener;
        InterfaceC17839i2 interfaceC17839i2 = this.engine;
        if (interfaceC17839i2 != null) {
            interfaceC17839i2.mo116933a(nativeBannerAdMediaListener);
        }
    }

    public void setMediationEnabled(boolean z2) {
        this.adConfig.setMediationEnabled(z2);
    }

    @Override // com.p346my.target.nativeads.INativeAd
    public void unregisterView() {
        AbstractC18008r6.m117744a(this);
        InterfaceC17839i2 interfaceC17839i2 = this.engine;
        if (interfaceC17839i2 != null) {
            interfaceC17839i2.unregisterView();
        }
    }
}
