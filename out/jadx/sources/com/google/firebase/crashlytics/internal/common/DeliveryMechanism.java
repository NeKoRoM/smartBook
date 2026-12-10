package com.google.firebase.crashlytics.internal.common;

/* JADX INFO: loaded from: classes4.dex */
public enum DeliveryMechanism {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);


    /* JADX INFO: renamed from: b */
    private final int f89255b;

    DeliveryMechanism(int i3) {
        this.f89255b = i3;
    }

    /* JADX INFO: renamed from: b */
    public static DeliveryMechanism m82927b(String str) {
        return str != null ? APP_STORE : DEVELOPER;
    }

    /* JADX INFO: renamed from: c */
    public int m82928c() {
        return this.f89255b;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.f89255b);
    }
}
