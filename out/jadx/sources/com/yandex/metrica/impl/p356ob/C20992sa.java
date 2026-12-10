package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sa */
/* JADX INFO: loaded from: classes3.dex */
public class C20992sa implements InterfaceC20614ea {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20965ra f148621a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C21019ta f148622b;

    public C20992sa() {
        this(new C20965ra(), new C21019ta());
    }

    @VisibleForTesting
    C20992sa(@NonNull C20965ra c20965ra, @NonNull C21019ta c21019ta) {
        this.f148621a = c20965ra;
        this.f148622b = c21019ta;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20405Wc mo130023a(@NonNull C20782kg.k kVar) {
        C20965ra c20965ra = this.f148621a;
        C20782kg.k.a aVar = kVar.f147983b;
        C20782kg.k.a aVar2 = new C20782kg.k.a();
        if (aVar == null) {
            aVar = aVar2;
        }
        C20355Uc c20355UcMo130023a = c20965ra.mo130023a(aVar);
        C21019ta c21019ta = this.f148622b;
        C20782kg.k.b bVar = kVar.f147984c;
        C20782kg.k.b bVar2 = new C20782kg.k.b();
        if (bVar == null) {
            bVar = bVar2;
        }
        return new C20405Wc(c20355UcMo130023a, c21019ta.mo130023a(bVar));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.k mo130024b(@NonNull C20405Wc c20405Wc) {
        C20782kg.k kVar = new C20782kg.k();
        kVar.f147983b = this.f148621a.mo130024b(c20405Wc.f146641a);
        kVar.f147984c = this.f148622b.mo130024b(c20405Wc.f146642b);
        return kVar;
    }
}
