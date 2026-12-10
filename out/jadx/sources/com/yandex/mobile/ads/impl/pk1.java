package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class pk1<T> implements ok1<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ab2<T> f156778a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ua2 f156779b;

    public /* synthetic */ pk1(ab2 ab2Var) {
        this(ab2Var, new ua2());
    }

    public pk1(@NotNull ab2<T> responseBodyParser, @NotNull ua2 volleyMapper) {
        Intrinsics.m151744j(responseBodyParser, "responseBodyParser");
        Intrinsics.m151744j(volleyMapper, "volleyMapper");
        this.f156778a = responseBodyParser;
        this.f156779b = volleyMapper;
    }

    @Override // com.yandex.mobile.ads.impl.ok1
    @Nullable
    /* JADX INFO: renamed from: a */
    public final T mo139491a(@NotNull jk1 response) {
        Intrinsics.m151744j(response, "networkResponse");
        this.f156779b.getClass();
        Intrinsics.m151744j(response, "response");
        return this.f156778a.mo133902a(new d71(response.m137795c(), response.m137793a().m139188a(), response.m137794b(), true));
    }
}
