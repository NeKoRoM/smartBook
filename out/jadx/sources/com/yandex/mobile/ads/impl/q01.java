package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class q01 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f157034a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final AbstractC22190oi.a<C21976l7<s11>> f157035b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final lh1 f157036c;

    public /* synthetic */ q01(Context context, AbstractC22190oi.a aVar) {
        this(context, aVar, lh1.f155127b.m138586a());
    }

    public q01(@NotNull Context context, @NotNull AbstractC22190oi.a<C21976l7<s11>> responseListener, @NotNull lh1 responseStorage) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(responseListener, "responseListener");
        Intrinsics.m151744j(responseStorage, "responseStorage");
        this.f157034a = context;
        this.f157035b = responseListener;
        this.f157036c = responseStorage;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final p01 m139934a(@NotNull vj1<s11> requestPolicy, @NotNull C21645g3 adConfiguration, @NotNull C22422s6 adRequestData, @NotNull String url, @NotNull String query) {
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(query, "query");
        String strM140633k = adRequestData.m140633k();
        p01 p01Var = new p01(this.f157034a, requestPolicy, adConfiguration, url, query, this.f157035b, new i11(requestPolicy), new r11());
        if (strM140633k != null) {
            this.f157036c.m138585a(p01Var, strM140633k);
        }
        return p01Var;
    }
}
