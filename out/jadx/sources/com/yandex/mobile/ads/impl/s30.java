package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class s30 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C22061me<?>> f158184a;

    /* JADX WARN: Multi-variable type inference failed */
    public s30(@NotNull List<? extends C22061me<?>> assets) {
        Intrinsics.m151744j(assets, "assets");
        this.f158184a = assets;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m140607a(@NotNull a21 nativeAdViewAdapter) {
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        List<C22061me<?>> list = this.f158184a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((C22061me) obj).m138849f()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            InterfaceC22126ne<?> interfaceC22126neM133692a = nativeAdViewAdapter.m133692a((C22061me) obj2);
            if (interfaceC22126neM133692a == null || !interfaceC22126neM133692a.mo137573b()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C22061me) it.next()).m138845b());
        }
        return arrayList3;
    }
}
