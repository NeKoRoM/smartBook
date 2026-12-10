package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class os0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static Set m139533a(@NotNull fz0 nativeAd) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        List<C22061me<?>> listM136491b = nativeAd.m136491b();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM136491b, 10));
        Iterator<T> it = listM136491b.iterator();
        while (it.hasNext()) {
            arrayList.add(((C22061me) it.next()).m138847d());
        }
        return CollectionsKt.m151147t1(CollectionsKt.m151083b0(arrayList, ms0.class));
    }
}
