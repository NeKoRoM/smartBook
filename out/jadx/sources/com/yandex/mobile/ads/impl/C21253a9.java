package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a9 */
/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class C21253a9 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static List m133867a(@NotNull AbstractC22526tv.g adapter) {
        Intrinsics.m151744j(adapter, "adapter");
        List listC = CollectionsKt.m151031c();
        listC.add(AbstractC22526tv.d.f158965a);
        listC.add(new AbstractC22526tv.e("Info"));
        if (adapter.m141214i() == EnumC21569eu.f152126c && adapter.m141206a() != null) {
            String strM141212g = adapter.m141212g();
            listC.add(new AbstractC22526tv.f((strM141212g == null || StringsKt.m158041n0(strM141212g)) ? "ID" : adapter.m141212g(), adapter.m141206a()));
        }
        listC.add(new AbstractC22526tv.f("Type", adapter.m141214i().m135986a()));
        List<C21372bv> listM141213h = adapter.m141213h();
        if (listM141213h != null) {
            for (C21372bv c21372bv : listM141213h) {
                listC.add(new AbstractC22526tv.f(c21372bv.m134625a(), c21372bv.m134626b()));
            }
        }
        List<C22716wv> listM141207b = adapter.m141207b();
        if (listM141207b != null && !listM141207b.isEmpty()) {
            listC.add(AbstractC22526tv.d.f158965a);
            listC.add(new AbstractC22526tv.e("CPM floors"));
            String strM141212g2 = adapter.m141212g();
            String str = (strM141212g2 == null || StringsKt.m158041n0(strM141212g2)) ? "" : adapter.m141212g() + ": ";
            for (C22716wv c22716wv : adapter.m141207b()) {
                listC.add(new AbstractC22526tv.f(str + c22716wv.m142568b(), "cpm: " + c22716wv.m142567a()));
            }
        }
        return CollectionsKt.m151029a(listC);
    }
}
