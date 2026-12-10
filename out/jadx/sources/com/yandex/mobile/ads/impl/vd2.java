package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.InstreamAd;
import com.yandex.mobile.ads.instream.InstreamAdBreak;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class vd2 implements InstreamAd {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22458sq f159857a;

    public vd2(@NotNull C22458sq coreInstreamAd) {
        Intrinsics.m151744j(coreInstreamAd, "coreInstreamAd");
        this.f159857a = coreInstreamAd;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22458sq m141988a() {
        return this.f159857a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vd2) && Intrinsics.m151739e(this.f159857a, ((vd2) obj).f159857a);
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAd
    @NotNull
    public final List<InstreamAdBreak> getAdBreaks() {
        List<C22577uq> listM140811a = this.f159857a.m140811a();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM140811a, 10));
        Iterator<T> it = listM140811a.iterator();
        while (it.hasNext()) {
            arrayList.add(new wd2((C22577uq) it.next()));
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.f159857a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "YandexInstreamAd(coreInstreamAd=" + this.f159857a + ")";
    }
}
