package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Xb */
/* JADX INFO: loaded from: classes13.dex */
public class C20429Xb implements InterfaceC20329Tb, InterfaceC20354Ub {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21013t4 f146742a;

    /* JADX INFO: renamed from: b */
    private AtomicLong f146743b;

    public C20429Xb(@NonNull C21017t8 c21017t8, @NonNull C21013t4 c21013t4) {
        this.f146742a = c21013t4;
        this.f146743b = new AtomicLong(c21017t8.m133035c());
        c21017t8.m133029a(this);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20354Ub
    /* JADX INFO: renamed from: a */
    public void mo131287a(@NonNull List<Integer> list) {
        this.f146743b.addAndGet(list.size());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20329Tb
    /* JADX INFO: renamed from: a */
    public boolean mo131288a() {
        return this.f146743b.get() >= ((long) ((C20756jh) this.f146742a.m132124b()).m132322J());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20354Ub
    /* JADX INFO: renamed from: b */
    public void mo131289b(@NonNull List<Integer> list) {
        this.f146743b.addAndGet(-list.size());
    }
}
