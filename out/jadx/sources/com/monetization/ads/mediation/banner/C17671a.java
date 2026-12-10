package com.monetization.ads.mediation.banner;

import android.content.Context;
import android.view.View;
import com.monetization.ads.mediation.base.MediatedAdRequestError;
import com.yandex.mobile.ads.impl.C21409ch;
import com.yandex.mobile.ads.impl.C22170o9;
import com.yandex.mobile.ads.impl.C22224p3;
import com.yandex.mobile.ads.impl.cg0;
import com.yandex.mobile.ads.impl.vh1;
import com.yandex.mobile.ads.impl.wh1;
import com.yandex.mobile.ads.impl.zs0;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.monetization.ads.mediation.banner.a */
/* JADX INFO: loaded from: classes13.dex */
public final class C17671a implements MediatedBannerAdapter.MediatedBannerAdapterListener {

    /* JADX INFO: renamed from: f */
    static final /* synthetic */ KProperty<Object>[] f127718f = {C22170o9.m139387a(C17671a.class, "loadController", "getLoadController()Lcom/monetization/ads/banner/BannerAdLoadController;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zs0<MediatedBannerAdapter, MediatedBannerAdapter.MediatedBannerAdapterListener> f127719a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C17674d f127720b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final cg0 f127721c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final vh1 f127722d;

    /* JADX INFO: renamed from: e */
    private boolean f127723e;

    /* JADX INFO: renamed from: com.monetization.ads.mediation.banner.a$a */
    /* JADX INFO: loaded from: classes5.dex */
    private final class a implements C17674d.a {
        public a() {
        }

        @Override // com.monetization.ads.mediation.banner.C17674d.a
        /* JADX INFO: renamed from: a */
        public final void mo116364a() {
            C21409ch c21409chM116360a = C17671a.this.m116360a();
            if (c21409chM116360a != null) {
                C17671a.this.f127719a.m143616c(c21409chM116360a.m134474j());
            }
            if (C17671a.this.f127719a.m143615b()) {
                C17671a.m116363c(C17671a.this);
            }
        }
    }

    public /* synthetic */ C17671a(C21409ch c21409ch, zs0 zs0Var, C17674d c17674d) {
        this(c21409ch, zs0Var, c17674d, new cg0(zs0Var));
    }

    public C17671a(@NotNull C21409ch loadController, @NotNull zs0<MediatedBannerAdapter, MediatedBannerAdapter.MediatedBannerAdapterListener> mediatedAdController, @NotNull C17674d mediatedContentViewPublisher, @NotNull cg0 impressionDataProvider) {
        Intrinsics.m151744j(loadController, "loadController");
        Intrinsics.m151744j(mediatedAdController, "mediatedAdController");
        Intrinsics.m151744j(mediatedContentViewPublisher, "mediatedContentViewPublisher");
        Intrinsics.m151744j(impressionDataProvider, "impressionDataProvider");
        this.f127719a = mediatedAdController;
        this.f127720b = mediatedContentViewPublisher;
        this.f127721c = impressionDataProvider;
        this.f127722d = wh1.m142438a(loadController);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final C21409ch m116360a() {
        return (C21409ch) this.f127722d.getValue(this, f127718f[0]);
    }

    /* JADX INFO: renamed from: c */
    public static final void m116363c(C17671a c17671a) {
        C21409ch c21409chM116360a = c17671a.m116360a();
        if (c21409chM116360a != null) {
            c17671a.f127719a.m143614b(c21409chM116360a.m134474j(), MapsKt.m151206k());
            c21409chM116360a.mo134931a(c17671a.f127721c.m134919a());
        }
    }

    @Override // com.monetization.ads.mediation.banner.MediatedBannerAdapter.MediatedBannerAdapterListener
    public final void onAdClicked() {
        C21409ch c21409chM116360a = m116360a();
        if (c21409chM116360a != null) {
            this.f127719a.m143611a(c21409chM116360a.m134474j(), MapsKt.m151206k());
        }
    }

    @Override // com.monetization.ads.mediation.banner.MediatedBannerAdapter.MediatedBannerAdapterListener
    public final void onAdFailedToLoad(@NotNull MediatedAdRequestError adRequestError) {
        Intrinsics.m151744j(adRequestError, "adRequestError");
        C21409ch c21409chM116360a = m116360a();
        if (c21409chM116360a != null) {
            Context contextM134474j = c21409chM116360a.m134474j();
            C22224p3 c22224p3 = new C22224p3(adRequestError.getCode(), adRequestError.getDescription(), adRequestError.getDescription(), null);
            if (this.f127723e) {
                this.f127719a.m143609a(contextM134474j, c22224p3, this);
            } else {
                this.f127719a.m143613b(contextM134474j, c22224p3, this);
            }
        }
    }

    @Override // com.monetization.ads.mediation.banner.MediatedBannerAdapter.MediatedBannerAdapterListener
    public final void onAdImpression() {
        C21409ch c21409chM116360a;
        if (this.f127719a.m143615b() || (c21409chM116360a = m116360a()) == null) {
            return;
        }
        this.f127719a.m143614b(c21409chM116360a.m134474j(), MapsKt.m151206k());
        c21409chM116360a.mo134931a(this.f127721c.m134919a());
    }

    @Override // com.monetization.ads.mediation.banner.MediatedBannerAdapter.MediatedBannerAdapterListener
    public final void onAdLeftApplication() {
        C21409ch c21409chM116360a = m116360a();
        if (c21409chM116360a != null) {
            c21409chM116360a.onLeftApplication();
        }
    }

    @Override // com.monetization.ads.mediation.banner.MediatedBannerAdapter.MediatedBannerAdapterListener
    public final void onAdLoaded(@NotNull View view) {
    }
}
