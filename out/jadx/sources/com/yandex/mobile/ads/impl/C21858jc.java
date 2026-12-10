package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jc */
/* JADX INFO: loaded from: classes3.dex */
public final class C21858jc {
    private C21858jc() {
    }

    /* JADX INFO: renamed from: a */
    public static void m137729a(Context context, hj1 reporter) {
        C21784ic c21784ic;
        CoroutineDispatcher coroutineContext = Dispatchers.m158454b();
        CoroutineScope coroutineScope = CoroutineScopeKt.m158407a(coroutineContext);
        C21662gc anrChecker = new C21662gc(coroutineContext, new Handler(Looper.getMainLooper()));
        C21723hc anrReporter = new C21723hc(reporter);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(coroutineContext, "coroutineContext");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(anrChecker, "anrChecker");
        Intrinsics.m151744j(anrReporter, "anrReporter");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        if (un1VarM142488a == null || !un1VarM142488a.m141534g()) {
            return;
        }
        Long lM141536h = un1VarM142488a.m141536h();
        long jLongValue = lM141536h != null ? lM141536h.longValue() : 1000L;
        Long lM141538i = un1VarM142488a.m141538i();
        long jLongValue2 = lM141538i != null ? lM141538i.longValue() : 3500L;
        int i4 = C21784ic.f153715i;
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(anrChecker, "anrChecker");
        Intrinsics.m151744j(anrReporter, "anrReporter");
        C21784ic c21784ic2 = C21784ic.f153714h;
        if (c21784ic2 == null) {
            synchronized (C21784ic.f153713g) {
                c21784ic = C21784ic.f153714h;
                if (c21784ic == null) {
                    c21784ic = new C21784ic(jLongValue, jLongValue2, coroutineScope, anrChecker, anrReporter, 0);
                    C21784ic.f153714h = c21784ic;
                }
            }
            c21784ic2 = c21784ic;
        }
        c21784ic2.m137421c();
    }
}
