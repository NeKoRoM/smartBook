package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wa */
/* JADX INFO: loaded from: classes11.dex */
public class C21100wa implements InterfaceC20614ea<List<C20726ie>, C20647fg> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public List<C20726ie> mo130023a(@NonNull C20647fg c20647fg) {
        C20647fg c20647fg2 = c20647fg;
        ArrayList arrayList = new ArrayList(c20647fg2.f147396b.length);
        int i3 = 0;
        while (true) {
            C20647fg.a[] aVarArr = c20647fg2.f147396b;
            if (i3 >= aVarArr.length) {
                return arrayList;
            }
            C20647fg.a aVar = aVarArr[i3];
            arrayList.add(new C20726ie(aVar.f147398b, aVar.f147399c));
            i3++;
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: b */
    public C20647fg mo130024b(@NonNull List<C20726ie> list) {
        List<C20726ie> list2 = list;
        C20647fg c20647fg = new C20647fg();
        c20647fg.f147396b = new C20647fg.a[list2.size()];
        for (int i3 = 0; i3 < list2.size(); i3++) {
            C20647fg.a[] aVarArr = c20647fg.f147396b;
            C20726ie c20726ie = list2.get(i3);
            C20647fg.a aVar = new C20647fg.a();
            aVar.f147398b = c20726ie.f147605a;
            aVar.f147399c = c20726ie.f147606b;
            aVarArr[i3] = aVar;
        }
        return c20647fg;
    }
}
