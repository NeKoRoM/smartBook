package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class ki1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C22061me<?>> f154669a;

    /* JADX WARN: Multi-variable type inference failed */
    public ki1(@NotNull List<? extends C22061me<?>> assets) {
        Intrinsics.m151744j(assets, "assets");
        this.f154669a = assets;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m138229a(@NotNull a21 viewAdapter) {
        Intrinsics.m151744j(viewAdapter, "viewAdapter");
        List<C22061me<?>> list = this.f154669a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            InterfaceC22126ne<?> interfaceC22126neM133692a = viewAdapter.m133692a((C22061me) obj);
            if (interfaceC22126neM133692a != null && interfaceC22126neM133692a.mo137573b()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C22061me) it.next()).m138845b());
        }
        return arrayList2;
    }
}
