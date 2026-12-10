package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hc */
/* JADX INFO: loaded from: classes6.dex */
public final class C21723hc {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hj1 f153136a;

    public C21723hc(@NotNull hj1 reporter) {
        Intrinsics.m151744j(reporter, "reporter");
        this.f153136a = reporter;
    }

    /* JADX INFO: renamed from: a */
    public final void m136946a(@NotNull StackTraceElement[] reportedStackTrace) {
        Intrinsics.m151744j(reportedStackTrace, "reportedStackTrace");
        StackTraceElement stackTraceElementM137598a = iv1.m137598a(reportedStackTrace);
        if (stackTraceElementM137598a != null) {
            hj1 hj1Var = this.f153136a;
            String string = stackTraceElementM137598a.toString();
            Intrinsics.m151743i(string, "toString(...)");
            Intrinsics.m151744j(reportedStackTrace, "<this>");
            Throwable th = new Throwable();
            th.setStackTrace(reportedStackTrace);
            hj1Var.mo137041a(string, th);
        }
    }
}
