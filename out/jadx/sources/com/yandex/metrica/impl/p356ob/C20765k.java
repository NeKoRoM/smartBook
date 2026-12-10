package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.billing_interface.C19802a;
import com.yandex.metrica.billing_interface.C19808g;
import com.yandex.metrica.billing_interface.EnumC19806e;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k */
/* JADX INFO: loaded from: classes7.dex */
public class C20765k implements InterfaceC21062v {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19808g f147784a;

    public C20765k() {
        this(new C19808g());
    }

    C20765k(@NonNull C19808g c19808g) {
        this.f147784a = c19808g;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21062v
    @NonNull
    /* JADX INFO: renamed from: a */
    public Map<String, C19802a> mo132393a(@NonNull C20900p c20900p, @NonNull Map<String, C19802a> map, @NonNull InterfaceC20981s interfaceC20981s) {
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            C19802a c19802a = map.get(str);
            this.f147784a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c19802a.f144657a != EnumC19806e.INAPP || interfaceC20981s.mo132289a()) {
                C19802a c19802aMo132287a = interfaceC20981s.mo132287a(c19802a.f144658b);
                if (c19802aMo132287a == null || !c19802aMo132287a.f144659c.equals(c19802a.f144659c) || (c19802a.f144657a == EnumC19806e.SUBS && jCurrentTimeMillis - c19802aMo132287a.f144661e >= TimeUnit.SECONDS.toMillis(c20900p.f148355a))) {
                    map2.put(str, c19802a);
                }
            } else if (jCurrentTimeMillis - c19802a.f144660d <= TimeUnit.SECONDS.toMillis(c20900p.f148356b)) {
                map2.put(str, c19802a);
            }
        }
        return map2;
    }
}
