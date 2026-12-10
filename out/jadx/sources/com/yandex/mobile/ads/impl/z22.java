package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class z22 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final k32 f161766a;

    public z22(@NotNull Context context, @NotNull m32 verificationResourcesLoaderProvider, @Nullable k32 k32Var) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(verificationResourcesLoaderProvider, "verificationResourcesLoaderProvider");
        this.f161766a = k32Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m143486a(@NotNull List<v32> videoAds, @NotNull l32 listener) {
        Intrinsics.m151744j(videoAds, "videoAds");
        Intrinsics.m151744j(listener, "listener");
        if (this.f161766a != null && (!(videoAds instanceof Collection) || !videoAds.isEmpty())) {
            Iterator<T> it = videoAds.iterator();
            while (it.hasNext()) {
                if (!((v32) it.next()).m141877d().isEmpty()) {
                    this.f161766a.mo136171a(listener);
                    return;
                }
            }
        }
        listener.mo135689b();
    }
}
