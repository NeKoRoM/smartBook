package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ci */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21410ci<T> implements zj1<C21645g3, C21976l7<T>> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22876z6 f151031a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22111n7<T> f151032b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ci$a */
    /* JADX INFO: loaded from: classes11.dex */
    public interface a<K> {
        @NotNull
        /* JADX INFO: renamed from: a */
        ej1 mo134939a(@Nullable kk1<C21976l7<K>> kk1Var, @NotNull C21645g3 c21645g3);
    }

    public AbstractC21410ci(@NotNull a<T> responseReportDataProvider) {
        Intrinsics.m151744j(responseReportDataProvider, "responseReportDataProvider");
        this.f151031a = new C22876z6();
        this.f151032b = new C22111n7<>(responseReportDataProvider);
    }

    @Override // com.yandex.mobile.ads.impl.zj1
    /* JADX INFO: renamed from: a */
    public final dj1 mo134936a(kk1 kk1Var, int i3, C21645g3 c21645g3) {
        C21645g3 adConfiguration = c21645g3;
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        ej1 ej1VarMo134938a = mo134938a(i3, adConfiguration, kk1Var);
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151562l;
        Map<String, Object> mapM135832b = ej1VarMo134938a.m135832b();
        return new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarMo134938a, enumC21483b, "reportType", mapM135832b, "reportData"));
    }

    @Override // com.yandex.mobile.ads.impl.zj1
    /* JADX INFO: renamed from: a */
    public final dj1 mo134937a(C21645g3 c21645g3) {
        C21645g3 adConfiguration = c21645g3;
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        ej1 ej1VarMo140217a = mo140217a(adConfiguration);
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151561k;
        Map<String, Object> mapM135832b = ej1VarMo140217a.m135832b();
        return new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarMo140217a, enumC21483b, "reportType", mapM135832b, "reportData"));
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    protected ej1 mo134938a(int i3, @NotNull C21645g3 adConfiguration, @Nullable kk1 kk1Var) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        return this.f151032b.m139040a(i3, adConfiguration, kk1Var);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    protected ej1 mo140217a(@NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        ej1 ej1Var = new ej1(new HashMap(), 2);
        C22422s6 c22422s6M136541a = adConfiguration.m136541a();
        if (c22422s6M136541a != null) {
            ej1Var = fj1.m136204a(ej1Var, this.f151031a.m143506a(c22422s6M136541a));
        }
        ej1Var.m135833b(adConfiguration.m136556c(), "block_id");
        ej1Var.m135833b(adConfiguration.m136556c(), "ad_unit_id");
        ej1Var.m135833b(adConfiguration.m136554b().m137087a(), "ad_type");
        ms1 ms1VarM136574r = adConfiguration.m136574r();
        if (ms1VarM136574r != null) {
            ej1Var.m135833b(ms1VarM136574r.mo138965a().m138969a(), "size_type");
        }
        ej1Var.m135833b(Boolean.valueOf(adConfiguration.m136576t() == g12.EnumC21642a.f152607c), "is_passback");
        return ej1Var;
    }
}
