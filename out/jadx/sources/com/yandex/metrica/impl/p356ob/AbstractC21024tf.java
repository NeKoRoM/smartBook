package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tf */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC21024tf<T> extends AbstractC21159yf {

    /* JADX INFO: renamed from: f */
    @NonNull
    private final T f148812f;

    AbstractC21024tf(int i3, @NonNull String str, @NonNull T t2, @NonNull InterfaceC21060uo<String> interfaceC21060uo, @NonNull AbstractC20943qf abstractC20943qf) {
        super(i3, str, interfaceC21060uo, abstractC20943qf);
        this.f148812f = t2;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20034Hf
    /* JADX INFO: renamed from: a */
    public void mo130110a(@NonNull C20009Gf c20009Gf) {
        C20509ag.a aVarMo130038a;
        if (!m133441e() || (aVarMo130038a = m133438b().mo130038a(c20009Gf, c20009Gf.m130373a(m133440d(), m133439c()), this)) == null) {
            return;
        }
        mo130219a(aVarMo130038a);
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo130219a(@NonNull C20509ag.a aVar);

    @NonNull
    /* JADX INFO: renamed from: f */
    public T m133060f() {
        return this.f148812f;
    }
}
