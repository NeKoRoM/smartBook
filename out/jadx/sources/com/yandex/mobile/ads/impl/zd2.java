package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.InstreamAdBreakQueue;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class zd2<T> implements InstreamAdBreakQueue<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ep0<T> f161870a;

    public zd2(@NotNull ep0<T> manualAdBreakQueue) {
        Intrinsics.m151744j(manualAdBreakQueue, "manualAdBreakQueue");
        this.f161870a = manualAdBreakQueue;
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAdBreakQueue
    public final int getCount() {
        return this.f161870a.m135884a();
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAdBreakQueue
    @Nullable
    public final T poll() {
        return this.f161870a.m135885b();
    }
}
