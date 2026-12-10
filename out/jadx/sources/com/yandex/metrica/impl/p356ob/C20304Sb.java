package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Sb */
/* JADX INFO: loaded from: classes13.dex */
public class C20304Sb implements InterfaceC20329Tb, InterfaceC20354Ub {

    /* JADX INFO: renamed from: a */
    private final Set<Integer> f146256a;

    /* JADX INFO: renamed from: b */
    private AtomicLong f146257b;

    public C20304Sb(@NonNull C21017t8 c21017t8) {
        HashSet hashSet = new HashSet();
        this.f146256a = hashSet;
        hashSet.add(Integer.valueOf(EnumC20767k1.EVENT_TYPE_FIRST_ACTIVATION.m132437b()));
        hashSet.add(Integer.valueOf(EnumC20767k1.EVENT_TYPE_APP_UPDATE.m132437b()));
        hashSet.add(Integer.valueOf(EnumC20767k1.EVENT_TYPE_INIT.m132437b()));
        hashSet.add(Integer.valueOf(EnumC20767k1.EVENT_TYPE_IDENTITY.m132437b()));
        hashSet.add(Integer.valueOf(EnumC20767k1.EVENT_TYPE_SEND_REFERRER.m132437b()));
        c21017t8.m133029a(this);
        this.f146257b = new AtomicLong(c21017t8.m133023a(hashSet));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20354Ub
    /* JADX INFO: renamed from: a */
    public void mo131287a(@NonNull List<Integer> list) {
        int i3 = 0;
        for (Integer num : list) {
            num.intValue();
            if (this.f146256a.contains(num)) {
                i3++;
            }
        }
        this.f146257b.addAndGet(i3);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20329Tb
    /* JADX INFO: renamed from: a */
    public boolean mo131288a() {
        return this.f146257b.get() > 0;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20354Ub
    /* JADX INFO: renamed from: b */
    public void mo131289b(@NonNull List<Integer> list) {
        int i3 = 0;
        for (Integer num : list) {
            num.intValue();
            if (this.f146256a.contains(num)) {
                i3++;
            }
        }
        this.f146257b.addAndGet(-i3);
    }
}
