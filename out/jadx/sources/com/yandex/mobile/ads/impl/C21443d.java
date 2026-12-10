package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.d */
/* JADX INFO: loaded from: classes8.dex */
public final class C21443d {
    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C21303b m135170a() {
        return new C21303b(new l12());
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C21985lc m135171a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        int i3 = wp1.f160607l;
        return new C21985lc(context, wp1.C22708a.m142505a(), new xn1());
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C22534u1 m135172a(@NotNull Context context, @NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(coroutineDispatcher, "coroutineDispatcher");
        int i3 = C22599v1.f159667h;
        return new C22534u1(context, coroutineDispatcher, C22599v1.a.m141815a(context));
    }
}
