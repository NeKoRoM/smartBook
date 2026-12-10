package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class wh0 implements ji0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final xh0 f160534a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final gw1 f160535b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22874z4 f160536c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ki0 f160537d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final o42 f160538e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ii0 f160539f;

    public wh0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull xh0 itemFinishedListener, @NotNull gw1 strongReferenceKeepingManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(itemFinishedListener, "itemFinishedListener");
        Intrinsics.m151744j(strongReferenceKeepingManager, "strongReferenceKeepingManager");
        this.f160534a = itemFinishedListener;
        this.f160535b = strongReferenceKeepingManager;
        C22874z4 c22874z4 = new C22874z4();
        this.f160536c = c22874z4;
        ki0 ki0Var = new ki0(context, new C21645g3(EnumC21747hq.f153296i, sdkEnvironmentModule), c22874z4, this);
        this.f160537d = ki0Var;
        o42 o42Var = new o42(context, sdkEnvironmentModule, c22874z4);
        this.f160538e = o42Var;
        this.f160539f = new ii0(context, sdkEnvironmentModule, o42Var, ki0Var);
    }

    @Override // com.yandex.mobile.ads.impl.ji0
    /* JADX INFO: renamed from: a */
    public final void mo137786a() {
        this.f160534a.mo142006a(this);
        this.f160535b.m136854a(hm0.f153260b, this);
    }

    /* JADX INFO: renamed from: a */
    public final void m142435a(@NotNull oa2 requestConfig) {
        Intrinsics.m151744j(requestConfig, "requestConfig");
        this.f160535b.m136855b(hm0.f153260b, this);
        this.f160537d.m138227a(requestConfig);
        C22874z4 c22874z4 = this.f160536c;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161258e;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4.m143499a(adLoadingPhaseType, null);
        this.f160538e.m139353a(requestConfig, this.f160539f);
    }

    /* JADX INFO: renamed from: a */
    public final void m142436a(@Nullable InterfaceC22709wq interfaceC22709wq) {
        this.f160537d.m138228a(interfaceC22709wq);
    }
}
