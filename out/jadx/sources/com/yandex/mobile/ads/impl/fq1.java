package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class fq1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final x12 f152506a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final z12 f152507b;

    public /* synthetic */ fq1(Context context) {
        this(context, new x12(context), new z12(context));
    }

    @JvmOverloads
    public fq1(@NotNull Context context, @NotNull x12 indicatorController, @NotNull z12 logController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(indicatorController, "indicatorController");
        Intrinsics.m151744j(logController, "logController");
        this.f152506a = indicatorController;
        this.f152507b = logController;
    }

    /* JADX INFO: renamed from: a */
    public final void m136274a() {
        this.f152507b.m143483a();
        this.f152506a.m142599a();
    }
}
