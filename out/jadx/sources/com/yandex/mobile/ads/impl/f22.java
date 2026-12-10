package com.yandex.mobile.ads.impl;

import java.util.Objects;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f22 {
    /* JADX INFO: renamed from: a */
    public static final void m136076a(@NotNull e22 e22Var, @NotNull dj1 report) {
        String strM136036a;
        Set<Long> setE;
        Intrinsics.m151744j(e22Var, "<this>");
        Intrinsics.m151744j(report, "report");
        try {
            C21576f c21576fM135476a = report.m135476a();
            if (c21576fM135476a == null || (strM136036a = c21576fM135476a.m136036a()) == null) {
                strM136036a = "";
            }
            C21576f c21576fM135476a2 = report.m135476a();
            if (c21576fM135476a2 == null || (setE = c21576fM135476a2.m136037b()) == null) {
                setE = SetsKt.m151242e();
            }
            e22Var.setExperiments(strM136036a);
            e22Var.setTriggeredTestIds(setE);
            Objects.toString(setE);
            dl0.m135495a(new Object[0]);
        } catch (Throwable th) {
            th.toString();
            dl0.m135497b(new Object[0]);
        }
    }
}
