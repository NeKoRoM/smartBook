package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.E7 */
/* JADX INFO: loaded from: classes14.dex */
public class C19951E7 implements InterfaceC20614ea<C20854n7, C20259Qf> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19876B7 f145034a;

    public C19951E7() {
        this(new C19876B7());
    }

    @VisibleForTesting
    C19951E7(@NonNull C19876B7 c19876b7) {
        this.f145034a = c19876b7;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20259Qf mo130024b(@NonNull C20854n7 c20854n7) {
        C20259Qf c20259Qf = new C20259Qf();
        String strM132668b = c20854n7.m132668b();
        if (strM132668b == null) {
            strM132668b = "";
        }
        c20259Qf.f145972b = strM132668b;
        String strM132669c = c20854n7.m132669c();
        c20259Qf.f145973c = strM132669c != null ? strM132669c : "";
        c20259Qf.f145974d = this.f145034a.mo130024b(c20854n7.m132670d());
        if (c20854n7.m132667a() != null) {
            c20259Qf.f145975e = mo130024b(c20854n7.m132667a());
        }
        List<C20854n7> listM132671e = c20854n7.m132671e();
        int i3 = 0;
        if (listM132671e == null) {
            c20259Qf.f145976f = new C20259Qf[0];
        } else {
            c20259Qf.f145976f = new C20259Qf[listM132671e.size()];
            Iterator<C20854n7> it = listM132671e.iterator();
            while (it.hasNext()) {
                c20259Qf.f145976f[i3] = mo130024b(it.next());
                i3++;
            }
        }
        return c20259Qf;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20854n7 mo130023a(@NonNull C20259Qf c20259Qf) {
        throw new UnsupportedOperationException();
    }
}
