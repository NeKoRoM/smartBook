package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Tc */
/* JADX INFO: loaded from: classes5.dex */
public final class C23801Tc implements Converter {

    /* JADX INFO: renamed from: a */
    public final C23349Aj f163876a = C24235ka.m145367h().m145381m();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, Object> toModel(@NotNull C24506ul[] c24506ulArr) {
        Map<String, C23538Ic> mapMo143940b = this.f163876a.mo143940b();
        ArrayList arrayList = new ArrayList();
        for (C24506ul c24506ul : c24506ulArr) {
            C23538Ic c23538Ic = mapMo143940b.get(c24506ul.f165847a);
            Pair pairM150704a = c23538Ic != null ? TuplesKt.m150704a(c24506ul.f165847a, c23538Ic.f163379c.toModel(c24506ul.f165848b)) : null;
            if (pairM150704a != null) {
                arrayList.add(pairM150704a);
            }
        }
        return MapsKt.m151221z(arrayList);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24506ul[] fromModel(@NotNull Map<String, ? extends Object> map) {
        C24506ul c24506ul;
        Map<String, C23538Ic> mapMo143940b = this.f163876a.mo143940b();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            C23538Ic c23538Ic = mapMo143940b.get(key);
            if (c23538Ic == null || value == null) {
                c24506ul = null;
            } else {
                c24506ul = new C24506ul();
                c24506ul.f165847a = key;
                c24506ul.f165848b = (byte[]) c23538Ic.f163379c.fromModel(value);
            }
            if (c24506ul != null) {
                arrayList.add(c24506ul);
            }
        }
        Object[] array = arrayList.toArray(new C24506ul[0]);
        if (array != null) {
            return (C24506ul[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }
}
