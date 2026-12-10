package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.E8 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC23438E8 {
    NONE(0),
    EXTERNALLY_ENCRYPTED_EVENT_CRYPTER(1),
    AES_VALUE_ENCRYPTION(2);


    /* JADX INFO: renamed from: a */
    public final int f163156a;

    EnumC23438E8(int i3) {
        this.f163156a = i3;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC23438E8 m144090a(Integer num) {
        if (num != null) {
            for (EnumC23438E8 enumC23438E8 : values()) {
                if (enumC23438E8.f163156a == num.intValue()) {
                    return enumC23438E8;
                }
            }
        }
        return NONE;
    }
}
