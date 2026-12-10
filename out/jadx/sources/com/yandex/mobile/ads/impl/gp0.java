package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class gp0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22458sq f152879a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22726x2 f152880b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22803y2 f152881c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final bp0 f152882d;

    public gp0(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull C22458sq instreamAd) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(instreamAd, "instreamAd");
        this.f152879a = instreamAd;
        this.f152880b = new C22726x2();
        this.f152881c = new C22803y2();
        this.f152882d = new bp0(context, sdkEnvironmentModule, instreamAd);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m136778a(@Nullable String breakType) {
        C22803y2 c22803y2 = this.f152881c;
        List<C22577uq> adBreaks = this.f152879a.m140811a();
        c22803y2.getClass();
        Intrinsics.m151744j(adBreaks, "adBreaks");
        ArrayList arrayList = new ArrayList(adBreaks);
        Collections.sort(arrayList, new C22803y2.a());
        ArrayList<C22577uq> adBreaks2 = new ArrayList(arrayList);
        this.f152880b.getClass();
        Intrinsics.m151744j(breakType, "breakType");
        Intrinsics.m151744j(adBreaks2, "adBreaks");
        ArrayList arrayList2 = new ArrayList();
        for (C22577uq c22577uq : adBreaks2) {
            if (Intrinsics.m151739e(c22577uq.m141652e(), breakType)) {
                if (C22645vq.a.f160152d == c22577uq.m141649b().m142182a()) {
                    arrayList2.add(c22577uq);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(this.f152882d.m134550a((C22577uq) it.next()));
        }
        return arrayList3;
    }
}
