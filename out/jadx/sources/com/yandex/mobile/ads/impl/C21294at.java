package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.at */
/* JADX INFO: loaded from: classes.dex */
public final class C21294at {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f150067a;

    public C21294at(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f150067a = applicationContext;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m134088a() {
        return (this.f150067a.getResources().getConfiguration().uiMode & 48) == 32;
    }
}
