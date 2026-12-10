package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x8 */
/* JADX INFO: loaded from: classes.dex */
public class C21125x8 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final HashMap<String, List<String>> f149193a;

    public C21125x8() {
        HashMap<String, List<String>> map = new HashMap<>();
        this.f149193a = map;
        map.put("reports", C20202O8.d.f145814a);
        map.put("sessions", C20202O8.e.f145816a);
        map.put("preferences", C20202O8.c.f145813a);
        map.put("binary_data", C20202O8.b.f145812a);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public HashMap<String, List<String>> m133372a() {
        return this.f149193a;
    }
}
