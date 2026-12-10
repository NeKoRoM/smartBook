package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.h2 */
/* JADX INFO: loaded from: classes7.dex */
public final class C21711h2 {

    /* JADX INFO: renamed from: c */
    private static final long f153060c = TimeUnit.HOURS.toMillis(1);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wp1 f153061a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Context f153062b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C21711h2(Context context) {
        this(context, wp1.C22708a.m142505a());
        int i3 = wp1.f160607l;
    }

    public C21711h2(@NotNull Context context, @NotNull wp1 sdkSettings) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        this.f153061a = sdkSettings;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f153062b = applicationContext;
    }

    /* JADX INFO: renamed from: a */
    public final long m136875a() {
        un1 un1VarM142488a = this.f153061a.m142488a(this.f153062b);
        Long lM141526c = un1VarM142488a != null ? un1VarM142488a.m141526c() : null;
        return lM141526c != null ? lM141526c.longValue() : f153060c;
    }
}
