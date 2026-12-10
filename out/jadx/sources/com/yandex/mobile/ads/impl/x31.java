package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class x31 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22874z4 f160732a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21543ef f160733b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final rf0 f160734c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final tf0 f160735d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final bf0 f160736e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.x31$a */
    /* JADX INFO: loaded from: classes11.dex */
    public interface InterfaceC22728a {
        /* JADX INFO: renamed from: a */
        void mo135688a();
    }

    public /* synthetic */ x31(Context context, C22874z4 c22874z4) {
        this(context, c22874z4, new C21543ef(), new rf0(), new tf0(), new bf0(context));
    }

    @JvmOverloads
    public x31(@NotNull Context context, @NotNull C22874z4 adLoadingPhasesManager, @NotNull C21543ef assetsFilter, @NotNull rf0 imageValuesFilter, @NotNull tf0 imageValuesProvider, @NotNull bf0 imageLoadManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(assetsFilter, "assetsFilter");
        Intrinsics.m151744j(imageValuesFilter, "imageValuesFilter");
        Intrinsics.m151744j(imageValuesProvider, "imageValuesProvider");
        Intrinsics.m151744j(imageLoadManager, "imageLoadManager");
        this.f160732a = adLoadingPhasesManager;
        this.f160733b = assetsFilter;
        this.f160734c = imageValuesFilter;
        this.f160735d = imageValuesProvider;
        this.f160736e = imageLoadManager;
    }

    /* JADX INFO: renamed from: a */
    public final void m142608a(@NotNull rz0 nativeAdBlock, @NotNull we1 imageProvider, @NotNull InterfaceC22728a nativeImagesLoadListener) {
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(nativeImagesLoadListener, "nativeImagesLoadListener");
        if (!nativeAdBlock.m140587b().m138407M()) {
            ((e41.C21520b) nativeImagesLoadListener).mo135688a();
            return;
        }
        s11 nativeAdResponse = nativeAdBlock.m140588c();
        List<fz0> nativeAds = nativeAdResponse.m140599e();
        tf0 tf0Var = this.f160735d;
        tf0Var.getClass();
        Intrinsics.m151744j(nativeAds, "nativeAds");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(nativeAds, 10));
        for (fz0 fz0Var : nativeAds) {
            arrayList.add(tf0Var.m141073a(fz0Var.m136491b(), fz0Var.m136494e()));
        }
        Set setT1 = CollectionsKt.m151147t1(CollectionsKt.m151054A(arrayList));
        this.f160736e.getClass();
        Intrinsics.m151744j(nativeAdResponse, "nativeAdResponse");
        List<d00> listM140597c = nativeAdResponse.m140597c();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = listM140597c.iterator();
        while (it.hasNext()) {
            List<mf0> listM135176d = ((d00) it.next()).m135176d();
            if (listM135176d != null) {
                arrayList2.add(listM135176d);
            }
        }
        Set setL = SetsKt.m151249l(setT1, CollectionsKt.m151147t1(CollectionsKt.m151054A(arrayList2)));
        HashSet hashSet = new HashSet();
        for (Object obj : setL) {
            if (((mf0) obj).m138867b()) {
                hashSet.add(obj);
            }
        }
        C22874z4 c22874z4 = this.f160732a;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161267n;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4.m143499a(adLoadingPhaseType, null);
        this.f160736e.m134401a(hashSet, new y31(this, nativeAdBlock, imageProvider, nativeImagesLoadListener));
    }
}
