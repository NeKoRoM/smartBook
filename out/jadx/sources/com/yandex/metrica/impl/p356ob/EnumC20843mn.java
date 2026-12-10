package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mn */
/* JADX INFO: loaded from: classes9.dex */
public enum EnumC20843mn {
    NONE(0),
    EXTERNALLY_ENCRYPTED_EVENT_CRYPTER(1),
    AES_VALUE_ENCRYPTION(2);


    /* JADX INFO: renamed from: a */
    private final int f148228a;

    EnumC20843mn(int i3) {
        this.f148228a = i3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static EnumC20843mn m132624a(@Nullable Integer num) {
        if (num != null) {
            EnumC20843mn[] enumC20843mnArrValues = values();
            for (int i3 = 0; i3 < 3; i3++) {
                EnumC20843mn enumC20843mn = enumC20843mnArrValues[i3];
                if (enumC20843mn.f148228a == num.intValue()) {
                    return enumC20843mn;
                }
            }
        }
        return NONE;
    }

    /* JADX INFO: renamed from: a */
    public int m132625a() {
        return this.f148228a;
    }
}
