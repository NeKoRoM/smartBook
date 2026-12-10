package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.w6 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24543w6 implements Converter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, List<String>> toModel(@NotNull C24428rl[] c24428rlArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(c24428rlArr.length), 16));
        for (C24428rl c24428rl : c24428rlArr) {
            Pair pairM150704a = TuplesKt.m150704a(c24428rl.f165656a, ArraysKt.m151013y1(c24428rl.f165657b));
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        return linkedHashMap;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24428rl[] fromModel(@NotNull Map<String, ? extends List<String>> map) {
        C24428rl[] c24428rlArr = new C24428rl[map.size()];
        int i3 = 0;
        for (Object obj : map.entrySet()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            Map.Entry entry = (Map.Entry) obj;
            C24428rl c24428rl = new C24428rl();
            c24428rl.f165656a = (String) entry.getKey();
            Object[] array = ((Collection) entry.getValue()).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            c24428rl.f165657b = (String[]) array;
            c24428rlArr[i3] = c24428rl;
            i3 = i4;
        }
        return c24428rlArr;
    }
}
