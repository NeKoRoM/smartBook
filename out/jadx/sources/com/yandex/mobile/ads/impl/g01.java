package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class g01 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21600ff f152584a;

    public /* synthetic */ g01() {
        this(new C21600ff());
    }

    @JvmOverloads
    public g01(@NotNull C21600ff assetsImagesProvider) {
        Intrinsics.m151744j(assetsImagesProvider, "assetsImagesProvider");
        this.f152584a = assetsImagesProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<String> m136506a(@NotNull fz0 nativeAd) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        C21600ff c21600ff = this.f152584a;
        List<C22061me<?>> listM136491b = nativeAd.m136491b();
        c21600ff.getClass();
        Set setM136148a = C21600ff.m136148a(listM136491b);
        ArrayList arrayList = new ArrayList();
        Iterator it = setM136148a.iterator();
        while (it.hasNext()) {
            String strM138868c = ((mf0) it.next()).m138868c();
            if (strM138868c != null) {
                arrayList.add(strM138868c);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.m151137o1(arrayList2);
    }
}
