package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class jf2 implements o32 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a91 f154190a;

    public jf2(@NotNull a91 omSdkUsageValidator) {
        Intrinsics.m151744j(omSdkUsageValidator, "omSdkUsageValidator");
        this.f154190a = omSdkUsageValidator;
    }

    @Override // com.yandex.mobile.ads.impl.o32
    @Nullable
    /* JADX INFO: renamed from: a */
    public final if2 mo137761a(@NotNull Context context, @NotNull f52 videoAdPosition, @Nullable t52 t52Var, @NotNull List verifications) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(videoAdPosition, "videoAdPosition");
        Intrinsics.m151744j(verifications, "verifications");
        if (this.f154190a.m133871a(context)) {
            return new if2(context, videoAdPosition, t52Var, verifications, new l82(context), new b91(), new ze2(context).mo138625b());
        }
        return null;
    }
}
