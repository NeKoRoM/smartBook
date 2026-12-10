package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pc */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8606Pc {
    public static String[] A00 = {"M7M7680JiQXMJzeuHBUdBK3CqcsunIE3", "7YJQc0MEUr6fNb1HoLhvfznehf2fNPi1", "fqXve0BGHc", "EJDyhBK8ScH8NN0H4G45MCvGKFSIU6i3", "lE5hsHUrpnTpaSUAUiDOdKdDJm2EXpBt", "fXhWa5fzMs", "jGMjXmbPjJmsUXbAj46daPhZmilD9JtA", "gy7nSuWAyo"};
    public static final Map<String, WeakReference<C8605Pb>> A01 = new HashMap();

    public static int A00() {
        Map<String, WeakReference<C8605Pb>> map = A01;
        if (A00[4].charAt(3) != 'h') {
            throw new RuntimeException();
        }
        String[] strArr = A00;
        strArr[3] = "KcOG1rzwVGm5OqslsWQoAqhkYEC7FRij";
        strArr[1] = "Dhj4Lprngz6YVn4AutwbBiUWJOZdaDii";
        return map.size();
    }

    public static C8605Pb A01(C9237Zs c9237Zs, AbstractC9379cD abstractC9379cD, int i3, InterfaceC8603PZ interfaceC8603PZ) {
        C8605Pb c8605Pb = new C8605Pb(c9237Zs, abstractC9379cD, c9237Zs.A01().A09(), i3);
        c8605Pb.A0b(interfaceC8603PZ);
        c8605Pb.A0X();
        A01.put(abstractC9379cD.A0l(), new WeakReference<>(c8605Pb));
        return c8605Pb;
    }

    public static C8605Pb A02(String str) {
        WeakReference<C8605Pb> weakReference = A01.get(str);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static void A03(AbstractC9379cD abstractC9379cD, C8605Pb c8605Pb) {
        A01.put(abstractC9379cD.A0l(), new WeakReference<>(c8605Pb));
    }

    public static void A04(String str) {
        A01.remove(str);
    }
}
