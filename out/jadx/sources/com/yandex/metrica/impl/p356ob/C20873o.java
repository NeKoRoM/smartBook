package com.yandex.metrica.impl.p356ob;

import com.yandex.metrica.billing_interface.C19802a;
import com.yandex.metrica.billing_interface.C19808g;
import com.yandex.metrica.billing_interface.EnumC19806e;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o */
/* JADX INFO: loaded from: classes3.dex */
public final class C20873o implements InterfaceC21062v {

    /* JADX INFO: renamed from: a */
    private final C19808g f148289a;

    public C20873o(@NotNull C19808g systemTimeProvider) {
        Intrinsics.m151744j(systemTimeProvider, "systemTimeProvider");
        this.f148289a = systemTimeProvider;
    }

    public /* synthetic */ C20873o(C19808g c19808g, int i3) {
        this((i3 & 1) != 0 ? new C19808g() : null);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21062v
    @NotNull
    /* JADX INFO: renamed from: a */
    public Map<String, C19802a> mo132393a(@NotNull C20900p config, @NotNull Map<String, ? extends C19802a> history, @NotNull InterfaceC20981s storage) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(history, "history");
        Intrinsics.m151744j(storage, "storage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends C19802a> entry : history.entrySet()) {
            C19802a value = entry.getValue();
            this.f148289a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (value.f144657a != EnumC19806e.INAPP || storage.mo132289a()) {
                C19802a c19802aMo132287a = storage.mo132287a(value.f144658b);
                if (c19802aMo132287a != null) {
                    Intrinsics.m151743i(c19802aMo132287a, "storage[historyEntry.sku] ?: return true");
                    if (Intrinsics.m151739e(c19802aMo132287a.f144659c, value.f144659c) && (value.f144657a != EnumC19806e.SUBS || jCurrentTimeMillis - c19802aMo132287a.f144661e < TimeUnit.SECONDS.toMillis(config.f148355a))) {
                    }
                }
                linkedHashMap.put(entry.getKey(), entry.getValue());
            } else if (jCurrentTimeMillis - value.f144660d <= TimeUnit.SECONDS.toMillis(config.f148356b)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }
}
