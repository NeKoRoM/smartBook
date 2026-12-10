package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.aa */
/* JADX INFO: loaded from: classes11.dex */
public class C20503aa implements InterfaceC20614ea<C20018H, C20537bg.a> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C20018H mo130023a(@NonNull C20537bg.a aVar) {
        C20018H.a aVar2;
        int i3 = aVar.f147098b;
        Boolean bool = null;
        if (i3 == 1) {
            aVar2 = C20018H.a.ACTIVE;
        } else if (i3 == 2) {
            aVar2 = C20018H.a.WORKING_SET;
        } else if (i3 == 3) {
            aVar2 = C20018H.a.FREQUENT;
        } else if (i3 != 4) {
            aVar2 = i3 != 5 ? null : C20018H.a.RESTRICTED;
        } else {
            aVar2 = C20018H.a.RARE;
        }
        int i4 = aVar.f147099c;
        if (i4 == 0) {
            bool = Boolean.FALSE;
        } else if (i4 == 1) {
            bool = Boolean.TRUE;
        }
        return new C20018H(aVar2, bool);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20537bg.a mo130024b(@NonNull C20018H c20018h) {
        C20537bg.a aVar = new C20537bg.a();
        C20018H.a aVar2 = c20018h.f145284a;
        if (aVar2 != null) {
            int iOrdinal = aVar2.ordinal();
            if (iOrdinal == 0) {
                aVar.f147098b = 1;
            } else if (iOrdinal == 1) {
                aVar.f147098b = 2;
            } else if (iOrdinal == 2) {
                aVar.f147098b = 3;
            } else if (iOrdinal == 3) {
                aVar.f147098b = 4;
            } else if (iOrdinal == 4) {
                aVar.f147098b = 5;
            }
        }
        Boolean bool = c20018h.f145285b;
        if (bool != null) {
            if (bool.booleanValue()) {
                aVar.f147099c = 1;
            } else {
                aVar.f147099c = 0;
            }
        }
        return aVar;
    }
}
