package com.yandex.mobile.ads.impl;

import android.content.Context;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ew0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f152160a;

    public ew0(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f152160a = applicationContext;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final dw0 m135998a(@Nullable SSLSocketFactory sSLSocketFactory) {
        Context context = this.f152160a;
        return new dw0(context, sSLSocketFactory, new C21379c(context, sSLSocketFactory), new ih1(), C21443d.m135171a(context), new e71(), new fe0());
    }
}
