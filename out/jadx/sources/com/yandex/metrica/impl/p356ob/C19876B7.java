package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.B7 */
/* JADX INFO: loaded from: classes14.dex */
public class C19876B7 implements InterfaceC20614ea {

    /* JADX INFO: renamed from: a */
    @NonNull
    private C19901C7 f144880a = new C19901C7();

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public Object mo130023a(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20209Of[] mo130024b(@NonNull List<C20800l7> list) {
        C20209Of[] c20209OfArr = new C20209Of[list.size()];
        Iterator<C20800l7> it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            c20209OfArr[i3] = this.f144880a.mo130024b(it.next());
            i3++;
        }
        return c20209OfArr;
    }
}
