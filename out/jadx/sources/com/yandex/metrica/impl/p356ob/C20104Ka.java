package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ka */
/* JADX INFO: loaded from: classes10.dex */
public class C20104Ka implements InterfaceC20614ea<C20543bm, C20782kg.v> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20054Ia f145538a;

    public C20104Ka() {
        this(new C20054Ia());
    }

    @VisibleForTesting
    C20104Ka(@NonNull C20054Ia c20054Ia) {
        this.f145538a = c20054Ia;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C20543bm mo130023a(@NonNull C20782kg.v vVar) {
        return new C20543bm(vVar.f148066b, vVar.f148067c, vVar.f148068d, vVar.f148069e, vVar.f148070f, vVar.f148071g, vVar.f148072h, this.f145538a.mo130023a(vVar.f148073i));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.v mo130024b(@NonNull C20543bm c20543bm) {
        C20782kg.v vVar = new C20782kg.v();
        vVar.f148066b = c20543bm.f147106a;
        vVar.f148067c = c20543bm.f147107b;
        vVar.f148068d = c20543bm.f147108c;
        vVar.f148069e = c20543bm.f147109d;
        vVar.f148070f = c20543bm.f147110e;
        vVar.f148071g = c20543bm.f147111f;
        vVar.f148072h = c20543bm.f147112g;
        vVar.f148073i = this.f145538a.mo130024b(c20543bm.f147113h);
        return vVar;
    }
}
