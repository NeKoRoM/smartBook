package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Player;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class v20 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21934kj f159691a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22353r5 f159692b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final h30 f159693c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final hj1 f159694d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22113n8 f159695e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22420s4 f159696f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final C21714h5 f159697g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final C22820y9 f159698h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final Handler f159699i;

    public v20(@NotNull C21934kj bindingControllerHolder, @NotNull C21980l8 adStateDataController, @NotNull C22353r5 adPlayerEventsController, @NotNull h30 playerProvider, @NotNull hj1 reporter, @NotNull C22113n8 adStateHolder, @NotNull C22420s4 adInfoStorage, @NotNull C21714h5 adPlaybackStateController, @NotNull C22820y9 adsLoaderPlaybackErrorConverter, @NotNull Handler prepareCompleteHandler) {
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
        this.f159691a = bindingControllerHolder;
        this.f159692b = adPlayerEventsController;
        this.f159693c = playerProvider;
        this.f159694d = reporter;
        this.f159695e = adStateHolder;
        this.f159696f = adInfoStorage;
        this.f159697g = adPlaybackStateController;
        this.f159698h = adsLoaderPlaybackErrorConverter;
        this.f159699i = prepareCompleteHandler;
    }

    /* JADX INFO: renamed from: a */
    private final void m141861a(final int i3, final int i4, final long j3) {
        if (SystemClock.elapsedRealtime() - j3 >= 200) {
            tj0 tj0VarM140612a = this.f159696f.m140612a(new C22107n4(i3, i4));
            if (tj0VarM140612a == null) {
                dl0.m135497b(new Object[0]);
                return;
            } else {
                this.f159695e.m139075a(tj0VarM140612a, li0.f155134c);
                this.f159692b.mo133991g(tj0VarM140612a);
                return;
            }
        }
        Player playerM136892a = this.f159693c.m136892a();
        if (playerM136892a == null || playerM136892a.getDuration() == C16907C.TIME_UNSET) {
            this.f159699i.postDelayed(new Runnable() { // from class: com.yandex.mobile.ads.impl.cv2
                @Override // java.lang.Runnable
                public final void run() {
                    v20.m141863a(this.f151156b, i3, i4, j3);
                }
            }, 20L);
            return;
        }
        tj0 tj0VarM140612a2 = this.f159696f.m140612a(new C22107n4(i3, i4));
        if (tj0VarM140612a2 == null) {
            dl0.m135497b(new Object[0]);
        } else {
            this.f159695e.m139075a(tj0VarM140612a2, li0.f155134c);
            this.f159692b.mo133991g(tj0VarM140612a2);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m141862a(int i3, int i4, IOException iOException) {
        AdPlaybackState adPlaybackStateM31742l = this.f159697g.m136899a().m31742l(i3, i4);
        Intrinsics.m151743i(adPlaybackStateM31742l, "withAdLoadError(...)");
        this.f159697g.m136900a(adPlaybackStateM31742l);
        tj0 tj0VarM140612a = this.f159696f.m140612a(new C22107n4(i3, i4));
        if (tj0VarM140612a == null) {
            dl0.m135497b(new Object[0]);
            return;
        }
        this.f159695e.m139075a(tj0VarM140612a, li0.f155138g);
        this.f159698h.getClass();
        this.f159692b.mo133983a(tj0VarM140612a, C22820y9.m143110c(iOException));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m141863a(v20 this$0, int i3, int i4, long j3) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m141861a(i3, i4, j3);
    }

    /* JADX INFO: renamed from: a */
    public final void m141865a(int i3, int i4) {
        m141861a(i3, i4, SystemClock.elapsedRealtime());
    }

    /* JADX INFO: renamed from: b */
    public final void m141866b(int i3, int i4, @NotNull IOException exception) {
        Intrinsics.m151744j(exception, "exception");
        if (!this.f159693c.m136895b() || !this.f159691a.m138233b()) {
            dl0.m135501f(new Object[0]);
            return;
        }
        try {
            m141862a(i3, i4, exception);
        } catch (RuntimeException e3) {
            dl0.m135497b(e3);
            this.f159694d.reportError("Unexpected exception while handling prepare error", e3);
        }
    }
}
