package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t3 */
/* JADX INFO: loaded from: classes.dex */
public final class C22478t3 {
    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m140945a(@NotNull String adConfigurationInfo) {
        Intrinsics.m151744j(adConfigurationInfo, "adConfigurationInfo");
        tk0.m141123b(C22666w0.m142272a(new Object[]{adConfigurationInfo}, 1, "Ad type %s was integrated successfully", "format(...)"), new Object[0]);
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m140946a(@NotNull String adType, @NotNull ArrayList errors) {
        Intrinsics.m151744j(adType, "adType");
        Intrinsics.m151744j(errors, "errors");
        if (errors.isEmpty()) {
            return;
        }
        tk0.m141121a(C22666w0.m142272a(new Object[]{adType, CollectionsKt.m151091E0(errors, "\n - ", "\n - ", null, 0, null, null, 60, null)}, 2, "Found following errors for %s ad type: %s", "format(...)"), new Object[0]);
    }
}
