package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.V3 */
/* JADX INFO: loaded from: classes3.dex */
class C20371V3 {

    /* JADX INFO: renamed from: a */
    private final HashMap<String, C19843A> f146465a = new HashMap<>();

    C20371V3() {
    }

    /* JADX INFO: renamed from: a */
    public synchronized C19843A m131474a(@NonNull C20553c4 c20553c4, @NonNull C20066Im c20066Im, @NonNull C20003G9 c20003g9) {
        C19843A c19843a;
        c19843a = this.f146465a.get(c20553c4.toString());
        if (c19843a == null) {
            C19843A.a aVarM130345e = c20003g9.m130345e();
            c19843a = new C19843A(aVarM130345e.f144783a, aVarM130345e.f144784b, c20066Im);
            this.f146465a.put(c20553c4.toString(), c19843a);
        }
        return c19843a;
    }
}
