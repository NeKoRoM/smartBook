package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ao */
/* JADX INFO: loaded from: classes10.dex */
public class C20517ao<T, R> implements InterfaceC20655fo<T, R> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Map<T, InterfaceC20682go<R>> f147032a;

    public C20517ao(@NonNull Map<T, InterfaceC20682go<R>> map) {
        this.f147032a = Collections.unmodifiableMap(map);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20682go
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20763jo<Map<T, R>> get(@NonNull Map<T, R> map) {
        C20763jo.a.values();
        int[] iArr = new int[3];
        HashMap map2 = new HashMap();
        for (Map.Entry<T, R> entry : map.entrySet()) {
            InterfaceC20682go<R> interfaceC20682go = this.f147032a.get(entry.getKey());
            if (interfaceC20682go != null) {
                C20763jo<R> c20763jo = interfaceC20682go.get(entry.getValue());
                int iOrdinal = c20763jo.f147778a.ordinal();
                iArr[iOrdinal] = iArr[iOrdinal] + 1;
                map2.put(entry.getKey(), c20763jo.f147779b);
            }
        }
        C20763jo.a aVar = C20763jo.a.NEW;
        if (iArr[0] > 0) {
            return new C20763jo<>(aVar, map2);
        }
        return iArr[2] > 0 ? new C20763jo<>(C20763jo.a.REFRESH, map2) : new C20763jo<>(C20763jo.a.NOT_CHANGED, map2);
    }
}
