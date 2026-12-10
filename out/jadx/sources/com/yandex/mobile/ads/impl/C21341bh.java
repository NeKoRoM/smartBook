package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.monetization.ads.common.AdImpressionData;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bh */
/* JADX INFO: loaded from: classes7.dex */
public final class C21341bh implements InterfaceC22038m3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Handler f150398a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21311b5 f150399b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private InterfaceC22084mq f150400c;

    public /* synthetic */ C21341bh(Context context, C21645g3 c21645g3, C22874z4 c22874z4) {
        this(context, c21645g3, c22874z4, new Handler(Looper.getMainLooper()), new C21311b5(context, c21645g3, c22874z4));
    }

    @JvmOverloads
    public C21341bh(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C22874z4 adLoadingPhasesManager, @NotNull Handler handler, @NotNull C21311b5 adLoadingResultReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(handler, "handler");
        Intrinsics.m151744j(adLoadingResultReporter, "adLoadingResultReporter");
        this.f150398a = handler;
        this.f150399b = adLoadingResultReporter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m134426a(C21341bh this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC22084mq interfaceC22084mq = this$0.f150400c;
        if (interfaceC22084mq != null) {
            interfaceC22084mq.onAdLoaded();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m134427a(C21341bh this$0, AdImpressionData adImpressionData) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC22084mq interfaceC22084mq = this$0.f150400c;
        if (interfaceC22084mq != null) {
            interfaceC22084mq.mo138935a(adImpressionData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m134428a(C21341bh this$0, C22224p3 error) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(error, "$error");
        InterfaceC22084mq interfaceC22084mq = this$0.f150400c;
        if (interfaceC22084mq != null) {
            interfaceC22084mq.mo138936a(error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m134429b(C21341bh this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC22084mq interfaceC22084mq = this$0.f150400c;
        if (interfaceC22084mq != null) {
            interfaceC22084mq.onAdClicked();
            interfaceC22084mq.onLeftApplication();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m134430c(C21341bh this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC22084mq interfaceC22084mq = this$0.f150400c;
        if (interfaceC22084mq != null) {
            interfaceC22084mq.onReturnedToApplication();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134436a() {
        this.f150398a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.gi2
            @Override // java.lang.Runnable
            public final void run() {
                C21341bh.m134429b(this.f152814b);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m134437a(@Nullable final AdImpressionData adImpressionData) {
        this.f150398a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.fi2
            @Override // java.lang.Runnable
            public final void run() {
                C21341bh.m134427a(this.f152415b, adImpressionData);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m134438a(@NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f150399b.m134216a(new C22607v6(adConfiguration));
    }

    /* JADX INFO: renamed from: a */
    public final void m134439a(@NotNull oc0 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f150399b.m134215a(reportParameterManager);
    }

    /* JADX INFO: renamed from: a */
    public final void m134440a(@Nullable od2 od2Var) {
        this.f150400c = od2Var;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22038m3
    /* JADX INFO: renamed from: a */
    public final void mo134441a(@NotNull final C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        this.f150399b.m134217a(error.m139731c());
        this.f150398a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ei2
            @Override // java.lang.Runnable
            public final void run() {
                C21341bh.m134428a(this.f151957b, error);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m134442b() {
        this.f150398a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ci2
            @Override // java.lang.Runnable
            public final void run() {
                C21341bh.m134430c(this.f151040b);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22038m3
    public final void onAdLoaded() {
    }
}
