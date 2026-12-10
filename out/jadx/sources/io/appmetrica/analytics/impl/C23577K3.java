package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.K3 */
/* JADX INFO: loaded from: classes10.dex */
public final class C23577K3 implements ProtobufConverter {
    /* JADX INFO: renamed from: a */
    public static C23529I3 m144292a(C23601L3 c23601l3) {
        LinkedHashMap linkedHashMap;
        EnumC23701P7 enumC23701P7;
        C23649N3 c23649n3 = c23601l3.f163513a;
        if (c23649n3 != null) {
            C23625M3[] c23625m3Arr = c23649n3.f163599a;
            linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(c23625m3Arr.length), 16));
            for (C23625M3 c23625m3 : c23625m3Arr) {
                Pair pairM150704a = TuplesKt.m150704a(c23625m3.f163556a, c23625m3.f163557b);
                linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
            }
        } else {
            linkedHashMap = null;
        }
        int i3 = c23601l3.f163514b;
        if (i3 == 0) {
            enumC23701P7 = EnumC23701P7.f163701b;
        } else if (i3 == 1) {
            enumC23701P7 = EnumC23701P7.f163702c;
        } else if (i3 != 2) {
            enumC23701P7 = i3 != 3 ? EnumC23701P7.f163701b : EnumC23701P7.f163704e;
        } else {
            enumC23701P7 = EnumC23701P7.f163703d;
        }
        return new C23529I3(linkedHashMap, enumC23701P7);
    }

    /* JADX INFO: renamed from: a */
    public static C23601L3 m144293a(C23529I3 c23529i3) {
        C23649N3 c23649n3;
        C23601L3 c23601l3 = new C23601L3();
        Map map = c23529i3.f163364a;
        int i3 = 0;
        if (map != null) {
            c23649n3 = new C23649N3();
            int size = map.size();
            C23625M3[] c23625m3Arr = new C23625M3[size];
            for (int i4 = 0; i4 < size; i4++) {
                c23625m3Arr[i4] = new C23625M3();
            }
            c23649n3.f163599a = c23625m3Arr;
            int i5 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                C23625M3 c23625m3 = c23649n3.f163599a[i5];
                c23625m3.f163556a = str;
                c23625m3.f163557b = str2;
                i5++;
            }
        } else {
            c23649n3 = null;
        }
        c23601l3.f163513a = c23649n3;
        int iOrdinal = c23529i3.f163365b.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                i3 = 2;
                if (iOrdinal != 2) {
                    i3 = 3;
                    if (iOrdinal != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            } else {
                i3 = 1;
            }
        }
        c23601l3.f163514b = i3;
        return c23601l3;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23553J3 toModel(@NotNull C23673O3 c23673o3) {
        C23601L3 c23601l3 = c23673o3.f163642a;
        if (c23601l3 == null) {
            c23601l3 = new C23601L3();
        }
        C23529I3 c23529i3M144292a = m144292a(c23601l3);
        C23601L3[] c23601l3Arr = c23673o3.f163643b;
        ArrayList arrayList = new ArrayList(c23601l3Arr.length);
        for (C23601L3 c23601l4 : c23601l3Arr) {
            arrayList.add(m144292a(c23601l4));
        }
        return new C23553J3(c23529i3M144292a, arrayList);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23673O3 fromModel(@NotNull C23553J3 c23553j3) {
        C23673O3 c23673o3 = new C23673O3();
        c23673o3.f163642a = m144293a(c23553j3.f163427a);
        int size = c23553j3.f163428b.size();
        C23601L3[] c23601l3Arr = new C23601L3[size];
        for (int i3 = 0; i3 < size; i3++) {
            c23601l3Arr[i3] = m144293a((C23529I3) c23553j3.f163428b.get(i3));
        }
        c23673o3.f163643b = c23601l3Arr;
        return c23673o3;
    }
}
