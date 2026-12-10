package com.yandex.metrica.impl.p356ob;

import androidx.annotation.WorkerThread;
import com.yandex.metrica.billing_interface.C19802a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C20819m implements InterfaceC20981s {

    /* JADX INFO: renamed from: a */
    private boolean f148191a;

    /* JADX INFO: renamed from: b */
    private final Map<String, C19802a> f148192b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC21035u f148193c;

    public C20819m(@NotNull InterfaceC21035u storage) {
        Intrinsics.m151744j(storage, "storage");
        this.f148193c = storage;
        C21093w3 c21093w3 = (C21093w3) storage;
        this.f148191a = c21093w3.m133312b();
        List<C19802a> listM133310a = c21093w3.m133310a();
        Intrinsics.m151743i(listM133310a, "storage.billingInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listM133310a) {
            linkedHashMap.put(((C19802a) obj).f144658b, obj);
        }
        this.f148192b = linkedHashMap;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20981s
    @Nullable
    /* JADX INFO: renamed from: a */
    public C19802a mo132287a(@NotNull String sku) {
        Intrinsics.m151744j(sku, "sku");
        return this.f148192b.get(sku);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20981s
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public void mo132288a(@NotNull Map<String, ? extends C19802a> history) {
        Intrinsics.m151744j(history, "history");
        for (C19802a c19802a : history.values()) {
            Map<String, C19802a> map = this.f148192b;
            String str = c19802a.f144658b;
            Intrinsics.m151743i(str, "billingInfo.sku");
            map.put(str, c19802a);
        }
        ((C21093w3) this.f148193c).m133311a(CollectionsKt.m151137o1(this.f148192b.values()), this.f148191a);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20981s
    /* JADX INFO: renamed from: a */
    public boolean mo132289a() {
        return this.f148191a;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20981s
    /* JADX INFO: renamed from: b */
    public void mo132290b() {
        if (this.f148191a) {
            return;
        }
        this.f148191a = true;
        ((C21093w3) this.f148193c).m133311a(CollectionsKt.m151137o1(this.f148192b.values()), this.f148191a);
    }
}
