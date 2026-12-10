package com.yandex.mobile.ads.impl;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.r2 */
/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class C22349r2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedHashMap f157526a;

    public C22349r2(@NotNull List<C22577uq> adBreaks) {
        Intrinsics.m151744j(adBreaks, "adBreaks");
        this.f157526a = m140219a(adBreaks);
    }

    /* JADX INFO: renamed from: a */
    private static LinkedHashMap m140219a(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedHashMap.put((C22577uq) it.next(), EnumC22286q2.f157051b);
        }
        return linkedHashMap;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final EnumC22286q2 m140220a(@NotNull C22577uq adBreak) {
        Intrinsics.m151744j(adBreak, "adBreak");
        EnumC22286q2 enumC22286q2 = (EnumC22286q2) this.f157526a.get(adBreak);
        return enumC22286q2 == null ? EnumC22286q2.f157055f : enumC22286q2;
    }

    /* JADX INFO: renamed from: a */
    public final void m140221a(@NotNull C22577uq adBreak, @NotNull EnumC22286q2 status) {
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(status, "status");
        if (status == EnumC22286q2.f157052c) {
            for (C22577uq c22577uq : this.f157526a.keySet()) {
                EnumC22286q2 enumC22286q2 = (EnumC22286q2) this.f157526a.get(c22577uq);
                if (EnumC22286q2.f157052c == enumC22286q2 || EnumC22286q2.f157053d == enumC22286q2) {
                    this.f157526a.put(c22577uq, EnumC22286q2.f157051b);
                }
            }
        }
        this.f157526a.put(adBreak, status);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m140222a() {
        List listQ = CollectionsKt.m151045q(EnumC22286q2.f157058i, EnumC22286q2.f157057h);
        Collection collectionValues = this.f157526a.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (listQ.contains((EnumC22286q2) it.next())) {
                return true;
            }
        }
        return false;
    }
}
