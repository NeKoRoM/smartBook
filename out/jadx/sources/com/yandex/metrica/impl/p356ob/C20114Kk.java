package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Kk */
/* JADX INFO: loaded from: classes5.dex */
class C20114Kk implements InterfaceC20707hm {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final String f145549a;

    C20114Kk(@NonNull String str) {
        this.f145549a = str;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20707hm
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20414Wl.b mo130146a() {
        return C20414Wl.b.CONTAINS;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20707hm
    /* JADX INFO: renamed from: a */
    public boolean mo130147a(@NonNull Object obj) {
        return ((String) obj).contains(this.f145549a);
    }
}
