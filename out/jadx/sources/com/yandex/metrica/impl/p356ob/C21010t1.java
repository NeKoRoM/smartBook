package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t1 */
/* JADX INFO: loaded from: classes7.dex */
public class C21010t1 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20343U0 f148748a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20955r0 f148749b;

    public C21010t1(@NonNull InterfaceC20343U0 interfaceC20343U0) {
        this(interfaceC20343U0, new C20955r0(interfaceC20343U0));
    }

    @VisibleForTesting
    C21010t1(@NonNull InterfaceC20343U0 interfaceC20343U0, @NonNull C20955r0 c20955r0) {
        this.f148748a = interfaceC20343U0;
        this.f148749b = c20955r0;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20955r0 m133000a() {
        return this.f148749b;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public InterfaceC20343U0 m133001b() {
        return this.f148748a;
    }
}
