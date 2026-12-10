package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class j22 extends bz1<u22, m22> {

    /* JADX INFO: renamed from: A */
    @NotNull
    private final p22 f154059A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j22(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull String url, @NotNull za2 listener, @NotNull u22 configuration, @NotNull x22 requestReporter, @NotNull p22 vastDataResponseParser) {
        super(context, adConfiguration, 0, url, listener, configuration, requestReporter);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(configuration, "configuration");
        Intrinsics.m151744j(requestReporter, "requestReporter");
        Intrinsics.m151744j(vastDataResponseParser, "vastDataResponseParser");
        this.f154059A = vastDataResponseParser;
        dl0.m135500e(url);
    }

    @Override // com.yandex.mobile.ads.impl.bz1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kk1<m22> mo134656a(@NotNull d71 networkResponse, int i3) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        m22 m22VarM139728a = this.f154059A.m139728a(networkResponse);
        if (m22VarM139728a == null) {
            kk1<m22> kk1VarM138270a = kk1.m138270a(new ea1("Can't parse VAST response."));
            Intrinsics.m151743i(kk1VarM138270a, "error(...)");
            return kk1VarM138270a;
        }
        if (m22VarM139728a.m138790b().m136880b().isEmpty()) {
            kk1<m22> kk1VarM138270a2 = kk1.m138270a(new t10());
            Intrinsics.m151741g(kk1VarM138270a2);
            return kk1VarM138270a2;
        }
        kk1<m22> kk1VarM138271a = kk1.m138271a(m22VarM139728a, null);
        Intrinsics.m151741g(kk1VarM138271a);
        return kk1VarM138271a;
    }
}
