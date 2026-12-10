package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class fc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21771i5 f152350a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final qc1 f152351b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final tn0 f152352c;

    @JvmOverloads
    public fc1(@NotNull C21771i5 adPlaybackStateController, @NotNull td1 positionProviderHolder, @NotNull r62 videoDurationHolder, @NotNull qc1 playerStateChangedListener, @NotNull tn0 loadingAdGroupIndexProvider) {
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        Intrinsics.m151744j(videoDurationHolder, "videoDurationHolder");
        Intrinsics.m151744j(playerStateChangedListener, "playerStateChangedListener");
        Intrinsics.m151744j(loadingAdGroupIndexProvider, "loadingAdGroupIndexProvider");
        this.f152350a = adPlaybackStateController;
        this.f152351b = playerStateChangedListener;
        this.f152352c = loadingAdGroupIndexProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m136135a(int i3, @NotNull Player player) {
        Intrinsics.m151744j(player, "player");
        if (i3 == 2 && !player.isPlayingAd()) {
            AdPlaybackState adPlaybackStateM137226a = this.f152350a.m137226a();
            int iM141133a = this.f152352c.m141133a(adPlaybackStateM137226a);
            if (iM141133a == -1) {
                return;
            }
            AdPlaybackState.AdGroup adGroupM71050d = adPlaybackStateM137226a.m71050d(iM141133a);
            Intrinsics.m151743i(adGroupM71050d, "getAdGroup(...)");
            int i4 = adGroupM71050d.f77335c;
            if (i4 != -1 && i4 != 0 && adGroupM71050d.f77338g[0] != 0) {
                return;
            }
        }
        this.f152351b.m140031a(player.getPlayWhenReady(), i3);
    }
}
