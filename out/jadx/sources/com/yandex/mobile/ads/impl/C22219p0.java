package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.p0 */
/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class C22219p0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C22219p0 f156548a = new C22219p0();

    /* JADX INFO: renamed from: b */
    @Nullable
    private static C22283q0 f156549b;

    private C22219p0() {
    }

    @JvmStatic
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Activity m139722a() {
        Activity activityM139933a;
        synchronized (f156548a) {
            C22283q0 c22283q0 = f156549b;
            activityM139933a = c22283q0 != null ? c22283q0.m139933a() : null;
        }
        return activityM139933a;
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m139723a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        synchronized (f156548a) {
            try {
                if (f156549b == null) {
                    Context applicationContext = context.getApplicationContext();
                    Activity activity = null;
                    Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                    if (application != null) {
                        Activity activity2 = context instanceof Activity ? (Activity) context : null;
                        if (activity2 != null && !activity2.isFinishing() && !activity2.isDestroyed()) {
                            activity = activity2;
                        }
                        C22283q0 c22283q0 = new C22283q0(new C22416s0(activity));
                        f156549b = c22283q0;
                        application.registerActivityLifecycleCallbacks(c22283q0);
                    }
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
