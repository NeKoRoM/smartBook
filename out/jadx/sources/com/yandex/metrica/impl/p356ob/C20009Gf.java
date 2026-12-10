package com.yandex.metrica.impl.p356ob;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Gf */
/* JADX INFO: loaded from: classes6.dex */
public class C20009Gf {

    /* JADX INFO: renamed from: c */
    private static final int[] f145270c = {0, 1, 2, 3};

    /* JADX INFO: renamed from: a */
    private final SparseArray<HashMap<String, C20509ag.a>> f145271a;

    /* JADX INFO: renamed from: b */
    private int f145272b;

    public C20009Gf() {
        this(f145270c);
    }

    @VisibleForTesting
    C20009Gf(int[] iArr) {
        this.f145271a = new SparseArray<>();
        this.f145272b = 0;
        for (int i3 : iArr) {
            this.f145271a.put(i3, new HashMap<>());
        }
    }

    /* JADX INFO: renamed from: a */
    public int m130372a() {
        return this.f145272b;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public C20509ag.a m130373a(int i3, @NonNull String str) {
        return this.f145271a.get(i3).get(str);
    }

    /* JADX INFO: renamed from: a */
    void m130374a(@NonNull C20509ag.a aVar) {
        this.f145271a.get(aVar.f147012c).put(new String(aVar.f147011b), aVar);
    }

    /* JADX INFO: renamed from: b */
    public void m130375b() {
        this.f145272b++;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C20509ag m130376c() {
        C20509ag c20509ag = new C20509ag();
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < this.f145271a.size(); i3++) {
            SparseArray<HashMap<String, C20509ag.a>> sparseArray = this.f145271a;
            Iterator<C20509ag.a> it = sparseArray.get(sparseArray.keyAt(i3)).values().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        c20509ag.f147009b = (C20509ag.a[]) arrayList.toArray(new C20509ag.a[arrayList.size()]);
        return c20509ag;
    }
}
