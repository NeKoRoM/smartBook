package com.yandex.metrica.impl.p356ob;

import com.applovin.sdk.AppLovinEventTypes;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Qm */
/* JADX INFO: loaded from: classes11.dex */
public enum EnumC20266Qm {
    LOGIN(AppLovinEventTypes.USER_LOGGED_IN),
    LOGOUT("logout"),
    SWITCH("switch"),
    UPDATE("update");


    /* JADX INFO: renamed from: a */
    private String f146041a;

    EnumC20266Qm(String str) {
        this.f146041a = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f146041a;
    }
}
