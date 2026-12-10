package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class cv0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final dv0 f151154a;

    public cv0(@NotNull dv0 networksDataProvider) {
        Intrinsics.m151744j(networksDataProvider, "networksDataProvider");
        this.f151154a = networksDataProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m135084a(@NotNull List mediationNetworks) {
        Intrinsics.m151744j(mediationNetworks, "mediationNetworks");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(mediationNetworks, 10));
        Iterator it = mediationNetworks.iterator();
        while (it.hasNext()) {
            C21433cv c21433cv = (C21433cv) it.next();
            List<String> listM135080b = c21433cv.m135080b();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listM135080b, 10));
            for (String str : listM135080b) {
                List listN0 = StringsKt.m157994N0(str, new char[]{'.'}, false, 0, 6, null);
                String str2 = (String) CollectionsKt.m151154x0(listN0, CollectionsKt.m151044p(listN0) - 1);
                if (str2 == null) {
                    str2 = "";
                }
                arrayList2.add(new pu0.C22272b(str2, str));
            }
            arrayList.add(new pu0(c21433cv.m135083e(), arrayList2));
        }
        return this.f151154a.m135583a(arrayList);
    }
}
