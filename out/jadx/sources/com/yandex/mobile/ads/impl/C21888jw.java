package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jw */
/* JADX INFO: loaded from: classes9.dex */
public final class C21888jw implements cx1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f154323a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<?> f154324b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22296q7 f154325c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22033m1 f154326d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final c20 f154327e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final WeakReference<Context> f154328f;

    @JvmOverloads
    public C21888jw(@NotNull Context context, @NotNull C22033m1 adActivityShowManager, @NotNull C21976l7 adResponse, @NotNull C22296q7 receiver, @NotNull lo1 sdkEnvironmentModule, @NotNull c20 environmentController, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(receiver, "receiver");
        Intrinsics.m151744j(adActivityShowManager, "adActivityShowManager");
        Intrinsics.m151744j(environmentController, "environmentController");
        this.f154323a = adConfiguration;
        this.f154324b = adResponse;
        this.f154325c = receiver;
        this.f154326d = adActivityShowManager;
        this.f154327e = environmentController;
        this.f154328f = new WeakReference<>(context);
    }

    @Override // com.yandex.mobile.ads.impl.cx1
    /* JADX INFO: renamed from: a */
    public final void mo135114a(@NotNull ij1 reporter, @NotNull String targetUrl) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(targetUrl, "targetUrl");
        this.f154327e.m134686c().getClass();
        this.f154326d.m138742a(this.f154328f.get(), this.f154323a, this.f154324b, reporter, targetUrl, this.f154325c);
    }
}
