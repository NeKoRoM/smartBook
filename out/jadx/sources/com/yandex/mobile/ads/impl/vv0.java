package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class vv0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f160303a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22349r2 f160304b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final zh0 f160305c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final oi0 f160306d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final si0 f160307e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final yj0 f160308f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final LinkedHashMap f160309g;

    public vv0(@NotNull Context context, @NotNull C22349r2 adBreakStatusController, @NotNull zh0 instreamAdPlayerController, @NotNull oi0 instreamAdUiElementsManager, @NotNull si0 instreamAdViewsHolderManager, @NotNull yj0 adCreativePlaybackEventListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adBreakStatusController, "adBreakStatusController");
        Intrinsics.m151744j(instreamAdPlayerController, "instreamAdPlayerController");
        Intrinsics.m151744j(instreamAdUiElementsManager, "instreamAdUiElementsManager");
        Intrinsics.m151744j(instreamAdViewsHolderManager, "instreamAdViewsHolderManager");
        Intrinsics.m151744j(adCreativePlaybackEventListener, "adCreativePlaybackEventListener");
        this.f160303a = context;
        this.f160304b = adBreakStatusController;
        this.f160305c = instreamAdPlayerController;
        this.f160306d = instreamAdUiElementsManager;
        this.f160307e = instreamAdViewsHolderManager;
        this.f160308f = adCreativePlaybackEventListener;
        this.f160309g = new LinkedHashMap();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22035m2 m142243a(@NotNull C22577uq adBreak) {
        Intrinsics.m151744j(adBreak, "adBreak");
        LinkedHashMap linkedHashMap = this.f160309g;
        Object obj = linkedHashMap.get(adBreak);
        Object obj2 = obj;
        if (obj == null) {
            Context applicationContext = this.f160303a.getApplicationContext();
            Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
            C22035m2 c22035m2 = new C22035m2(applicationContext, adBreak, this.f160305c, this.f160306d, this.f160307e, this.f160304b);
            c22035m2.m138757a(this.f160308f);
            linkedHashMap.put(adBreak, c22035m2);
            obj2 = c22035m2;
        }
        return (C22035m2) obj2;
    }
}
