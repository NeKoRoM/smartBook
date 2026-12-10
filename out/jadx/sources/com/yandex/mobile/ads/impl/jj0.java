package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class jj0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21963l0 f154222a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jj0$a */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class C21872a implements InterfaceC22102n0 {
        @Override // com.yandex.mobile.ads.impl.InterfaceC22102n0
        public final void onReturnedToApplication() {
        }
    }

    @JvmOverloads
    public jj0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C21625fs creative, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(creative, "creative");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        C21872a c21872a = new C21872a();
        C21813is c21813isM136443c = creative.m136443c();
        this.f154222a = new C21963l0(context, adConfiguration, null, c21872a, c21813isM136443c != null ? c21813isM136443c.m137584a() : null);
    }

    /* JADX INFO: renamed from: a */
    public final void m137789a() {
        this.f154222a.m138344e();
    }
}
