package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class oz1 implements InterfaceC22347r0 {

    /* JADX INFO: renamed from: d */
    static final /* synthetic */ KProperty<Object>[] f156544d = {C22170o9.m139387a(oz1.class, "contextReference", "getContextReference()Landroid/content/Context;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final nz1.InterfaceC22154a f156545a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC21634g0 f156546b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vh1 f156547c;

    public oz1(@NotNull Context context, @NotNull u31 trackingListener, @NotNull InterfaceC21634g0 activityBackgroundListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(trackingListener, "trackingListener");
        Intrinsics.m151744j(activityBackgroundListener, "activityBackgroundListener");
        this.f156545a = trackingListener;
        this.f156546b = activityBackgroundListener;
        this.f156547c = wh1.m142438a(context);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22347r0
    /* JADX INFO: renamed from: a */
    public final void mo138347a(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        Context context = (Context) this.f156547c.getValue(this, f156544d[0]);
        if (context == null || !Intrinsics.m151739e(context, activity)) {
            return;
        }
        this.f156545a.mo139297b();
    }

    /* JADX INFO: renamed from: a */
    public final void m139720a(@NotNull Context activityContext) {
        Intrinsics.m151744j(activityContext, "activityContext");
        this.f156546b.mo136504b(activityContext, this);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22347r0
    /* JADX INFO: renamed from: b */
    public final void mo138349b(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        Context context = (Context) this.f156547c.getValue(this, f156544d[0]);
        if (context == null || !Intrinsics.m151739e(context, activity)) {
            return;
        }
        this.f156545a.mo139296a();
    }

    /* JADX INFO: renamed from: b */
    public final void m139721b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f156546b.mo136502a(context, this);
    }
}
