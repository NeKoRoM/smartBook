package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class jc2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final v32 f154157a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hc2 f154158b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ic2 f154159c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final kc2 f154160d;

    /* JADX INFO: renamed from: e */
    private final Context f154161e;

    public /* synthetic */ jc2(Context context, v32 v32Var) {
        this(context, v32Var, new hc2(v32Var), new ic2(), new kc2());
    }

    @JvmOverloads
    public jc2(@NotNull Context context, @NotNull v32 wrapperVideoAd, @NotNull hc2 wrappedAdCreativesCreator, @NotNull ic2 wrappedAdExtensionsCreator, @NotNull kc2 wrappedViewableImpressionCreator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(wrapperVideoAd, "wrapperVideoAd");
        Intrinsics.m151744j(wrappedAdCreativesCreator, "wrappedAdCreativesCreator");
        Intrinsics.m151744j(wrappedAdExtensionsCreator, "wrappedAdExtensionsCreator");
        Intrinsics.m151744j(wrappedViewableImpressionCreator, "wrappedViewableImpressionCreator");
        this.f154157a = wrapperVideoAd;
        this.f154158b = wrappedAdCreativesCreator;
        this.f154159c = wrappedAdExtensionsCreator;
        this.f154160d = wrappedViewableImpressionCreator;
        this.f154161e = context.getApplicationContext();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m137732a(@NotNull List videoAds) {
        Intrinsics.m151744j(videoAds, "videoAds");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(videoAds, 10));
        Iterator it = videoAds.iterator();
        while (it.hasNext()) {
            v32 inlineVideoAd = (v32) it.next();
            ArrayList arrayListM136966a = this.f154158b.m136966a(inlineVideoAd);
            ic2 ic2Var = this.f154159c;
            v32 wrapperVideoAd = this.f154157a;
            ic2Var.getClass();
            Intrinsics.m151744j(inlineVideoAd, "videoAd");
            Intrinsics.m151744j(wrapperVideoAd, "wrapperVideoAd");
            d42 d42VarM141885l = inlineVideoAd.m141885l();
            d42 d42VarM141885l2 = wrapperVideoAd.m141885l();
            d42 d42VarM135229a = new d42.C21451a().m135228a(CollectionsKt.m151106T0(d42VarM141885l.m135226a(), d42VarM141885l2.m135226a())).m135230b(CollectionsKt.m151106T0(d42VarM141885l.m135227b(), d42VarM141885l2.m135227b())).m135229a();
            kc2 kc2Var = this.f154160d;
            v32 wrapperVideoAd2 = this.f154157a;
            kc2Var.getClass();
            Intrinsics.m151744j(inlineVideoAd, "inlineVideoAd");
            Intrinsics.m151744j(wrapperVideoAd2, "wrapperVideoAd");
            List listQ = CollectionsKt.m151045q(inlineVideoAd, wrapperVideoAd2);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listQ.iterator();
            while (it2.hasNext()) {
                z92 z92VarM141886m = ((v32) it2.next()).m141886m();
                List<String> listM143529a = z92VarM141886m != null ? z92VarM141886m.m143529a() : null;
                if (listM143529a == null) {
                    listM143529a = CollectionsKt.m151042n();
                }
                CollectionsKt.m151060E(arrayList2, listM143529a);
            }
            z92 z92Var = new z92(arrayList2);
            Map<String, List<String>> mapM141881h = inlineVideoAd.m141881h();
            Map<String, List<String>> mapM141881h2 = this.f154157a.m141881h();
            List listT0 = CollectionsKt.m151106T0(inlineVideoAd.m141877d(), this.f154157a.m141877d());
            Context context = this.f154161e;
            Intrinsics.m151743i(context, "context");
            arrayList.add(new v32.C22603a(context, inlineVideoAd.m141888o()).m141902f(inlineVideoAd.m141880g()).m141892a(arrayListM136966a).m141894a(mapM141881h).m141899c(inlineVideoAd.m141875b()).m141900d(inlineVideoAd.m141876c()).m141901e(inlineVideoAd.m141879f()).m141903g(inlineVideoAd.m141883j()).m141904h(inlineVideoAd.m141884k()).m141889a(d42VarM135229a).m141891a(z92Var).m141890a(inlineVideoAd.m141887n()).m141894a(mapM141881h2).m141893a(listT0).m141895a());
        }
        return arrayList;
    }
}
