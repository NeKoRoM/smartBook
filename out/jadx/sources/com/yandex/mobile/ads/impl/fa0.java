package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.location.Location;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class fa0 implements io0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final no0 f152333a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Object f152334b;

    public /* synthetic */ fa0(Context context, String str) {
        this(context, str, new no0(context, str));
    }

    public fa0(@NotNull Context context, @NotNull String locationServicesClassName, @NotNull no0 locationTaskManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(locationServicesClassName, "locationServicesClassName");
        Intrinsics.m151744j(locationTaskManager, "locationTaskManager");
        this.f152333a = locationTaskManager;
        this.f152334b = new Object();
    }

    @Override // com.yandex.mobile.ads.impl.io0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Location mo136124a() {
        Location locationM138920a;
        synchronized (this.f152334b) {
            mo0 mo0VarM139212b = this.f152333a.m139212b();
            if (mo0VarM139212b == null || !mo0VarM139212b.m138921b()) {
                locationM138920a = null;
            } else {
                locationM138920a = mo0VarM139212b.m138920a();
                this.f152333a.m139213c();
            }
        }
        return locationM138920a;
    }
}
