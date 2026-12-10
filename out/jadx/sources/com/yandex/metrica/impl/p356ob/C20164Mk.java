package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Mk */
/* JADX INFO: loaded from: classes9.dex */
class C20164Mk {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19978F9 f145711a;

    /* JADX INFO: renamed from: b */
    private long f145712b;

    C20164Mk(@NonNull C19978F9 c19978f9) {
        this.f145711a = c19978f9;
        this.f145712b = c19978f9.m130255c(-1L);
    }

    /* JADX INFO: renamed from: a */
    long m130803a() {
        C19978F9 c19978f9 = this.f145711a;
        long j3 = this.f145712b + 1;
        this.f145712b = j3;
        c19978f9.m130264f(j3);
        return this.f145712b;
    }
}
