package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ok0 extends AbstractC22190oi<C21503dv> {

    /* JADX INFO: renamed from: w */
    @NotNull
    private final Context f156360w;

    /* JADX INFO: renamed from: x */
    @NotNull
    private final vj1<C21503dv> f156361x;

    /* JADX INFO: renamed from: y */
    @NotNull
    private final Map<String, String> f156362y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok0(@NotNull Context context, @NotNull String url, @NotNull vj1 requestPolicy, @NotNull Map customHeaders, @NotNull ah0 listener) {
        super(context, 0, url, listener);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        Intrinsics.m151744j(customHeaders, "customHeaders");
        Intrinsics.m151744j(listener, "listener");
        this.f156360w = context;
        this.f156361x = requestPolicy;
        this.f156362y = customHeaders;
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    @NotNull
    /* JADX INFO: renamed from: a */
    protected final kk1<C21503dv> mo134636a(@NotNull d71 response) {
        Intrinsics.m151744j(response, "response");
        if (200 != response.f151316a) {
            kk1<C21503dv> kk1VarM138270a = kk1.m138270a(new C21898k3(EnumC22288q3.f157078e, response));
            Intrinsics.m151741g(kk1VarM138270a);
            return kk1VarM138270a;
        }
        C21503dv c21503dvMo135882a = this.f156361x.mo135882a(response);
        kk1<C21503dv> kk1VarM138271a = c21503dvMo135882a != null ? kk1.m138271a(c21503dvMo135882a, sd0.m140693a(response)) : kk1.m138270a(new C21898k3(EnumC22288q3.f157076c, response));
        Intrinsics.m151741g(kk1VarM138271a);
        return kk1VarM138271a;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22190oi, com.yandex.mobile.ads.impl.kj1
    @NotNull
    /* JADX INFO: renamed from: b */
    protected final sa2 mo134657b(@NotNull sa2 volleyError) {
        Intrinsics.m151744j(volleyError, "volleyError");
        dl0.m135498c(new Object[0]);
        return super.mo134657b(volleyError);
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    @NotNull
    /* JADX INFO: renamed from: e */
    public final Map<String, String> mo135231e() {
        HashMap headers = new HashMap();
        Context context = this.f156360w;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(headers, "headers");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        if (un1VarM142488a != null && un1VarM142488a.m141511P()) {
            headers.put(rd0.f157658V.m140294a(), "1");
        }
        headers.putAll(this.f156362y);
        return headers;
    }
}
