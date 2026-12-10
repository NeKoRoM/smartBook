package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.Player;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class yc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i30 f161391a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private Float f161392b;

    public yc1(@NotNull i30 playerProvider) {
        Intrinsics.m151744j(playerProvider, "playerProvider");
        this.f161391a = playerProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Float m143175a() {
        Player playerM137209a = this.f161391a.m137209a();
        if (playerM137209a != null) {
            return Float.valueOf(playerM137209a.getVolume());
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m143176a(float f3) {
        if (this.f161392b == null) {
            this.f161392b = m143175a();
        }
        Player playerM137209a = this.f161391a.m137209a();
        if (playerM137209a == null) {
            return;
        }
        playerM137209a.setVolume(f3);
    }

    /* JADX INFO: renamed from: b */
    public final void m143177b() {
        Float f3 = this.f161392b;
        if (f3 != null) {
            float fFloatValue = f3.floatValue();
            Player playerM137209a = this.f161391a.m137209a();
            if (playerM137209a != null) {
                playerM137209a.setVolume(fFloatValue);
            }
        }
        this.f161392b = null;
    }
}
