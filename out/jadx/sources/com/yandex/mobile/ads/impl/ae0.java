package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class ae0 extends AbstractC22006li {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final AbstractC22006li f149917a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final r12 f149918b;

    public ae0(@NotNull AbstractC22006li httpStackDelegate, @NotNull r12 userAgentProvider) {
        Intrinsics.m151744j(httpStackDelegate, "httpStackDelegate");
        Intrinsics.m151744j(userAgentProvider, "userAgentProvider");
        this.f149917a = httpStackDelegate;
        this.f149918b = userAgentProvider;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22006li
    @NotNull
    /* JADX INFO: renamed from: a */
    public final xd0 mo133932a(@NotNull kj1<?> request, @NotNull Map<String, String> additionalHeaders) throws C21478dg, IOException {
        Intrinsics.m151744j(request, "request");
        Intrinsics.m151744j(additionalHeaders, "additionalHeaders");
        HashMap map = new HashMap();
        map.putAll(additionalHeaders);
        map.put(rd0.f157657U.m140294a(), this.f149918b.mo140218a());
        xd0 xd0VarMo133932a = this.f149917a.mo133932a(request, map);
        Intrinsics.m151743i(xd0VarMo133932a, "executeRequest(...)");
        return xd0VarMo133932a;
    }
}
