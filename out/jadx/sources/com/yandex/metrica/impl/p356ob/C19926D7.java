package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.D7 */
/* JADX INFO: loaded from: classes6.dex */
public class C19926D7 implements InterfaceC20614ea<C20827m7, C20234Pf> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19876B7 f144966a;

    public C19926D7() {
        this(new C19876B7());
    }

    @VisibleForTesting
    C19926D7(@NonNull C19876B7 c19876b7) {
        this.f144966a = c19876b7;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20234Pf mo130024b(@NonNull C20827m7 c20827m7) {
        C20234Pf c20234Pf = new C20234Pf();
        Integer num = c20827m7.f148207e;
        c20234Pf.f145917f = num == null ? -1 : num.intValue();
        c20234Pf.f145916e = c20827m7.f148206d;
        c20234Pf.f145914c = c20827m7.f148204b;
        c20234Pf.f145913b = c20827m7.f148203a;
        c20234Pf.f145915d = c20827m7.f148205c;
        C19876B7 c19876b7 = this.f144966a;
        List<StackTraceElement> list = c20827m7.f148208f;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C20800l7((StackTraceElement) it.next()));
        }
        c20234Pf.f145918g = c19876b7.mo130024b((List<C20800l7>) arrayList);
        return c20234Pf;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20827m7 mo130023a(@NonNull C20234Pf c20234Pf) {
        throw new UnsupportedOperationException();
    }
}
