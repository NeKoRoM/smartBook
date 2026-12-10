package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vb */
/* JADX INFO: loaded from: classes8.dex */
public class C21074vb implements InterfaceC20804lb<C20055Ib> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21047ub f148961a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20912pb f148962b;

    public C21074vb() {
        this(new C21047ub(), new C20912pb());
    }

    @VisibleForTesting
    C21074vb(@NonNull C21047ub c21047ub, @NonNull C20912pb c20912pb) {
        this.f148961a = c21047ub;
        this.f148962b = c20912pb;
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
        C20055Ib c20055Ib = (C20055Ib) obj;
        C20283Rf c20283Rf = new C20283Rf();
        c20283Rf.f146087b = 2;
        c20283Rf.f146089d = new C20283Rf.o();
        C21020tb<C20283Rf.n, InterfaceC19992Fn> c21020tbMo130024b = this.f148961a.mo130024b(c20055Ib.f145384c);
        c20283Rf.f146089d.f146137c = c21020tbMo130024b.f148774a;
        C21020tb<C20283Rf.k, InterfaceC19992Fn> c21020tbMo130024b2 = this.f148962b.mo130024b(c20055Ib.f145383b);
        c20283Rf.f146089d.f146136b = c21020tbMo130024b2.f148774a;
        return Collections.singletonList(new C21020tb(c20283Rf, C19967En.m130225a(c21020tbMo130024b, c21020tbMo130024b2)));
    }
}
