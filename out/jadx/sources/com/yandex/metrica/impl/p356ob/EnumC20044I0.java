package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.I0 */
/* JADX INFO: loaded from: classes9.dex */
public enum EnumC20044I0 {
    NATIVE(0),
    JS(1);


    /* JADX INFO: renamed from: a */
    public final int f145345a;

    EnumC20044I0(int i3) {
        this.f145345a = i3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static EnumC20044I0 m130448a(int i3) {
        EnumC20044I0[] enumC20044I0ArrValues = values();
        for (int i4 = 0; i4 < 2; i4++) {
            EnumC20044I0 enumC20044I0 = enumC20044I0ArrValues[i4];
            if (enumC20044I0.f145345a == i3) {
                return enumC20044I0;
            }
        }
        return NATIVE;
    }
}
