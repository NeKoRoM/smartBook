package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e1 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC20605e1 {
    OK("OK"),
    IDENTIFIER_PROVIDER_UNAVAILABLE("IDENTIFIER_PROVIDER_UNAVAILABLE"),
    INVALID_ADV_ID("INVALID_ADV_ID"),
    NO_STARTUP("NO_STARTUP"),
    FEATURE_DISABLED("FEATURE_DISABLED"),
    UNKNOWN("UNKNOWN");


    /* JADX INFO: renamed from: a */
    private final String f147249a;

    EnumC20605e1(String str) {
        this.f147249a = str;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static EnumC20605e1 m131991a(@Nullable String str) {
        EnumC20605e1[] enumC20605e1ArrValues = values();
        for (int i3 = 0; i3 < 6; i3++) {
            EnumC20605e1 enumC20605e1 = enumC20605e1ArrValues[i3];
            if (enumC20605e1.f147249a.equals(str)) {
                return enumC20605e1;
            }
        }
        return UNKNOWN;
    }

    /* JADX INFO: renamed from: a */
    public String m131992a() {
        return this.f147249a;
    }
}
