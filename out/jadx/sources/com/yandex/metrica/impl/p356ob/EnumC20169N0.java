package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.N0 */
/* JADX INFO: loaded from: classes10.dex */
public enum EnumC20169N0 {
    UNKNOWN(0),
    FIRST_OCCURRENCE(1),
    NON_FIRST_OCCURENCE(2);


    /* JADX INFO: renamed from: a */
    public final int f145718a;

    EnumC20169N0(int i3) {
        this.f145718a = i3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static EnumC20169N0 m130810a(@Nullable Integer num) {
        if (num != null) {
            EnumC20169N0[] enumC20169N0ArrValues = values();
            for (int i3 = 0; i3 < 3; i3++) {
                EnumC20169N0 enumC20169N0 = enumC20169N0ArrValues[i3];
                if (enumC20169N0.f145718a == num.intValue()) {
                    return enumC20169N0;
                }
            }
        }
        return UNKNOWN;
    }
}
