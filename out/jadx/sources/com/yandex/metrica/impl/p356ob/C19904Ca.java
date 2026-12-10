package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ca */
/* JADX INFO: loaded from: classes7.dex */
public class C19904Ca implements InterfaceC20614ea<C19961Eh, C20755jg> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C19961Eh mo130023a(@NonNull C20755jg c20755jg) {
        C20755jg c20755jg2 = c20755jg;
        ArrayList arrayList = new ArrayList(c20755jg2.f147682b.length);
        int i3 = 0;
        while (true) {
            C20755jg.a[] aVarArr = c20755jg2.f147682b;
            if (i3 >= aVarArr.length) {
                return new C19961Eh(arrayList, c20755jg2.f147683c, c20755jg2.f147684d, c20755jg2.f147685e, c20755jg2.f147686f);
            }
            C20755jg.a aVar = aVarArr[i3];
            ArrayList arrayList2 = new ArrayList();
            String[] strArr = aVar.f147689c;
            if (strArr != null && strArr.length > 0) {
                arrayList2 = new ArrayList(aVar.f147689c.length);
                int i4 = 0;
                while (true) {
                    String[] strArr2 = aVar.f147689c;
                    if (i4 < strArr2.length) {
                        arrayList2.add(strArr2[i4]);
                        i4++;
                    }
                }
            }
            arrayList.add(new C20036Hh(C20196O2.m130863b(aVar.f147688b), arrayList2));
            i3++;
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: b */
    public C20755jg mo130024b(@NonNull C19961Eh c19961Eh) {
        C19961Eh c19961Eh2 = c19961Eh;
        C20755jg c20755jg = new C20755jg();
        c20755jg.f147682b = new C20755jg.a[c19961Eh2.f145075a.size()];
        for (int i3 = 0; i3 < c19961Eh2.f145075a.size(); i3++) {
            C20755jg.a[] aVarArr = c20755jg.f147682b;
            C20036Hh c20036Hh = c19961Eh2.f145075a.get(i3);
            C20755jg.a aVar = new C20755jg.a();
            aVar.f147688b = c20036Hh.f145322a;
            List<String> list = c20036Hh.f145323b;
            aVar.f147689c = new String[list.size()];
            Iterator<String> it = list.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                aVar.f147689c[i4] = it.next();
                i4++;
            }
            aVarArr[i3] = aVar;
        }
        c20755jg.f147683c = c19961Eh2.f145076b;
        c20755jg.f147684d = c19961Eh2.f145077c;
        c20755jg.f147685e = c19961Eh2.f145078d;
        c20755jg.f147686f = c19961Eh2.f145079e;
        return c20755jg;
    }
}
