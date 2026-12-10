package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class pc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22113n8 f156669a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21517e3 f156670b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final n62 f156671c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22353r5 f156672d;

    /* JADX INFO: renamed from: e */
    private boolean f156673e;

    public pc1(@NotNull C22113n8 adStateHolder, @NotNull C21517e3 adCompletionListener, @NotNull n62 videoCompletedNotifier, @NotNull C22353r5 adPlayerEventsController) {
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(adCompletionListener, "adCompletionListener");
        Intrinsics.m151744j(videoCompletedNotifier, "videoCompletedNotifier");
        Intrinsics.m151744j(adPlayerEventsController, "adPlayerEventsController");
        this.f156669a = adStateHolder;
        this.f156670b = adCompletionListener;
        this.f156671c = videoCompletedNotifier;
        this.f156672d = adPlayerEventsController;
    }

    /* JADX INFO: renamed from: a */
    public final void m139772a(boolean z2, int i3) {
        ad1 ad1VarM139077c = this.f156669a.m139077c();
        if (ad1VarM139077c == null) {
            return;
        }
        C22107n4 c22107n4M133921a = ad1VarM139077c.m133921a();
        tj0 tj0VarM133922b = ad1VarM139077c.m133922b();
        if (li0.f155133b == this.f156669a.m139072a(tj0VarM133922b)) {
            if (z2 && i3 == 2) {
                this.f156671c.m139039c();
                return;
            }
            return;
        }
        if (i3 == 2) {
            this.f156673e = true;
            this.f156672d.mo133993i(tj0VarM133922b);
        } else if (i3 == 3 && this.f156673e) {
            this.f156673e = false;
            this.f156672d.mo133992h(tj0VarM133922b);
        } else if (i3 == 4) {
            this.f156670b.m135675a(c22107n4M133921a, tj0VarM133922b);
        }
    }
}
