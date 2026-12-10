package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class nl1 extends y90<nl1> {

    /* JADX INFO: renamed from: t */
    @NotNull
    private final ng1 f155949t;

    /* JADX INFO: renamed from: u */
    @NotNull
    private final in1 f155950u;

    /* JADX INFO: renamed from: v */
    @Nullable
    private final zl1 f155951v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl1(@NotNull Context context, @NotNull C21976l7<String> adResponse, @NotNull C21645g3 adConfiguration, @NotNull c90<nl1> fullScreenController, @NotNull ng1 proxyRewardedListener, @NotNull am1 rewardedExecutorProvider, @NotNull oc0 htmlAdResponseReportManager, @NotNull v80 fullScreenAdVisibilityValidator, @NotNull in1 sdkAdapterReporter) {
        super(context, adResponse, adConfiguration, fullScreenAdVisibilityValidator, fullScreenController, new C22226p4());
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(fullScreenController, "fullScreenController");
        Intrinsics.m151744j(proxyRewardedListener, "proxyRewardedListener");
        Intrinsics.m151744j(rewardedExecutorProvider, "rewardedExecutorProvider");
        Intrinsics.m151744j(htmlAdResponseReportManager, "htmlAdResponseReportManager");
        Intrinsics.m151744j(fullScreenAdVisibilityValidator, "fullScreenAdVisibilityValidator");
        Intrinsics.m151744j(sdkAdapterReporter, "sdkAdapterReporter");
        this.f155949t = proxyRewardedListener;
        this.f155950u = sdkAdapterReporter;
        this.f155951v = rewardedExecutorProvider.m134029a(context, adResponse, adConfiguration);
        htmlAdResponseReportManager.m139404a(adResponse);
        htmlAdResponseReportManager.m139403a(adConfiguration);
    }

    @Override // com.yandex.mobile.ads.impl.y90, com.yandex.mobile.ads.impl.az1, com.yandex.mobile.ads.impl.InterfaceC21837j3
    /* JADX INFO: renamed from: a */
    public final void mo134130a(int i3, @Nullable Bundle bundle) {
        if (i3 == 13) {
            m139191r();
        } else {
            super.mo134130a(i3, bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m139190a(@NotNull mg1 listener) {
        Intrinsics.m151744j(listener, "listener");
        m143112a((m90) listener);
        this.f155949t.m139124a(listener);
    }

    @Override // com.yandex.mobile.ads.impl.y90
    /* JADX INFO: renamed from: o */
    public final y90 mo136243o() {
        return this;
    }

    /* JADX INFO: renamed from: r */
    public final void m139191r() {
        this.f155950u.m137554b(m142779e(), m142778d());
        zl1 zl1Var = this.f155951v;
        if (zl1Var != null) {
            zl1Var.mo142796a();
        }
    }
}
