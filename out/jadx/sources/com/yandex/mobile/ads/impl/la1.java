package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class la1 implements g12 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ma1 f155028a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final x10 f155029b;

    public la1(@NotNull ma1 passbackUrlParametersProvider) {
        Intrinsics.m151744j(passbackUrlParametersProvider, "passbackUrlParametersProvider");
        this.f155028a = passbackUrlParametersProvider;
        this.f155029b = new x10();
    }

    @Override // com.yandex.mobile.ads.impl.g12
    @NotNull
    /* JADX INFO: renamed from: a */
    public final g12.EnumC21642a mo136529a() {
        return g12.EnumC21642a.f152607c;
    }

    @Override // com.yandex.mobile.ads.impl.g12
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo136530a(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull rq1 sensitiveModeChecker) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
        return this.f155029b.m142597a(context, new i70(i70.C21776b.m137366a(context, adConfiguration, sensitiveModeChecker).m137289a(this.f155028a.m138824a()), 0).toString());
    }

    @Override // com.yandex.mobile.ads.impl.g12
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo136531a(@NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        String strM134157a = adConfiguration.m136567k().m134157a();
        if (strM134157a == null || strM134157a.length() <= 0) {
            return null;
        }
        return Uri.parse(strM134157a).buildUpon().path("v4/ad").build().toString();
    }
}
