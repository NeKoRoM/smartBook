package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class v42 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final z42 f159746a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hj1 f159747b;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ v42(Context context, C21645g3 c21645g3, z42 z42Var) {
        c21645g3.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        c21645g3.m136573q().getClass();
        this(context, c21645g3, z42Var, C22622vb.m141970a(context, ef2Var, kd2.f154614a));
    }

    @JvmOverloads
    public v42(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull z42 reportParametersProvider, @NotNull hj1 metricaReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(reportParametersProvider, "reportParametersProvider");
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        this.f159746a = reportParametersProvider;
        this.f159747b = metricaReporter;
    }

    /* JADX INFO: renamed from: a */
    public final void m141906a() {
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151568r;
        ej1 ej1VarMo139969a = this.f159746a.mo139969a();
        Map<String, Object> mapM135832b = ej1VarMo139969a.m135832b();
        this.f159747b.mo137040a(new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarMo139969a, enumC21483b, "reportType", mapM135832b, "reportData")));
    }

    /* JADX INFO: renamed from: b */
    public final void m141907b() {
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151567q;
        ej1 ej1VarMo139969a = this.f159746a.mo139969a();
        Map<String, Object> mapM135832b = ej1VarMo139969a.m135832b();
        this.f159747b.mo137040a(new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarMo139969a, enumC21483b, "reportType", mapM135832b, "reportData")));
    }
}
