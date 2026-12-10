package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qo */
/* JADX INFO: loaded from: classes9.dex */
public class C20952qo<T> implements InterfaceC21060uo<T> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final String f148526a;

    public C20952qo(@NonNull String str) {
        this.f148526a = str;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21060uo
    /* JADX INFO: renamed from: a */
    public C21006so mo130566a(@Nullable T t2) {
        if (t2 != null) {
            return C21006so.m132995a(this);
        }
        return C21006so.m132996a(this, this.f148526a + " is null.");
    }
}
