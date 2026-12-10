package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class i91 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hj1 f153666a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22895zi f153667b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final eb1 f153668c;

    public i91(@NotNull C22874z4 adLoadingPhasesManager, @NotNull hj1 reporter, @NotNull C22895zi reportDataProvider, @NotNull eb1 phasesParametersProvider) {
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(reportDataProvider, "reportDataProvider");
        Intrinsics.m151744j(phasesParametersProvider, "phasesParametersProvider");
        this.f153666a = reporter;
        this.f153667b = reportDataProvider;
        this.f153668c = phasesParametersProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m137381a(@Nullable C21279aj c21279aj) {
        Intrinsics.m151744j("Cannot load bidder token. Token generation failed", "reason");
        this.f153667b.getClass();
        ej1 ej1VarM143577a = C22895zi.m143577a(c21279aj);
        ej1VarM143577a.m135833b(dj1.EnumC21484c.f151579d.m135480a(), "status");
        ej1VarM143577a.m135833b("Cannot load bidder token. Token generation failed", "failure_reason");
        ej1VarM143577a.m135833b(this.f153668c.mo133832a(), "durations");
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151549W;
        Map<String, Object> mapM135832b = ej1VarM143577a.m135832b();
        this.f153666a.mo137040a(new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarM143577a, enumC21483b, "reportType", mapM135832b, "reportData")));
    }

    /* JADX INFO: renamed from: b */
    public final void m137382b(@Nullable C21279aj c21279aj) {
        this.f153667b.getClass();
        ej1 ej1VarM143577a = C22895zi.m143577a(c21279aj);
        ej1VarM143577a.m135833b(dj1.EnumC21484c.f151578c.m135480a(), "status");
        ej1VarM143577a.m135833b(this.f153668c.mo133832a(), "durations");
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151549W;
        Map<String, Object> mapM135832b = ej1VarM143577a.m135832b();
        this.f153666a.mo137040a(new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarM143577a, enumC21483b, "reportType", mapM135832b, "reportData")));
    }
}
