package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class iv0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final List<String> f153935a = CollectionsKt.m151042n();

    /* JADX INFO: renamed from: a */
    public static boolean m137597a(@NotNull Context context, @NotNull String adapterName) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adapterName, "adapterName");
        return !f153935a.contains(adapterName) || b50.m134218a(context, a50.f149799d);
    }
}
