package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.common.AdInfo;
import com.yandex.mobile.ads.common.AdSize;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class fd2 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static AdInfo m136140a(@NotNull C21684gq coreAdInfo) {
        Intrinsics.m151744j(coreAdInfo, "coreAdInfo");
        C21528e8 c21528e8M136785a = coreAdInfo.m136785a();
        return new AdInfo(coreAdInfo.m136786b(), c21528e8M136785a != null ? new AdSize(c21528e8M136785a.m135723b(), c21528e8M136785a.m135722a()) : null, coreAdInfo.m136787c());
    }
}
