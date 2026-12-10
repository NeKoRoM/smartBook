package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class do1 extends AbstractC22190oi<un1> {

    /* JADX INFO: renamed from: w */
    @NotNull
    private final Context f151624w;

    /* JADX INFO: renamed from: x */
    @NotNull
    private final vj1<un1> f151625x;

    /* JADX INFO: renamed from: y */
    @NotNull
    private final Map<String, String> f151626y;

    /* JADX INFO: renamed from: z */
    @NotNull
    private final ak1 f151627z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public do1(@NotNull Context context, @NotNull String url, @NotNull eo1 requestPolicy, @NotNull Map customHeaders, @NotNull fo1 listener) {
        super(context, 0, url, listener);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        Intrinsics.m151744j(customHeaders, "customHeaders");
        Intrinsics.m151744j(listener, "listener");
        this.f151624w = context;
        this.f151625x = requestPolicy;
        this.f151626y = customHeaders;
        m138262r();
        m138263s();
        this.f151627z = ak1.f149975c;
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kk1<un1> mo134636a(@NotNull d71 response) {
        EnumC22288q3 enumC22288q3;
        Intrinsics.m151744j(response, "response");
        m139468a(Integer.valueOf(response.f151316a));
        if (200 == response.f151316a) {
            un1 un1VarMo135882a = this.f151625x.mo135882a(response);
            if (un1VarMo135882a != null) {
                Map<String, String> mapK = response.f151318c;
                if (mapK == null) {
                    mapK = MapsKt.m151206k();
                }
                m139469a(mapK);
                kk1<un1> kk1VarM138271a = kk1.m138271a(un1VarMo135882a, sd0.m140693a(response));
                Intrinsics.m151743i(kk1VarM138271a, "success(...)");
                return kk1VarM138271a;
            }
            enumC22288q3 = EnumC22288q3.f157076c;
        } else {
            enumC22288q3 = EnumC22288q3.f157078e;
        }
        kk1<un1> kk1VarM138270a = kk1.m138270a(new C21898k3(enumC22288q3, response));
        Intrinsics.m151743i(kk1VarM138270a, "error(...)");
        return kk1VarM138270a;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22190oi, com.yandex.mobile.ads.impl.kj1
    @NotNull
    /* JADX INFO: renamed from: b */
    public final sa2 mo134657b(@NotNull sa2 volleyError) {
        Intrinsics.m151744j(volleyError, "volleyError");
        dl0.m135498c(new Object[0]);
        int i3 = C21898k3.f154380d;
        return super.mo134657b((sa2) C21898k3.a.m137916a(volleyError));
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    @NotNull
    /* JADX INFO: renamed from: e */
    public final Map<String, String> mo135231e() throws C21478dg {
        HashMap headers = new HashMap();
        Context context = this.f151624w;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(headers, "headers");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        if (un1VarM142488a != null && un1VarM142488a.m141511P()) {
            headers.put(rd0.f157658V.m140294a(), "1");
        }
        headers.putAll(this.f151626y);
        return headers;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22190oi
    @NotNull
    /* JADX INFO: renamed from: w */
    protected final ak1 mo135524w() {
        return this.f151627z;
    }
}
