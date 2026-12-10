package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class v11 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final g01 f159681a;

    public /* synthetic */ v11() {
        this(new g01());
    }

    public v11(@NotNull g01 nativeAdDataExtractor) {
        Intrinsics.m151744j(nativeAdDataExtractor, "nativeAdDataExtractor");
        this.f159681a = nativeAdDataExtractor;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static ArrayList m141818b(@NotNull s11 responseBody) {
        Intrinsics.m151744j(responseBody, "responseBody");
        List<fz0> listM140599e = responseBody.m140599e();
        if (listM140599e == null) {
            listM140599e = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM140599e.iterator();
        while (it.hasNext()) {
            String strM136489a = ((fz0) it.next()).m136489a();
            if (strM136489a != null) {
                arrayList.add(strM136489a);
            }
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static ArrayList m141819c(@NotNull s11 responseBody) {
        Intrinsics.m151744j(responseBody, "responseBody");
        List<fz0> listM140599e = responseBody.m140599e();
        if (listM140599e == null) {
            listM140599e = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM140599e, 10));
        Iterator<T> it = listM140599e.iterator();
        while (it.hasNext()) {
            arrayList.add(((fz0) it.next()).m136496g().m141125a());
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<String> m141820a(@NotNull s11 responseBody) {
        Intrinsics.m151744j(responseBody, "responseBody");
        List<fz0> listM140599e = responseBody.m140599e();
        if (listM140599e == null) {
            listM140599e = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM140599e, 10));
        Iterator<T> it = listM140599e.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f159681a.m136506a((fz0) it.next()));
        }
        return CollectionsKt.m151054A(arrayList);
    }
}
