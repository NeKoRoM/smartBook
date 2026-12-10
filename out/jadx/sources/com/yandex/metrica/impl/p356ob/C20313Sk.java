package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Sk */
/* JADX INFO: loaded from: classes3.dex */
public class C20313Sk {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Map<Float, Integer> f146288a = new HashMap();

    public C20313Sk(@NonNull TreeSet<Float> treeSet) {
        Iterator<Float> it = treeSet.descendingSet().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            this.f146288a.put(it.next(), Integer.valueOf(i3));
            i3++;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m131312a(@NonNull C19965El c19965El) {
        c19965El.f145105s = this.f146288a.get(c19965El.f145099m);
    }
}
