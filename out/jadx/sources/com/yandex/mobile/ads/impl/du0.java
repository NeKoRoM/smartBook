package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class du0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f151668a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final zs0<?, ?> f151669b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Map<String, Object> f151670c;

    public du0(@NotNull Context context, @NotNull zs0 mediatedAdController, @NotNull LinkedHashMap mediatedReportData) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediatedAdController, "mediatedAdController");
        Intrinsics.m151744j(mediatedReportData, "mediatedReportData");
        this.f151668a = context;
        this.f151669b = mediatedAdController;
        this.f151670c = mediatedReportData;
    }

    /* JADX INFO: renamed from: a */
    public final void m135571a() {
        this.f151669b.m143619e(this.f151668a, this.f151670c);
    }
}
