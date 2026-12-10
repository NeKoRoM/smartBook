package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vm */
/* JADX INFO: loaded from: classes8.dex */
public final class C22634vm implements ij1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f159956a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21645g3 f159957b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final vz0 f159958c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final hj1 f159959d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22013lo f159960e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final rv0 f159961f;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C22634vm(Context context, C21976l7 c21976l7, C21645g3 c21645g3, vz0 vz0Var) {
        c21645g3.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        c21645g3.m136573q().getClass();
        this(context, c21976l7, c21645g3, vz0Var, C22622vb.m141970a(context, ef2Var, kd2.f154614a), new C22013lo(), new rv0(context));
    }

    @JvmOverloads
    public C22634vm(@NotNull Context context, @NotNull C21976l7<?> adResponse, @NotNull C21645g3 adConfiguration, @Nullable vz0 vz0Var, @NotNull hj1 metricaReporter, @NotNull C22013lo commonReportDataProvider, @NotNull rv0 metricaLibraryEventReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        Intrinsics.m151744j(commonReportDataProvider, "commonReportDataProvider");
        Intrinsics.m151744j(metricaLibraryEventReporter, "metricaLibraryEventReporter");
        this.f159956a = adResponse;
        this.f159957b = adConfiguration;
        this.f159958c = vz0Var;
        this.f159959d = metricaReporter;
        this.f159960e = commonReportDataProvider;
        this.f159961f = metricaLibraryEventReporter;
    }

    /* JADX INFO: renamed from: a */
    private final dj1 m142069a(dj1.EnumC21483b enumC21483b, HashMap map) {
        ej1 ej1Var = new ej1(map, 2);
        ej1Var.m135833b(dj1.C21482a.f151526a, "adapter");
        ej1 ej1VarM136204a = fj1.m136204a(ej1Var, this.f159960e.m138622a(this.f159956a, this.f159957b));
        ms1 ms1VarM136574r = this.f159957b.m136574r();
        if (ms1VarM136574r != null) {
            ej1VarM136204a.m135833b(ms1VarM136574r.mo138965a().m138969a(), "size_type");
            ej1VarM136204a.m135833b(Integer.valueOf(ms1VarM136574r.getWidth()), "width");
            ej1VarM136204a.m135833b(Integer.valueOf(ms1VarM136574r.getHeight()), "height");
        }
        vz0 vz0Var = this.f159958c;
        if (vz0Var != null) {
            ej1VarM136204a.m135831a((Map<String, ? extends Object>) vz0Var.m142268a());
        }
        Map<String, Object> mapM135832b = ej1VarM136204a.m135832b();
        return new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarM136204a, enumC21483b, "reportType", mapM135832b, "reportData"));
    }

    @Override // com.yandex.mobile.ads.impl.ij1
    /* JADX INFO: renamed from: a */
    public final void mo137494a(@NotNull dj1.EnumC21483b reportType) {
        Intrinsics.m151744j(reportType, "reportType");
        this.f159959d.mo137040a(m142069a(reportType, new HashMap()));
    }

    @Override // com.yandex.mobile.ads.impl.ij1
    /* JADX INFO: renamed from: a */
    public final void mo137495a(@NotNull HashMap reportData) {
        dj1.EnumC21483b reportType = dj1.EnumC21483b.f151529C;
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(reportData, "reportData");
        dj1 dj1VarM142069a = m142069a(reportType, reportData);
        this.f159959d.mo137040a(dj1VarM142069a);
        this.f159961f.m140510a(reportType, dj1VarM142069a.m135477b(), dj1.C21482a.f151526a, null);
    }
}
