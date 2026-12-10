package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C21584f5 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final o40 f152284a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final o62 f152285b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22169o8 f152286c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21771i5 f152287d;

    @JvmOverloads
    public C21584f5(@NotNull C22046m8 adStateDataController, @NotNull o40 fakePositionConfigurator, @NotNull o62 videoCompletedNotifier, @NotNull C22169o8 adStateHolder, @NotNull C21771i5 adPlaybackStateController) {
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(fakePositionConfigurator, "fakePositionConfigurator");
        Intrinsics.m151744j(videoCompletedNotifier, "videoCompletedNotifier");
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        this.f152284a = fakePositionConfigurator;
        this.f152285b = videoCompletedNotifier;
        this.f152286c = adStateHolder;
        this.f152287d = adPlaybackStateController;
    }

    /* JADX INFO: renamed from: a */
    public final void m136084a(@NotNull Player player, boolean z2) {
        Intrinsics.m151744j(player, "player");
        boolean zM139367b = this.f152285b.m139367b();
        int currentAdGroupIndex = player.getCurrentAdGroupIndex();
        if (currentAdGroupIndex == -1) {
            AdPlaybackState adPlaybackStateM137226a = this.f152287d.m137226a();
            long contentPosition = player.getContentPosition();
            long jMo67197d = player.mo67197d();
            if (jMo67197d == C16907C.TIME_UNSET || contentPosition == C16907C.TIME_UNSET) {
                currentAdGroupIndex = -1;
            } else {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                currentAdGroupIndex = adPlaybackStateM137226a.m71052f(timeUnit.toMicros(contentPosition), timeUnit.toMicros(jMo67197d));
            }
        }
        boolean zM139382b = this.f152286c.m139382b();
        if (zM139367b || z2 || currentAdGroupIndex == -1 || zM139382b) {
            return;
        }
        AdPlaybackState adPlaybackStateM137226a2 = this.f152287d.m137226a();
        if (adPlaybackStateM137226a2.m71050d(currentAdGroupIndex).f77334b == Long.MIN_VALUE) {
            this.f152285b.m139366a();
        } else {
            this.f152284a.m139352a(adPlaybackStateM137226a2, currentAdGroupIndex);
        }
    }
}
