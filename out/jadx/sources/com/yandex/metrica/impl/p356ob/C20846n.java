package com.yandex.metrica.impl.p356ob;

import com.yandex.metrica.billing_interface.C19802a;
import com.yandex.metrica.billing_interface.C19808g;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n */
/* JADX INFO: loaded from: classes7.dex */
public final class C20846n {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C20846n f148229a = new C20846n();

    private C20846n() {
    }

    /* JADX INFO: renamed from: a */
    public static void m132627a(C20846n c20846n, Map history, Map newBillingInfo, String type, InterfaceC20981s billingInfoManager, C19808g c19808g, int i3) {
        C19808g systemTimeProvider = (i3 & 16) != 0 ? new C19808g() : null;
        Intrinsics.m151744j(history, "history");
        Intrinsics.m151744j(newBillingInfo, "newBillingInfo");
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(billingInfoManager, "billingInfoManager");
        Intrinsics.m151744j(systemTimeProvider, "systemTimeProvider");
        systemTimeProvider.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (C19802a c19802a : history.values()) {
            if (newBillingInfo.containsKey(c19802a.f144658b)) {
                c19802a.f144661e = jCurrentTimeMillis;
            } else {
                C19802a c19802aMo132287a = billingInfoManager.mo132287a(c19802a.f144658b);
                if (c19802aMo132287a != null) {
                    c19802a.f144661e = c19802aMo132287a.f144661e;
                }
            }
        }
        billingInfoManager.mo132288a((Map<String, C19802a>) history);
        if (billingInfoManager.mo132289a() || !Intrinsics.m151739e("inapp", type)) {
            return;
        }
        billingInfoManager.mo132290b();
    }
}
