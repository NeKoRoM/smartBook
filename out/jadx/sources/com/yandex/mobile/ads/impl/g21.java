package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class g21 implements InterfaceC22115n9 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f152623a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final u21 f152624b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final q21 f152625c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final wp1 f152626d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g21(Context context, nz0 nz0Var, q21 q21Var) {
        this(context, nz0Var, q21Var, wp1.C22708a.m142505a());
        int i3 = wp1.f160607l;
    }

    public g21(@NotNull Context context, @NotNull nz0 nativeAssetsValidator, @NotNull q21 nativeAdsConfiguration, @NotNull wp1 sdkSettings) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAssetsValidator, "nativeAssetsValidator");
        Intrinsics.m151744j(nativeAdsConfiguration, "nativeAdsConfiguration");
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        this.f152623a = context;
        this.f152624b = nativeAssetsValidator;
        this.f152625c = nativeAdsConfiguration;
        this.f152626d = sdkSettings;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22115n9
    /* JADX INFO: renamed from: a */
    public final boolean mo136540a() {
        this.f152625c.getClass();
        un1 un1VarM142488a = this.f152626d.m142488a(this.f152623a);
        return !(un1VarM142488a != null && un1VarM142488a.m141541j0()) || this.f152624b.mo139288a(false).m140941b() == c22.EnumC21385a.f150742c;
    }
}
