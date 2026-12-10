package com.yandex.metrica.impl.p356ob;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fa */
/* JADX INFO: loaded from: classes5.dex */
public final class C20641fa implements InterfaceC20614ea<Map<String, ? extends List<? extends String>>, C20782kg.d[]> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NotNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Map<String, List<String>> mo130023a(@NotNull C20782kg.d[] dVarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(dVarArr.length), 16));
        for (C20782kg.d dVar : dVarArr) {
            String str = dVar.f147943b;
            String[] strArr = dVar.f147944c;
            Intrinsics.m151743i(strArr, "it.hosts");
            Pair pairM150704a = TuplesKt.m150704a(str, ArraysKt.m151013y1(strArr));
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        return linkedHashMap;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public C20782kg.d[] m132110a(@NotNull Map<String, ? extends List<String>> map) {
        int size = map.size();
        C20782kg.d[] dVarArr = new C20782kg.d[size];
        for (int i3 = 0; i3 < size; i3++) {
            dVarArr[i3] = new C20782kg.d();
        }
        int i4 = 0;
        for (Object obj : map.entrySet()) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.m151052x();
            }
            Map.Entry entry = (Map.Entry) obj;
            dVarArr[i4].f147943b = (String) entry.getKey();
            C20782kg.d dVar = dVarArr[i4];
            Object[] array = ((Collection) entry.getValue()).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            dVar.f147944c = (String[]) array;
            i4 = i5;
        }
        return dVarArr;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ C20782kg.d[] mo130024b(Map<String, ? extends List<? extends String>> map) {
        return m132110a((Map<String, ? extends List<String>>) map);
    }
}
