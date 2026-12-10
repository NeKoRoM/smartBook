package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kl */
/* JADX INFO: loaded from: classes9.dex */
public final class C21940kl {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Handler f154713a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC21596fc<TextView> f154714b;

    public /* synthetic */ C21940kl(Context context) {
        this(context, new Handler(Looper.getMainLooper()), C22076ml.m138906a(context));
    }

    @JvmOverloads
    public C21940kl(@NotNull Context context, @NotNull Handler handler, @NotNull InterfaceC21596fc<TextView> callToActionAnimator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(handler, "handler");
        Intrinsics.m151744j(callToActionAnimator, "callToActionAnimator");
        this.f154713a = handler;
        this.f154714b = callToActionAnimator;
    }

    /* JADX INFO: renamed from: a */
    public final void m138272a() {
        this.f154713a.removeCallbacksAndMessages(null);
        this.f154714b.cancel();
    }

    /* JADX INFO: renamed from: a */
    public final void m138273a(@NotNull TextView callToActionView) {
        Intrinsics.m151744j(callToActionView, "callToActionView");
        this.f154713a.postDelayed(new nv1(callToActionView, this.f154714b), 2000L);
    }
}
