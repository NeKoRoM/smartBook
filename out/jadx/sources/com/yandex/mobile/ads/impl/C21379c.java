package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.io.IOException;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.c */
/* JADX INFO: loaded from: classes7.dex */
public final class C21379c extends AbstractC22006li implements ee0.InterfaceC21540b {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21233a f150693a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final AbstractC22006li f150694b;

    public /* synthetic */ C21379c(Context context, SSLSocketFactory sSLSocketFactory) {
        this(context, sSLSocketFactory, new fe0(), C21443d.m135170a());
    }

    public C21379c(@NotNull Context context, @Nullable SSLSocketFactory sSLSocketFactory, @NotNull fe0 hurlStackFactory, @NotNull InterfaceC21233a aabCryptedUrlValidator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(hurlStackFactory, "hurlStackFactory");
        Intrinsics.m151744j(aabCryptedUrlValidator, "aabCryptedUrlValidator");
        this.f150693a = aabCryptedUrlValidator;
        hurlStackFactory.getClass();
        this.f150694b = fe0.m136144a(context, this, sSLSocketFactory);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22006li
    @NotNull
    /* JADX INFO: renamed from: a */
    public final xd0 mo133932a(@NotNull kj1<?> request, @NotNull Map<String, String> additionalHeaders) throws C21478dg, IOException {
        Intrinsics.m151744j(request, "request");
        Intrinsics.m151744j(additionalHeaders, "additionalHeaders");
        String strMo138256l = request.mo138256l();
        boolean zMo133660a = this.f150693a.mo133660a(strMo138256l);
        if (strMo138256l != null && !zMo133660a) {
            String strM140294a = rd0.f157665c.m140294a();
            String strMo138256l2 = request.mo138256l();
            Intrinsics.m151741g(strMo138256l2);
            additionalHeaders.put(strM140294a, strMo138256l2);
        }
        xd0 xd0VarMo133932a = this.f150694b.mo133932a(request, additionalHeaders);
        Intrinsics.m151743i(xd0VarMo133932a, "executeRequest(...)");
        return xd0VarMo133932a;
    }

    @Override // com.yandex.mobile.ads.impl.j12
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo134659a(@Nullable String str) {
        return (str == null || this.f150693a.mo133660a(str)) ? str : "https://yandex.ru/appcry";
    }
}
