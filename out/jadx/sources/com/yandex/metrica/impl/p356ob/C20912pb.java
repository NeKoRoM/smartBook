package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pb */
/* JADX INFO: loaded from: classes4.dex */
public class C20912pb implements InterfaceC20614ea<C19955Eb, C21020tb<C20283Rf.k, InterfaceC19992Fn>> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20858nb f148393a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20885ob f148394b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20750jb f148395c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20939qb f148396d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20366Un f148397e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20366Un f148398f;

    public C20912pb() {
        this(new C20858nb(), new C20885ob(), new C20750jb(), new C20939qb(), new C20366Un(100), new C20366Un(1000));
    }

    @VisibleForTesting
    C20912pb(@NonNull C20858nb c20858nb, @NonNull C20885ob c20885ob, @NonNull C20750jb c20750jb, @NonNull C20939qb c20939qb, @NonNull C20366Un c20366Un, @NonNull C20366Un c20366Un2) {
        this.f148393a = c20858nb;
        this.f148394b = c20885ob;
        this.f148395c = c20750jb;
        this.f148396d = c20939qb;
        this.f148397e = c20366Un;
        this.f148398f = c20366Un2;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C21020tb<C20283Rf.k, InterfaceC19992Fn> mo130024b(@NonNull C19955Eb c19955Eb) {
        C21020tb<C20283Rf.d, InterfaceC19992Fn> c21020tbMo130024b;
        C21020tb<C20283Rf.i, InterfaceC19992Fn> c21020tbMo130024b2;
        C21020tb<C20283Rf.j, InterfaceC19992Fn> c21020tbMo130024b3;
        C21020tb<C20283Rf.j, InterfaceC19992Fn> c21020tbMo130024b4;
        C20283Rf.k kVar = new C20283Rf.k();
        C20267Qn<String, InterfaceC19992Fn> c20267QnMo131264a = this.f148397e.mo131264a(c19955Eb.f145062a);
        kVar.f146120b = C20196O2.m130864c(c20267QnMo131264a.f146042a);
        C20267Qn<String, InterfaceC19992Fn> c20267QnMo131264a2 = this.f148398f.mo131264a(c19955Eb.f145063b);
        kVar.f146121c = C20196O2.m130864c(c20267QnMo131264a2.f146042a);
        List<String> list = c19955Eb.f145064c;
        C21020tb<C20283Rf.l[], InterfaceC19992Fn> c21020tbMo130024b5 = null;
        if (list != null) {
            c21020tbMo130024b = this.f148395c.mo130024b(list);
            kVar.f146122d = c21020tbMo130024b.f148774a;
        } else {
            c21020tbMo130024b = null;
        }
        Map<String, String> map = c19955Eb.f145065d;
        if (map != null) {
            c21020tbMo130024b2 = this.f148393a.mo130024b(map);
            kVar.f146123e = c21020tbMo130024b2.f148774a;
        } else {
            c21020tbMo130024b2 = null;
        }
        C19930Db c19930Db = c19955Eb.f145066e;
        if (c19930Db != null) {
            c21020tbMo130024b3 = this.f148394b.mo130024b(c19930Db);
            kVar.f146124f = c21020tbMo130024b3.f148774a;
        } else {
            c21020tbMo130024b3 = null;
        }
        C19930Db c19930Db2 = c19955Eb.f145067f;
        if (c19930Db2 != null) {
            c21020tbMo130024b4 = this.f148394b.mo130024b(c19930Db2);
            kVar.f146125g = c21020tbMo130024b4.f148774a;
        } else {
            c21020tbMo130024b4 = null;
        }
        List<String> list2 = c19955Eb.f145068g;
        if (list2 != null) {
            c21020tbMo130024b5 = this.f148396d.mo130024b(list2);
            kVar.f146126h = c21020tbMo130024b5.f148774a;
        }
        return new C21020tb<>(kVar, C19967En.m130225a(c20267QnMo131264a, c20267QnMo131264a2, c21020tbMo130024b, c21020tbMo130024b2, c21020tbMo130024b3, c21020tbMo130024b4, c21020tbMo130024b5));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C19955Eb mo130023a(@NonNull C21020tb<C20283Rf.k, InterfaceC19992Fn> c21020tb) {
        throw new UnsupportedOperationException();
    }
}
