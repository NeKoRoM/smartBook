package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class y12 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wp1 f161182a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y12() {
        this(wp1.C22708a.m142505a());
        int i3 = wp1.f160607l;
    }

    public y12(@NotNull wp1 sdkSettings) {
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        this.f161182a = sdkSettings;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m142954a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        un1 un1VarM142488a = this.f161182a.m142488a(context);
        return un1VarM142488a != null && un1VarM142488a.m141500E();
    }
}
