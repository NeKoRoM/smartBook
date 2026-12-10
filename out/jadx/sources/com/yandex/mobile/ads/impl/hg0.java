package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.common.AdImpressionData;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class hg0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private C21976l7<?> f153193a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21645g3 f153194b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final AdImpressionData f153195c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final hj1 f153196d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final un1 f153197e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22013lo f153198f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final rv0 f153199g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private r21 f153200h;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ hg0(Context context, C21976l7 c21976l7, C21645g3 c21645g3, AdImpressionData adImpressionData) {
        c21645g3.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        c21645g3.m136573q().getClass();
        tv0 tv0VarM141970a = C22622vb.m141970a(context, ef2Var, kd2.f154614a);
        int i3 = wp1.f160607l;
        this(context, c21976l7, c21645g3, adImpressionData, tv0VarM141970a, wp1.C22708a.m142505a().m142488a(context), new C22013lo(), new rv0(context));
    }

    @JvmOverloads
    public hg0(@NotNull Context context, @NotNull C21976l7<?> adResponse, @NotNull C21645g3 adConfiguration, @Nullable AdImpressionData adImpressionData, @NotNull hj1 metricaReporter, @Nullable un1 un1Var, @NotNull C22013lo commonReportDataProvider, @NotNull rv0 metricaLibraryEventReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        Intrinsics.m151744j(commonReportDataProvider, "commonReportDataProvider");
        Intrinsics.m151744j(metricaLibraryEventReporter, "metricaLibraryEventReporter");
        this.f153193a = adResponse;
        this.f153194b = adConfiguration;
        this.f153195c = adImpressionData;
        this.f153196d = metricaReporter;
        this.f153197e = un1Var;
        this.f153198f = commonReportDataProvider;
        this.f153199g = metricaLibraryEventReporter;
    }

    /* JADX INFO: renamed from: a */
    private final ej1 m136991a() {
        ej1 ej1VarM138622a = this.f153198f.m138622a(this.f153193a, this.f153194b);
        ej1VarM138622a.m135833b(dj1.C21482a.f151526a, "adapter");
        ms1 ms1VarM136574r = this.f153194b.m136574r();
        if (ms1VarM136574r != null) {
            ej1VarM138622a.m135833b(ms1VarM136574r.mo138965a().m138969a(), "size_type");
            ej1VarM138622a.m135833b(Integer.valueOf(ms1VarM136574r.getWidth()), "width");
            ej1VarM138622a.m135833b(Integer.valueOf(ms1VarM136574r.getHeight()), "height");
        }
        un1 un1Var = this.f153197e;
        if (un1Var != null) {
            ej1VarM138622a.m135833b(un1Var.m141544l(), "banner_size_calculation_type");
        }
        r21 r21Var = this.f153200h;
        return r21Var != null ? fj1.m136204a(ej1VarM138622a, r21Var.m140223a()) : ej1VarM138622a;
    }

    /* JADX INFO: renamed from: a */
    public final void m136992a(@NotNull dj1.EnumC21483b reportType) {
        Intrinsics.m151744j(reportType, "reportType");
        ej1 ej1VarM136991a = m136991a();
        dj1 dj1Var = new dj1(reportType, (Map<String, ? extends Object>) ej1VarM136991a.m135832b(), ej1VarM136991a.m135827a());
        this.f153196d.mo137040a(dj1Var);
        this.f153199g.m140510a(reportType, dj1Var.m135477b(), dj1.C21482a.f151526a, this.f153195c);
    }

    /* JADX INFO: renamed from: a */
    public final void m136993a(@NotNull dj1.EnumC21483b reportType, @NotNull c22 validationResult) {
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(validationResult, "validationResult");
        ej1 ej1VarM136991a = m136991a();
        ej1VarM136991a.m135833b(validationResult.m134693b().m134694a(), "reason");
        String strM134691a = validationResult.m134691a();
        if (strM134691a != null && strM134691a.length() > 0) {
            ej1VarM136991a.m135833b(strM134691a, "asset_name");
        }
        dj1 dj1Var = new dj1(reportType, (Map<String, ? extends Object>) ej1VarM136991a.m135832b(), ej1VarM136991a.m135827a());
        this.f153196d.mo137040a(dj1Var);
        this.f153199g.m140510a(reportType, dj1Var.m135477b(), dj1.C21482a.f151526a, this.f153195c);
    }

    /* JADX INFO: renamed from: a */
    public final void m136994a(@NotNull dj1.EnumC21483b reportType, @NotNull Map<String, ? extends Object> additionalReportData) {
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(additionalReportData, "additionalReportData");
        ej1 ej1VarM136991a = m136991a();
        ej1VarM136991a.m135831a(additionalReportData);
        dj1 dj1Var = new dj1(reportType, (Map<String, ? extends Object>) ej1VarM136991a.m135832b(), ej1VarM136991a.m135827a());
        this.f153196d.mo137040a(dj1Var);
        this.f153199g.m140510a(reportType, dj1Var.m135477b(), dj1.C21482a.f151526a, this.f153195c);
    }

    /* JADX INFO: renamed from: a */
    public final void m136995a(@NotNull C21976l7<?> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f153193a = adResponse;
    }

    /* JADX INFO: renamed from: a */
    public final void m136996a(@NotNull r21 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f153200h = reportParameterManager;
    }

    /* JADX INFO: renamed from: b */
    public final void m136997b(@NotNull dj1.EnumC21483b reportType, @NotNull c22 validationResult) {
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(validationResult, "validationResult");
        ej1 ej1VarM136991a = m136991a();
        ej1VarM136991a.m135833b(validationResult.m134693b().m134694a(), "reason");
        String strM134691a = validationResult.m134691a();
        if (strM134691a != null && strM134691a.length() > 0) {
            ej1VarM136991a.m135833b(strM134691a, "asset_name");
        }
        dj1 dj1Var = new dj1(reportType, (Map<String, ? extends Object>) ej1VarM136991a.m135832b(), ej1VarM136991a.m135827a());
        this.f153196d.mo137040a(dj1Var);
        this.f153199g.m140510a(reportType, dj1Var.m135477b(), dj1.C21482a.f151526a, this.f153195c);
    }
}
