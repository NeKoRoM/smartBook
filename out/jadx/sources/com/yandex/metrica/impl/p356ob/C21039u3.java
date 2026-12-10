package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.billing_interface.C19802a;
import com.yandex.metrica.billing_interface.EnumC19806e;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u3 */
/* JADX INFO: loaded from: classes4.dex */
class C21039u3 implements InterfaceC20614ea<C19802a, C20565cg.a> {
    C21039u3() {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C19802a mo130023a(@NonNull C20565cg.a aVar) {
        EnumC19806e enumC19806e;
        int i3 = aVar.f147142b;
        if (i3 != 2) {
            enumC19806e = i3 != 3 ? EnumC19806e.UNKNOWN : EnumC19806e.SUBS;
        } else {
            enumC19806e = EnumC19806e.INAPP;
        }
        return new C19802a(enumC19806e, aVar.f147143c, aVar.f147144d, aVar.f147145e, aVar.f147146f);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20565cg.a mo130024b(@NonNull C19802a c19802a) {
        int i3;
        C20565cg.a aVar = new C20565cg.a();
        int iOrdinal = c19802a.f144657a.ordinal();
        if (iOrdinal != 0) {
            i3 = 1;
            if (iOrdinal == 1) {
                i3 = 3;
            }
        } else {
            i3 = 2;
        }
        aVar.f147142b = i3;
        aVar.f147143c = c19802a.f144658b;
        aVar.f147144d = c19802a.f144659c;
        aVar.f147145e = c19802a.f144660d;
        aVar.f147146f = c19802a.f144661e;
        return aVar;
    }
}
