package com.mbridge.msdk.dycreator.p243g;

import com.mbridge.msdk.dycreator.p238c.C16274a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.g.a */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC16285a extends C16274a {

    /* JADX INFO: renamed from: b */
    private List<Object> f122588b = new ArrayList();

    /* JADX INFO: renamed from: a */
    protected ConcurrentHashMap<Integer, Object> f122587a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public final synchronized void m111842a() {
        this.f122587a.clear();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m111843a(Object obj, int i3) {
        if (obj != null) {
            ConcurrentHashMap<Integer, Object> concurrentHashMap = this.f122587a;
            if (concurrentHashMap != null && !concurrentHashMap.containsValue(obj)) {
                this.f122587a.put(Integer.valueOf(i3), obj);
            }
        }
    }
}
