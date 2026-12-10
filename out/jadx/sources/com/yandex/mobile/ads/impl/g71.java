package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class g71 implements f71 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22559uh f152704a;

    public /* synthetic */ g71() {
        this(new C22559uh());
    }

    public g71(@NotNull C22559uh base64Decoder) {
        Intrinsics.m151744j(base64Decoder, "base64Decoder");
        this.f152704a = base64Decoder;
    }

    @Override // com.yandex.mobile.ads.impl.f71
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo136108a(@NotNull jk1 networkResponse) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        byte[] bArrM139188a = networkResponse.m137793a().m139188a();
        if (bArrM139188a == null) {
            return null;
        }
        this.f152704a.getClass();
        return C22559uh.m141415a(bArrM139188a);
    }
}
