package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gg */
/* JADX INFO: loaded from: classes8.dex */
public final class C21671gg {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final rq1 f152780a;

    public C21671gg(@NotNull rq1 sensitiveModeChecker) {
        Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
        this.f152780a = sensitiveModeChecker;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m136685a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f152780a.getClass();
        boolean zM140443b = rq1.m140443b(context);
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        return (zM140443b || un1VarM142488a == null || !un1VarM142488a.m141506K()) ? false : true;
    }
}
