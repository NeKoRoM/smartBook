package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C22602v3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f159705a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22577uq f159706b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final zh0 f159707c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final hf0 f159708d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final si0 f159709e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final u42<tj0> f159710f;

    public C22602v3(@NotNull Context context, @NotNull C22577uq adBreak, @NotNull zh0 adPlayerController, @NotNull we1 imageProvider, @NotNull si0 adViewsHolderManager, @NotNull C21309b4 playbackEventsListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(adPlayerController, "adPlayerController");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(adViewsHolderManager, "adViewsHolderManager");
        Intrinsics.m151744j(playbackEventsListener, "playbackEventsListener");
        this.f159705a = context;
        this.f159706b = adBreak;
        this.f159707c = adPlayerController;
        this.f159708d = imageProvider;
        this.f159709e = adViewsHolderManager;
        this.f159710f = playbackEventsListener;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22540u3 m141868a() {
        return new C22540u3(new C21583f4(this.f159705a, this.f159706b, this.f159707c, this.f159708d, this.f159709e, this.f159710f).m136082a(this.f159706b.m141653f()));
    }
}
