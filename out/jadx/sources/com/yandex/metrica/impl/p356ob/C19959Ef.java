package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ef */
/* JADX INFO: loaded from: classes14.dex */
public class C19959Ef extends AbstractC21024tf<String> {

    /* JADX INFO: renamed from: g */
    private final InterfaceC20242Pn<String> f145074g;

    public C19959Ef(@NonNull String str, @NonNull String str2, @NonNull InterfaceC20242Pn<String> interfaceC20242Pn, @NonNull InterfaceC21060uo<String> interfaceC21060uo, @NonNull AbstractC20943qf abstractC20943qf) {
        super(0, str, str2, interfaceC21060uo, abstractC20943qf);
        this.f145074g = interfaceC20242Pn;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC21024tf
    /* JADX INFO: renamed from: a */
    protected void mo130219a(@NonNull C20509ag.a aVar) {
        String strMo130191a = this.f145074g.mo130191a(m133060f());
        aVar.f147014e.f147017b = strMo130191a == null ? new byte[0] : strMo130191a.getBytes();
    }
}
