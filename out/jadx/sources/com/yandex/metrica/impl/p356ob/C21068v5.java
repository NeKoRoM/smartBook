package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.v5 */
/* JADX INFO: loaded from: classes12.dex */
public class C21068v5 extends AbstractC20987s5 {

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20052I8 f148935b;

    public C21068v5(@NonNull C20635f4 c20635f4) {
        this(c20635f4, c20635f4.m132105w());
    }

    @VisibleForTesting
    C21068v5(@NonNull C20635f4 c20635f4, @NonNull C20052I8 c20052i8) {
        super(c20635f4);
        this.f148935b = c20052i8;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20852n5
    /* JADX INFO: renamed from: a */
    public boolean mo130021a(@NonNull C20766k0 c20766k0) {
        C20635f4 c20635f4M132911a = m132911a();
        if (this.f148935b.m130476m()) {
            return false;
        }
        if (!this.f148935b.m130477n()) {
            c20635f4M132911a.m132101r().m133085a(C20766k0.m132404b(c20766k0));
        }
        this.f148935b.m130459a(true);
        return false;
    }
}
