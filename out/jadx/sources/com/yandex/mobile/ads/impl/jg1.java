package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class jg1 implements j90<fl0> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ml0 f154199a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Handler f154200b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21311b5 f154201c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private InterfaceC21422cr f154202d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private InterfaceC22672w4 f154203e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private String f154204f;

    public /* synthetic */ jg1(Context context, C21645g3 c21645g3, C22874z4 c22874z4, ml0 ml0Var) {
        this(context, c21645g3, c22874z4, ml0Var, new Handler(Looper.getMainLooper()), new C21311b5(context, c21645g3, c22874z4));
    }

    public jg1(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C22874z4 adLoadingPhasesManager, @NotNull ml0 adShowApiControllerFactory, @NotNull Handler handler, @NotNull C21311b5 adLoadingResultReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(adShowApiControllerFactory, "adShowApiControllerFactory");
        Intrinsics.m151744j(handler, "handler");
        Intrinsics.m151744j(adLoadingResultReporter, "adLoadingResultReporter");
        this.f154199a = adShowApiControllerFactory;
        this.f154200b = handler;
        this.f154201c = adLoadingResultReporter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137766a(jg1 this$0, ll0 interstitial) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(interstitial, "$interstitial");
        InterfaceC21422cr interfaceC21422cr = this$0.f154202d;
        if (interfaceC21422cr != null) {
            interfaceC21422cr.mo135009a(interstitial);
        }
        InterfaceC22672w4 interfaceC22672w4 = this$0.f154203e;
        if (interfaceC22672w4 != null) {
            interfaceC22672w4.mo133931a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137767a(jg1 this$0, C22224p3 requestError) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(requestError, "$requestError");
        InterfaceC21422cr interfaceC21422cr = this$0.f154202d;
        if (interfaceC21422cr != null) {
            interfaceC21422cr.mo135010a(requestError);
        }
        InterfaceC22672w4 interfaceC22672w4 = this$0.f154203e;
        if (interfaceC22672w4 != null) {
            interfaceC22672w4.mo133931a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137770a(@Nullable InterfaceC21422cr interfaceC21422cr) {
        this.f154202d = interfaceC21422cr;
    }

    @Override // com.yandex.mobile.ads.impl.j90
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void mo137007a(@NotNull fl0 ad) {
        Intrinsics.m151744j(ad, "ad");
        this.f154201c.m134214a();
        final ll0 ll0VarM138907a = this.f154199a.m138907a(ad);
        this.f154200b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.cm2
            @Override // java.lang.Runnable
            public final void run() {
                jg1.m137766a(this.f151078b, ll0VarM138907a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m137772a(@NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f154201c.m134216a(new C22607v6(adConfiguration));
    }

    /* JADX INFO: renamed from: a */
    public final void m137773a(@NotNull oc0 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f154201c.m134215a(reportParameterManager);
    }

    @Override // com.yandex.mobile.ads.impl.j90
    /* JADX INFO: renamed from: a */
    public final void mo137005a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        this.f154201c.m134217a(error.m139731c());
        final C22224p3 c22224p3 = new C22224p3(error.m139730b(), error.m139731c(), error.m139732d(), this.f154204f);
        this.f154200b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.bm2
            @Override // java.lang.Runnable
            public final void run() {
                jg1.m137767a(this.f150479b, c22224p3);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m137774a(@NotNull InterfaceC22672w4 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f154203e = listener;
    }

    /* JADX INFO: renamed from: a */
    public final void m137775a(@Nullable String str) {
        this.f154204f = str;
    }
}
