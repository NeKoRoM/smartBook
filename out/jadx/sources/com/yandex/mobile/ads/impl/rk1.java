package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class rk1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final xk1 f157821a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final v11 f157822b;

    public /* synthetic */ rk1() {
        this(new xk1(), new v11());
    }

    public rk1(@NotNull xk1 responseTypeProvider, @NotNull v11 nativeAdResponseDataProvider) {
        Intrinsics.m151744j(responseTypeProvider, "responseTypeProvider");
        Intrinsics.m151744j(nativeAdResponseDataProvider, "nativeAdResponseDataProvider");
        this.f157821a = responseTypeProvider;
        this.f157822b = nativeAdResponseDataProvider;
    }

    /* JADX INFO: renamed from: a */
    private final ej1 m140382a(C21976l7<?> c21976l7, C21645g3 c21645g3) {
        String strM136556c;
        String strM136556c2;
        String strM137087a;
        String str;
        Map<String, ? extends Object> mapM138430s;
        EnumC21747hq enumC21747hqM138425n;
        ej1 ej1Var = new ej1(new LinkedHashMap(), 2);
        if (c21976l7 == null || !c21976l7.m138405K()) {
            ej1Var.m135833b(c21976l7 != null ? c21976l7.m138426o() : null, "ad_type_format");
            ej1Var.m135833b(c21976l7 != null ? c21976l7.m138398D() : null, "product_type");
        }
        if (c21976l7 == null || (strM136556c = c21976l7.m138427p()) == null) {
            strM136556c = c21645g3.m136556c();
        }
        ej1Var.m135833b(strM136556c, "block_id");
        if (c21976l7 == null || (strM136556c2 = c21976l7.m138427p()) == null) {
            strM136556c2 = c21645g3.m136556c();
        }
        ej1Var.m135833b(strM136556c2, "ad_unit_id");
        ej1Var.m135833b(c21976l7 != null ? c21976l7.m138424m() : null, "ad_source");
        if (c21976l7 == null || (enumC21747hqM138425n = c21976l7.m138425n()) == null || (strM137087a = enumC21747hqM138425n.m137087a()) == null) {
            strM137087a = c21645g3.m136554b().m137087a();
        }
        ej1Var.m135833b(strM137087a, "ad_type");
        ej1Var.m135829a(c21976l7 != null ? c21976l7.m138434w() : null, "design");
        ej1Var.m135830a(c21976l7 != null ? c21976l7.m138413b() : null);
        ej1Var.m135829a(c21976l7 != null ? c21976l7.m138402H() : null, "server_log_id");
        this.f157821a.getClass();
        if ((c21976l7 != null ? c21976l7.m138396B() : null) != null) {
            str = "mediation";
        } else {
            str = (c21976l7 != null ? c21976l7.m138399E() : null) != null ? "ad" : "empty";
        }
        ej1Var.m135833b(str, "response_type");
        if (c21976l7 != null && (mapM138430s = c21976l7.m138430s()) != null) {
            ej1Var.m135831a(mapM138430s);
        }
        ej1Var.m135828a(c21976l7 != null ? c21976l7.m138412a() : null);
        return ej1Var;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 m140383a(@Nullable C21976l7 c21976l7, @NotNull C21645g3 adConfiguration, @Nullable s11 s11Var) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        ej1 ej1VarM140382a = m140382a(c21976l7, adConfiguration);
        ej1 ej1Var = new ej1(new LinkedHashMap(), 2);
        if (s11Var != null) {
            List<String> listM141820a = this.f157822b.m141820a(s11Var);
            if (!listM141820a.isEmpty()) {
                ej1Var.m135829a(listM141820a, "image_sizes");
            }
            this.f157822b.getClass();
            ArrayList arrayListM141819c = v11.m141819c(s11Var);
            if (!arrayListM141819c.isEmpty()) {
                ej1Var.m135829a(arrayListM141819c, "native_ad_types");
            }
            this.f157822b.getClass();
            ArrayList arrayListM141818b = v11.m141818b(s11Var);
            if (!arrayListM141818b.isEmpty()) {
                ej1Var.m135829a(arrayListM141818b, "ad_ids");
            }
        }
        return fj1.m136204a(ej1VarM140382a, ej1Var);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 m140384a(@Nullable C21976l7<?> c21976l7, @Nullable s11 s11Var, @NotNull C21645g3 adConfiguration, @NotNull fz0 fz0Var) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(fz0Var, "native");
        ej1 ej1VarM140382a = m140382a(c21976l7, adConfiguration);
        if (s11Var != null) {
            List<String> listM141820a = this.f157822b.m141820a(s11Var);
            if (!listM141820a.isEmpty()) {
                ej1VarM140382a.m135829a(listM141820a, "image_sizes");
            }
        }
        ej1VarM140382a.m135833b(fz0Var.m136489a(), "ad_id");
        return ej1VarM140382a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final ej1 m140385b(@Nullable C21976l7<?> c21976l7, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        ej1 ej1VarM140382a = m140382a(c21976l7, adConfiguration);
        ej1VarM140382a.m135833b(c21976l7 != null ? c21976l7.m138415d() : null, "ad_id");
        return ej1VarM140382a;
    }
}
