package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C22283q0 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22416s0 f157033a;

    @JvmOverloads
    public C22283q0(@NotNull C22416s0 referenceHolder) {
        Intrinsics.m151744j(referenceHolder, "referenceHolder");
        this.f157033a = referenceHolder;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Activity m139933a() {
        return this.f157033a.m140590a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        Intrinsics.m151744j(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        this.f157033a.m140592b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        if (activity.isFinishing()) {
            this.f157033a.m140592b(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        Intrinsics.m151744j(activity, "activity");
        this.f157033a.m140591a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
    }
}
