package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class fo0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final do0 f152477a = new do0();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m136252a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Locale locale = context.getResources().getConfiguration().locale;
        do0 do0Var = this.f152477a;
        Intrinsics.m151741g(locale);
        do0Var.getClass();
        return do0.m135523a(locale);
    }
}
