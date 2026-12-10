package com.yandex.mobile.ads.impl;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z4 */
/* JADX INFO: loaded from: classes5.dex */
public final class C22874z4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f161790a = new Object();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ab1 f161791b = new ab1();

    /* JADX INFO: renamed from: c */
    @NotNull
    private final LinkedHashMap f161792c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ArrayList f161793d = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final void m143496a() {
        synchronized (this.f161790a) {
            this.f161792c.clear();
            this.f161793d.clear();
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m143497a(@NotNull EnumC22809y4 adLoadingPhaseType) {
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        ab1 parametersProvider = this.f161791b;
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        Intrinsics.m151744j(parametersProvider, "parametersProvider");
        m143498a(adLoadingPhaseType, parametersProvider, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m143498a(@NotNull EnumC22809y4 adLoadingPhaseType, @NotNull bb1 parametersProvider, @Nullable u22 u22Var) {
        Long l2;
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        Intrinsics.m151744j(parametersProvider, "parametersProvider");
        synchronized (this.f161790a) {
            try {
                Map map = (Map) this.f161792c.get(adLoadingPhaseType);
                Long lValueOf = (map == null || (l2 = (Long) map.get(u22Var)) == null) ? null : Long.valueOf(SystemClock.elapsedRealtime() - l2.longValue());
                if (lValueOf != null) {
                    this.f161793d.add(new C22730x4(adLoadingPhaseType, parametersProvider.mo133901a(lValueOf.longValue())));
                }
                Map map2 = (Map) this.f161792c.get(adLoadingPhaseType);
                if (map2 != null) {
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m143499a(@NotNull EnumC22809y4 adLoadingPhaseType, @Nullable Object obj) {
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        synchronized (this.f161790a) {
            try {
                Map linkedHashMap = (Map) this.f161792c.get(adLoadingPhaseType);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                this.f161792c.put(adLoadingPhaseType, linkedHashMap);
                linkedHashMap.put(obj, Long.valueOf(SystemClock.elapsedRealtime()));
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<C22730x4> m143500b() {
        List<C22730x4> listO1;
        synchronized (this.f161790a) {
            listO1 = CollectionsKt.m151137o1(this.f161793d);
        }
        return listO1;
    }

    /* JADX INFO: renamed from: c */
    public final void m143501c() {
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161258e;
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        m143499a(adLoadingPhaseType, null);
    }
}
