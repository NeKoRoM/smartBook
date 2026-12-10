package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class ho1 implements vk1<un1> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final uk1<un1> f153282a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ua2 f153283b;

    public /* synthetic */ ho1(hj1 hj1Var) {
        this(hj1Var, b71.m134233a(hj1Var), new ua2());
    }

    public ho1(@NotNull hj1 reporter, @NotNull uk1<un1> sdkConfigurationResponseParser, @NotNull ua2 volleyMapper) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(sdkConfigurationResponseParser, "sdkConfigurationResponseParser");
        Intrinsics.m151744j(volleyMapper, "volleyMapper");
        this.f153282a = sdkConfigurationResponseParser;
        this.f153283b = volleyMapper;
    }

    @Override // com.yandex.mobile.ads.impl.vk1
    /* JADX INFO: renamed from: a */
    public final un1 mo137077a(d71 networkResponse) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        this.f153283b.getClass();
        return this.f153282a.mo135094a(ua2.m141382a(networkResponse));
    }
}
