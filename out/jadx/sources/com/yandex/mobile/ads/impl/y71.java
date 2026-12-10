package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class y71 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final u71 f161314a;

    public /* synthetic */ y71() {
        this(new u71());
    }

    public y71(@NotNull u71 noticeReportControllerCreator) {
        Intrinsics.m151744j(noticeReportControllerCreator, "noticeReportControllerCreator");
        this.f161314a = noticeReportControllerCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final dy0 m143101a(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull hg0 impressionReporter, @NotNull cz1 trackingChecker, @NotNull String viewControllerDescription, @NotNull EnumC22231p8 adStructureType) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(impressionReporter, "impressionReporter");
        Intrinsics.m151744j(trackingChecker, "trackingChecker");
        Intrinsics.m151744j(viewControllerDescription, "viewControllerDescription");
        Intrinsics.m151744j(adStructureType, "adStructureType");
        t71 t71VarM141367a = this.f161314a.m141367a(impressionReporter, adStructureType);
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.m151743i(mainLooper, "getMainLooper(...)");
        dy0.HandlerC21507a handlerC21507a = new dy0.HandlerC21507a(mainLooper, t71VarM141367a);
        C22428s8 c22428s8 = new C22428s8(context, adConfiguration);
        int i3 = wp1.f160607l;
        return new dy0(context, adConfiguration, t71VarM141367a, trackingChecker, viewControllerDescription, adStructureType, handlerC21507a, c22428s8, wp1.C22708a.m142505a(), new kz1());
    }
}
