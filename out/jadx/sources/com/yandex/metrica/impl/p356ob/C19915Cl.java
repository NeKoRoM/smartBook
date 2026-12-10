package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Cl */
/* JADX INFO: loaded from: classes13.dex */
public class C19915Cl implements InterfaceC20707hm {

    /* JADX INFO: renamed from: a */
    private final int f144944a;

    public C19915Cl(int i3) {
        this.f144944a = i3;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20707hm
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20414Wl.b mo130146a() {
        return C20414Wl.b.TEXT_TOO_LONG;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20707hm
    /* JADX INFO: renamed from: a */
    public boolean mo130147a(@NonNull Object obj) {
        return ((String) obj).length() > this.f144944a;
    }
}
