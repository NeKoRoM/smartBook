package com.mbridge.msdk.dycreator.p243g;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.g.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C16288d extends AbstractC16285a {
    /* JADX INFO: renamed from: a */
    public final void m111845a(Object obj) {
        InterfaceC16293i interfaceC16293i;
        try {
            synchronized (this) {
                try {
                    ConcurrentHashMap<Integer, Object> concurrentHashMap = this.f122587a;
                    if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                        for (Map.Entry<Integer, Object> entry : this.f122587a.entrySet()) {
                            if (entry != null && (entry.getValue() instanceof InterfaceC16293i) && (interfaceC16293i = (InterfaceC16293i) entry.getValue()) != null) {
                                interfaceC16293i.mo111801a(obj);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
