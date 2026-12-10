package com.yandex.mobile.ads.impl;

import androidx.media3.common.Player;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class xc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final h30 f160838a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private Float f160839b;

    public xc1(@NotNull h30 playerProvider) {
        Intrinsics.m151744j(playerProvider, "playerProvider");
        this.f160838a = playerProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Float m142705a() {
        Player playerM136892a = this.f160838a.m136892a();
        if (playerM136892a != null) {
            return Float.valueOf(playerM136892a.getVolume());
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m142706a(float f3) {
        if (this.f160839b == null) {
            this.f160839b = m142705a();
        }
        Player playerM136892a = this.f160838a.m136892a();
        if (playerM136892a == null) {
            return;
        }
        playerM136892a.setVolume(f3);
    }

    /* JADX INFO: renamed from: b */
    public final void m142707b() {
        Float f3 = this.f160839b;
        if (f3 != null) {
            float fFloatValue = f3.floatValue();
            Player playerM136892a = this.f160838a.m136892a();
            if (playerM136892a != null) {
                playerM136892a.setVolume(fFloatValue);
            }
        }
        this.f160839b = null;
    }
}
