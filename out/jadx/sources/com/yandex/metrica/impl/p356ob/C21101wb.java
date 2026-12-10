package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wb */
/* JADX INFO: loaded from: classes8.dex */
public class C21101wb implements InterfaceC20804lb<C20080Jb> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20912pb f149126a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20993sb f149127b;

    public C21101wb() {
        this(new C20912pb(), new C20993sb());
    }

    @VisibleForTesting
    C21101wb(@NonNull C20912pb c20912pb, @NonNull C20993sb c20993sb) {
        this.f149126a = c20912pb;
        this.f149127b = c20993sb;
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
        C21020tb<C20283Rf.m, InterfaceC19992Fn> c21020tbMo130024b;
        C20080Jb c20080Jb = (C20080Jb) obj;
        C20283Rf c20283Rf = new C20283Rf();
        c20283Rf.f146087b = 3;
        c20283Rf.f146090e = new C20283Rf.p();
        C21020tb<C20283Rf.k, InterfaceC19992Fn> c21020tbMo130024b2 = this.f149126a.mo130024b(c20080Jb.f145504b);
        c20283Rf.f146090e.f146138b = c21020tbMo130024b2.f148774a;
        C20005Gb c20005Gb = c20080Jb.f145505c;
        if (c20005Gb != null) {
            c21020tbMo130024b = this.f149127b.mo130024b(c20005Gb);
            c20283Rf.f146090e.f146139c = c21020tbMo130024b.f148774a;
        } else {
            c21020tbMo130024b = null;
        }
        return Collections.singletonList(new C21020tb(c20283Rf, C19967En.m130225a(c21020tbMo130024b2, c21020tbMo130024b)));
    }
}
