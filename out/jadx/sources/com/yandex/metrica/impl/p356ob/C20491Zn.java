package com.yandex.metrica.impl.p356ob;

import java.util.Comparator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zn */
/* JADX INFO: loaded from: classes3.dex */
public class C20491Zn implements Comparator<C20387Vj> {
    @Override // java.util.Comparator
    public int compare(C20387Vj c20387Vj, C20387Vj c20387Vj2) {
        C20387Vj c20387Vj3 = c20387Vj;
        C20387Vj c20387Vj4 = c20387Vj2;
        if (c20387Vj3 == c20387Vj4) {
            return 0;
        }
        if (!((c20387Vj4 == null) ^ (c20387Vj3 == null)) && c20387Vj3.m131518q() == c20387Vj4.m131518q() && c20387Vj3.m131504c() == c20387Vj4.m131504c() && (c20387Vj3.m131512k() == null ? c20387Vj4.m131512k() == null : c20387Vj3.m131512k().equals(c20387Vj4.m131512k())) && (c20387Vj3.m131513l() == null ? c20387Vj4.m131513l() == null : c20387Vj3.m131513l().equals(c20387Vj4.m131513l())) && (c20387Vj3.m131506e() == null ? c20387Vj4.m131506e() == null : c20387Vj3.m131506e().equals(c20387Vj4.m131506e())) && (c20387Vj3.m131503b() == null ? c20387Vj4.m131503b() == null : c20387Vj3.m131503b().equals(c20387Vj4.m131503b())) && (c20387Vj3.m131515n() == null ? c20387Vj4.m131515n() == null : c20387Vj3.m131515n().equals(c20387Vj4.m131515n())) && (c20387Vj3.m131514m() == null ? c20387Vj4.m131514m() == null : c20387Vj3.m131514m().equals(c20387Vj4.m131514m()))) {
            if (c20387Vj3.m131516o() != null) {
                if (c20387Vj3.m131516o().equals(c20387Vj4.m131516o())) {
                    return 0;
                }
            } else if (c20387Vj4.m131516o() == null) {
                return 0;
            }
        }
        return 10;
    }
}
