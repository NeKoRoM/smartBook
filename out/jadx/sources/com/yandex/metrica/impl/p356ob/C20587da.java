package com.yandex.metrica.impl.p356ob;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.da */
/* JADX INFO: loaded from: classes13.dex */
public final class C20587da implements InterfaceC20614ea<C20222P3, C20593dg> {
    /* JADX INFO: renamed from: a */
    private final C20222P3.a m131924a(C20593dg.a aVar) {
        EnumC19944E0 enumC19944E0;
        C20593dg.b bVar = aVar.f147210b;
        Map<String, String> mapM131926a = bVar != null ? m131926a(bVar) : null;
        int i3 = aVar.f147211c;
        if (i3 == 0) {
            enumC19944E0 = EnumC19944E0.UNDEFINED;
        } else if (i3 == 1) {
            enumC19944E0 = EnumC19944E0.APP;
        } else if (i3 != 2) {
            enumC19944E0 = i3 != 3 ? EnumC19944E0.UNDEFINED : EnumC19944E0.RETAIL;
        } else {
            enumC19944E0 = EnumC19944E0.SATELLITE;
        }
        return new C20222P3.a(mapM131926a, enumC19944E0);
    }

    /* JADX INFO: renamed from: a */
    private final C20593dg.a m131925a(C20222P3.a aVar) {
        C20593dg.b bVar;
        C20593dg.a aVar2 = new C20593dg.a();
        Map<String, String> mapM130935b = aVar.m130935b();
        int i3 = 0;
        if (mapM130935b != null) {
            bVar = new C20593dg.b();
            int size = mapM130935b.size();
            C20593dg.b.a[] aVarArr = new C20593dg.b.a[size];
            for (int i4 = 0; i4 < size; i4++) {
                aVarArr[i4] = new C20593dg.b.a();
            }
            bVar.f147212b = aVarArr;
            int i5 = 0;
            for (Map.Entry<String, String> entry : mapM130935b.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                C20593dg.b.a aVar3 = bVar.f147212b[i5];
                aVar3.f147214b = key;
                aVar3.f147215c = value;
                i5++;
            }
        } else {
            bVar = null;
        }
        aVar2.f147210b = bVar;
        int iOrdinal = aVar.mo130228a().ordinal();
        if (iOrdinal == 1) {
            i3 = 1;
        } else if (iOrdinal == 2) {
            i3 = 2;
        } else if (iOrdinal == 3) {
            i3 = 3;
        }
        aVar2.f147211c = i3;
        return aVar2;
    }

    /* JADX INFO: renamed from: a */
    private final Map<String, String> m131926a(C20593dg.b bVar) {
        C20593dg.b.a[] aVarArr = bVar.f147212b;
        Intrinsics.m151743i(aVarArr, "proto.pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(aVarArr.length), 16));
        for (C20593dg.b.a aVar : aVarArr) {
            Pair pairM150704a = TuplesKt.m150704a(aVar.f147214b, aVar.f147215c);
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        return linkedHashMap;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    /* JADX INFO: renamed from: a */
    public C20222P3 mo130023a(C20593dg c20593dg) {
        C20593dg c20593dg2 = c20593dg;
        C20593dg.a aVar = c20593dg2.f147207b;
        if (aVar == null) {
            aVar = new C20593dg.a();
        }
        C20222P3.a aVarM131924a = m131924a(aVar);
        C20593dg.a[] aVarArr = c20593dg2.f147208c;
        Intrinsics.m151743i(aVarArr, "nano.candidates");
        ArrayList arrayList = new ArrayList(aVarArr.length);
        for (C20593dg.a it : aVarArr) {
            Intrinsics.m151743i(it, "it");
            arrayList.add(m131924a(it));
        }
        return new C20222P3(aVarM131924a, arrayList);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    /* JADX INFO: renamed from: b */
    public C20593dg mo130024b(C20222P3 c20222p3) {
        C20222P3 c20222p4 = c20222p3;
        C20593dg c20593dg = new C20593dg();
        c20593dg.f147207b = m131925a(c20222p4.m130934c());
        int size = c20222p4.mo130108a().size();
        C20593dg.a[] aVarArr = new C20593dg.a[size];
        for (int i3 = 0; i3 < size; i3++) {
            aVarArr[i3] = m131925a(c20222p4.mo130108a().get(i3));
        }
        c20593dg.f147208c = aVarArr;
        return c20593dg;
    }
}
