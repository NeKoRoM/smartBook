package com.yandex.metrica.impl.p356ob;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ff */
/* JADX INFO: loaded from: classes9.dex */
public class C19984Ff {

    /* JADX INFO: renamed from: a */
    private static SparseArray<String> f145173a;

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        f145173a = sparseArray;
        sparseArray.put(0, "String");
        f145173a.put(1, "Number");
        f145173a.put(2, "Counter");
    }

    /* JADX INFO: renamed from: a */
    static String m130306a(int i3) {
        return f145173a.get(i3);
    }
}
