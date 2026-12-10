package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.common.AdImpressionData;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class k01 implements j20, eg0.InterfaceC21545a {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final m01 f154355a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22032m0 f154356b;

    public /* synthetic */ k01(Context context, C21645g3 c21645g3, C21976l7 c21976l7) {
        m01 m01Var = new m01();
        this(context, c21645g3, c21976l7, m01Var, new C22032m0(context, c21645g3, c21976l7, m01Var));
    }

    @JvmOverloads
    public k01(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C21976l7<?> adResponse, @NotNull m01 nativeAdEventListenerController, @NotNull C22032m0 activityInteractionControllerWrapper) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeAdEventListenerController, "nativeAdEventListenerController");
        Intrinsics.m151744j(activityInteractionControllerWrapper, "activityInteractionControllerWrapper");
        this.f154355a = nativeAdEventListenerController;
        this.f154356b = activityInteractionControllerWrapper;
    }

    @Override // com.yandex.mobile.ads.impl.j20
    /* JADX INFO: renamed from: a */
    public final void mo137676a() {
        this.f154355a.m138703a();
    }

    @Override // com.yandex.mobile.ads.impl.eg0.InterfaceC21545a
    /* JADX INFO: renamed from: a */
    public final void mo135790a(@Nullable AdImpressionData adImpressionData) {
        this.f154355a.m138704a(adImpressionData);
    }

    /* JADX INFO: renamed from: a */
    public final void m137889a(@NotNull fn0 link) {
        Intrinsics.m151744j(link, "link");
        this.f154356b.m138687a(link.m136248c());
    }

    /* JADX INFO: renamed from: a */
    public final void m137890a(@Nullable InterfaceC21624fr interfaceC21624fr) {
        this.f154355a.m138705a(interfaceC21624fr);
    }

    /* JADX INFO: renamed from: a */
    public final void m137891a(@NotNull r21 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f154356b.m138688a(reportParameterManager);
    }

    /* JADX INFO: renamed from: b */
    public final void m137892b() {
        dl0.m135495a(new Object[0]);
        this.f154356b.m138686a();
    }

    /* JADX INFO: renamed from: c */
    public final void m137893c() {
        this.f154356b.m138692e();
    }

    /* JADX INFO: renamed from: d */
    public final void m137894d() {
        this.f154355a.onLeftApplication();
        this.f154356b.m138691d();
    }

    /* JADX INFO: renamed from: e */
    public final void m137895e() {
        this.f154355a.onLeftApplication();
        this.f154356b.m138693f();
    }

    /* JADX INFO: renamed from: f */
    public final void m137896f() {
        this.f154356b.m138689b();
    }

    /* JADX INFO: renamed from: g */
    public final void m137897g() {
        this.f154355a.onLeftApplication();
        this.f154356b.m138690c();
    }
}
