package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class f42 implements k82 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ v32 f152283a;

    f42(v32 v32Var) {
        this.f152283a = v32Var;
    }

    @Override // com.yandex.mobile.ads.impl.k82
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, List<String>> mo136078a() {
        List<ez1> listM135227b = this.f152283a.m141885l().m135227b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listM135227b) {
            String strM136033a = ((ez1) obj).m136033a();
            Object arrayList = linkedHashMap.get(strM136033a);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strM136033a, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.m151195f(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ez1) it.next()).m136035c());
            }
            linkedHashMap2.put(key, arrayList2);
        }
        return linkedHashMap2;
    }
}
