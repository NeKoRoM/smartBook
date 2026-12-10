package com.yandex.mobile.ads.impl;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class y40 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final so0 f161279a;

    public y40(@NotNull so0 mainThreadHandler) {
        Intrinsics.m151744j(mainThreadHandler, "mainThreadHandler");
        this.f161279a = mainThreadHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m143077a(long j3, Function0 successCallback) {
        Intrinsics.m151744j(successCallback, "$successCallback");
        if (SystemClock.elapsedRealtime() - j3 <= DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
            successCallback.invoke();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m143079a(@NotNull final Function0<Unit> successCallback) {
        Intrinsics.m151744j(successCallback, "successCallback");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f161279a.m140795a(new Runnable() { // from class: com.yandex.mobile.ads.impl.ky2
            @Override // java.lang.Runnable
            public final void run() {
                y40.m143077a(jElapsedRealtime, successCallback);
            }
        });
    }
}
