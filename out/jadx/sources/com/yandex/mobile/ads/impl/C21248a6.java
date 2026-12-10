package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a6 */
/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class C21248a6 implements InterfaceC22417s1 {

    /* JADX INFO: renamed from: a */
    private final long f149805a;

    public C21248a6(@NotNull List<C21586f6> adPodItems) {
        Intrinsics.m151744j(adPodItems, "adPodItems");
        Iterator<T> it = adPodItems.iterator();
        long jM136100a = 0;
        while (it.hasNext()) {
            jM136100a += ((C21586f6) it.next()).m136100a();
        }
        this.f149805a = jM136100a;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22417s1
    /* JADX INFO: renamed from: a */
    public final long mo133841a() {
        return this.f149805a;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22417s1
    /* JADX INFO: renamed from: a */
    public final long mo133842a(long j3) {
        return this.f149805a;
    }
}
