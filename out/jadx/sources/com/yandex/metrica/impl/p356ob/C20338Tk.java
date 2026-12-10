package com.yandex.metrica.impl.p356ob;

import android.util.SparseIntArray;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Tk */
/* JADX INFO: loaded from: classes14.dex */
public class C20338Tk implements InterfaceC21003sl {

    /* JADX INFO: renamed from: a */
    private final SparseIntArray f146371a = new SparseIntArray();

    /* JADX INFO: renamed from: b */
    private final int f146372b;

    public C20338Tk(int i3) {
        this.f146372b = i3;
    }

    /* JADX INFO: renamed from: a */
    public int m131374a(int i3) {
        return this.f146372b - Integer.valueOf(this.f146371a.get(i3)).intValue();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21003sl
    /* JADX INFO: renamed from: a */
    public void mo131132a(@NonNull C20414Wl c20414Wl) {
        SparseIntArray sparseIntArray = this.f146371a;
        int i3 = c20414Wl.f146668d;
        sparseIntArray.put(i3, sparseIntArray.get(i3) + 1);
    }
}
