package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.if */
/* JADX INFO: loaded from: classes7.dex */
public final class C21794if {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C22061me<?>> f153751a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private a21 f153752b;

    /* JADX WARN: Multi-variable type inference failed */
    public C21794if(@NotNull List<? extends C22061me<?>> assets) {
        Intrinsics.m151744j(assets, "assets");
        this.f153751a = assets;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final HashMap m137435a() {
        InterfaceC22126ne<?> interfaceC22126neM133692a;
        ps0.EnumC22268a enumC22268aM137578f;
        String strM139861a;
        HashMap map = new HashMap();
        Iterator<C22061me<?>> it = this.f153751a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C22061me<?> next = it.next();
            String strM138845b = next.m138845b();
            a21 a21Var = this.f153752b;
            if (a21Var != null && (interfaceC22126neM133692a = a21Var.m133692a(next)) != null && interfaceC22126neM133692a.mo137573b()) {
                HashMap map2 = new HashMap();
                l92 l92VarMo137574c = interfaceC22126neM133692a.mo137574c();
                if (l92VarMo137574c != null) {
                    map2.put("width", Integer.valueOf(l92VarMo137574c.m138504b()));
                    map2.put("height", Integer.valueOf(l92VarMo137574c.m138503a()));
                }
                iq0 iq0Var = interfaceC22126neM133692a instanceof iq0 ? (iq0) interfaceC22126neM133692a : null;
                if (iq0Var != null && (enumC22268aM137578f = iq0Var.m137578f()) != null && (strM139861a = enumC22268aM137578f.m139861a()) != null) {
                    map2.put("value_type", strM139861a);
                }
                map.put(strM138845b, map2);
            }
        }
        a21 a21Var2 = this.f153752b;
        View viewM133697e = a21Var2 != null ? a21Var2.m133697e() : null;
        Map mapD = MapsKt.m151193d();
        if (viewM133697e != null) {
            mapD.put("width", Integer.valueOf(viewM133697e.getWidth()));
            mapD.put("height", Integer.valueOf(viewM133697e.getHeight()));
        }
        Map mapC = MapsKt.m151192c(mapD);
        if (!mapC.isEmpty()) {
            map.put("superview", mapC);
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public final void m137436a(@Nullable a21 a21Var) {
        this.f153752b = a21Var;
    }
}
