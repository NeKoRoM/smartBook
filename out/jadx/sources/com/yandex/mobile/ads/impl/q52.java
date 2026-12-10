package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class q52 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final C21976l7<?> f157122a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final tv0 f157123b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final p52 f157124c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private InterfaceC22293a f157125d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private InterfaceC22294b f157126e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private Map<String, ? extends Object> f157127f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q52$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface InterfaceC22293a {
        @NotNull
        /* JADX INFO: renamed from: a */
        Map<String, Object> mo138581a();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q52$b */
    public interface InterfaceC22294b {
        @NotNull
        /* JADX INFO: renamed from: a */
        ej1 mo139969a();
    }

    public q52(@NotNull Context context, @NotNull C21645g3 adConfiguration, @Nullable C21976l7<?> c21976l7, @NotNull C22874z4 adLoadingPhasesManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        this.f157122a = c21976l7;
        adConfiguration.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        adConfiguration.m136573q().getClass();
        this.f157123b = C22622vb.m141970a(context, ef2Var, kd2.f154614a);
        this.f157124c = new p52(adLoadingPhasesManager);
    }

    /* JADX INFO: renamed from: a */
    private final void m139963a(Map<String, Object> reportData) {
        Map<String, ? extends Object> mapK = this.f157127f;
        if (mapK == null) {
            mapK = MapsKt.m151206k();
        }
        reportData.putAll(mapK);
        InterfaceC22293a interfaceC22293a = this.f157125d;
        Map<String, Object> mapMo138581a = interfaceC22293a != null ? interfaceC22293a.mo138581a() : null;
        if (mapMo138581a == null) {
            mapMo138581a = MapsKt.m151206k();
        }
        reportData.putAll(mapMo138581a);
        InterfaceC22294b interfaceC22294b = this.f157126e;
        Map<String, Object> mapM135832b = interfaceC22294b != null ? interfaceC22294b.mo139969a().m135832b() : null;
        if (mapM135832b == null) {
            mapM135832b = MapsKt.m151206k();
        }
        reportData.putAll(mapM135832b);
        dj1.EnumC21483b reportType = dj1.EnumC21483b.f151541O;
        C21976l7<?> c21976l7 = this.f157122a;
        C21576f c21576fM138412a = c21976l7 != null ? c21976l7.m138412a() : null;
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(reportData, "reportData");
        this.f157123b.mo137040a(new dj1(reportType.m135479a(), (Map<String, Object>) MapsKt.m151205F(reportData), c21576fM138412a));
    }

    /* JADX INFO: renamed from: a */
    public final void m139964a() {
        m139963a(MapsKt.m151213r(TuplesKt.m150704a("status", "success"), TuplesKt.m150704a("durations", this.f157124c.mo133832a())));
    }

    /* JADX INFO: renamed from: a */
    public final void m139965a(@Nullable InterfaceC22293a interfaceC22293a) {
        this.f157125d = interfaceC22293a;
    }

    /* JADX INFO: renamed from: a */
    public final void m139966a(@Nullable InterfaceC22294b interfaceC22294b) {
        this.f157126e = interfaceC22294b;
    }

    /* JADX INFO: renamed from: a */
    public final void m139967a(@NotNull String failureReason, @NotNull String errorMessage) {
        Intrinsics.m151744j(failureReason, "failureReason");
        Intrinsics.m151744j(errorMessage, "errorMessage");
        m139963a(MapsKt.m151213r(TuplesKt.m150704a("status", "error"), TuplesKt.m150704a("failure_reason", failureReason), TuplesKt.m150704a("error_message", errorMessage)));
    }

    /* JADX INFO: renamed from: b */
    public final void m139968b(@Nullable Map<String, ? extends Object> map) {
        this.f157127f = map;
    }
}
