package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ha */
/* JADX INFO: loaded from: classes7.dex */
public class C20695ha implements InterfaceC20614ea {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20668ga f147529a;

    public C20695ha() {
        this(new C20668ga());
    }

    @VisibleForTesting
    C20695ha(@NonNull C20668ga c20668ga) {
        this.f147529a = c20668ga;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private C20403Wa m132222a(@Nullable C20782kg.e eVar) {
        if (eVar == null) {
            return null;
        }
        return this.f147529a.mo130023a(eVar);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private C20782kg.e m132223a(@Nullable C20403Wa c20403Wa) {
        if (c20403Wa == null) {
            return null;
        }
        this.f147529a.getClass();
        C20782kg.e eVar = new C20782kg.e();
        eVar.f147945b = c20403Wa.f146639a;
        eVar.f147946c = c20403Wa.f146640b;
        return eVar;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20428Xa m132224a(@NonNull C20782kg.f fVar) {
        return new C20428Xa(m132222a(fVar.f147947b), m132222a(fVar.f147948c), m132222a(fVar.f147949d));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.f mo130024b(@NonNull C20428Xa c20428Xa) {
        C20782kg.f fVar = new C20782kg.f();
        fVar.f147947b = m132223a(c20428Xa.f146739a);
        fVar.f147948c = m132223a(c20428Xa.f146740b);
        fVar.f147949d = m132223a(c20428Xa.f146741c);
        return fVar;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public Object mo130023a(@NonNull Object obj) {
        C20782kg.f fVar = (C20782kg.f) obj;
        return new C20428Xa(m132222a(fVar.f147947b), m132222a(fVar.f147948c), m132222a(fVar.f147949d));
    }
}
