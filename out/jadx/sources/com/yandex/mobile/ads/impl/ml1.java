package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class ml1 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static y80 m138908a(@NotNull sf1 progressListener, @NotNull c41 nativeMediaContent, @NotNull ay1 timeProviderContainer) {
        Intrinsics.m151744j(progressListener, "progressListener");
        Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        p51 p51VarM134710a = nativeMediaContent.m134710a();
        t61 t61VarM134711b = nativeMediaContent.m134711b();
        if (p51VarM134710a != null) {
            return new c61(p51VarM134710a, progressListener, timeProviderContainer, timeProviderContainer.m134126e(), timeProviderContainer.m134122a());
        }
        if (t61VarM134711b != null) {
            return null;
        }
        int i3 = oa1.f156222a;
        return new w31(progressListener, timeProviderContainer, oa1.C22172a.m139398a(false), timeProviderContainer.m134126e(), timeProviderContainer.m134122a(), timeProviderContainer.m134125d());
    }
}
