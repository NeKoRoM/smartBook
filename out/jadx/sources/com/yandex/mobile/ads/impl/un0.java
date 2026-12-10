package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class un0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final oa2 f159313a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vh0 f159314b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.un0$a */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class C22570a implements InterfaceC22709wq {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final InterfaceC22571b f159315a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final WeakReference<ViewGroup> f159316b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final WeakReference<List<g42>> f159317c;

        public C22570a(@NotNull ViewGroup viewGroup, @NotNull List<g42> friendlyOverlays, @NotNull InterfaceC22571b instreamAdLoadListener) {
            Intrinsics.m151744j(viewGroup, "viewGroup");
            Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
            Intrinsics.m151744j(instreamAdLoadListener, "instreamAdLoadListener");
            this.f159315a = instreamAdLoadListener;
            this.f159316b = new WeakReference<>(viewGroup);
            this.f159317c = new WeakReference<>(friendlyOverlays);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22709wq
        /* JADX INFO: renamed from: a */
        public final void mo134399a(@NotNull C22458sq instreamAd) {
            Intrinsics.m151744j(instreamAd, "instreamAd");
            ViewGroup viewGroup = this.f159316b.get();
            List<g42> listN = this.f159317c.get();
            if (listN == null) {
                listN = CollectionsKt.m151042n();
            }
            if (viewGroup != null) {
                this.f159315a.mo141104a(viewGroup, listN, instreamAd);
            } else {
                this.f159315a.mo141105a("Ad was received but there's no view group to display it");
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22709wq
        public final void onInstreamAdFailedToLoad(@NotNull String reason) {
            Intrinsics.m151744j(reason, "reason");
            this.f159315a.mo141105a(reason);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.un0$b */
    /* JADX INFO: loaded from: classes9.dex */
    public interface InterfaceC22571b {
        /* JADX INFO: renamed from: a */
        void mo141104a(@NotNull ViewGroup viewGroup, @NotNull List<g42> list, @NotNull C22458sq c22458sq);

        /* JADX INFO: renamed from: a */
        void mo141105a(@NotNull String str);
    }

    @JvmOverloads
    public un0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull oa2 vmapRequestConfig, @NotNull vh0 instreamAdLoadingController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(vmapRequestConfig, "vmapRequestConfig");
        Intrinsics.m151744j(instreamAdLoadingController, "instreamAdLoadingController");
        this.f159313a = vmapRequestConfig;
        this.f159314b = instreamAdLoadingController;
    }

    /* JADX INFO: renamed from: a */
    public final void m141494a() {
        this.f159314b.m142007a((InterfaceC22709wq) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m141495a(@NotNull ViewGroup adViewGroup, @NotNull List<g42> friendlyOverlays, @NotNull InterfaceC22571b loadListener) {
        Intrinsics.m151744j(adViewGroup, "adViewGroup");
        Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
        Intrinsics.m151744j(loadListener, "loadListener");
        C22570a c22570a = new C22570a(adViewGroup, friendlyOverlays, loadListener);
        vh0 vh0Var = this.f159314b;
        vh0Var.m142007a(c22570a);
        vh0Var.m142005a(this.f159313a);
    }
}
