package com.yandex.mobile.ads.impl;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Player;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ec1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21714h5 f151894a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final pc1 f151895b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final sn0 f151896c;

    @JvmOverloads
    public ec1(@NotNull C21714h5 adPlaybackStateController, @NotNull sd1 positionProviderHolder, @NotNull q62 videoDurationHolder, @NotNull pc1 playerStateChangedListener, @NotNull sn0 loadingAdGroupIndexProvider) {
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(playerStateChangedListener, "playerStateChangedListener");
        Intrinsics.m151744j(loadingAdGroupIndexProvider, "loadingAdGroupIndexProvider");
        this.f151894a = adPlaybackStateController;
        this.f151895b = playerStateChangedListener;
        this.f151896c = loadingAdGroupIndexProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m135755a(int i3, @NotNull Player player) {
        Intrinsics.m151744j(player, "player");
        if (i3 == 2 && !player.isPlayingAd()) {
            AdPlaybackState adPlaybackStateM136899a = this.f151894a.m136899a();
            int iM140787a = this.f151896c.m140787a(adPlaybackStateM136899a);
            if (iM140787a == -1) {
                return;
            }
            AdPlaybackState.AdGroup adGroupM31735d = adPlaybackStateM136899a.m31735d(iM140787a);
            Intrinsics.m151743i(adGroupM31735d, "getAdGroup(...)");
            int i4 = adGroupM31735d.f38806c;
            if (i4 != -1 && i4 != 0 && adGroupM31735d.f38809g[0] != 0) {
                return;
            }
        }
        this.f151895b.m139772a(player.getPlayWhenReady(), i3);
    }
}
