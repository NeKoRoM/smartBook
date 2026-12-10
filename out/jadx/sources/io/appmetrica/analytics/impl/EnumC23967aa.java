package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.aa */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC23967aa {
    UNKNOWN(0),
    FIRST_OCCURRENCE(1),
    NON_FIRST_OCCURENCE(2);


    /* JADX INFO: renamed from: a */
    public final int f164355a;

    EnumC23967aa(int i3) {
        this.f164355a = i3;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC23967aa m144869a(Integer num) {
        if (num != null) {
            for (EnumC23967aa enumC23967aa : values()) {
                if (enumC23967aa.f164355a == num.intValue()) {
                    return enumC23967aa;
                }
            }
        }
        return UNKNOWN;
    }
}
