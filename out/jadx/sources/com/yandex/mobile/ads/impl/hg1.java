package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class hg1 implements j90<C22826yd> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Handler f153201a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21311b5 f153202b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21667ge f153203c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private InterfaceC21950kq f153204d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private InterfaceC22672w4 f153205e;

    public hg1(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C22874z4 adLoadingPhasesManager, @NotNull Handler handler, @NotNull C21311b5 adLoadingResultReporter, @NotNull C21667ge appOpenAdShowApiControllerFactory) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(handler, "handler");
        Intrinsics.m151744j(adLoadingResultReporter, "adLoadingResultReporter");
        Intrinsics.m151744j(appOpenAdShowApiControllerFactory, "appOpenAdShowApiControllerFactory");
        this.f153201a = handler;
        this.f153202b = adLoadingResultReporter;
        this.f153203c = appOpenAdShowApiControllerFactory;
    }

    public /* synthetic */ hg1(Context context, C21645g3 c21645g3, C22874z4 c22874z4, l90 l90Var) {
        this(context, c21645g3, c22874z4, new Handler(Looper.getMainLooper()), new C21311b5(context, c21645g3, c22874z4), new C21667ge(context, l90Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m136998a(hg1 this$0, C21598fe appOpenAdApiController) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(appOpenAdApiController, "$appOpenAdApiController");
        InterfaceC21950kq interfaceC21950kq = this$0.f153204d;
        if (interfaceC21950kq != null) {
            interfaceC21950kq.mo135492a(appOpenAdApiController);
        }
        InterfaceC22672w4 interfaceC22672w4 = this$0.f153205e;
        if (interfaceC22672w4 != null) {
            interfaceC22672w4.mo133931a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m136999a(hg1 this$0, C22224p3 error) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(error, "$error");
        InterfaceC21950kq interfaceC21950kq = this$0.f153204d;
        if (interfaceC21950kq != null) {
            interfaceC21950kq.mo135493a(error);
        }
        InterfaceC22672w4 interfaceC22672w4 = this$0.f153205e;
        if (interfaceC22672w4 != null) {
            interfaceC22672w4.mo133931a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137002a(@NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f153202b.m134216a(new C22607v6(adConfiguration));
    }

    /* JADX INFO: renamed from: a */
    public final void m137003a(@Nullable InterfaceC21950kq interfaceC21950kq) {
        this.f153204d = interfaceC21950kq;
    }

    /* JADX INFO: renamed from: a */
    public final void m137004a(@NotNull oc0 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f153202b.m134215a(reportParameterManager);
    }

    @Override // com.yandex.mobile.ads.impl.j90
    /* JADX INFO: renamed from: a */
    public final void mo137005a(@NotNull final C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        this.f153202b.m134217a(error.m139731c());
        this.f153201a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.bl2
            @Override // java.lang.Runnable
            public final void run() {
                hg1.m136999a(this.f150474b, error);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m137006a(@NotNull InterfaceC22672w4 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f153205e = listener;
    }

    @Override // com.yandex.mobile.ads.impl.j90
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void mo137007a(@NotNull C22826yd ad) {
        Intrinsics.m151744j(ad, "ad");
        this.f153202b.m134214a();
        final C21598fe c21598feM136675a = this.f153203c.m136675a(ad);
        this.f153201a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.cl2
            @Override // java.lang.Runnable
            public final void run() {
                hg1.m136998a(this.f151063b, c21598feM136675a);
            }
        });
    }
}
