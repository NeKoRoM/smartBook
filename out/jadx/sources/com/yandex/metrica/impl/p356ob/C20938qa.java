package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qa */
/* JADX INFO: loaded from: classes7.dex */
public class C20938qa implements InterfaceC20614ea {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<C20181Nc> mo130023a(@NonNull C20782kg.y.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (C20782kg.y.a aVar : aVarArr) {
            arrayList.add(new C20181Nc(aVar.f148083b, aVar.f148084c));
        }
        return arrayList;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.y.a[] mo130024b(@NonNull List<C20181Nc> list) {
        C20782kg.y.a[] aVarArr = new C20782kg.y.a[list.size()];
        for (int i3 = 0; i3 < list.size(); i3++) {
            C20181Nc c20181Nc = list.get(i3);
            C20782kg.y.a aVar = new C20782kg.y.a();
            aVar.f148083b = c20181Nc.f145730a;
            aVar.f148084c = c20181Nc.f145731b;
            aVarArr[i3] = aVar;
        }
        return aVarArr;
    }
}
