package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.so */
/* JADX INFO: loaded from: classes10.dex */
public final class C21006so {

    /* JADX INFO: renamed from: a */
    private final boolean f148745a;

    /* JADX INFO: renamed from: b */
    private final String f148746b;

    private C21006so(@NonNull InterfaceC21060uo<?> interfaceC21060uo, boolean z2, @NonNull String str) {
        interfaceC21060uo.getClass();
        this.f148745a = z2;
        this.f148746b = str;
    }

    /* JADX INFO: renamed from: a */
    public static final C21006so m132995a(@NonNull InterfaceC21060uo<?> interfaceC21060uo) {
        return new C21006so(interfaceC21060uo, true, "");
    }

    /* JADX INFO: renamed from: a */
    public static final C21006so m132996a(@NonNull InterfaceC21060uo<?> interfaceC21060uo, @NonNull String str) {
        return new C21006so(interfaceC21060uo, false, str);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final String m132997a() {
        return this.f148746b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m132998b() {
        return this.f148745a;
    }
}
