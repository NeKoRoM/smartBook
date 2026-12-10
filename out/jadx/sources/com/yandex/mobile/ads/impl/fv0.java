package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class fv0 {
    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m136467a(@NotNull ArrayList report) {
        Intrinsics.m151744j(report, "report");
        Iterator it = report.iterator();
        while (it.hasNext()) {
            gv0.C21696a c21696a = (gv0.C21696a) it.next();
            int iOrdinal = c21696a.m136831b().ordinal();
            if (iOrdinal == 0) {
                tk0.m141123b(c21696a.m136830a(), new Object[0]);
            } else if (iOrdinal == 1) {
                tk0.m141121a(c21696a.m136830a(), new Object[0]);
            }
        }
    }
}
