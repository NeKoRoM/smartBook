package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Jk */
/* JADX INFO: loaded from: classes10.dex */
class C20089Jk {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final List<Object> f145516a;

    C20089Jk(@NonNull List<Object> list) {
        this.f145516a = list;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    C20414Wl.b m130620a(@NonNull String str) {
        Iterator<Object> it = this.f145516a.iterator();
        while (it.hasNext()) {
            InterfaceC20707hm interfaceC20707hm = (InterfaceC20707hm) it.next();
            if (interfaceC20707hm.mo130147a(str)) {
                return interfaceC20707hm.mo130146a();
            }
        }
        return null;
    }
}
