package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qt */
/* JADX INFO: loaded from: classes2.dex */
public final class C22339qt implements InterfaceC22269pt {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hj1 f157429a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ej1 f157430b;

    public C22339qt(@NotNull tv0 metricaReporter, @NotNull ej1 reportDataWrapper) {
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        Intrinsics.m151744j(reportDataWrapper, "reportDataWrapper");
        this.f157429a = metricaReporter;
        this.f157430b = reportDataWrapper;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22269pt
    /* JADX INFO: renamed from: a */
    public final void mo139862a(@NotNull EnumC22209ot eventType) {
        Intrinsics.m151744j(eventType, "eventType");
        this.f157430b.m135833b(eventType.m139535a(), "log_type");
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151548V;
        Map<String, Object> mapM135832b = this.f157430b.m135832b();
        this.f157429a.mo137040a(new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(this.f157430b, enumC21483b, "reportType", mapM135832b, "reportData")));
    }
}
