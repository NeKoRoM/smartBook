package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.p6 */
/* JADX INFO: loaded from: classes8.dex */
public final class C22229p6 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f156611a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21645g3 f156612b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final oc0 f156613c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final hj1 f156614d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final eb1 f156615e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final un1 f156616f;

    public /* synthetic */ C22229p6(Context context, C21976l7 c21976l7, C21645g3 c21645g3, C22874z4 c22874z4, oc0 oc0Var) {
        c21645g3.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        c21645g3.m136573q().getClass();
        tv0 tv0VarM141970a = C22622vb.m141970a(context, ef2Var, kd2.f154614a);
        C22164o6 c22164o6 = new C22164o6(c22874z4);
        int i3 = wp1.f160607l;
        this(context, c21976l7, c21645g3, c22874z4, oc0Var, tv0VarM141970a, c22164o6, wp1.C22708a.m142505a().m142488a(context));
    }

    @JvmOverloads
    public C22229p6(@NotNull Context context, @NotNull C21976l7<?> adResponse, @NotNull C21645g3 adConfiguration, @NotNull C22874z4 adLoadingPhasesManager, @NotNull oc0 reportParameterManager, @NotNull hj1 metricaReporter, @NotNull eb1 phasesParametersProvider, @Nullable un1 un1Var) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        Intrinsics.m151744j(phasesParametersProvider, "phasesParametersProvider");
        this.f156611a = adResponse;
        this.f156612b = adConfiguration;
        this.f156613c = reportParameterManager;
        this.f156614d = metricaReporter;
        this.f156615e = phasesParametersProvider;
        this.f156616f = un1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m139748a() {
        ej1 ej1VarMo139402a = this.f156613c.mo139402a();
        ej1VarMo139402a.m135833b(dj1.C21482a.f151526a, "adapter");
        ej1VarMo139402a.m135831a(this.f156615e.mo133832a());
        ms1 ms1VarM136574r = this.f156612b.m136574r();
        if (ms1VarM136574r != null) {
            ej1VarMo139402a.m135833b(ms1VarM136574r.mo138965a().m138969a(), "size_type");
            ej1VarMo139402a.m135833b(Integer.valueOf(ms1VarM136574r.getWidth()), "width");
            ej1VarMo139402a.m135833b(Integer.valueOf(ms1VarM136574r.getHeight()), "height");
        }
        un1 un1Var = this.f156616f;
        if (un1Var != null) {
            ej1VarMo139402a.m135833b(un1Var.m141544l(), "banner_size_calculation_type");
        }
        ej1VarMo139402a.m135828a(this.f156611a.m138412a());
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151554d;
        Map<String, Object> mapM135832b = ej1VarMo139402a.m135832b();
        this.f156614d.mo137040a(new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarMo139402a, enumC21483b, "reportType", mapM135832b, "reportData")));
    }
}
