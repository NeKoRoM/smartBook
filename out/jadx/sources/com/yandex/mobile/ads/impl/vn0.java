package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class vn0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final oa2 f160017a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vh0 f160018b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vn0$a */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class C22639a implements InterfaceC22709wq {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final InterfaceC22640b f160019a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final WeakReference<ViewGroup> f160020b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final WeakReference<List<g42>> f160021c;

        public C22639a(@NotNull ViewGroup viewGroup, @NotNull List<g42> friendlyOverlays, @NotNull InterfaceC22640b instreamAdLoadListener) {
            Intrinsics.m151744j(viewGroup, "viewGroup");
            Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
            Intrinsics.m151744j(instreamAdLoadListener, "instreamAdLoadListener");
            this.f160019a = instreamAdLoadListener;
            this.f160020b = new WeakReference<>(viewGroup);
            this.f160021c = new WeakReference<>(friendlyOverlays);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22709wq
        /* JADX INFO: renamed from: a */
        public final void mo134399a(@NotNull C22458sq instreamAd) {
            Intrinsics.m151744j(instreamAd, "instreamAd");
            ViewGroup viewGroup = this.f160020b.get();
            List<g42> listN = this.f160021c.get();
            if (listN == null) {
                listN = CollectionsKt.m151042n();
            }
            if (viewGroup != null) {
                this.f160019a.mo141438a(viewGroup, listN, instreamAd);
            } else {
                this.f160019a.mo141439a("Ad was received but there's no view group to display it");
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22709wq
        public final void onInstreamAdFailedToLoad(@NotNull String reason) {
            Intrinsics.m151744j(reason, "reason");
            this.f160019a.mo141439a(reason);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vn0$b */
    /* JADX INFO: loaded from: classes4.dex */
    public interface InterfaceC22640b {
        /* JADX INFO: renamed from: a */
        void mo141438a(@NotNull ViewGroup viewGroup, @NotNull List<g42> list, @NotNull C22458sq c22458sq);

        /* JADX INFO: renamed from: a */
        void mo141439a(@NotNull String str);
    }

    @JvmOverloads
    public vn0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull oa2 vmapRequestConfig, @NotNull vh0 instreamAdLoadingController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(vmapRequestConfig, "vmapRequestConfig");
        Intrinsics.m151744j(instreamAdLoadingController, "instreamAdLoadingController");
        this.f160017a = vmapRequestConfig;
        this.f160018b = instreamAdLoadingController;
    }

    /* JADX INFO: renamed from: a */
    public final void m142100a() {
        this.f160018b.m142007a((InterfaceC22709wq) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m142101a(@NotNull ViewGroup adViewGroup, @NotNull List<g42> friendlyOverlays, @NotNull InterfaceC22640b loadListener) {
        Intrinsics.m151744j(adViewGroup, "adViewGroup");
        Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
        Intrinsics.m151744j(loadListener, "loadListener");
        C22639a c22639a = new C22639a(adViewGroup, friendlyOverlays, loadListener);
        vh0 vh0Var = this.f160018b;
        vh0Var.m142007a(c22639a);
        vh0Var.m142005a(this.f160017a);
    }
}
