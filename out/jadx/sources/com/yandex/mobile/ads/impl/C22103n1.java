package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.n1 */
/* JADX INFO: loaded from: classes9.dex */
public final class C22103n1 implements cx1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<String> f155770a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21645g3 f155771b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22296q7 f155772c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22033m1 f155773d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final c20 f155774e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final WeakReference<Context> f155775f;

    public /* synthetic */ C22103n1(Context context, C21976l7 c21976l7, C22296q7 c22296q7, lo1 lo1Var, C21645g3 c21645g3) {
        C22033m1 c22033m1 = new C22033m1(lo1Var);
        int i3 = c20.f150733e;
        this(context, c22033m1, c21976l7, c22296q7, lo1Var, c20.C21384a.m134688a(context), c21645g3);
    }

    @JvmOverloads
    public C22103n1(@NotNull Context context, @NotNull C22033m1 adActivityShowManager, @NotNull C21976l7 adResponse, @NotNull C22296q7 resultReceiver, @NotNull lo1 sdkEnvironmentModule, @NotNull c20 environmentController, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(resultReceiver, "resultReceiver");
        Intrinsics.m151744j(adActivityShowManager, "adActivityShowManager");
        Intrinsics.m151744j(environmentController, "environmentController");
        this.f155770a = adResponse;
        this.f155771b = adConfiguration;
        this.f155772c = resultReceiver;
        this.f155773d = adActivityShowManager;
        this.f155774e = environmentController;
        this.f155775f = new WeakReference<>(context);
    }

    @Override // com.yandex.mobile.ads.impl.cx1
    /* JADX INFO: renamed from: a */
    public final void mo135114a(@NotNull ij1 reporter, @NotNull String targetUrl) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(targetUrl, "targetUrl");
        this.f155774e.m134686c().getClass();
        this.f155773d.m138742a(this.f155775f.get(), this.f155771b, this.f155770a, reporter, targetUrl, this.f155772c);
    }
}
