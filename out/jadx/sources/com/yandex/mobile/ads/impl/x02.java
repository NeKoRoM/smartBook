package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class x02 {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f160710a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f160711b = new Object();

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f160712c = 0;

    private x02() {
    }

    /* JADX INFO: renamed from: a */
    public static void m142596a(Context context, hj1 reporter) {
        ux1 threadUtils = new ux1();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(threadUtils, "threadUtils");
        if (f160710a) {
            return;
        }
        synchronized (f160711b) {
            try {
                if (!f160710a) {
                    int i3 = wp1.f160607l;
                    un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
                    if (un1VarM142488a != null && un1VarM142488a.m141552p()) {
                        w02 handler = new w02(reporter, Thread.getDefaultUncaughtExceptionHandler(), un1VarM142488a);
                        Intrinsics.m151744j(handler, "handler");
                        Thread.setDefaultUncaughtExceptionHandler(handler);
                        f160710a = true;
                    }
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
