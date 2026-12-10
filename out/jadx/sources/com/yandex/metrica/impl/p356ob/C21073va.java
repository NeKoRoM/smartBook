package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.va */
/* JADX INFO: loaded from: classes2.dex */
public class C21073va implements InterfaceC20614ea {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<C20726ie> mo130023a(@NonNull C20782kg.l[] lVarArr) {
        ArrayList arrayList = new ArrayList(lVarArr.length);
        for (C20782kg.l lVar : lVarArr) {
            arrayList.add(new C20726ie(lVar.f148016b, lVar.f148017c));
        }
        return arrayList;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.l[] mo130024b(@NonNull List<C20726ie> list) {
        C20782kg.l[] lVarArr = new C20782kg.l[list.size()];
        for (int i3 = 0; i3 < list.size(); i3++) {
            C20726ie c20726ie = list.get(i3);
            C20782kg.l lVar = new C20782kg.l();
            lVar.f148016b = c20726ie.f147605a;
            lVar.f148017c = c20726ie.f147606b;
            lVarArr[i3] = lVar;
        }
        return lVarArr;
    }
}
