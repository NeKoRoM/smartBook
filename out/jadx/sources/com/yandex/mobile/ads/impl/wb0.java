package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class wb0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final yb0 f160471a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21643g2 f160472b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final dc0 f160473c;

    public /* synthetic */ wb0(Context context) {
        yb0 yb0Var = new yb0();
        int i3 = C21643g2.f152612e;
        this(context, yb0Var, C21643g2.a.m136537a(context), new dc0(context));
    }

    public wb0(@NotNull Context context, @NotNull yb0 hostAccessAdBlockerDetector, @NotNull C21643g2 adBlockerStateStorageManager, @NotNull dc0 hostAccessCheckerFactory) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(hostAccessAdBlockerDetector, "hostAccessAdBlockerDetector");
        Intrinsics.m151744j(adBlockerStateStorageManager, "adBlockerStateStorageManager");
        Intrinsics.m151744j(hostAccessCheckerFactory, "hostAccessCheckerFactory");
        this.f160471a = hostAccessAdBlockerDetector;
        this.f160472b = adBlockerStateStorageManager;
        this.f160473c = hostAccessCheckerFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m142381a(wb0 this$0, EnumC22870z1 requestPolicy, InterfaceC22725x1 adBlockerDetectorListener, Boolean bool) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(requestPolicy, "$requestPolicy");
        Intrinsics.m151744j(adBlockerDetectorListener, "$adBlockerDetectorListener");
        this$0.f160472b.m136536a(bool, requestPolicy);
        adBlockerDetectorListener.mo141272a();
    }

    /* JADX INFO: renamed from: a */
    public final void m142383a(@NotNull final InterfaceC22725x1 adBlockerDetectorListener, @NotNull final EnumC22870z1 requestPolicy) {
        Intrinsics.m151744j(adBlockerDetectorListener, "adBlockerDetectorListener");
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        this.f160471a.m143138a(new zb0() { // from class: com.yandex.mobile.ads.impl.iw2
            @Override // com.yandex.mobile.ads.impl.zb0
            /* JADX INFO: renamed from: a */
            public final void mo137605a(Boolean bool) {
                wb0.m142381a(this.f153947a, requestPolicy, adBlockerDetectorListener, bool);
            }
        }, this.f160473c.m135353a(requestPolicy));
    }
}
