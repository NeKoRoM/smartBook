package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d4 */
/* JADX INFO: loaded from: classes14.dex */
public class C20581d4 {

    /* JADX INFO: renamed from: a */
    private final List<InterfaceC19948E4> f147171a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    public List<InterfaceC19948E4> m131917a() {
        return this.f147171a;
    }

    /* JADX INFO: renamed from: a */
    public void m131918a(@NonNull InterfaceC19948E4 interfaceC19948E4) {
        this.f147171a.add(interfaceC19948E4);
    }

    /* JADX INFO: renamed from: b */
    public void m131919b(@NonNull InterfaceC19948E4 interfaceC19948E4) {
        this.f147171a.remove(interfaceC19948E4);
    }
}
