package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v6 */
/* JADX INFO: loaded from: classes12.dex */
public final class C22607v6 implements yj1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f159763a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22876z6 f159764b;

    public C22607v6(@NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f159763a = adConfiguration;
        this.f159764b = new C22876z6();
    }

    @Override // com.yandex.mobile.ads.impl.yj1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> mo138614a() {
        Map<String, Object> mapR = MapsKt.m151213r(TuplesKt.m150704a("ad_type", this.f159763a.m136554b().m137087a()));
        String strM136556c = this.f159763a.m136556c();
        if (strM136556c != null) {
            mapR.put("block_id", strM136556c);
            mapR.put("ad_unit_id", strM136556c);
        }
        mapR.putAll(this.f159764b.m143506a(this.f159763a.m136541a()).m135832b());
        return mapR;
    }
}
