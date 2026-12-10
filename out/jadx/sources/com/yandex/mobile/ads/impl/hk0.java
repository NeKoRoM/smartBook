package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class hk0 implements v72 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final u82 f153239a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final jk0 f153240b;

    @JvmOverloads
    public hk0(@NotNull C22577uq adBreak, @NotNull i42 videoAdInfo, @NotNull v52 statusController, @NotNull ik0 viewProvider, @NotNull u82 containerVisibleAreaValidator, @NotNull jk0 videoVisibleStartValidator) {
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(statusController, "statusController");
        Intrinsics.m151744j(viewProvider, "viewProvider");
        Intrinsics.m151744j(containerVisibleAreaValidator, "containerVisibleAreaValidator");
        Intrinsics.m151744j(videoVisibleStartValidator, "videoVisibleStartValidator");
        this.f153239a = containerVisibleAreaValidator;
        this.f153240b = videoVisibleStartValidator;
    }

    @Override // com.yandex.mobile.ads.impl.v72
    /* JADX INFO: renamed from: a */
    public final boolean mo133851a() {
        return this.f153240b.m137792a() && this.f153239a.m141371a();
    }
}
