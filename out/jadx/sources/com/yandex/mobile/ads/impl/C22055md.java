package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.md */
/* JADX INFO: loaded from: classes10.dex */
public final class C22055md {
    /* JADX INFO: renamed from: a */
    public static boolean m138842a(@NotNull C21785id appMetricaIdentifiers) {
        Intrinsics.m151744j(appMetricaIdentifiers, "appMetricaIdentifiers");
        String strM137425a = appMetricaIdentifiers.m137425a();
        String strM137426b = appMetricaIdentifiers.m137426b();
        String strM137427c = appMetricaIdentifiers.m137427c();
        if (!(strM137427c == null || strM137427c.length() == 0)) {
            if (!(strM137425a == null || strM137425a.length() == 0)) {
                if (!(strM137426b == null || strM137426b.length() == 0)) {
                    return true;
                }
            }
        }
        return false;
    }
}
