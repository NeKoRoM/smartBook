package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dq */
/* JADX INFO: loaded from: classes14.dex */
final class C21494dq implements InterfaceC21562eq {
    @Override // com.yandex.mobile.ads.impl.InterfaceC21562eq
    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<C21421cq> mo135531a(@NotNull be0 url) {
        Intrinsics.m151744j(url, "url");
        return CollectionsKt.m151042n();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21562eq
    /* JADX INFO: renamed from: a */
    public final void mo135532a(@NotNull be0 url, @NotNull List<C21421cq> cookies) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(cookies, "cookies");
    }
}
