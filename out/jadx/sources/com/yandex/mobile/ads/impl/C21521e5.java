package com.yandex.mobile.ads.impl;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Player;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e5 */
/* JADX INFO: loaded from: classes14.dex */
public final class C21521e5 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final n40 f151836a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final n62 f151837b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22113n8 f151838c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21714h5 f151839d;

    @JvmOverloads
    public C21521e5(@NotNull C21980l8 adStateDataController, @NotNull n40 fakePositionConfigurator, @NotNull n62 videoCompletedNotifier, @NotNull C22113n8 adStateHolder, @NotNull C21714h5 adPlaybackStateController) {
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(fakePositionConfigurator, "fakePositionConfigurator");
        Intrinsics.m151744j(videoCompletedNotifier, "videoCompletedNotifier");
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        this.f151836a = fakePositionConfigurator;
        this.f151837b = videoCompletedNotifier;
        this.f151838c = adStateHolder;
        this.f151839d = adPlaybackStateController;
    }

    /* JADX INFO: renamed from: a */
    public final void m135694a(@NotNull Player player, boolean z2) {
        Intrinsics.m151744j(player, "player");
        boolean zM139038b = this.f151837b.m139038b();
        int currentAdGroupIndex = player.getCurrentAdGroupIndex();
        if (currentAdGroupIndex == -1) {
            AdPlaybackState adPlaybackStateM136899a = this.f151839d.m136899a();
            long contentPosition = player.getContentPosition();
            long jMo31776d = player.mo31776d();
            if (jMo31776d == C16907C.TIME_UNSET || contentPosition == C16907C.TIME_UNSET) {
                currentAdGroupIndex = -1;
            } else {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                currentAdGroupIndex = adPlaybackStateM136899a.m31737f(timeUnit.toMicros(contentPosition), timeUnit.toMicros(jMo31776d));
            }
        }
        boolean zM139076b = this.f151838c.m139076b();
        if (zM139038b || z2 || currentAdGroupIndex == -1 || zM139076b) {
            return;
        }
        AdPlaybackState adPlaybackStateM136899a2 = this.f151839d.m136899a();
        if (adPlaybackStateM136899a2.m31735d(currentAdGroupIndex).f38805b == Long.MIN_VALUE) {
            this.f151837b.m139037a();
        } else {
            this.f151836a.m139026a(adPlaybackStateM136899a2, currentAdGroupIndex);
        }
    }
}
