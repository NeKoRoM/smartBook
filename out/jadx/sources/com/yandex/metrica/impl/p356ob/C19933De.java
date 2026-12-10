package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.De */
/* JADX INFO: loaded from: classes12.dex */
public class C19933De implements InterfaceC20614ea<C19883Be, C20674gg> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20158Me f144982a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C21185ze f144983b;

    public C19933De() {
        this(new C20158Me(), new C21185ze());
    }

    @VisibleForTesting
    C19933De(@NonNull C20158Me c20158Me, @NonNull C21185ze c21185ze) {
        this.f144982a = c20158Me;
        this.f144983b = c21185ze;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C19883Be mo130023a(@NonNull C20674gg c20674gg) {
        C20674gg c20674gg2 = c20674gg;
        ArrayList arrayList = new ArrayList(c20674gg2.f147474c.length);
        for (C20674gg.b bVar : c20674gg2.f147474c) {
            arrayList.add(this.f144983b.mo130023a(bVar));
        }
        C20674gg.a aVar = c20674gg2.f147473b;
        return new C19883Be(aVar == null ? this.f144982a.mo130023a(new C20674gg.a()) : this.f144982a.mo130023a(aVar), arrayList);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: b */
    public C20674gg mo130024b(@NonNull C19883Be c19883Be) {
        C19883Be c19883Be2 = c19883Be;
        C20674gg c20674gg = new C20674gg();
        c20674gg.f147473b = this.f144982a.mo130024b(c19883Be2.f144888a);
        c20674gg.f147474c = new C20674gg.b[c19883Be2.f144889b.size()];
        Iterator<C19883Be.a> it = c19883Be2.f144889b.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            c20674gg.f147474c[i3] = this.f144983b.mo130024b(it.next());
            i3++;
        }
        return c20674gg;
    }
}
