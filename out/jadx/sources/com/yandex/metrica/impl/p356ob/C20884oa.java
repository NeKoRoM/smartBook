package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.oa */
/* JADX INFO: loaded from: classes8.dex */
public class C20884oa implements InterfaceC20614ea {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20857na f148329a;

    public C20884oa() {
        this(new C20857na());
    }

    @VisibleForTesting
    C20884oa(@NonNull C20857na c20857na) {
        this.f148329a = c20857na;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20081Jc mo130023a(@NonNull C20782kg.k.a.b bVar) {
        C20782kg.k.a.b.C28390a c28390a = bVar.f148009d;
        return new C20081Jc(new C21157yd(bVar.f148007b, bVar.f148008c), c28390a != null ? this.f148329a.mo130023a(c28390a) : null);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.k.a.b mo130024b(@NonNull C20081Jc c20081Jc) {
        C20782kg.k.a.b bVar = new C20782kg.k.a.b();
        C21157yd c21157yd = c20081Jc.f145507a;
        bVar.f148007b = c21157yd.f149264a;
        bVar.f148008c = c21157yd.f149265b;
        C20031Hc c20031Hc = c20081Jc.f145508b;
        if (c20031Hc != null) {
            bVar.f148009d = this.f148329a.mo130024b(c20031Hc);
        }
        return bVar;
    }
}
