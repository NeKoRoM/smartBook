package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.gpllibrary.C19814a;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.na */
/* JADX INFO: loaded from: classes8.dex */
public class C20857na implements InterfaceC20614ea {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20031Hc mo130023a(@NonNull C20782kg.k.a.b.C28390a c28390a) {
        C19814a.b bVar;
        int i3 = c28390a.f148012d;
        if (i3 == 1) {
            bVar = C19814a.b.PRIORITY_LOW_POWER;
        } else if (i3 != 2) {
            bVar = i3 != 3 ? C19814a.b.PRIORITY_NO_POWER : C19814a.b.PRIORITY_HIGH_ACCURACY;
        } else {
            bVar = C19814a.b.PRIORITY_BALANCED_POWER_ACCURACY;
        }
        return new C20031Hc(bVar, c28390a.f148010b, c28390a.f148011c);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.k.a.b.C28390a mo130024b(@NonNull C20031Hc c20031Hc) {
        C20782kg.k.a.b.C28390a c28390a = new C20782kg.k.a.b.C28390a();
        c28390a.f148010b = c20031Hc.f145318b;
        c28390a.f148011c = c20031Hc.f145319c;
        int iOrdinal = c20031Hc.f145317a.ordinal();
        int i3 = 1;
        if (iOrdinal != 1) {
            i3 = 2;
            if (iOrdinal != 2) {
                i3 = 3;
                if (iOrdinal != 3) {
                    i3 = 0;
                }
            }
        }
        c28390a.f148012d = i3;
        return c28390a;
    }
}
