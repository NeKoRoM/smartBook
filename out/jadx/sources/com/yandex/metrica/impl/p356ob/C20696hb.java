package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hb */
/* JADX INFO: loaded from: classes4.dex */
public class C20696hb implements InterfaceC20804lb<C21182zb> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20723ib f147530a;

    public C20696hb() {
        this(new C20723ib());
    }

    @VisibleForTesting
    C20696hb(@NonNull C20723ib c20723ib) {
        this.f147530a = c20723ib;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public Object mo130023a(@NonNull List<C21020tb<C20283Rf, InterfaceC19992Fn>> list) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: b */
    public List<C21020tb<C20283Rf, InterfaceC19992Fn>> mo130024b(@NonNull Object obj) {
        C21182zb c21182zb = (C21182zb) obj;
        C20283Rf c20283Rf = new C20283Rf();
        c20283Rf.f146091f = new C20283Rf.b();
        C21020tb<C20283Rf.c, InterfaceC19992Fn> c21020tbMo130024b = this.f147530a.mo130024b(c21182zb.f149371c);
        c20283Rf.f146091f.f146096b = c21020tbMo130024b.f148774a;
        c20283Rf.f146087b = c21182zb.f149370b;
        return Collections.singletonList(new C21020tb(c20283Rf, C19967En.m130225a(c21020tbMo130024b)));
    }
}
