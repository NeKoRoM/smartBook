package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q6 */
/* JADX INFO: loaded from: classes7.dex */
public final class C22295q6 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f157128a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22304q9 f157129b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC22115n9 f157130c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final wp1 f157131d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C22295q6(Context context, InterfaceC22304q9 interfaceC22304q9, InterfaceC22115n9 interfaceC22115n9) {
        this(context, interfaceC22304q9, interfaceC22115n9, wp1.C22708a.m142505a());
        int i3 = wp1.f160607l;
    }

    public C22295q6(@NotNull Context context, @NotNull InterfaceC22304q9 adVisibilityValidator, @NotNull InterfaceC22115n9 adViewRenderingValidator, @NotNull wp1 sdkSettings) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adVisibilityValidator, "adVisibilityValidator");
        Intrinsics.m151744j(adViewRenderingValidator, "adViewRenderingValidator");
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        this.f157128a = context;
        this.f157129b = adVisibilityValidator;
        this.f157130c = adViewRenderingValidator;
        this.f157131d = sdkSettings;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m139970a() {
        un1 un1VarM142488a = this.f157131d.m142488a(this.f157128a);
        return ((un1VarM142488a == null || un1VarM142488a.m141517V()) ? this.f157129b.mo137678b() : this.f157129b.mo137677a()) && this.f157130c.mo136540a();
    }
}
