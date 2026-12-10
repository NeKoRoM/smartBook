package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ye */
/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class C22827ye {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedHashMap f161403a;

    public C22827ye(@NotNull List<? extends C22061me<?>> assets) {
        Intrinsics.m151744j(assets, "assets");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(assets, 10)), 16));
        Iterator<T> it = assets.iterator();
        while (it.hasNext()) {
            C22061me c22061me = (C22061me) it.next();
            Pair pairM150704a = TuplesKt.m150704a(c22061me.m138845b(), c22061me.m138847d());
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        this.f161403a = linkedHashMap;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final ms0 m143183a() {
        Object obj = this.f161403a.get(C14170v8.h.f104142I0);
        if (obj instanceof ms0) {
            return (ms0) obj;
        }
        return null;
    }
}
