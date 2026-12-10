package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j1 */
/* JADX INFO: loaded from: classes11.dex */
public class C20740j1 {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j1$a */
    /* JADX INFO: loaded from: classes5.dex */
    static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static String m132294a(int i3) {
        Map<String, Integer> map = C19846A2.f144790a;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Integer> entry : C19846A2.f144790a.entrySet()) {
            if (entry.getValue().intValue() == i3) {
                arrayList.add(entry.getKey());
            }
        }
        if (arrayList.size() == 1) {
            return (String) arrayList.get(0);
        }
        return arrayList.size() != 0 ? String.format("One of %s", arrayList) : "unknown";
    }

    /* JADX INFO: renamed from: a */
    public static boolean m132295a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
