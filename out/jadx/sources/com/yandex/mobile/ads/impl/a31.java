package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class a31 implements sz0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final o01 f149769a;

    public /* synthetic */ a31(lo1 lo1Var) {
        this(lo1Var, new o01(lo1Var));
    }

    public a31(@NotNull lo1 sdkEnvironmentModule, @NotNull o01 nativeAdFactory) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(nativeAdFactory, "nativeAdFactory");
        this.f149769a = nativeAdFactory;
    }

    @Override // com.yandex.mobile.ads.impl.sz0
    /* JADX INFO: renamed from: a */
    public final void mo133783a(@NotNull Context context, @NotNull rz0 nativeAdBlock, @NotNull hf0 imageProvider, @NotNull qz0 nativeAdBinderFactory, @NotNull n01 nativeAdFactoriesProvider, @NotNull a01 nativeAdControllers, @NotNull c01 nativeAdCreationListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(nativeAdBinderFactory, "nativeAdBinderFactory");
        Intrinsics.m151744j(nativeAdFactoriesProvider, "nativeAdFactoriesProvider");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        Intrinsics.m151744j(nativeAdCreationListener, "nativeAdCreationListener");
        List<fz0> listM140599e = nativeAdBlock.m140588c().m140599e();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM140599e.iterator();
        while (it.hasNext()) {
            fz0 fz0Var = (fz0) it.next();
            Iterator it2 = it;
            ArrayList arrayList2 = arrayList;
            k11 k11VarM139326a = this.f149769a.m139326a(context, nativeAdBlock, imageProvider, nativeAdBinderFactory, nativeAdFactoriesProvider, nativeAdControllers, fz0Var);
            if (k11VarM139326a != null) {
                arrayList2.add(k11VarM139326a);
            }
            arrayList = arrayList2;
            it = it2;
        }
        ArrayList arrayList3 = arrayList;
        if (arrayList3.isEmpty()) {
            nativeAdCreationListener.mo133688a(C22485t6.m141014v());
        } else {
            nativeAdCreationListener.mo133689a(arrayList3);
        }
    }
}
