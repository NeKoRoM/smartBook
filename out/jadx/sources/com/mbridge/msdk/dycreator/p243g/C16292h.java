package com.mbridge.msdk.dycreator.p243g;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.g.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C16292h extends AbstractC16285a {
    /* JADX INFO: renamed from: a */
    public final void m111847a(Object obj) {
        InterfaceC16291g interfaceC16291g;
        ConcurrentHashMap<Integer, Object> concurrentHashMap = this.f122587a;
        if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
            return;
        }
        for (Map.Entry<Integer, Object> entry : this.f122587a.entrySet()) {
            if (entry != null) {
                try {
                    if (entry.getValue() != null && (interfaceC16291g = (InterfaceC16291g) entry.getValue()) != null) {
                        interfaceC16291g.mo111799a(obj);
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }
}
