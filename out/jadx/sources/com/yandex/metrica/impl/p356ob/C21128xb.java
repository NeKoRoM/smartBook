package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xb */
/* JADX INFO: loaded from: classes8.dex */
public class C21128xb implements InterfaceC20804lb<C20105Kb> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21047ub f149194a;

    public C21128xb() {
        this(new C21047ub());
    }

    @VisibleForTesting
    C21128xb(@NonNull C21047ub c21047ub) {
        this.f149194a = c21047ub;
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
        C20283Rf c20283Rf = new C20283Rf();
        c20283Rf.f146087b = 1;
        c20283Rf.f146088c = new C20283Rf.q();
        C21020tb<C20283Rf.n, InterfaceC19992Fn> c21020tbMo130024b = this.f149194a.mo130024b(((C20105Kb) obj).f145539b);
        c20283Rf.f146088c.f146140b = c21020tbMo130024b.f148774a;
        return Collections.singletonList(new C21020tb(c20283Rf, C19967En.m130225a(c21020tbMo130024b)));
    }
}
