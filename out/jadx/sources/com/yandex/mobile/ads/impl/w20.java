package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class w20 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22007lj f160390a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22421s5 f160391b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final i30 f160392c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final hj1 f160393d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22169o8 f160394e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22481t4 f160395f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final C21771i5 f160396g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final C22880z9 f160397h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final Handler f160398i;

    public w20(@NotNull C22007lj bindingControllerHolder, @NotNull C22046m8 adStateDataController, @NotNull C22421s5 adPlayerEventsController, @NotNull i30 playerProvider, @NotNull hj1 reporter, @NotNull C22169o8 adStateHolder, @NotNull C22481t4 adInfoStorage, @NotNull C21771i5 adPlaybackStateController, @NotNull C22880z9 adsLoaderPlaybackErrorConverter, @NotNull Handler prepareCompleteHandler) {
        Intrinsics.m151744j(bindingControllerHolder, "bindingControllerHolder");
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(adPlayerEventsController, "adPlayerEventsController");
        Intrinsics.m151744j(playerProvider, "playerProvider");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(adInfoStorage, "adInfoStorage");
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(adsLoaderPlaybackErrorConverter, "adsLoaderPlaybackErrorConverter");
        Intrinsics.m151744j(prepareCompleteHandler, "prepareCompleteHandler");
        this.f160390a = bindingControllerHolder;
        this.f160391b = adPlayerEventsController;
        this.f160392c = playerProvider;
        this.f160393d = reporter;
        this.f160394e = adStateHolder;
        this.f160395f = adInfoStorage;
        this.f160396g = adPlaybackStateController;
        this.f160397h = adsLoaderPlaybackErrorConverter;
        this.f160398i = prepareCompleteHandler;
    }

    /* JADX INFO: renamed from: a */
    private final void m142279a(final int i3, final int i4, final long j3) {
        if (SystemClock.elapsedRealtime() - j3 >= 200) {
            tj0 tj0VarM140966a = this.f160395f.m140966a(new C22162o4(i3, i4));
            if (tj0VarM140966a == null) {
                dl0.m135497b(new Object[0]);
                return;
            } else {
                this.f160394e.m139381a(tj0VarM140966a, mi0.f155541c);
                this.f160391b.mo133991g(tj0VarM140966a);
                return;
            }
        }
        Player playerM137209a = this.f160392c.m137209a();
        if (playerM137209a == null || playerM137209a.getDuration() == C16907C.TIME_UNSET) {
            this.f160398i.postDelayed(new Runnable() { // from class: com.yandex.mobile.ads.impl.uv2
                @Override // java.lang.Runnable
                public final void run() {
                    w20.m142281a(this.f159619b, i3, i4, j3);
                }
            }, 20L);
            return;
        }
        tj0 tj0VarM140966a2 = this.f160395f.m140966a(new C22162o4(i3, i4));
        if (tj0VarM140966a2 == null) {
            dl0.m135497b(new Object[0]);
        } else {
            this.f160394e.m139381a(tj0VarM140966a2, mi0.f155541c);
            this.f160391b.mo133991g(tj0VarM140966a2);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m142280a(int i3, int i4, IOException iOException) {
        AdPlaybackState adPlaybackStateM71057l = this.f160396g.m137226a().m71057l(i3, i4);
        Intrinsics.m151743i(adPlaybackStateM71057l, "withAdLoadError(...)");
        this.f160396g.m137227a(adPlaybackStateM71057l);
        tj0 tj0VarM140966a = this.f160395f.m140966a(new C22162o4(i3, i4));
        if (tj0VarM140966a == null) {
            dl0.m135497b(new Object[0]);
            return;
        }
        this.f160394e.m139381a(tj0VarM140966a, mi0.f155545g);
        this.f160397h.getClass();
        this.f160391b.mo133983a(tj0VarM140966a, C22880z9.m143528c(iOException));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m142281a(w20 this$0, int i3, int i4, long j3) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m142279a(i3, i4, j3);
    }

    /* JADX INFO: renamed from: a */
    public final void m142283a(int i3, int i4) {
        m142279a(i3, i4, SystemClock.elapsedRealtime());
    }

    /* JADX INFO: renamed from: b */
    public final void m142284b(int i3, int i4, @NotNull IOException exception) {
        Intrinsics.m151744j(exception, "exception");
        if (!this.f160392c.m137212b() || !this.f160390a.m138591b()) {
            dl0.m135501f(new Object[0]);
            return;
        }
        try {
            m142280a(i3, i4, exception);
        } catch (RuntimeException e3) {
            dl0.m135497b(e3);
            this.f160393d.reportError("Unexpected exception while handling prepare error", e3);
        }
    }
}
