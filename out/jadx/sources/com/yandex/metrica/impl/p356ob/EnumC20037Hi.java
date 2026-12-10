package com.yandex.metrica.impl.p356ob;

import android.os.Bundle;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Hi */
/* JADX INFO: loaded from: classes13.dex */
public enum EnumC20037Hi {
    UNKNOWN(0),
    NETWORK(1),
    PARSE(2);


    /* JADX INFO: renamed from: a */
    private int f145328a;

    EnumC20037Hi(int i3) {
        this.f145328a = i3;
    }

    /* JADX INFO: renamed from: a */
    public Bundle m130440a(Bundle bundle) {
        bundle.putInt("startup_error_key_code", this.f145328a);
        return bundle;
    }
}
