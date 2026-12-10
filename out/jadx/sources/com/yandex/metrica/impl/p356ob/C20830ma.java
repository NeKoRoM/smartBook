package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ma */
/* JADX INFO: loaded from: classes14.dex */
public class C20830ma implements InterfaceC20614ea {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20803la f148210a;

    public C20830ma() {
        this(new C20803la());
    }

    @VisibleForTesting
    C20830ma(@NonNull C20803la c20803la) {
        this.f148210a = c20803la;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C19956Ec mo130023a(@NonNull C20782kg.k.a.C28388a c28388a) {
        C19931Dc c19931Dc;
        C20782kg.k.a.C28388a.C28389a c28389a = c28388a.f148004d;
        if (c28389a != null) {
            this.f148210a.getClass();
            c19931Dc = new C19931Dc(c28389a.f148005b, c28389a.f148006c);
        } else {
            c19931Dc = null;
        }
        return new C19956Ec(new C21157yd(c28388a.f148002b, c28388a.f148003c), c19931Dc);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20782kg.k.a.C28388a mo130024b(@NonNull C19956Ec c19956Ec) {
        C20782kg.k.a.C28388a c28388a = new C20782kg.k.a.C28388a();
        C21157yd c21157yd = c19956Ec.f145069a;
        c28388a.f148002b = c21157yd.f149264a;
        c28388a.f148003c = c21157yd.f149265b;
        C19931Dc c19931Dc = c19956Ec.f145070b;
        if (c19931Dc != null) {
            this.f148210a.getClass();
            C20782kg.k.a.C28388a.C28389a c28389a = new C20782kg.k.a.C28388a.C28389a();
            c28389a.f148005b = c19931Dc.f144975a;
            c28389a.f148006c = c19931Dc.f144976b;
            c28388a.f148004d = c28389a;
        }
        return c28388a;
    }
}
