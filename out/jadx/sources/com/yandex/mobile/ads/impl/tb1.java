package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class tb1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22007lj f158726a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21582f3 f158727b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21584f5 f158728c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21771i5 f158729d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22481t4 f158730e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final uc1 f158731f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final i30 f158732g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final f82 f158733h;

    /* JADX INFO: renamed from: i */
    private int f158734i;

    /* JADX INFO: renamed from: j */
    private int f158735j;

    @JvmOverloads
    public tb1(@NotNull C22007lj bindingControllerHolder, @NotNull sc1 playerStateController, @NotNull C22046m8 adStateDataController, @NotNull o62 videoCompletedNotifier, @NotNull o40 fakePositionConfigurator, @NotNull C21582f3 adCompletionListener, @NotNull C21584f5 adPlaybackConsistencyManager, @NotNull C21771i5 adPlaybackStateController, @NotNull C22481t4 adInfoStorage, @NotNull uc1 playerStateHolder, @NotNull i30 playerProvider, @NotNull f82 videoStateUpdateController) {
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
        this.f158726a = bindingControllerHolder;
        this.f158727b = adCompletionListener;
        this.f158728c = adPlaybackConsistencyManager;
        this.f158729d = adPlaybackStateController;
        this.f158730e = adInfoStorage;
        this.f158731f = playerStateHolder;
        this.f158732g = playerProvider;
        this.f158733h = videoStateUpdateController;
        this.f158734i = -1;
        this.f158735j = -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX INFO: renamed from: a */
    public final void m141040a() {
        boolean z2;
        Player playerM137209a = this.f158732g.m137209a();
        if (!this.f158726a.m138591b() || playerM137209a == null) {
            return;
        }
        this.f158733h.m136117a(playerM137209a);
        boolean zM141391c = this.f158731f.m141391c();
        boolean zIsPlayingAd = playerM137209a.isPlayingAd();
        int currentAdGroupIndex = playerM137209a.getCurrentAdGroupIndex();
        int currentAdIndexInAdGroup = playerM137209a.getCurrentAdIndexInAdGroup();
        this.f158731f.m141389a(zIsPlayingAd);
        int i3 = zIsPlayingAd ? currentAdGroupIndex : this.f158734i;
        int i4 = this.f158735j;
        this.f158735j = currentAdIndexInAdGroup;
        this.f158734i = currentAdGroupIndex;
        C22162o4 c22162o4 = new C22162o4(i3, i4);
        tj0 tj0VarM140966a = this.f158730e.m140966a(c22162o4);
        if (zM141391c) {
            AdPlaybackState adPlaybackStateM137226a = this.f158729d.m137226a();
            if ((adPlaybackStateM137226a.f77320c <= i3 || i3 == -1 || adPlaybackStateM137226a.m71050d(i3).f77334b != Long.MIN_VALUE || playerM137209a.isPlaying()) && (currentAdIndexInAdGroup == -1 || i4 < currentAdIndexInAdGroup)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (tj0VarM140966a != null && z2) {
            this.f158727b.m136077a(c22162o4, tj0VarM140966a);
        }
        this.f158728c.m136084a(playerM137209a, zM141391c);
    }
}
