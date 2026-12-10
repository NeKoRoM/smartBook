package com.yandex.metrica.impl.p356ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Y9 */
/* JADX INFO: loaded from: classes6.dex */
public class C20452Y9 implements InterfaceC20614ea<C20892oi, C20782kg.a> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.a mo130024b(@NonNull C20892oi c20892oi) {
        C20782kg.a.C28387a c28387a;
        C20782kg.a aVar = new C20782kg.a();
        aVar.f147931b = new C20782kg.a.b[c20892oi.f148351a.size()];
        for (int i3 = 0; i3 < c20892oi.f148351a.size(); i3++) {
            C20782kg.a.b bVar = new C20782kg.a.b();
            Pair<String, C20892oi.a> pair = c20892oi.f148351a.get(i3);
            bVar.f147934b = (String) pair.first;
            if (pair.second != null) {
                bVar.f147935c = new C20782kg.a.C28387a();
                C20892oi.a aVar2 = (C20892oi.a) pair.second;
                if (aVar2 == null) {
                    c28387a = null;
                } else {
                    C20782kg.a.C28387a c28387a2 = new C20782kg.a.C28387a();
                    c28387a2.f147932b = aVar2.f148352a;
                    c28387a = c28387a2;
                }
                bVar.f147935c = c28387a;
            }
            aVar.f147931b[i3] = bVar;
        }
        return aVar;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C20892oi mo130023a(@NonNull C20782kg.a aVar) {
        ArrayList arrayList = new ArrayList();
        for (C20782kg.a.b bVar : aVar.f147931b) {
            String str = bVar.f147934b;
            C20782kg.a.C28387a c28387a = bVar.f147935c;
            arrayList.add(new Pair(str, c28387a == null ? null : new C20892oi.a(c28387a.f147932b)));
        }
        return new C20892oi(arrayList);
    }
}
