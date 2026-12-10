package com.monetization.ads.mediation.interstitial;

import com.monetization.ads.mediation.base.MediatedAdRequestError;
import com.yandex.mobile.ads.impl.C22170o9;
import com.yandex.mobile.ads.impl.C22224p3;
import com.yandex.mobile.ads.impl.cg0;
import com.yandex.mobile.ads.impl.i90;
import com.yandex.mobile.ads.impl.vh1;
import com.yandex.mobile.ads.impl.wh1;
import com.yandex.mobile.ads.impl.y90;
import com.yandex.mobile.ads.impl.zs0;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.monetization.ads.mediation.interstitial.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C17679a<T extends y90<T>> implements MediatedInterstitialAdapter.MediatedInterstitialAdapterListener {

    /* JADX INFO: renamed from: e */
    static final /* synthetic */ KProperty<Object>[] f127753e = {Reflection.m151771f(new MutablePropertyReference1Impl(C17679a.class, "contentController", "getContentController()Lcom/monetization/ads/fullscreen/FullscreenContentController;", 0)), C22170o9.m139387a(C17679a.class, "loadController", "getLoadController()Lcom/monetization/ads/fullscreen/FullScreenLoadController;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zs0<MediatedInterstitialAdapter, MediatedInterstitialAdapter.MediatedInterstitialAdapterListener> f127754a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final cg0 f127755b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vh1 f127756c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final vh1 f127757d;

    public /* synthetic */ C17679a(i90 i90Var, zs0 zs0Var) {
        this(i90Var, zs0Var, new cg0(zs0Var));
    }

    public C17679a(@NotNull i90<T> loadController, @NotNull zs0<MediatedInterstitialAdapter, MediatedInterstitialAdapter.MediatedInterstitialAdapterListener> mediatedAdController, @NotNull cg0 impressionDataProvider) {
        Intrinsics.m151744j(loadController, "loadController");
        Intrinsics.m151744j(mediatedAdController, "mediatedAdController");
        Intrinsics.m151744j(impressionDataProvider, "impressionDataProvider");
        this.f127754a = mediatedAdController;
        this.f127755b = impressionDataProvider;
        this.f127756c = wh1.m142438a(null);
        this.f127757d = wh1.m142438a(loadController);
    }

    /* JADX INFO: renamed from: a */
    public final void m116374a(@Nullable y90<T> y90Var) {
        this.f127756c.setValue(this, f127753e[0], y90Var);
    }

    @Override // com.monetization.ads.mediation.interstitial.MediatedInterstitialAdapter.MediatedInterstitialAdapterListener
    public final void onAdImpression() {
        y90 y90Var;
        if (this.f127754a.m143615b() || (y90Var = (y90) this.f127756c.getValue(this, f127753e[0])) == null) {
            return;
        }
        this.f127754a.m143614b(y90Var.m142779e(), MapsKt.m151206k());
        y90Var.mo135790a(this.f127755b.m134919a());
    }

    @Override // com.monetization.ads.mediation.interstitial.MediatedInterstitialAdapter.MediatedInterstitialAdapterListener
    public final void onInterstitialClicked() {
        y90 y90Var = (y90) this.f127756c.getValue(this, f127753e[0]);
        if (y90Var != null) {
            this.f127754a.m143611a(y90Var.m142779e(), MapsKt.m151206k());
        }
    }

    @Override // com.monetization.ads.mediation.interstitial.MediatedInterstitialAdapter.MediatedInterstitialAdapterListener
    public final void onInterstitialDismissed() {
        y90 y90Var = (y90) this.f127756c.getValue(this, f127753e[0]);
        if (y90Var != null) {
            y90Var.m143114p();
        }
    }

    @Override // com.monetization.ads.mediation.interstitial.MediatedInterstitialAdapter.MediatedInterstitialAdapterListener
    public final void onInterstitialFailedToLoad(@NotNull MediatedAdRequestError adRequestError) {
        Intrinsics.m151744j(adRequestError, "adRequestError");
        i90 i90Var = (i90) this.f127757d.getValue(this, f127753e[1]);
        if (i90Var != null) {
            this.f127754a.m143613b(i90Var.m134474j(), new C22224p3(adRequestError.getCode(), adRequestError.getDescription(), adRequestError.getDescription(), null), this);
        }
    }

    @Override // com.monetization.ads.mediation.interstitial.MediatedInterstitialAdapter.MediatedInterstitialAdapterListener
    public final void onInterstitialLeftApplication() {
        y90 y90Var = (y90) this.f127756c.getValue(this, f127753e[0]);
        if (y90Var != null) {
            y90Var.onLeftApplication();
        }
    }

    @Override // com.monetization.ads.mediation.interstitial.MediatedInterstitialAdapter.MediatedInterstitialAdapterListener
    public final void onInterstitialLoaded() {
    }

    @Override // com.monetization.ads.mediation.interstitial.MediatedInterstitialAdapter.MediatedInterstitialAdapterListener
    public final void onInterstitialShown() {
        y90 y90Var;
        vh1 vh1Var = this.f127756c;
        KProperty<?>[] kPropertyArr = f127753e;
        y90 y90Var2 = (y90) vh1Var.getValue(this, kPropertyArr[0]);
        if (y90Var2 != null) {
            y90Var2.m143115q();
            this.f127754a.m143616c(y90Var2.m142779e());
        }
        if (!this.f127754a.m143615b() || (y90Var = (y90) this.f127756c.getValue(this, kPropertyArr[0])) == null) {
            return;
        }
        this.f127754a.m143614b(y90Var.m142779e(), MapsKt.m151206k());
        y90Var.mo135790a(this.f127755b.m134919a());
    }
}
