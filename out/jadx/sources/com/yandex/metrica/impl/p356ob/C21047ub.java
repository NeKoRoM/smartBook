package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ub */
/* JADX INFO: loaded from: classes9.dex */
public class C21047ub implements InterfaceC20614ea<C20030Hb, C21020tb<C20283Rf.n, InterfaceC19992Fn>> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20858nb f148861a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20750jb f148862b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20366Un f148863c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20366Un f148864d;

    public C21047ub() {
        this(new C20858nb(), new C20750jb(), new C20366Un(100), new C20366Un(1000));
    }

    @VisibleForTesting
    C21047ub(@NonNull C20858nb c20858nb, @NonNull C20750jb c20750jb, @NonNull C20366Un c20366Un, @NonNull C20366Un c20366Un2) {
        this.f148861a = c20858nb;
        this.f148862b = c20750jb;
        this.f148863c = c20366Un;
        this.f148864d = c20366Un2;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C21020tb<C20283Rf.n, InterfaceC19992Fn> mo130024b(@NonNull C20030Hb c20030Hb) {
        C21020tb<C20283Rf.d, InterfaceC19992Fn> c21020tbMo130024b;
        C20283Rf.n nVar = new C20283Rf.n();
        C20267Qn<String, InterfaceC19992Fn> c20267QnMo131264a = this.f148863c.mo131264a(c20030Hb.f145313a);
        nVar.f146132b = C20196O2.m130864c(c20267QnMo131264a.f146042a);
        List<String> list = c20030Hb.f145314b;
        C21020tb<C20283Rf.i, InterfaceC19992Fn> c21020tbMo130024b2 = null;
        if (list != null) {
            c21020tbMo130024b = this.f148862b.mo130024b(list);
            nVar.f146133c = c21020tbMo130024b.f148774a;
        } else {
            c21020tbMo130024b = null;
        }
        C20267Qn<String, InterfaceC19992Fn> c20267QnMo131264a2 = this.f148864d.mo131264a(c20030Hb.f145315c);
        nVar.f146134d = C20196O2.m130864c(c20267QnMo131264a2.f146042a);
        Map<String, String> map = c20030Hb.f145316d;
        if (map != null) {
            c21020tbMo130024b2 = this.f148861a.mo130024b(map);
            nVar.f146135e = c21020tbMo130024b2.f148774a;
        }
        return new C21020tb<>(nVar, C19967En.m130225a(c20267QnMo131264a, c21020tbMo130024b, c20267QnMo131264a2, c21020tbMo130024b2));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20030Hb mo130023a(@NonNull C21020tb<C20283Rf.n, InterfaceC19992Fn> c21020tb) {
        throw new UnsupportedOperationException();
    }
}
