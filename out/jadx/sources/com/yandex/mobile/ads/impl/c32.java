package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class c32 extends bz1<v32, List<? extends v32>> {

    /* JADX INFO: renamed from: A */
    @NotNull
    private final p22 f150764A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c32(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull String url, @NotNull za2 listener, @NotNull v32 wrapper, @NotNull vc2 requestReporter, @NotNull p22 vastDataResponseParser) {
        super(context, adConfiguration, 0, url, listener, wrapper, requestReporter);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(wrapper, "wrapper");
        Intrinsics.m151744j(requestReporter, "requestReporter");
        Intrinsics.m151744j(vastDataResponseParser, "vastDataResponseParser");
        this.f150764A = vastDataResponseParser;
    }

    @Override // com.yandex.mobile.ads.impl.bz1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kk1<List<? extends v32>> mo134656a(@NotNull d71 networkResponse, int i3) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        m22 m22VarM139728a = this.f150764A.m139728a(networkResponse);
        if (m22VarM139728a == null) {
            kk1<List<? extends v32>> kk1VarM138270a = kk1.m138270a(new ea1("Can't parse VAST response."));
            Intrinsics.m151743i(kk1VarM138270a, "error(...)");
            return kk1VarM138270a;
        }
        List<v32> listM136880b = m22VarM139728a.m138790b().m136880b();
        if (listM136880b.isEmpty()) {
            kk1<List<? extends v32>> kk1VarM138270a2 = kk1.m138270a(new t10());
            Intrinsics.m151741g(kk1VarM138270a2);
            return kk1VarM138270a2;
        }
        kk1<List<? extends v32>> kk1VarM138271a = kk1.m138271a(listM136880b, null);
        Intrinsics.m151741g(kk1VarM138271a);
        return kk1VarM138271a;
    }
}
