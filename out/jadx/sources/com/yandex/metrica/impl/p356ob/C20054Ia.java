package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ia */
/* JADX INFO: loaded from: classes4.dex */
class C20054Ia implements InterfaceC20614ea<List<C20626em>, C20782kg.x[]> {
    C20054Ia() {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public List<C20626em> mo130023a(@NonNull C20782kg.x[] xVarArr) {
        ArrayList arrayList = new ArrayList(xVarArr.length);
        for (C20782kg.x xVar : xVarArr) {
            arrayList.add(new C20626em(C20626em.b.m132042a(xVar.f148077b), xVar.f148078c));
        }
        return arrayList;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.x[] mo130024b(@NonNull List<C20626em> list) {
        C20782kg.x[] xVarArr = new C20782kg.x[list.size()];
        for (int i3 = 0; i3 < list.size(); i3++) {
            C20626em c20626em = list.get(i3);
            C20782kg.x xVar = new C20782kg.x();
            xVar.f148077b = c20626em.f147332a.f147339a;
            xVar.f148078c = c20626em.f147333b;
            xVarArr[i3] = xVar;
        }
        return xVarArr;
    }
}
