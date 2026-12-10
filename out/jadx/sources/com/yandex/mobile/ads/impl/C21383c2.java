package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.c2 */
/* JADX INFO: loaded from: classes7.dex */
public final class C21383c2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21711h2 f150730a;

    public /* synthetic */ C21383c2(Context context) {
        this(context, new C21711h2(context));
    }

    public C21383c2(@NotNull Context context, @NotNull C21711h2 adBlockerStatusValidityDurationProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adBlockerStatusValidityDurationProvider, "adBlockerStatusValidityDurationProvider");
        this.f150730a = adBlockerStatusValidityDurationProvider;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m134682a(@NotNull C21306b2 adBlockerState) {
        Intrinsics.m151744j(adBlockerState, "adBlockerState");
        return adBlockerState.m134154b() + this.f150730a.m136875a() < System.currentTimeMillis();
    }
}
