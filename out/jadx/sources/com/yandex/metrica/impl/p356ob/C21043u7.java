package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u7 */
/* JADX INFO: loaded from: classes10.dex */
public class C21043u7 implements InterfaceC20614ea<C20692h7, C20159Mf> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19851A7 f148856a;

    public C21043u7() {
        this(new C19851A7());
    }

    @VisibleForTesting
    C21043u7(@NonNull C19851A7 c19851a7) {
        this.f148856a = c19851a7;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20159Mf mo130024b(@NonNull C20692h7 c20692h7) {
        C20159Mf c20159MfMo130024b = this.f148856a.mo130024b(c20692h7.f147525a);
        c20159MfMo130024b.f145703h = 1;
        C20159Mf.a aVar = new C20159Mf.a();
        c20159MfMo130024b.f145704i = aVar;
        aVar.f145708b = c20692h7.f147526b;
        return c20159MfMo130024b;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20692h7 mo130023a(@NonNull C20159Mf c20159Mf) {
        throw new UnsupportedOperationException();
    }
}
