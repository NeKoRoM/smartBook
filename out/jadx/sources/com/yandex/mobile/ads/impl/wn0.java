package com.yandex.mobile.ads.impl;

import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class wn0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final CoroutineDispatcher f160590a = Dispatchers.m158454b();

    @NotNull
    /* JADX INFO: renamed from: a */
    public static CoroutineScope m142469a() {
        return CoroutineScopeKt.m158407a(SupervisorKt.m158647b(null, 1, null).plus(f160590a));
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static CoroutineDispatcher m142470b() {
        return f160590a;
    }
}
