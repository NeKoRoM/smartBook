package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Lj */
/* JADX INFO: loaded from: classes10.dex */
public final class C23617Lj implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23665Nj fromModel(@NotNull Map<String, byte[]> map) {
        C23665Nj c23665Nj = new C23665Nj();
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            C23689Oj c23689Oj = new C23689Oj();
            c23689Oj.f163683a = entry.getKey().getBytes(Charsets.UTF_8);
            c23689Oj.f163684b = entry.getValue();
            arrayList.add(c23689Oj);
        }
        Object[] array = arrayList.toArray(new C23689Oj[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        c23665Nj.f163627a = (C23689Oj[]) array;
        return c23665Nj;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, byte[]> toModel(@NotNull C23665Nj c23665Nj) {
        C23689Oj[] c23689OjArr = c23665Nj.f163627a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(c23689OjArr.length), 16));
        for (C23689Oj c23689Oj : c23689OjArr) {
            Pair pairM150704a = TuplesKt.m150704a(new String(c23689Oj.f163683a, Charsets.UTF_8), c23689Oj.f163684b);
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        return linkedHashMap;
    }
}
