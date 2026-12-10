package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m5 */
/* JADX INFO: loaded from: classes2.dex */
public class C20825m5 extends AbstractC20987s5 {

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20052I8 f148201b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20141Lm f148202c;

    public C20825m5(@NonNull C20635f4 c20635f4) {
        this(c20635f4, c20635f4.m132105w(), C20141Lm.m130726c());
    }

    @VisibleForTesting
    C20825m5(@NonNull C20635f4 c20635f4, @NonNull C20052I8 c20052i8, @NonNull C20141Lm c20141Lm) {
        super(c20635f4);
        this.f148201b = c20052i8;
        this.f148202c = c20141Lm;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20852n5
    /* JADX INFO: renamed from: a */
    public boolean mo130021a(@NonNull C20766k0 c20766k0) {
        C20635f4 c20635f4M132911a = m132911a();
        if (this.f148201b.m130476m() || this.f148201b.m130477n()) {
            return false;
        }
        if (c20635f4M132911a.m132096m().m132329Q()) {
            this.f148202c.m130728b();
        }
        m132911a().m132093j().m132164a();
        return false;
    }
}
