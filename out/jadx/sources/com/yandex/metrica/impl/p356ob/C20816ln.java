package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ln */
/* JADX INFO: loaded from: classes9.dex */
public class C20816ln {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19991Fm<EnumC20843mn, InterfaceC20789kn> f148189a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C19991Fm<EnumC20767k1, InterfaceC20789kn> f148190b;

    public C20816ln() {
        this(new C20735in(), new C20870nn(), new C20654fn());
    }

    public C20816ln(@NonNull InterfaceC20789kn interfaceC20789kn, @NonNull InterfaceC20789kn interfaceC20789kn2, @NonNull InterfaceC20789kn interfaceC20789kn3) {
        C19991Fm<EnumC20843mn, InterfaceC20789kn> c19991Fm = new C19991Fm<>(interfaceC20789kn);
        this.f148189a = c19991Fm;
        c19991Fm.m130321a(EnumC20843mn.NONE, interfaceC20789kn);
        c19991Fm.m130321a(EnumC20843mn.EXTERNALLY_ENCRYPTED_EVENT_CRYPTER, interfaceC20789kn2);
        c19991Fm.m130321a(EnumC20843mn.AES_VALUE_ENCRYPTION, interfaceC20789kn3);
        C19991Fm<EnumC20767k1, InterfaceC20789kn> c19991Fm2 = new C19991Fm<>(interfaceC20789kn);
        this.f148190b = c19991Fm2;
        c19991Fm2.m130321a(EnumC20767k1.EVENT_TYPE_IDENTITY, interfaceC20789kn3);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceC20789kn m132609a(@NonNull C20766k0 c20766k0) {
        return this.f148190b.m130319a(EnumC20767k1.m132435a(c20766k0.m132431n()));
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceC20789kn m132610a(EnumC20843mn enumC20843mn) {
        return this.f148189a.m130319a(enumC20843mn);
    }
}
