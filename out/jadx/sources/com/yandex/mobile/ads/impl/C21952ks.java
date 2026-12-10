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

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ks */
/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class C21952ks implements k82 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C21625fs f154769a;

    C21952ks(C21625fs c21625fs) {
        this.f154769a = c21625fs;
    }

    @Override // com.yandex.mobile.ads.impl.k82
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, List<String>> mo136078a() {
        C21813is c21813isM136443c = this.f154769a.m136443c();
        List<ez1> listM137586c = c21813isM136443c != null ? c21813isM136443c.m137586c() : null;
        if (listM137586c == null) {
            listM137586c = CollectionsKt.m151042n();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listM137586c) {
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
