package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Aa */
/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class C19854Aa implements InterfaceC20614ea<C21011t2, C20728ig> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C21011t2 mo130023a(@NonNull C20728ig c20728ig) {
        HashMap map;
        C20728ig c20728ig2 = c20728ig;
        C20728ig.a aVar = c20728ig2.f147607b;
        if (aVar == null) {
            map = null;
        } else {
            HashMap map2 = new HashMap();
            for (C20728ig.a.C28386a c28386a : aVar.f147609b) {
                map2.put(c28386a.f147611b, c28386a.f147612c);
            }
            map = map2;
        }
        return new C21011t2(map, c20728ig2.f147608c);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: b */
    public C20728ig mo130024b(@NonNull C21011t2 c21011t2) {
        C20728ig.a aVar;
        C21011t2 c21011t3 = c21011t2;
        C20728ig c20728ig = new C20728ig();
        Map<String, String> map = c21011t3.f148750a;
        if (map == null) {
            aVar = null;
        } else {
            C20728ig.a aVar2 = new C20728ig.a();
            aVar2.f147609b = new C20728ig.a.C28386a[map.size()];
            int i3 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                C20728ig.a.C28386a c28386a = new C20728ig.a.C28386a();
                c28386a.f147611b = entry.getKey();
                c28386a.f147612c = entry.getValue();
                aVar2.f147609b[i3] = c28386a;
                i3++;
            }
            aVar = aVar2;
        }
        c20728ig.f147607b = aVar;
        c20728ig.f147608c = c21011t3.f148751b;
        return c20728ig;
    }
}
