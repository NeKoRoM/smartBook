package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Vb */
/* JADX INFO: loaded from: classes3.dex */
public class C20379Vb {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final List<InterfaceC20329Tb> f146490a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20404Wb f146491b;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f146492c = new AtomicBoolean(true);

    public C20379Vb(@NonNull List<InterfaceC20329Tb> list, @NonNull InterfaceC20404Wb interfaceC20404Wb) {
        this.f146490a = list;
        this.f146491b = interfaceC20404Wb;
    }

    /* JADX INFO: renamed from: a */
    public void m131477a() {
        this.f146492c.set(false);
    }

    /* JADX INFO: renamed from: b */
    public void m131478b() {
        this.f146492c.set(true);
    }

    /* JADX INFO: renamed from: c */
    public void m131479c() {
        if (this.f146492c.get()) {
            if (this.f146490a.isEmpty()) {
                ((C20635f4) this.f146491b).m132086c();
                return;
            }
            Iterator<InterfaceC20329Tb> it = this.f146490a.iterator();
            boolean zMo131288a = false;
            while (it.hasNext()) {
                zMo131288a |= it.next().mo131288a();
            }
            if (zMo131288a) {
                ((C20635f4) this.f146491b).m132086c();
            }
        }
    }
}
