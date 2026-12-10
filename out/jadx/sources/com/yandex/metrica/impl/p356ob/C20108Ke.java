package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ke */
/* JADX INFO: loaded from: classes3.dex */
public class C20108Ke implements InterfaceC20614ea<EnumC19944E0, Integer> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public EnumC19944E0 mo130023a(@NonNull Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            return EnumC19944E0.APP;
        }
        if (iIntValue != 2) {
            return iIntValue != 3 ? EnumC19944E0.UNDEFINED : EnumC19944E0.SATELLITE;
        }
        return EnumC19944E0.RETAIL;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer mo130024b(@NonNull EnumC19944E0 enumC19944E0) {
        int iOrdinal = enumC19944E0.ordinal();
        if (iOrdinal == 1) {
            return 1;
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? 0 : 2;
        }
        return 3;
    }
}
