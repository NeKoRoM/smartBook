package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ji1 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static ii1 m137787a(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull C21645g3 adConfiguration, @NotNull C22040m4 adIdStorageManager, @NotNull InterfaceC22304q9 adVisibilityValidator, @NotNull ri1 renderingImpressionTrackingListener) {
        EnumC22231p8 adStructureType = EnumC22231p8.f156622b;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adIdStorageManager, "adIdStorageManager");
        Intrinsics.m151744j(adVisibilityValidator, "adVisibilityValidator");
        Intrinsics.m151744j(renderingImpressionTrackingListener, "renderingImpressionTrackingListener");
        Intrinsics.m151744j(adStructureType, "adStructureType");
        return new ii1(context, new C22295q6(context, adVisibilityValidator, new nc0()), adResponse, adConfiguration, adStructureType, adIdStorageManager, renderingImpressionTrackingListener, (li1) null, adResponse.m138421j());
    }
}
