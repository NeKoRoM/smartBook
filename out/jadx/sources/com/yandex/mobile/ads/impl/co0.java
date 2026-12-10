package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class co0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final ConcurrentHashMap<String, ao0> f151090a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f151091b = 0;

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final ao0 m134981a(@NotNull Context context, @NotNull String filename) {
        ao0 ao0VarPutIfAbsent;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(filename, "filename");
        ConcurrentHashMap<String, ao0> concurrentHashMap = f151090a;
        ao0 bo0Var = concurrentHashMap.get(filename);
        if (bo0Var == null && (ao0VarPutIfAbsent = concurrentHashMap.putIfAbsent(filename, (bo0Var = new bo0(context, filename, new hr1())))) != null) {
            bo0Var = ao0VarPutIfAbsent;
        }
        Intrinsics.m151743i(bo0Var, "getOrPut(...)");
        return bo0Var;
    }
}
