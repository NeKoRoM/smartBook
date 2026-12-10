package com.mbridge.msdk.dycreator.p243g;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.g.f */
/* JADX INFO: loaded from: classes8.dex */
public final class C16290f extends AbstractC16285a {
    /* JADX INFO: renamed from: a */
    public final void m111846a(Object obj) {
        InterfaceC16289e interfaceC16289e;
        ConcurrentHashMap<Integer, Object> concurrentHashMap = this.f122587a;
        if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
            return;
        }
        for (Map.Entry<Integer, Object> entry : this.f122587a.entrySet()) {
            if (entry != null) {
                try {
                    if (entry.getValue() != null && (interfaceC16289e = (InterfaceC16289e) entry.getValue()) != null) {
                        interfaceC16289e.mo111800a(obj);
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }
}
