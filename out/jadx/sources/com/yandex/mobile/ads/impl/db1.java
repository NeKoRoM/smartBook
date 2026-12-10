package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class db1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22874z4 f151398a;

    public db1(@NotNull C22874z4 adLoadingPhasesManager) {
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        this.f151398a = adLoadingPhasesManager;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final LinkedHashMap m135340a(@NotNull Set phases) {
        Intrinsics.m151744j(phases, "phases");
        Sequence<C22730x4> sequenceR = SequencesKt.m157815r(CollectionsKt.m151120g0(this.f151398a.m143500b()), new cb1(phases));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C22730x4 c22730x4 : sequenceR) {
            String strM143076a = c22730x4.m142659a().m143076a();
            Object arrayList = linkedHashMap.get(strM143076a);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strM143076a, arrayList);
            }
            ((List) arrayList).add(c22730x4.m142660b());
        }
        return linkedHashMap;
    }
}
