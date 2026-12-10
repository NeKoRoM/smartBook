package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class y60 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21547ei f161309a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22048ma f161310b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22794xz f161311c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final n82 f161312d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final t62 f161313e;

    public y60(@NotNull InterfaceC21547ei action, @NotNull C22048ma adtuneRenderer, @NotNull C22794xz divKitAdtuneRenderer, @NotNull n82 videoTracker, @NotNull t62 videoEventUrlsTracker) {
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(adtuneRenderer, "adtuneRenderer");
        Intrinsics.m151744j(divKitAdtuneRenderer, "divKitAdtuneRenderer");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(videoEventUrlsTracker, "videoEventUrlsTracker");
        this.f161309a = action;
        this.f161310b = adtuneRenderer;
        this.f161311c = divKitAdtuneRenderer;
        this.f161312d = videoTracker;
        this.f161313e = videoEventUrlsTracker;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@NotNull View adtune) {
        Intrinsics.m151744j(adtune, "adtune");
        this.f161312d.mo137448a("feedback");
        this.f161313e.m141022a(this.f161309a.mo135734b(), null);
        InterfaceC21547ei interfaceC21547ei = this.f161309a;
        if (interfaceC21547ei instanceof C21530ea) {
            this.f161310b.m138822a(adtune, (C21530ea) interfaceC21547ei);
        } else if (interfaceC21547ei instanceof C22531tz) {
            C22794xz c22794xz = this.f161311c;
            Context context = adtune.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            c22794xz.m142920a(context, (C22531tz) interfaceC21547ei);
        }
    }
}
