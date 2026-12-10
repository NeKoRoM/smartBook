package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class hc2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final v32 f153157a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lc2 f153158b;

    public /* synthetic */ hc2(v32 v32Var) {
        this(v32Var, new lc2());
    }

    public hc2(@NotNull v32 wrapperAd, @NotNull lc2 iconsProvider) {
        Intrinsics.m151744j(wrapperAd, "wrapperAd");
        Intrinsics.m151744j(iconsProvider, "iconsProvider");
        this.f153157a = wrapperAd;
        this.f153158b = iconsProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m136966a(@NotNull v32 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        List<C21625fs> wrapperAdCreatives = this.f153157a.m141878e();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = wrapperAdCreatives.iterator();
        while (it.hasNext()) {
            CollectionsKt.m151060E(arrayList, ((C21625fs) it.next()).m136449i());
        }
        List<C21625fs> listM141878e = videoAd.m141878e();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listM141878e, 10));
        for (C21625fs adCreative : listM141878e) {
            this.f153158b.getClass();
            Intrinsics.m151744j(adCreative, "adCreative");
            Intrinsics.m151744j(wrapperAdCreatives, "wrapperAdCreatives");
            List<he0> listM136445e = adCreative.m136445e();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(listM136445e, 10));
            Iterator<T> it2 = listM136445e.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((he0) it2.next()).m136971a());
            }
            Set setS1 = CollectionsKt.m151145s1(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            Iterator<T> it3 = wrapperAdCreatives.iterator();
            while (it3.hasNext()) {
                CollectionsKt.m151060E(arrayList4, ((C21625fs) it3.next()).m136445e());
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : arrayList4) {
                if (setS1.add(((he0) obj).m136971a())) {
                    arrayList5.add(obj);
                }
            }
            arrayList2.add(new C21625fs.a().m136457b(adCreative.m136446f()).m136458b(adCreative.m136447g()).m136453a(adCreative.m136445e()).m136459c(arrayList).m136452a(adCreative.m136442b()).m136451a(adCreative.m136448h()).m136450a(adCreative.m136444d()).m136453a(arrayList5).m136459c(adCreative.m136449i()).m136454a());
        }
        return arrayList2;
    }
}
