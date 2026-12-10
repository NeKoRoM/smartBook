package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class gi1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f152807a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<?> f152808b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final EnumC22231p8 f152809c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final hj1 f152810d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final un1 f152811e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22013lo f152812f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private i41 f152813g;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ gi1(Context context, C21645g3 c21645g3, C21976l7 c21976l7, EnumC22231p8 enumC22231p8) {
        c21645g3.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        c21645g3.m136573q().getClass();
        tv0 tv0VarM141970a = C22622vb.m141970a(context, ef2Var, kd2.f154614a);
        int i3 = wp1.f160607l;
        this(context, c21645g3, c21976l7, enumC22231p8, tv0VarM141970a, wp1.C22708a.m142505a().m142488a(context), new C22013lo());
    }

    @JvmOverloads
    public gi1(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C21976l7<?> adResponse, @NotNull EnumC22231p8 adStructureType, @NotNull hj1 metricaReporter, @Nullable un1 un1Var, @NotNull C22013lo commonReportDataProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adStructureType, "adStructureType");
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        Intrinsics.m151744j(commonReportDataProvider, "commonReportDataProvider");
        this.f152807a = adConfiguration;
        this.f152808b = adResponse;
        this.f152809c = adStructureType;
        this.f152810d = metricaReporter;
        this.f152811e = un1Var;
        this.f152812f = commonReportDataProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m136712a() {
        List listQ;
        ej1 ej1VarM138622a = this.f152812f.m138622a(this.f152808b, this.f152807a);
        ej1VarM138622a.m135833b(dj1.C21482a.f151526a, "adapter");
        i41 i41Var = this.f152813g;
        if (i41Var != null) {
            ej1VarM138622a.m135831a((Map<String, ? extends Object>) i41Var.m137218a());
        }
        ms1 ms1VarM136574r = this.f152807a.m136574r();
        if (ms1VarM136574r != null) {
            ej1VarM138622a.m135833b(ms1VarM136574r.mo138965a().m138969a(), "size_type");
            ej1VarM138622a.m135833b(Integer.valueOf(ms1VarM136574r.getWidth()), "width");
            ej1VarM138622a.m135833b(Integer.valueOf(ms1VarM136574r.getHeight()), "height");
        }
        un1 un1Var = this.f152811e;
        if (un1Var != null) {
            ej1VarM138622a.m135833b(un1Var.m141544l(), "banner_size_calculation_type");
        }
        int iOrdinal = this.f152809c.ordinal();
        if (iOrdinal == 0) {
            listQ = CollectionsKt.m151045q(dj1.EnumC21483b.f151573w, dj1.EnumC21483b.f151572v);
        } else if (iOrdinal == 1) {
            listQ = CollectionsKt.m151033e(dj1.EnumC21483b.f151573w);
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            listQ = CollectionsKt.m151033e(dj1.EnumC21483b.f151572v);
        }
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            this.f152810d.mo137040a(new dj1((dj1.EnumC21483b) it.next(), (Map<String, ? extends Object>) ej1VarM138622a.m135832b(), ej1VarM138622a.m135827a()));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m136713a(@Nullable i41 i41Var) {
        this.f152813g = i41Var;
    }
}
