package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z6 */
/* JADX INFO: loaded from: classes2.dex */
public final class C22876z6 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22489t9 f161814a = new C22489t9();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final id1 f161815b = new id1();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 m143506a(@Nullable C22422s6 c22422s6) {
        ej1 ej1Var = new ej1((Map) null, 3);
        if (c22422s6 != null) {
            Map<String, String> mapM140630h = c22422s6.m140630h();
            this.f161814a.getClass();
            ej1 ej1Var2 = new ej1(new HashMap(), 2);
            if (mapM140630h != null) {
                Object obj = (String) mapM140630h.get("adapter_network_name");
                Object obj2 = (String) mapM140630h.get("adapter_version");
                Object obj3 = (String) mapM140630h.get("adapter_network_sdk_version");
                ej1Var2.m135829a(obj, "adapter_network_name");
                ej1Var2.m135829a(obj2, "adapter_version");
                ej1Var2.m135829a(obj3, "adapter_network_sdk_version");
            }
            Map<String, Object> mapM135832b = ej1Var2.m135832b();
            this.f161815b.getClass();
            ej1 ej1Var3 = new ej1(new HashMap(), 2);
            if (mapM140630h != null) {
                Object obj4 = (String) mapM140630h.get("plugin_type");
                Object obj5 = (String) mapM140630h.get("plugin_version");
                ej1Var3.m135829a(obj4, "plugin_type");
                ej1Var3.m135829a(obj5, "plugin_version");
            }
            Map<String, Object> mapM135832b2 = ej1Var3.m135832b();
            String strM140632j = c22422s6.m140632j();
            ej1Var.m135831a((Map<String, ? extends Object>) mapM135832b);
            ej1Var.m135831a((Map<String, ? extends Object>) mapM135832b2);
            ej1Var.m135829a(strM140632j, "preload_type");
        }
        String strM140629g = c22422s6 != null ? c22422s6.m140629g() : null;
        boolean z2 = strM140629g == null || strM140629g.length() == 0;
        ej1Var.m135833b(Boolean.valueOf(!z2), "open_bidding");
        if (!z2) {
            ej1Var.m135829a("openbidding", "integration_type");
        }
        return ej1Var;
    }
}
