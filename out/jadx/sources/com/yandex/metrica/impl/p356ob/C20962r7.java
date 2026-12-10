package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.r7 */
/* JADX INFO: loaded from: classes8.dex */
public class C20962r7 implements InterfaceC20614ea<C20611e7, C20059If> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private C19926D7 f148559a;

    public C20962r7(@NonNull C19926D7 c19926d7) {
        this.f148559a = c19926d7;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20059If mo130024b(@NonNull C20611e7 c20611e7) {
        C20059If c20059If = new C20059If();
        C20827m7 c20827m7 = c20611e7.f147285a;
        if (c20827m7 != null) {
            c20059If.f145388b = this.f148559a.mo130024b(c20827m7);
        }
        c20059If.f145389c = new C20234Pf[c20611e7.f147286b.size()];
        Iterator<C20827m7> it = c20611e7.f147286b.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            c20059If.f145389c[i3] = this.f148559a.mo130024b(it.next());
            i3++;
        }
        String str = c20611e7.f147287c;
        if (str != null) {
            c20059If.f145390d = str;
        }
        return c20059If;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20611e7 mo130023a(@NonNull C20059If c20059If) {
        throw new UnsupportedOperationException();
    }
}
