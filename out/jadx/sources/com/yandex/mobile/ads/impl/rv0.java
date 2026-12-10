package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.common.AdImpressionData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class rv0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f158012a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22365rc f158013b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final gj1 f158014c;

    public /* synthetic */ rv0(Context context) {
        this(context, sv0.m140882a(), new gj1());
    }

    public rv0(@NotNull Context context, @NotNull InterfaceC22365rc reporter, @NotNull gj1 mapper) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(mapper, "mapper");
        this.f158012a = context;
        this.f158013b = reporter;
        this.f158014c = mapper;
    }

    /* JADX INFO: renamed from: a */
    public final void m140510a(@NotNull dj1.EnumC21483b reportType, @NotNull Map<String, ? extends Object> reportData, @Nullable String str, @Nullable AdImpressionData adImpressionData) {
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(reportData, "reportData");
        int i3 = wp1.f160607l;
        wp1 wp1VarM142505a = wp1.C22708a.m142505a();
        un1 un1VarM142488a = wp1VarM142505a.m142488a(this.f158012a);
        if (wp1VarM142505a.m142500g()) {
            if (un1VarM142488a == null || un1VarM142488a.m141540j()) {
                this.f158014c.getClass();
                C22237pc c22237pcM136720a = gj1.m136720a(reportType, reportData, str, adImpressionData);
                if (c22237pcM136720a != null) {
                    this.f158013b.mo140169a(c22237pcM136720a);
                }
            }
        }
    }
}
