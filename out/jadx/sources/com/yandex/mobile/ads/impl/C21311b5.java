package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.b5 */
/* JADX INFO: loaded from: classes8.dex */
public final class C21311b5 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f150203a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hj1 f150204b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final eb1 f150205c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final rv0 f150206d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private yj1 f150207e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private wk1 f150208f;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C21311b5(Context context, C21645g3 c21645g3, C22874z4 c22874z4) {
        c21645g3.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        c21645g3.m136573q().getClass();
        this(context, c21645g3, c22874z4, C22622vb.m141970a(context, ef2Var, kd2.f154614a), new C21247a5(c22874z4), new rv0(context));
    }

    public C21311b5(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C22874z4 adLoadingPhasesManager, @NotNull hj1 metricaReporter, @NotNull eb1 phasesParametersProvider, @NotNull rv0 metricaLibraryEventReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        Intrinsics.m151744j(phasesParametersProvider, "phasesParametersProvider");
        Intrinsics.m151744j(metricaLibraryEventReporter, "metricaLibraryEventReporter");
        this.f150203a = adConfiguration;
        this.f150204b = metricaReporter;
        this.f150205c = phasesParametersProvider;
        this.f150206d = metricaLibraryEventReporter;
    }

    /* JADX INFO: renamed from: a */
    private final void m134213a(HashMap map) {
        ej1 ej1Var = new ej1(map, 2);
        yj1 yj1Var = this.f150207e;
        if (yj1Var != null) {
            ej1Var.m135831a((Map<String, ? extends Object>) yj1Var.mo138614a());
        }
        wk1 wk1Var = this.f150208f;
        if (wk1Var != null) {
            ej1Var = fj1.m136204a(ej1Var, wk1Var.mo139402a());
        }
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151553c;
        Map<String, Object> mapM135832b = ej1Var.m135832b();
        dj1 dj1Var = new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1Var, enumC21483b, "reportType", mapM135832b, "reportData"));
        this.f150204b.mo137040a(dj1Var);
        if (Intrinsics.m151739e(map.get("status"), "success")) {
            rv0 rv0Var = this.f150206d;
            Map<String, ? extends Object> mapM135477b = dj1Var.m135477b();
            String strM136566j = this.f150203a.m136566j();
            if (strM136566j == null) {
                strM136566j = dj1.C21482a.f151526a;
            }
            rv0Var.m140510a(enumC21483b, mapM135477b, strM136566j, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134214a() {
        HashMap map = new HashMap();
        map.put("status", "success");
        map.put("durations", this.f150205c.mo133832a());
        m134213a(map);
    }

    /* JADX INFO: renamed from: a */
    public final void m134215a(@NotNull wk1 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f150208f = reportParameterManager;
    }

    /* JADX INFO: renamed from: a */
    public final void m134216a(@NotNull yj1 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f150207e = reportParameterManager;
    }

    /* JADX INFO: renamed from: a */
    public final void m134217a(@NotNull String failureReason) {
        Intrinsics.m151744j(failureReason, "failureReason");
        HashMap map = new HashMap();
        map.put("status", "error");
        map.put("failure_reason", failureReason);
        map.put("durations", this.f150205c.mo133832a());
        m134213a(map);
    }
}
