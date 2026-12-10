package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.json.C14170v8;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class p92 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22876z6 f156634a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hj1 f156635b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final r91 f156636c;

    public /* synthetic */ p92(Context context, C21645g3 c21645g3) {
        C22876z6 c22876z6 = new C22876z6();
        c21645g3.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        c21645g3.m136573q().getClass();
        this(context, c21645g3, c22876z6, C22622vb.m141970a(context, ef2Var, kd2.f154614a), new r91());
    }

    public p92(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C22876z6 adRequestReportDataProvider, @NotNull hj1 metricaReporter, @NotNull r91 orientationNameProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adRequestReportDataProvider, "adRequestReportDataProvider");
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        Intrinsics.m151744j(orientationNameProvider, "orientationNameProvider");
        this.f156634a = adRequestReportDataProvider;
        this.f156635b = metricaReporter;
        this.f156636c = orientationNameProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m139756a(@NotNull n92 viewSizeInfo, @NotNull C21645g3 adConfiguration) {
        String str;
        ms1.EnumC22089a enumC22089aMo138965a;
        Intrinsics.m151744j(viewSizeInfo, "viewSizeInfo");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        C22422s6 c22422s6M136541a = adConfiguration.m136541a();
        ej1 ej1VarM143506a = c22422s6M136541a != null ? this.f156634a.m143506a(c22422s6M136541a) : new ej1((Map) null, 3);
        C22422s6 c22422s6M136541a2 = adConfiguration.m136541a();
        if (c22422s6M136541a2 != null) {
            fj1.m136204a(ej1VarM143506a, this.f156634a.m143506a(c22422s6M136541a2));
        }
        ej1VarM143506a.m135833b(adConfiguration.m136556c(), "ad_unit_id");
        ej1VarM143506a.m135833b(adConfiguration.m136556c(), "block_id");
        r91 r91Var = this.f156636c;
        int iM136571o = adConfiguration.m136571o();
        r91Var.getClass();
        if (iM136571o != 1) {
            str = iM136571o != 2 ? "undefined" : C14170v8.h.f104129C;
        } else {
            str = C14170v8.h.f104131D;
        }
        ej1VarM143506a.m135833b(str, "orientation");
        ms1 ms1VarM136574r = adConfiguration.m136574r();
        ej1VarM143506a.m135829a((ms1VarM136574r == null || (enumC22089aMo138965a = ms1VarM136574r.mo138965a()) == null) ? null : enumC22089aMo138965a.m138969a(), "size_type");
        ms1 ms1VarM136574r2 = adConfiguration.m136574r();
        ej1VarM143506a.m135829a(ms1VarM136574r2 != null ? Integer.valueOf(ms1VarM136574r2.getWidth()) : null, "size_info_width");
        ms1 ms1VarM136574r3 = adConfiguration.m136574r();
        ej1VarM143506a.m135829a(ms1VarM136574r3 != null ? Integer.valueOf(ms1VarM136574r3.getHeight()) : null, "size_info_height");
        ej1VarM143506a.m135833b(Integer.valueOf(viewSizeInfo.m139086d().m138820b()), "view_width");
        ej1VarM143506a.m135833b(Integer.valueOf(viewSizeInfo.m139086d().m138819a()), "view_height");
        ej1VarM143506a.m135829a(viewSizeInfo.m139084b().m142798b(), "layout_width");
        ej1VarM143506a.m135829a(viewSizeInfo.m139084b().m142797a(), "layout_height");
        ej1VarM143506a.m135833b(Integer.valueOf(viewSizeInfo.m139085c().m135008b().m135534b()), "measured_width");
        String strName = viewSizeInfo.m139085c().m135008b().m135533a().name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        ej1VarM143506a.m135833b(lowerCase, "measured_width_mode");
        ej1VarM143506a.m135833b(Integer.valueOf(viewSizeInfo.m139085c().m135007a().m135534b()), "measured_height");
        String lowerCase2 = viewSizeInfo.m139085c().m135007a().m135533a().name().toLowerCase(locale);
        Intrinsics.m151743i(lowerCase2, "toLowerCase(...)");
        ej1VarM143506a.m135833b(lowerCase2, "measured_height_mode");
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151543Q;
        Map<String, Object> mapM135832b = ej1VarM143506a.m135832b();
        this.f156635b.mo137040a(new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarM143506a, enumC21483b, "reportType", mapM135832b, "reportData")));
    }
}
