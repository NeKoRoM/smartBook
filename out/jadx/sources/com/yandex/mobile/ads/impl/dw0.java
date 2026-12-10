package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class dw0 extends AbstractC22006li {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21379c f151691a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ih1 f151692b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21920kc f151693c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final e71 f151694d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final AbstractC22006li f151695e;

    public dw0(@NotNull Context context, @Nullable SSLSocketFactory sSLSocketFactory, @NotNull C21379c aabHurlStack, @NotNull ih1 readyHttpResponseCreator, @NotNull InterfaceC21920kc antiAdBlockerStateValidator, @NotNull e71 networkResponseCreator, @NotNull fe0 hurlStackFactory) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(aabHurlStack, "aabHurlStack");
        Intrinsics.m151744j(readyHttpResponseCreator, "readyHttpResponseCreator");
        Intrinsics.m151744j(antiAdBlockerStateValidator, "antiAdBlockerStateValidator");
        Intrinsics.m151744j(networkResponseCreator, "networkResponseCreator");
        Intrinsics.m151744j(hurlStackFactory, "hurlStackFactory");
        this.f151691a = aabHurlStack;
        this.f151692b = readyHttpResponseCreator;
        this.f151693c = antiAdBlockerStateValidator;
        this.f151694d = networkResponseCreator;
        hurlStackFactory.getClass();
        this.f151695e = fe0.m136144a(context, null, sSLSocketFactory);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22006li
    @NotNull
    /* JADX INFO: renamed from: a */
    public final xd0 mo133932a(@NotNull kj1<?> request, @NotNull Map<String, String> additionalHeaders) throws C21478dg, IOException {
        Intrinsics.m151744j(request, "request");
        Intrinsics.m151744j(additionalHeaders, "additionalHeaders");
        long jCurrentTimeMillis = System.currentTimeMillis();
        d71 networkResponse = this.f151694d.m135714a(request);
        if (lw0.f155242a.m138663a()) {
            tj1.m141116a(jCurrentTimeMillis, request, networkResponse);
        }
        if (networkResponse == null) {
            if (this.f151693c.mo138120a()) {
                return this.f151691a.mo133932a(request, additionalHeaders);
            }
            xd0 xd0VarMo133932a = this.f151695e.mo133932a(request, additionalHeaders);
            Intrinsics.m151741g(xd0VarMo133932a);
            return xd0VarMo133932a;
        }
        this.f151692b.getClass();
        Intrinsics.m151744j(networkResponse, "networkResponse");
        ArrayList arrayList = new ArrayList();
        Map<String, String> map = networkResponse.f151318c;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(new hb0(entry.getKey(), entry.getValue()));
            }
        }
        return new xd0(networkResponse.f151316a, arrayList, networkResponse.f151317b);
    }
}
