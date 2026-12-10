package com.yandex.mobile.ads.impl;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Player;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class sb1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21934kj f158280a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21517e3 f158281b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21521e5 f158282c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21714h5 f158283d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22420s4 f158284e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final tc1 f158285f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final h30 f158286g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final e82 f158287h;

    /* JADX INFO: renamed from: i */
    private int f158288i;

    /* JADX INFO: renamed from: j */
    private int f158289j;

    @JvmOverloads
    public sb1(@NotNull C21934kj bindingControllerHolder, @NotNull rc1 playerStateController, @NotNull C21980l8 adStateDataController, @NotNull n62 videoCompletedNotifier, @NotNull n40 fakePositionConfigurator, @NotNull C21517e3 adCompletionListener, @NotNull C21521e5 adPlaybackConsistencyManager, @NotNull C21714h5 adPlaybackStateController, @NotNull C22420s4 adInfoStorage, @NotNull tc1 playerStateHolder, @NotNull h30 playerProvider, @NotNull e82 videoStateUpdateController) {
        Intrinsics.m151744j(bindingControllerHolder, "bindingControllerHolder");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(videoCompletedNotifier, "videoCompletedNotifier");
        Intrinsics.m151744j(fakePositionConfigurator, "fakePositionConfigurator");
        Intrinsics.m151744j(adCompletionListener, "adCompletionListener");
        Intrinsics.m151744j(adPlaybackConsistencyManager, "adPlaybackConsistencyManager");
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(adInfoStorage, "adInfoStorage");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        Intrinsics.m151744j(playerProvider, "playerProvider");
        Intrinsics.m151744j(videoStateUpdateController, "videoStateUpdateController");
        this.f158280a = bindingControllerHolder;
        this.f158281b = adCompletionListener;
        this.f158282c = adPlaybackConsistencyManager;
        this.f158283d = adPlaybackStateController;
        this.f158284e = adInfoStorage;
        this.f158285f = playerStateHolder;
        this.f158286g = playerProvider;
        this.f158287h = videoStateUpdateController;
        this.f158288i = -1;
        this.f158289j = -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX INFO: renamed from: a */
    public final void m140676a() {
        boolean z2;
        Player playerM136892a = this.f158286g.m136892a();
        if (!this.f158280a.m138233b() || playerM136892a == null) {
            return;
        }
        this.f158287h.m135728a(playerM136892a);
        boolean zM141049c = this.f158285f.m141049c();
        boolean zIsPlayingAd = playerM136892a.isPlayingAd();
        int currentAdGroupIndex = playerM136892a.getCurrentAdGroupIndex();
        int currentAdIndexInAdGroup = playerM136892a.getCurrentAdIndexInAdGroup();
        this.f158285f.m141047a(zIsPlayingAd);
        int i3 = zIsPlayingAd ? currentAdGroupIndex : this.f158288i;
        int i4 = this.f158289j;
        this.f158289j = currentAdIndexInAdGroup;
        this.f158288i = currentAdGroupIndex;
        C22107n4 c22107n4 = new C22107n4(i3, i4);
        tj0 tj0VarM140612a = this.f158284e.m140612a(c22107n4);
        if (zM141049c) {
            AdPlaybackState adPlaybackStateM136899a = this.f158283d.m136899a();
            if ((adPlaybackStateM136899a.f38791c <= i3 || i3 == -1 || adPlaybackStateM136899a.m31735d(i3).f38805b != Long.MIN_VALUE || playerM136892a.isPlaying()) && (currentAdIndexInAdGroup == -1 || i4 < currentAdIndexInAdGroup)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (tj0VarM140612a != null && z2) {
            this.f158281b.m135675a(c22107n4, tj0VarM140612a);
        }
        this.f158282c.m135694a(playerM136892a, zM141049c);
    }
}
