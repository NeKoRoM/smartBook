package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class nr1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f155993a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final r21 f155994b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final hj1 f155995c;

    @JvmOverloads
    public nr1(@NotNull Context context, @NotNull C21976l7<?> adResponse, @NotNull C21645g3 adConfiguration, @Nullable r21 r21Var, @NotNull hj1 metricaReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        this.f155993a = adResponse;
        this.f155994b = r21Var;
        this.f155995c = metricaReporter;
    }

    /* JADX INFO: renamed from: a */
    public final void m139219a(@NotNull List<du1> socialActionItems) {
        Intrinsics.m151744j(socialActionItems, "socialActionItems");
        ej1 ej1Var = new ej1((Map) null, 3);
        ej1Var.m135833b(dj1.C21482a.f151526a, "adapter");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(socialActionItems, 10));
        Iterator<T> it = socialActionItems.iterator();
        while (it.hasNext()) {
            arrayList.add(((du1) it.next()).m135573b());
        }
        ej1Var.m135833b((String[]) arrayList.toArray(new String[0]), "social_actions");
        r21 r21Var = this.f155994b;
        if (r21Var != null) {
            ej1Var = fj1.m136204a(ej1Var, r21Var.m140223a());
        }
        ej1Var.m135828a(this.f155993a.m138412a());
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151533G;
        Map<String, Object> mapM135832b = ej1Var.m135832b();
        this.f155995c.mo137040a(new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1Var, enumC21483b, "reportType", mapM135832b, "reportData")));
    }
}
