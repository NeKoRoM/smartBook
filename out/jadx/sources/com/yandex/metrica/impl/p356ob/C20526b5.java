package com.yandex.metrica.impl.p356ob;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b5 */
/* JADX INFO: loaded from: classes.dex */
public class C20526b5 extends AbstractC20636f5<AbstractC20690h5> {

    /* JADX INFO: renamed from: a */
    private final C20199O5 f147069a;

    public C20526b5(C20471Z3 c20471z3) {
        this.f147069a = new C20199O5(c20471z3);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20636f5
    /* JADX INFO: renamed from: a */
    public C20554c5 mo131855a(int i3) {
        ArrayList arrayList = new ArrayList();
        int iOrdinal = EnumC20767k1.m132435a(i3).ordinal();
        if (iOrdinal == 16) {
            arrayList.add(this.f147069a.m130866a());
        } else if (iOrdinal == 24) {
            arrayList.add(this.f147069a.m130867b());
        } else if (iOrdinal == 46) {
            arrayList.add(this.f147069a.m130868c());
        }
        return new C20554c5(arrayList);
    }
}
