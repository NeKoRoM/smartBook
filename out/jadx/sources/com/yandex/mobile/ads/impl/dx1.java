package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.yandex.mobile.ads.nativeads.C22918c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class dx1 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private InterfaceC22337qr f151715a;

    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    @NotNull
    /* JADX INFO: renamed from: a */
    public final cx1 m135593a(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C21645g3 adConfiguration, @NotNull C21976l7<?> adResponse, @NotNull C22296q7 receiver) {
        boolean z2;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(receiver, "receiver");
        InterfaceC22337qr interfaceC22337qr = this.f151715a;
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        if (un1VarM142488a != null) {
            z2 = un1VarM142488a.m141554q();
        }
        if (interfaceC22337qr != null && z2) {
            return new C22711ws(interfaceC22337qr, receiver, new Handler(Looper.getMainLooper()));
        }
        C22033m1 c22033m1 = new C22033m1(sdkEnvironmentModule);
        int i4 = c20.f150733e;
        return new C21888jw(context, c22033m1, adResponse, receiver, sdkEnvironmentModule, c20.C21384a.m134688a(context), adConfiguration);
    }

    /* JADX INFO: renamed from: a */
    public final void m135594a(@Nullable C22918c c22918c) {
        this.f151715a = c22918c;
    }
}
