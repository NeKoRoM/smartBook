package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a2 */
/* JADX INFO: loaded from: classes7.dex */
public final class C21237a2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22667w1 f149688a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21448d2 f149689b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21383c2 f149690c;

    public /* synthetic */ C21237a2(Context context) {
        this(context, new C22667w1(context), new C21448d2(context), new C21383c2(context));
    }

    public C21237a2(@NotNull Context context, @NotNull C22667w1 adBlockerDetectorHttpUsageChecker, @NotNull C21448d2 adBlockerStateProvider, @NotNull C21383c2 adBlockerStateExpiredValidator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adBlockerDetectorHttpUsageChecker, "adBlockerDetectorHttpUsageChecker");
        Intrinsics.m151744j(adBlockerStateProvider, "adBlockerStateProvider");
        Intrinsics.m151744j(adBlockerStateExpiredValidator, "adBlockerStateExpiredValidator");
        this.f149688a = adBlockerDetectorHttpUsageChecker;
        this.f149689b = adBlockerStateProvider;
        this.f149690c = adBlockerStateExpiredValidator;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final EnumC22870z1 m133690a() {
        C21306b2 c21306b2M135201a = this.f149689b.m135201a();
        if (this.f149690c.m134682a(c21306b2M135201a)) {
            return this.f149688a.m142275a(c21306b2M135201a) ? EnumC22870z1.f161745c : EnumC22870z1.f161744b;
        }
        return null;
    }
}
