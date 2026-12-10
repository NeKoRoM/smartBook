package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.q1 */
/* JADX INFO: loaded from: classes11.dex */
public class C20929q1 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20393W0 f148486a;

    public C20929q1() {
        this(C20211Oh.m130885a());
    }

    @VisibleForTesting
    C20929q1(@NonNull InterfaceC20393W0 interfaceC20393W0) {
        this.f148486a = interfaceC20393W0;
    }

    /* JADX INFO: renamed from: a */
    public void m132791a(@Nullable Map<String, Object> map) {
        this.f148486a.reportEvent("login_sdk", map);
    }
}
