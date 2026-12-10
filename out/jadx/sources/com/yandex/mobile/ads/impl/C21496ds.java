package com.yandex.mobile.ads.impl;

import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ds */
/* JADX INFO: loaded from: classes10.dex */
public final class C21496ds {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static CoroutineScope m135543a() {
        return CoroutineScopeKt.m158407a(SupervisorKt.m158647b(null, 1, null).plus(Dispatchers.m158455c().mo158676G0()));
    }
}
