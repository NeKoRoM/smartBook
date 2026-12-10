package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.ValidationException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ro */
/* JADX INFO: loaded from: classes12.dex */
public class C20979ro<T> implements InterfaceC21060uo<T> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC21060uo<T> f148585a;

    public C20979ro(@NonNull InterfaceC21060uo<T> interfaceC21060uo) {
        this.f148585a = interfaceC21060uo;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21060uo
    /* JADX INFO: renamed from: a */
    public C21006so mo130566a(@Nullable T t2) {
        C21006so c21006soMo130566a = this.f148585a.mo130566a(t2);
        if (c21006soMo130566a.m132998b()) {
            return c21006soMo130566a;
        }
        throw new ValidationException(c21006soMo130566a.m132997a());
    }
}
