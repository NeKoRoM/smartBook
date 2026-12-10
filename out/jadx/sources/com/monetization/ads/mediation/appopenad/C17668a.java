package com.monetization.ads.mediation.appopenad;

import com.monetization.ads.mediation.base.MediatedAdRequestError;
import com.yandex.mobile.ads.impl.C22224p3;
import com.yandex.mobile.ads.impl.cg0;
import com.yandex.mobile.ads.impl.i90;
import com.yandex.mobile.ads.impl.y90;
import com.yandex.mobile.ads.impl.zs0;
import java.lang.ref.WeakReference;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.monetization.ads.mediation.appopenad.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C17668a<T extends y90<T>> implements MediatedAppOpenAdAdapter.MediatedAppOpenAdAdapterListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zs0<MediatedAppOpenAdAdapter, MediatedAppOpenAdAdapter.MediatedAppOpenAdAdapterListener> f127709a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final WeakReference<i90<T>> f127710b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private WeakReference<y90<T>> f127711c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final cg0 f127712d;

    public C17668a(@NotNull i90<T> loadController, @NotNull zs0<MediatedAppOpenAdAdapter, MediatedAppOpenAdAdapter.MediatedAppOpenAdAdapterListener> mediatedAdController) {
        Intrinsics.m151744j(loadController, "loadController");
        Intrinsics.m151744j(mediatedAdController, "mediatedAdController");
        this.f127709a = mediatedAdController;
        this.f127710b = new WeakReference<>(loadController);
        this.f127711c = new WeakReference<>(null);
        this.f127712d = new cg0(mediatedAdController);
    }

    /* JADX INFO: renamed from: a */
    public final void m116353a(@NotNull y90<T> controller) {
        Intrinsics.m151744j(controller, "controller");
        this.f127711c = new WeakReference<>(controller);
    }

    @Override // com.monetization.ads.mediation.appopenad.MediatedAppOpenAdAdapter.MediatedAppOpenAdAdapterListener
    public final void onAdImpression() {
        y90<T> y90Var;
        if (this.f127709a.m143615b() || (y90Var = this.f127711c.get()) == null) {
            return;
        }
        this.f127709a.m143614b(y90Var.m142779e(), MapsKt.m151206k());
        y90Var.mo135790a(this.f127712d.m134919a());
    }

    @Override // com.monetization.ads.mediation.appopenad.MediatedAppOpenAdAdapter.MediatedAppOpenAdAdapterListener
    public final void onAppOpenAdClicked() {
        y90<T> y90Var = this.f127711c.get();
        if (y90Var != null) {
            this.f127709a.m143611a(y90Var.m142779e(), MapsKt.m151206k());
        }
    }

    @Override // com.monetization.ads.mediation.appopenad.MediatedAppOpenAdAdapter.MediatedAppOpenAdAdapterListener
    public final void onAppOpenAdDismissed() {
        y90<T> y90Var = this.f127711c.get();
        if (y90Var != null) {
            y90Var.m143114p();
        }
    }

    @Override // com.monetization.ads.mediation.appopenad.MediatedAppOpenAdAdapter.MediatedAppOpenAdAdapterListener
    public final void onAppOpenAdFailedToLoad(@NotNull MediatedAdRequestError error) {
        Intrinsics.m151744j(error, "error");
        i90<T> i90Var = this.f127710b.get();
        if (i90Var != null) {
            this.f127709a.m143613b(i90Var.m134474j(), new C22224p3(error.getCode(), error.getDescription(), error.getDescription(), null), this);
        }
    }

    @Override // com.monetization.ads.mediation.appopenad.MediatedAppOpenAdAdapter.MediatedAppOpenAdAdapterListener
    public final void onAppOpenAdLeftApplication() {
        y90<T> y90Var = this.f127711c.get();
        if (y90Var != null) {
            y90Var.onLeftApplication();
        }
    }

    @Override // com.monetization.ads.mediation.appopenad.MediatedAppOpenAdAdapter.MediatedAppOpenAdAdapterListener
    public final void onAppOpenAdLoaded() {
    }

    @Override // com.monetization.ads.mediation.appopenad.MediatedAppOpenAdAdapter.MediatedAppOpenAdAdapterListener
    public final void onAppOpenAdShown() {
        y90<T> y90Var;
        y90<T> y90Var2 = this.f127711c.get();
        if (y90Var2 != null) {
            y90Var2.m143115q();
            this.f127709a.m143616c(y90Var2.m142779e());
        }
        if (!this.f127709a.m143615b() || (y90Var = this.f127711c.get()) == null) {
            return;
        }
        this.f127709a.m143614b(y90Var.m142779e(), MapsKt.m151206k());
        y90Var.mo135790a(this.f127712d.m134919a());
    }
}
