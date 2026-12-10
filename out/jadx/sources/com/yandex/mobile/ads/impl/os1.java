package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class os1 {
    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final boolean m139534a(@NotNull Context context, @NotNull C21976l7<?> adResponse, @NotNull ms1 responseSizeInfo, @NotNull InterfaceC21656g8 adSizeValidator, @NotNull ms1 containerSizeInfo) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(responseSizeInfo, "responseSizeInfo");
        Intrinsics.m151744j(adSizeValidator, "adSizeValidator");
        Intrinsics.m151744j(containerSizeInfo, "containerSizeInfo");
        boolean zMo135791a = adSizeValidator.mo135791a(context, responseSizeInfo);
        boolean zM138404J = adResponse.m138404J();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        return zM138404J || (zMo135791a && C21981l9.m138500a(applicationContext, responseSizeInfo, containerSizeInfo));
    }
}
