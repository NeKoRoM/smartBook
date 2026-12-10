package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.n3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C22106n3 extends AbstractC22839yh<String> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public C22106n3(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull String url, @NotNull String query, @NotNull AbstractC22190oi.a<C21976l7<String>> listener, @NotNull yq1 sessionStorage, @NotNull i71<String> networkResponseParserCreator, @NotNull C21251a7 adRequestReporter) {
        super(context, adConfiguration, url, query, networkResponseParserCreator, listener, adRequestReporter, sessionStorage, 768);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(query, "query");
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(sessionStorage, "sessionStorage");
        Intrinsics.m151744j(networkResponseParserCreator, "networkResponseParserCreator");
        Intrinsics.m151744j(adRequestReporter, "adRequestReporter");
    }
}
