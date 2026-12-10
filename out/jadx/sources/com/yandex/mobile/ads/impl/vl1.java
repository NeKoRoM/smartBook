package com.yandex.mobile.ads.impl;

import com.monetization.ads.mediation.base.MediatedAdRequestError;
import com.monetization.ads.mediation.rewarded.MediatedReward;
import com.monetization.ads.mediation.rewarded.MediatedRewardedAdapter;
import com.monetization.ads.mediation.rewarded.MediatedRewardedAdapterListener;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class vl1 implements MediatedRewardedAdapterListener {

    /* JADX INFO: renamed from: e */
    static final /* synthetic */ KProperty<Object>[] f159949e = {Reflection.m151771f(new MutablePropertyReference1Impl(vl1.class, "contentController", "getContentController()Lcom/monetization/ads/rewarded/content/RewardedAdContentController;", 0)), C22170o9.m139387a(vl1.class, "loadController", "getLoadController()Lcom/monetization/ads/fullscreen/FullScreenLoadController;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zs0<MediatedRewardedAdapter, MediatedRewardedAdapterListener> f159950a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final cg0 f159951b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vh1 f159952c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final vh1 f159953d;

    public /* synthetic */ vl1(i90 i90Var, zs0 zs0Var) {
        this(i90Var, zs0Var, new cg0(zs0Var));
    }

    public vl1(@NotNull i90<nl1> loadController, @NotNull zs0<MediatedRewardedAdapter, MediatedRewardedAdapterListener> mediatedAdController, @NotNull cg0 impressionDataProvider) {
        Intrinsics.m151744j(loadController, "loadController");
        Intrinsics.m151744j(mediatedAdController, "mediatedAdController");
        Intrinsics.m151744j(impressionDataProvider, "impressionDataProvider");
        this.f159950a = mediatedAdController;
        this.f159951b = impressionDataProvider;
        this.f159952c = wh1.m142438a(null);
        this.f159953d = wh1.m142438a(loadController);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final nl1 m142067a() {
        return (nl1) this.f159952c.getValue(this, f159949e[0]);
    }

    /* JADX INFO: renamed from: a */
    public final void m142068a(@Nullable nl1 nl1Var) {
        this.f159952c.setValue(this, f159949e[0], nl1Var);
    }

    @Override // com.monetization.ads.mediation.rewarded.MediatedRewardedAdapterListener
    public final void onAdImpression() {
        nl1 nl1VarM142067a;
        if (this.f159950a.m143615b() || (nl1VarM142067a = m142067a()) == null) {
            return;
        }
        this.f159950a.m143614b(nl1VarM142067a.m142779e(), MapsKt.m151206k());
        nl1VarM142067a.mo135790a(this.f159951b.m134919a());
    }

    @Override // com.monetization.ads.mediation.rewarded.MediatedRewardedAdapterListener
    public final void onRewarded(@Nullable MediatedReward mediatedReward) {
        nl1 nl1VarM142067a = m142067a();
        if (nl1VarM142067a != null) {
            this.f159950a.m143608a(nl1VarM142067a.m142779e(), nl1VarM142067a.m142778d());
            nl1VarM142067a.m139191r();
        }
    }

    @Override // com.monetization.ads.mediation.rewarded.MediatedRewardedAdapterListener
    public final void onRewardedAdClicked() {
        nl1 nl1VarM142067a = m142067a();
        if (nl1VarM142067a != null) {
            this.f159950a.m143611a(nl1VarM142067a.m142779e(), MapsKt.m151206k());
        }
    }

    @Override // com.monetization.ads.mediation.rewarded.MediatedRewardedAdapterListener
    public final void onRewardedAdDismissed() {
        nl1 nl1VarM142067a = m142067a();
        if (nl1VarM142067a != null) {
            nl1VarM142067a.m143114p();
        }
    }

    @Override // com.monetization.ads.mediation.rewarded.MediatedRewardedAdapterListener
    public final void onRewardedAdFailedToLoad(@NotNull MediatedAdRequestError error) {
        Intrinsics.m151744j(error, "error");
        i90 i90Var = (i90) this.f159953d.getValue(this, f159949e[1]);
        if (i90Var != null) {
            this.f159950a.m143613b(i90Var.m134474j(), new C22224p3(error.getCode(), error.getDescription(), error.getDescription(), null), this);
        }
    }

    @Override // com.monetization.ads.mediation.rewarded.MediatedRewardedAdapterListener
    public final void onRewardedAdLeftApplication() {
        nl1 nl1VarM142067a = m142067a();
        if (nl1VarM142067a != null) {
            nl1VarM142067a.onLeftApplication();
        }
    }

    @Override // com.monetization.ads.mediation.rewarded.MediatedRewardedAdapterListener
    public final void onRewardedAdLoaded() {
    }

    @Override // com.monetization.ads.mediation.rewarded.MediatedRewardedAdapterListener
    public final void onRewardedAdShown() {
        nl1 nl1VarM142067a;
        nl1 nl1VarM142067a2 = m142067a();
        if (nl1VarM142067a2 != null) {
            nl1VarM142067a2.m143115q();
            this.f159950a.m143616c(nl1VarM142067a2.m142779e());
        }
        if (!this.f159950a.m143615b() || (nl1VarM142067a = m142067a()) == null) {
            return;
        }
        this.f159950a.m143614b(nl1VarM142067a.m142779e(), MapsKt.m151206k());
        nl1VarM142067a.mo135790a(this.f159951b.m134919a());
    }
}
