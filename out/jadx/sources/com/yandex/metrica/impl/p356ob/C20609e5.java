package com.yandex.metrica.impl.p356ob;

import java.util.LinkedList;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e5 */
/* JADX INFO: loaded from: classes10.dex */
public class C20609e5 extends AbstractC20636f5<AbstractC20987s5> {

    /* JADX INFO: renamed from: a */
    private final C19899C5 f147282a;

    /* JADX INFO: renamed from: b */
    private final C20610e6 f147283b;

    /* JADX INFO: renamed from: c */
    private final C21149y5 f147284c;

    public C20609e5(C20635f4 c20635f4) {
        this.f147282a = new C19899C5(c20635f4);
        this.f147283b = new C20610e6(c20635f4);
        this.f147284c = new C21149y5(c20635f4);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20636f5
    /* JADX INFO: renamed from: a */
    public C20554c5 mo131855a(int i3) {
        LinkedList linkedList = new LinkedList();
        int iOrdinal = EnumC20767k1.m132435a(i3).ordinal();
        if (iOrdinal == 1) {
            linkedList.add(this.f147282a);
        } else if (iOrdinal == 3) {
            linkedList.add(this.f147284c);
        } else if (iOrdinal == 40) {
            linkedList.add(this.f147283b);
            linkedList.add(this.f147282a);
        }
        return new C20554c5(linkedList);
    }
}
