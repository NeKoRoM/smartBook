package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Uk */
/* JADX INFO: loaded from: classes6.dex */
public class C20363Uk implements InterfaceC20707hm {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final String f146453a;

    C20363Uk(@NonNull String str) {
        this.f146453a = str;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20707hm
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20414Wl.b mo130146a() {
        return C20414Wl.b.EQUALS;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20707hm
    /* JADX INFO: renamed from: a */
    public boolean mo130147a(@NonNull Object obj) {
        return ((String) obj).equals(this.f146453a);
    }
}
