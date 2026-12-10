package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tc */
/* JADX INFO: loaded from: classes6.dex */
public class C21021tc extends AbstractC19907Cd<C19956Ec> {

    /* JADX INFO: renamed from: c */
    @NonNull
    private final String f148776c;

    public C21021tc(@NonNull InterfaceC20206Oc interfaceC20206Oc, @NonNull String str) {
        this(interfaceC20206Oc, str, new C20270R2());
    }

    @VisibleForTesting
    C21021tc(@NonNull InterfaceC20206Oc interfaceC20206Oc, @NonNull String str, @NonNull C20270R2 c20270r2) {
        super(interfaceC20206Oc, c20270r2);
        this.f148776c = str;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC19907Cd
    @NonNull
    /* JADX INFO: renamed from: a */
    protected String mo130141a() {
        return this.f148776c;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20994sc
    /* JADX INFO: renamed from: a */
    public boolean mo130365a(@NonNull Object obj) {
        C19931Dc c19931Dc = ((C19956Ec) obj).f145070b;
        return c19931Dc != null && m130142a(c19931Dc.f144976b);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20994sc
    /* JADX INFO: renamed from: b */
    public boolean mo130366b(@NonNull Object obj) {
        return ((C19956Ec) obj).f145069a.f149264a;
    }
}
