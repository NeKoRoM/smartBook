package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a91 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wp1 f149836a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a91() {
        this(wp1.C22708a.m142505a());
        int i3 = wp1.f160607l;
    }

    public a91(@NotNull wp1 sdkSettings) {
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        this.f149836a = sdkSettings;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m133871a(@NotNull Context context) {
        un1 un1VarM142488a;
        Intrinsics.m151744j(context, "context");
        return (!C21850j9.m137714a(context) || (un1VarM142488a = this.f149836a.m142488a(context)) == null || un1VarM142488a.m141535g0()) ? false : true;
    }
}
