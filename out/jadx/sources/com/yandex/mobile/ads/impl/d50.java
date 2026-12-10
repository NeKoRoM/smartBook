package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d50 extends AbstractC22839yh<String> {

    /* JADX INFO: renamed from: I */
    @Nullable
    private final p60 f151297I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public d50(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull String url, @NotNull String query, @NotNull AbstractC22190oi.a<C21976l7<String>> listener, @Nullable p60 p60Var, @NotNull yq1 sessionStorage, @NotNull i71<String> networkResponseParserCreator, @NotNull C21251a7 adRequestReporter) {
        super(context, adConfiguration, url, query, networkResponseParserCreator, listener, adRequestReporter, sessionStorage, 768);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(query, "query");
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(sessionStorage, "sessionStorage");
        Intrinsics.m151744j(networkResponseParserCreator, "networkResponseParserCreator");
        Intrinsics.m151744j(adRequestReporter, "adRequestReporter");
        this.f151297I = p60Var;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22839yh, com.yandex.mobile.ads.impl.kj1
    @NotNull
    /* JADX INFO: renamed from: e */
    public final Map<String, String> mo135231e() {
        Map<String, String> mapMo135231e = super.mo135231e();
        Map mapD = MapsKt.m151193d();
        if (this.f151297I != null) {
            mapD.put(rd0.f157649M.m140294a(), this.f151297I.m139749a());
        }
        mapD.putAll(mapMo135231e);
        return MapsKt.m151192c(mapD);
    }
}
