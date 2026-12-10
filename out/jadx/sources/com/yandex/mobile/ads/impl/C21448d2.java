package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.d2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21448d2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21515e2 f151262a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C21448d2(Context context) {
        this(context, C21581f2.a.m136075a(context).m136074c());
        int i3 = C21581f2.f152261d;
    }

    public C21448d2(@NotNull Context context, @NotNull C21515e2 adBlockerStateStorage) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adBlockerStateStorage, "adBlockerStateStorage");
        this.f151262a = adBlockerStateStorage;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21306b2 m135201a() {
        return this.f151262a.m135637b();
    }
}
