package com.yandex.mobile.ads.impl;

import com.monetization.ads.mediation.base.C17678a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class dv0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private String f151685a;

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m135583a(@NotNull List networks) {
        C17678a c17678a;
        tu0.C22525c c22525c;
        Intrinsics.m151744j(networks, "networks");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(networks, 10));
        Iterator it = networks.iterator();
        while (it.hasNext()) {
            pu0 pu0Var = (pu0) it.next();
            List<pu0.C22272b> listM139897b = pu0Var.m139897b();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listM139897b, 10));
            for (pu0.C22272b c22272b : listM139897b) {
                try {
                    c17678a = (C17678a) yh1.C22841a.m143252a(c22272b.m139901a(), new Object[0]);
                } catch (Exception unused) {
                    c17678a = null;
                }
                if (c17678a == null) {
                    c22525c = new tu0.C22525c(c22272b.m139902b(), null, false);
                } else {
                    if (this.f151685a == null) {
                        this.f151685a = c17678a.getAdapterInfo().getNetworkSdkVersion();
                    }
                    c22525c = new tu0.C22525c(c22272b.m139902b(), c17678a.getAdapterInfo().getCom.ironsource.qs.c java.lang.String(), true);
                }
                arrayList2.add(c22525c);
            }
            String str = this.f151685a;
            this.f151685a = null;
            arrayList.add(new tu0(pu0Var.m139898c(), str, arrayList2));
        }
        return arrayList;
    }
}
