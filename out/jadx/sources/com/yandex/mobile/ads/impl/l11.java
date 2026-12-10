package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class l11 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static Set m138359a(@NotNull k11 nativeAdPrivate) {
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        return m138360a(nativeAdPrivate, null);
    }

    /* JADX INFO: renamed from: a */
    private static Set m138360a(k11 k11Var, EnumC22913zz enumC22913zz) {
        List<d00> listMo135218c = k11Var.mo135218c();
        if (listMo135218c != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listMo135218c.iterator();
            while (it.hasNext()) {
                CollectionsKt.m151060E(arrayList, ((d00) it.next()).m135173a());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                C22866yz c22866yz = (C22866yz) obj;
                if (enumC22913zz == null || c22866yz.m143459b() == enumC22913zz) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((C22866yz) it2.next()).m143458a());
            }
            Set setT1 = CollectionsKt.m151147t1(arrayList3);
            if (setT1 != null) {
                return setT1;
            }
        }
        return SetsKt.m151242e();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static Set m138361b(@NotNull k11 nativeAdPrivate) {
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        return m138360a(nativeAdPrivate, EnumC22913zz.f162084b);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static Set m138362c(@NotNull k11 nativeAdPrivate) {
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        return m138360a(nativeAdPrivate, EnumC22913zz.f162085c);
    }
}
