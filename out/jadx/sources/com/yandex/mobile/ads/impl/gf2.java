package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class gf2 implements m32 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a91 f152779a;

    public gf2(@NotNull a91 omSdkUsageValidator) {
        Intrinsics.m151744j(omSdkUsageValidator, "omSdkUsageValidator");
        this.f152779a = omSdkUsageValidator;
    }

    @Override // com.yandex.mobile.ads.impl.m32
    @Nullable
    /* JADX INFO: renamed from: a */
    public final ff2 mo136684a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        if (this.f152779a.m133871a(context)) {
            return new ff2(context);
        }
        return null;
    }
}
