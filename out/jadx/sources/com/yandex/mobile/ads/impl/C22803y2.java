package com.yandex.mobile.ads.impl;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C22803y2 {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y2$a */
    /* JADX INFO: loaded from: classes12.dex */
    static final class a implements Comparator<C22577uq> {
        @Override // java.util.Comparator
        public final int compare(C22577uq c22577uq, C22577uq c22577uq2) {
            C22577uq first = c22577uq;
            C22577uq second = c22577uq2;
            Intrinsics.m151744j(first, "first");
            Intrinsics.m151744j(second, "second");
            return (int) RangesKt.m151914o(first.m141649b().m142183b() - second.m141649b().m142183b(), -1L, 1L);
        }
    }
}
