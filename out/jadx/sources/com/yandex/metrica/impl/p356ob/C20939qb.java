package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qb */
/* JADX INFO: loaded from: classes4.dex */
public class C20939qb implements InterfaceC20614ea<List<String>, C21020tb<C20283Rf.l[], InterfaceC19992Fn>> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20341Tn f148497a;

    public C20939qb() {
        this(new C20341Tn(20, 100));
    }

    @VisibleForTesting
    public C20939qb(@NonNull C20341Tn c20341Tn) {
        this.f148497a = c20341Tn;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C21020tb<C20283Rf.l[], InterfaceC19992Fn> mo130024b(@NonNull List<String> list) {
        C20267Qn<List<Object>, C20042Hn> c20267QnMo131264a = this.f148497a.mo131264a((List<Object>) list);
        List<Object> list2 = c20267QnMo131264a.f146042a;
        C20283Rf.l[] lVarArr = new C20283Rf.l[0];
        if (list2 != null) {
            lVarArr = new C20283Rf.l[list2.size()];
            for (int i3 = 0; i3 < list2.size(); i3++) {
                C20283Rf.l lVar = new C20283Rf.l();
                lVarArr[i3] = lVar;
                lVar.f146128b = C20196O2.m130864c((String) list2.get(i3));
            }
        }
        return new C21020tb<>(lVarArr, c20267QnMo131264a.f146043b);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public List<String> mo130023a(@NonNull C21020tb<C20283Rf.l[], InterfaceC19992Fn> c21020tb) {
        throw new UnsupportedOperationException();
    }
}
