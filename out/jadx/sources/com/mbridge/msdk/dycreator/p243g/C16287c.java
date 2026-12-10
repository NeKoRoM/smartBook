package com.mbridge.msdk.dycreator.p243g;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.g.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C16287c extends AbstractC16285a {
    /* JADX INFO: renamed from: a */
    public final void m111844a(Object obj) {
        InterfaceC16286b interfaceC16286b;
        ConcurrentHashMap<Integer, Object> concurrentHashMap = this.f122587a;
        if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
            return;
        }
        for (Map.Entry<Integer, Object> entry : this.f122587a.entrySet()) {
            if (entry != null) {
                try {
                    if (entry.getValue() != null && (interfaceC16286b = (InterfaceC16286b) entry.getValue()) != null) {
                        interfaceC16286b.mo111802a(obj);
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }
}
