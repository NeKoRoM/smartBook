package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class fg0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static eg0 m136172a(@NotNull Context context, @NotNull eg0.InterfaceC21545a impressionListener, @NotNull hg0 impressionReporter, @NotNull C22040m4 adIdStorageManager, @NotNull dg0 eventsObservable) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(impressionListener, "impressionListener");
        Intrinsics.m151744j(impressionReporter, "impressionReporter");
        Intrinsics.m151744j(adIdStorageManager, "adIdStorageManager");
        Intrinsics.m151744j(eventsObservable, "eventsObservable");
        eg0 eg0Var = new eg0(context, impressionListener, impressionReporter, adIdStorageManager, new gg0(impressionReporter));
        eventsObservable.m135451b(eg0Var);
        eventsObservable.m135447a(eg0Var);
        eventsObservable.m135453c(eg0Var);
        eventsObservable.m135449a((rw0) eg0Var);
        return eg0Var;
    }
}
