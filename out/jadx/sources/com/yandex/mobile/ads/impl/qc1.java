package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class qc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22169o8 f157249a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21582f3 f157250b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final o62 f157251c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22421s5 f157252d;

    /* JADX INFO: renamed from: e */
    private boolean f157253e;

    public qc1(@NotNull C22169o8 adStateHolder, @NotNull C21582f3 adCompletionListener, @NotNull o62 videoCompletedNotifier, @NotNull C22421s5 adPlayerEventsController) {
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(adCompletionListener, "adCompletionListener");
        Intrinsics.m151744j(videoCompletedNotifier, "videoCompletedNotifier");
        Intrinsics.m151744j(adPlayerEventsController, "adPlayerEventsController");
        this.f157249a = adStateHolder;
        this.f157250b = adCompletionListener;
        this.f157251c = videoCompletedNotifier;
        this.f157252d = adPlayerEventsController;
    }

    /* JADX INFO: renamed from: a */
    public final void m140031a(boolean z2, int i3) {
        bd1 bd1VarM139383c = this.f157249a.m139383c();
        if (bd1VarM139383c == null) {
            return;
        }
        C22162o4 c22162o4M134350a = bd1VarM139383c.m134350a();
        tj0 tj0VarM134351b = bd1VarM139383c.m134351b();
        if (mi0.f155540b == this.f157249a.m139378a(tj0VarM134351b)) {
            if (z2 && i3 == 2) {
                this.f157251c.m139368c();
                return;
            }
            return;
        }
        if (i3 == 2) {
            this.f157253e = true;
            this.f157252d.mo133993i(tj0VarM134351b);
        } else if (i3 == 3 && this.f157253e) {
            this.f157253e = false;
            this.f157252d.mo133992h(tj0VarM134351b);
        } else if (i3 == 4) {
            this.f157250b.m136077a(c22162o4M134350a, tj0VarM134351b);
        }
    }
}
