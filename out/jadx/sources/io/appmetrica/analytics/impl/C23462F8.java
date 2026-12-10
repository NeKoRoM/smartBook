package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.F8 */
/* JADX INFO: loaded from: classes6.dex */
public final class C23462F8 implements Converter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, byte[]> toModel(@NotNull byte[] bArr) {
        C23486G8[] c23486g8Arr = ((C23510H8) MessageNano.mergeFrom(new C23510H8(), bArr)).f163343a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(c23486g8Arr.length), 16));
        for (C23486G8 c23486g8 : c23486g8Arr) {
            Pair pairM150704a = TuplesKt.m150704a(c23486g8.f163262a, c23486g8.f163263b);
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        return linkedHashMap;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final byte[] fromModel(@NotNull Map<String, byte[]> map) {
        C23510H8 c23510h8 = new C23510H8();
        C23486G8[] c23486g8Arr = new C23486G8[map.size()];
        int i3 = 0;
        for (Object obj : map.entrySet()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            Map.Entry entry = (Map.Entry) obj;
            C23486G8 c23486g8 = new C23486G8();
            c23486g8.f163262a = (String) entry.getKey();
            c23486g8.f163263b = (byte[]) entry.getValue();
            c23486g8Arr[i3] = c23486g8;
            i3 = i4;
        }
        c23510h8.f163343a = c23486g8Arr;
        return MessageNano.toByteArray(c23510h8);
    }
}
