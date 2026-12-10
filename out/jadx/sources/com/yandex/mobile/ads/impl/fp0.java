package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class fp0<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final gp0 f152492a;

    public fp0(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull C22458sq instreamAd) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(instreamAd, "instreamAd");
        this.f152492a = new gp0(context, sdkEnvironmentModule, instreamAd);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ep0<T> m136265a(@NotNull zo0<T> manualAdBreakFactory, @Nullable String str) {
        Intrinsics.m151744j(manualAdBreakFactory, "manualAdBreakFactory");
        ArrayList arrayListM136778a = this.f152492a.m136778a(str);
        ArrayDeque arrayDeque = new ArrayDeque();
        Iterator it = arrayListM136778a.iterator();
        while (it.hasNext()) {
            arrayDeque.add(manualAdBreakFactory.mo140674a((ap0) it.next()));
        }
        return new ep0<>(arrayDeque);
    }
}
