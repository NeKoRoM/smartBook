package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ob */
/* JADX INFO: loaded from: classes10.dex */
public class C20885ob implements InterfaceC20614ea<C19930Db, C21020tb<C20283Rf.j, InterfaceC19992Fn>> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20669gb f148330a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20130Lb f148331b;

    public C20885ob() {
        this(new C20669gb(), new C20130Lb(30));
    }

    @VisibleForTesting
    C20885ob(@NonNull C20669gb c20669gb, @NonNull C20130Lb c20130Lb) {
        this.f148330a = c20669gb;
        this.f148331b = c20130Lb;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C21020tb<C20283Rf.j, InterfaceC19992Fn> mo130024b(@NonNull C19930Db c19930Db) {
        int iMo130226a;
        C20283Rf.j jVar = new C20283Rf.j();
        C21020tb<C20283Rf.a, InterfaceC19992Fn> c21020tbMo130024b = this.f148330a.mo130024b(c19930Db.f144973a);
        jVar.f146118b = c21020tbMo130024b.f148774a;
        C20267Qn<List<Object>, C20042Hn> c20267QnMo131264a = this.f148331b.mo131264a((List<Object>) c19930Db.f144974b);
        if (C20345U2.m131423b(c20267QnMo131264a.f146042a)) {
            iMo130226a = 0;
        } else {
            jVar.f146119c = new C20283Rf.a[c20267QnMo131264a.f146042a.size()];
            iMo130226a = 0;
            for (int i3 = 0; i3 < c20267QnMo131264a.f146042a.size(); i3++) {
                C21020tb<C20283Rf.a, InterfaceC19992Fn> c21020tbMo130024b2 = this.f148330a.mo130024b((C21155yb) c20267QnMo131264a.f146042a.get(i3));
                jVar.f146119c[i3] = c21020tbMo130024b2.f148774a;
                iMo130226a += c21020tbMo130024b2.f148775b.mo130226a();
            }
        }
        return new C21020tb<>(jVar, C19967En.m130225a(c21020tbMo130024b, c20267QnMo131264a, new C19967En(iMo130226a)));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C19930Db mo130023a(@NonNull C21020tb<C20283Rf.j, InterfaceC19992Fn> c21020tb) {
        throw new UnsupportedOperationException();
    }
}
