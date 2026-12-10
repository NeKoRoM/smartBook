package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class mz0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hf0 f155755a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final v01 f155756b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final h11 f155757c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final s21 f155758d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final b31 f155759e;

    public /* synthetic */ mz0(hf0 hf0Var) {
        this(hf0Var, new v01(), new h11(), new s21(), new b31());
    }

    @JvmOverloads
    public mz0(@NotNull hf0 imageProvider, @NotNull v01 imageCreator, @NotNull h11 mediaCreator, @NotNull s21 assetRatingProvider, @NotNull b31 closeButtonCreator) {
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(imageCreator, "imageCreator");
        Intrinsics.m151744j(mediaCreator, "mediaCreator");
        Intrinsics.m151744j(assetRatingProvider, "assetRatingProvider");
        Intrinsics.m151744j(closeButtonCreator, "closeButtonCreator");
        this.f155755a = imageProvider;
        this.f155756b = imageCreator;
        this.f155757c = mediaCreator;
        this.f155758d = assetRatingProvider;
        this.f155759e = closeButtonCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21563er m139004a(@NotNull fz0 nativeAd) {
        C21878jn.a aVarM137807b;
        C22266pr.a aVar;
        List<mf0> listM138961a;
        Intrinsics.m151744j(nativeAd, "nativeAd");
        List<C22061me<?>> listM136491b = nativeAd.m136491b();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(listM136491b, 10)), 16));
        Iterator<T> it = listM136491b.iterator();
        while (it.hasNext()) {
            C22061me c22061me = (C22061me) it.next();
            Pair pairM150704a = TuplesKt.m150704a(c22061me.m138845b(), c22061me.m138847d());
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        Object obj = linkedHashMap.get(C14170v8.h.f104142I0);
        C22266pr c22266pr = null;
        ms0 ms0Var = obj instanceof ms0 ? (ms0) obj : null;
        Object obj2 = linkedHashMap.get("favicon");
        mf0 mf0Var = obj2 instanceof mf0 ? (mf0) obj2 : null;
        Object obj3 = linkedHashMap.get("icon");
        mf0 mf0Var2 = obj3 instanceof mf0 ? (mf0) obj3 : null;
        Object obj4 = linkedHashMap.get("close_button");
        C21878jn c21878jn = obj4 instanceof C21878jn ? (C21878jn) obj4 : null;
        Object obj5 = linkedHashMap.get(IronSourceSegment.AGE);
        String str = obj5 instanceof String ? (String) obj5 : null;
        Object obj6 = linkedHashMap.get("body");
        String str2 = obj6 instanceof String ? (String) obj6 : null;
        Object obj7 = linkedHashMap.get("call_to_action");
        String str3 = obj7 instanceof String ? (String) obj7 : null;
        Object obj8 = linkedHashMap.get(C14170v8.i.f104218D);
        String str4 = obj8 instanceof String ? (String) obj8 : null;
        Object obj9 = linkedHashMap.get("price");
        String str5 = obj9 instanceof String ? (String) obj9 : null;
        Object obj10 = linkedHashMap.get(CampaignEx.JSON_KEY_STAR);
        String str6 = obj10 instanceof String ? (String) obj10 : null;
        Object obj11 = linkedHashMap.get("review_count");
        String str7 = obj11 instanceof String ? (String) obj11 : null;
        Object obj12 = linkedHashMap.get("sponsored");
        String str8 = obj12 instanceof String ? (String) obj12 : null;
        Object obj13 = linkedHashMap.get("title");
        String str9 = obj13 instanceof String ? (String) obj13 : null;
        Object obj14 = linkedHashMap.get("warning");
        String str10 = obj14 instanceof String ? (String) obj14 : null;
        boolean z2 = linkedHashMap.get("feedback") != null;
        mf0 mf0Var3 = (ms0Var == null || (listM138961a = ms0Var.m138961a()) == null) ? null : (mf0) CollectionsKt.m151152w0(listM138961a);
        v01 v01Var = this.f155756b;
        hf0 imageProvider = this.f155755a;
        v01Var.getClass();
        Intrinsics.m151744j(imageProvider, "imageProvider");
        C21685gr c21685gr = mf0Var3 != null ? new C21685gr(imageProvider.mo136987a(mf0Var3), mf0Var3.m138868c(), mf0Var3.m138871f(), mf0Var3.m138866a()) : null;
        v01 v01Var2 = this.f155756b;
        hf0 imageProvider2 = this.f155755a;
        v01Var2.getClass();
        Intrinsics.m151744j(imageProvider2, "imageProvider");
        C21685gr c21685gr2 = mf0Var != null ? new C21685gr(imageProvider2.mo136987a(mf0Var), mf0Var.m138868c(), mf0Var.m138871f(), mf0Var.m138866a()) : null;
        v01 v01Var3 = this.f155756b;
        hf0 imageProvider3 = this.f155755a;
        v01Var3.getClass();
        Intrinsics.m151744j(imageProvider3, "imageProvider");
        C21685gr c21685gr3 = mf0Var2 != null ? new C21685gr(imageProvider3.mo136987a(mf0Var2), mf0Var2.m138868c(), mf0Var2.m138871f(), mf0Var2.m138866a()) : null;
        C21951kr c21951krM136873a = this.f155757c.m136873a(ms0Var);
        this.f155759e.getClass();
        if (c21878jn != null && (aVarM137807b = c21878jn.m137807b()) != null) {
            int iOrdinal = aVarM137807b.ordinal();
            if (iOrdinal == 0) {
                aVar = C22266pr.a.f156839b;
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar = C22266pr.a.f156840c;
            }
            c22266pr = new C22266pr(aVar, c21878jn.m137806a());
        }
        this.f155758d.getClass();
        return new C21563er(c21951krM136873a, c21685gr2, c21685gr3, c21685gr, c22266pr, str, str2, str3, str4, str5, s21.m140605a(str6), str7, str8, str9, str10, z2);
    }
}
