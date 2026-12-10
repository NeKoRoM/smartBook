package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ff */
/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class C21600ff {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static Set m136148a(@NotNull List assets) {
        Intrinsics.m151744j(assets, "assets");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(assets, 10));
        Iterator it = assets.iterator();
        while (it.hasNext()) {
            arrayList.add(((C22061me) it.next()).m138847d());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            List<mf0> listE = obj instanceof mf0 ? CollectionsKt.m151033e(obj) : obj instanceof ms0 ? ((ms0) obj).m138961a() : null;
            if (listE != null) {
                arrayList2.add(listE);
            }
        }
        return CollectionsKt.m151147t1(CollectionsKt.m151054A(arrayList2));
    }
}
