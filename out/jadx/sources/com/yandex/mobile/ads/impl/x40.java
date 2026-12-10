package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.tracker.interaction.model.FalseClick;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class x40 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final FalseClick f160773a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22428s8 f160774b;

    public /* synthetic */ x40(Context context, C21645g3 c21645g3, FalseClick falseClick) {
        this(context, c21645g3, falseClick, new C22428s8(context, c21645g3));
    }

    public x40(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull FalseClick falseClick, @NotNull C22428s8 adTracker) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(falseClick, "falseClick");
        Intrinsics.m151744j(adTracker, "adTracker");
        this.f160773a = falseClick;
        this.f160774b = adTracker;
    }

    /* JADX INFO: renamed from: a */
    public final void m142661a(long j3) {
        if (j3 <= this.f160773a.getInterval()) {
            this.f160774b.m140665a(this.f160773a.getUrl());
        }
    }
}
