package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class na2 extends bz1<oa2, ka2> {

    /* JADX INFO: renamed from: A */
    @NotNull
    private final ma2 f155857A;

    /* JADX INFO: renamed from: B */
    @NotNull
    private final va2 f155858B;

    /* JADX INFO: renamed from: C */
    @NotNull
    private final ak1 f155859C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public na2(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull String url, @NotNull za2 listener, @NotNull oa2 configuration, @NotNull ra2 requestReporter, @NotNull ma2 vmapParser, @NotNull va2 volleyNetworkResponseDecoder) {
        super(context, adConfiguration, 0, url, listener, configuration, requestReporter);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(configuration, "configuration");
        Intrinsics.m151744j(requestReporter, "requestReporter");
        Intrinsics.m151744j(vmapParser, "vmapParser");
        Intrinsics.m151744j(volleyNetworkResponseDecoder, "volleyNetworkResponseDecoder");
        this.f155857A = vmapParser;
        this.f155858B = volleyNetworkResponseDecoder;
        dl0.m135500e(url);
        this.f155859C = ak1.f149976d;
    }

    @Override // com.yandex.mobile.ads.impl.bz1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kk1<ka2> mo134656a(@NotNull d71 networkResponse, int i3) {
        byte[] data;
        Intrinsics.m151744j(networkResponse, "networkResponse");
        m139468a(Integer.valueOf(i3));
        if (200 == i3 && (data = networkResponse.f151317b) != null) {
            Intrinsics.m151743i(data, "data");
            if (data.length != 0) {
                String strMo141969a = this.f155858B.mo141969a(networkResponse);
                if (strMo141969a == null || strMo141969a.length() == 0) {
                    kk1<ka2> kk1VarM138270a = kk1.m138270a(new ea1("Can't parse VMAP response"));
                    Intrinsics.m151741g(kk1VarM138270a);
                    return kk1VarM138270a;
                }
                try {
                    kk1<ka2> kk1VarM138271a = kk1.m138271a(this.f155857A.m138825a(strMo141969a), null);
                    Intrinsics.m151743i(kk1VarM138271a, "success(...)");
                    return kk1VarM138271a;
                } catch (Exception e3) {
                    kk1<ka2> kk1VarM138270a2 = kk1.m138270a(new ea1(e3));
                    Intrinsics.m151743i(kk1VarM138270a2, "error(...)");
                    return kk1VarM138270a2;
                }
            }
        }
        int i4 = C21898k3.f154380d;
        kk1<ka2> kk1VarM138270a3 = kk1.m138270a(new sa2(C22350r3.a.m140228a(null, C21898k3.a.m137915a(networkResponse).m137914a()).m139731c()));
        Intrinsics.m151743i(kk1VarM138270a3, "error(...)");
        return kk1VarM138270a3;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22190oi
    @NotNull
    /* JADX INFO: renamed from: w */
    protected final ak1 mo135524w() {
        return this.f155859C;
    }
}
