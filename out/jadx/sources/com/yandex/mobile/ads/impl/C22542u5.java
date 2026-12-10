package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.util.Assertions;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C22542u5 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22421s5 f159110a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22169o8 f159111b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22481t4 f159112c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final uc1 f159113d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ic1 f159114e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22227p5 f159115f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final oj0 f159116g;

    public C22542u5(@NotNull C22046m8 adStateDataController, @NotNull sc1 playerStateController, @NotNull C22421s5 adPlayerEventsController, @NotNull C22169o8 adStateHolder, @NotNull C22481t4 adInfoStorage, @NotNull uc1 playerStateHolder, @NotNull ic1 playerAdPlaybackController, @NotNull C22227p5 adPlayerDiscardController, @NotNull oj0 instreamSettings) {
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(adPlayerEventsController, "adPlayerEventsController");
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(adInfoStorage, "adInfoStorage");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        Intrinsics.m151744j(playerAdPlaybackController, "playerAdPlaybackController");
        Intrinsics.m151744j(adPlayerDiscardController, "adPlayerDiscardController");
        Intrinsics.m151744j(instreamSettings, "instreamSettings");
        this.f159110a = adPlayerEventsController;
        this.f159111b = adStateHolder;
        this.f159112c = adInfoStorage;
        this.f159113d = playerStateHolder;
        this.f159114e = playerAdPlaybackController;
        this.f159115f = adPlayerDiscardController;
        this.f159116g = instreamSettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m141353a(C22542u5 this$0, tj0 videoAd) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(videoAd, "$videoAd");
        this$0.f159110a.mo133981a(videoAd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m141354b(C22542u5 this$0, tj0 videoAd) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(videoAd, "$videoAd");
        this$0.f159110a.mo133989e(videoAd);
    }

    /* JADX INFO: renamed from: a */
    public final void m141357a(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        if (mi0.f155542d == this.f159111b.m139378a(videoAd)) {
            this.f159111b.m139381a(videoAd, mi0.f155543e);
            bd1 bd1VarM139383c = this.f159111b.m139383c();
            Assertions.m73588g(Intrinsics.m151739e(videoAd, bd1VarM139383c != null ? bd1VarM139383c.m134353d() : null));
            this.f159113d.m141389a(false);
            this.f159114e.m137423a();
            this.f159110a.mo133985b(videoAd);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m141358b(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        mi0 mi0VarM139378a = this.f159111b.m139378a(videoAd);
        if (mi0.f155540b == mi0VarM139378a || mi0.f155541c == mi0VarM139378a) {
            this.f159111b.m139381a(videoAd, mi0.f155542d);
            Object objM73586e = Assertions.m73586e(this.f159112c.m140965a(videoAd));
            Intrinsics.m151743i(objM73586e, "checkNotNull(...)");
            this.f159111b.m139380a(new bd1((C22162o4) objM73586e, videoAd));
            this.f159110a.mo133987c(videoAd);
            return;
        }
        if (mi0.f155543e == mi0VarM139378a) {
            bd1 bd1VarM139383c = this.f159111b.m139383c();
            Assertions.m73588g(Intrinsics.m151739e(videoAd, bd1VarM139383c != null ? bd1VarM139383c.m134353d() : null));
            this.f159111b.m139381a(videoAd, mi0.f155542d);
            this.f159110a.mo133988d(videoAd);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m141359c(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        if (mi0.f155543e == this.f159111b.m139378a(videoAd)) {
            this.f159111b.m139381a(videoAd, mi0.f155542d);
            bd1 bd1VarM139383c = this.f159111b.m139383c();
            Assertions.m73588g(Intrinsics.m151739e(videoAd, bd1VarM139383c != null ? bd1VarM139383c.m134353d() : null));
            this.f159113d.m141389a(true);
            this.f159114e.m137424b();
            this.f159110a.mo133988d(videoAd);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m141360d(@NotNull final tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        C22227p5.b bVar = this.f159116g.m139484e() ? C22227p5.b.f156601c : C22227p5.b.f156600b;
        C22227p5.a aVar = new C22227p5.a() { // from class: com.yandex.mobile.ads.impl.ju2
            @Override // com.yandex.mobile.ads.impl.C22227p5.a
            /* JADX INFO: renamed from: a */
            public final void mo137854a() {
                C22542u5.m141353a(this.f154315a, videoAd);
            }
        };
        mi0 mi0VarM139378a = this.f159111b.m139378a(videoAd);
        mi0 mi0Var = mi0.f155540b;
        if (mi0Var == mi0VarM139378a) {
            C22162o4 c22162o4M140965a = this.f159112c.m140965a(videoAd);
            if (c22162o4M140965a != null) {
                this.f159115f.m139743a(c22162o4M140965a, bVar, aVar);
                return;
            }
            return;
        }
        this.f159111b.m139381a(videoAd, mi0Var);
        bd1 bd1VarM139383c = this.f159111b.m139383c();
        if (bd1VarM139383c != null) {
            this.f159115f.m139743a(bd1VarM139383c.m134352c(), bVar, aVar);
        } else {
            dl0.m135497b(new Object[0]);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m141361e(@NotNull final tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        C22227p5.b bVar = C22227p5.b.f156600b;
        C22227p5.a aVar = new C22227p5.a() { // from class: com.yandex.mobile.ads.impl.ku2
            @Override // com.yandex.mobile.ads.impl.C22227p5.a
            /* JADX INFO: renamed from: a */
            public final void mo137854a() {
                C22542u5.m141354b(this.f154793a, videoAd);
            }
        };
        mi0 mi0VarM139378a = this.f159111b.m139378a(videoAd);
        mi0 mi0Var = mi0.f155540b;
        if (mi0Var == mi0VarM139378a) {
            C22162o4 c22162o4M140965a = this.f159112c.m140965a(videoAd);
            if (c22162o4M140965a != null) {
                this.f159115f.m139743a(c22162o4M140965a, bVar, aVar);
                return;
            }
            return;
        }
        this.f159111b.m139381a(videoAd, mi0Var);
        bd1 bd1VarM139383c = this.f159111b.m139383c();
        if (bd1VarM139383c == null) {
            dl0.m135497b(new Object[0]);
        } else {
            this.f159115f.m139743a(bd1VarM139383c.m134352c(), bVar, aVar);
        }
    }
}
