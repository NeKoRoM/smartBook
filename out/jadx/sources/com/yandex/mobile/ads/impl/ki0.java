package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ki0 implements ii0.InterfaceC21799a {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22874z4 f154664a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ji0 f154665b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Handler f154666c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21311b5 f154667d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private InterfaceC22709wq f154668e;

    public /* synthetic */ ki0(Context context, C21645g3 c21645g3, C22874z4 c22874z4, ji0 ji0Var) {
        this(context, c21645g3, c22874z4, ji0Var, new Handler(Looper.getMainLooper()), new C21311b5(context, c21645g3, c22874z4));
    }

    public ki0(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C22874z4 adLoadingPhasesManager, @NotNull ji0 requestFinishedListener, @NotNull Handler handler, @NotNull C21311b5 adLoadingResultReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(requestFinishedListener, "requestFinishedListener");
        Intrinsics.m151744j(handler, "handler");
        Intrinsics.m151744j(adLoadingResultReporter, "adLoadingResultReporter");
        this.f154664a = adLoadingPhasesManager;
        this.f154665b = requestFinishedListener;
        this.f154666c = handler;
        this.f154667d = adLoadingResultReporter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138223a(ki0 this$0, C22458sq instreamAd) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(instreamAd, "$instreamAd");
        InterfaceC22709wq interfaceC22709wq = this$0.f154668e;
        if (interfaceC22709wq != null) {
            interfaceC22709wq.mo134399a(instreamAd);
        }
        this$0.f154665b.mo137786a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138224a(ki0 this$0, String error) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(error, "$error");
        InterfaceC22709wq interfaceC22709wq = this$0.f154668e;
        if (interfaceC22709wq != null) {
            interfaceC22709wq.onInstreamAdFailedToLoad(error);
        }
        this$0.f154665b.mo137786a();
    }

    /* JADX INFO: renamed from: a */
    public final void m138227a(@NotNull oa2 requestConfig) {
        Intrinsics.m151744j(requestConfig, "requestConfig");
        this.f154667d.m134216a(new lk0(requestConfig));
    }

    @Override // com.yandex.mobile.ads.impl.ii0.InterfaceC21799a
    /* JADX INFO: renamed from: a */
    public final void mo137488a(@NotNull final C22458sq instreamAd) {
        Intrinsics.m151744j(instreamAd, "instreamAd");
        C22478t3.m140945a(EnumC21747hq.f153296i.m137087a());
        this.f154664a.m143497a(EnumC22809y4.f161258e);
        this.f154667d.m134214a();
        this.f154666c.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.xm2
            @Override // java.lang.Runnable
            public final void run() {
                ki0.m138223a(this.f161002b, instreamAd);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m138228a(@Nullable InterfaceC22709wq interfaceC22709wq) {
        this.f154668e = interfaceC22709wq;
    }

    @Override // com.yandex.mobile.ads.impl.ii0.InterfaceC21799a
    /* JADX INFO: renamed from: a */
    public final void mo137489a(@NotNull final String error) {
        Intrinsics.m151744j(error, "error");
        this.f154664a.m143497a(EnumC22809y4.f161258e);
        this.f154667d.m134217a(error);
        this.f154666c.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ym2
            @Override // java.lang.Runnable
            public final void run() {
                ki0.m138224a(this.f161486b, error);
            }
        });
    }
}
