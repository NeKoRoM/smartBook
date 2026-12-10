package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.iw */
/* JADX INFO: loaded from: classes10.dex */
public final class C21816iw {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ij1 f153937a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final j91 f153938b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final k01 f153939c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ce1 f153940d;

    public C21816iw(@NotNull ij1 reporter, @NotNull f41 openUrlHandler, @NotNull k01 nativeAdEventController, @NotNull ce1 preferredPackagesViewer) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(openUrlHandler, "openUrlHandler");
        Intrinsics.m151744j(nativeAdEventController, "nativeAdEventController");
        Intrinsics.m151744j(preferredPackagesViewer, "preferredPackagesViewer");
        this.f153937a = reporter;
        this.f153938b = openUrlHandler;
        this.f153939c = nativeAdEventController;
        this.f153940d = preferredPackagesViewer;
    }

    /* JADX INFO: renamed from: a */
    public final void m137601a(@NotNull Context context, @NotNull C21629fw action) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(action, "action");
        if (this.f153940d.m134882a(context, action.m136470d())) {
            this.f153937a.mo137494a(dj1.EnumC21483b.f151532F);
            this.f153939c.m137894d();
        } else {
            this.f153938b.mo135475a(action.m136469c());
        }
    }
}
