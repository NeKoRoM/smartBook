package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y3 */
/* JADX INFO: loaded from: classes13.dex */
public final class C22808y3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22540u3 f161246a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final oi0 f161247b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21387c4 f161248c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21246a4 f161249d;

    public C22808y3(@NotNull C22540u3 adGroupController, @NotNull oi0 uiElementsManager, @NotNull InterfaceC21387c4 adGroupPlaybackEventsListener, @NotNull C21246a4 adGroupPlaybackController) {
        Intrinsics.m151744j(adGroupController, "adGroupController");
        Intrinsics.m151744j(uiElementsManager, "uiElementsManager");
        Intrinsics.m151744j(adGroupPlaybackEventsListener, "adGroupPlaybackEventsListener");
        Intrinsics.m151744j(adGroupPlaybackController, "adGroupPlaybackController");
        this.f161246a = adGroupController;
        this.f161247b = uiElementsManager;
        this.f161248c = adGroupPlaybackEventsListener;
        this.f161249d = adGroupPlaybackController;
    }

    /* JADX INFO: renamed from: a */
    public final void m143075a() {
        rj0 rj0VarM141346c = this.f161246a.m141346c();
        if (rj0VarM141346c != null) {
            rj0VarM141346c.m140344a();
        }
        C21450d4 c21450d4M141349f = this.f161246a.m141349f();
        if (c21450d4M141349f == null) {
            this.f161247b.m139470a();
            this.f161248c.mo134704g();
            return;
        }
        this.f161247b.m139471a(c21450d4M141349f.m135223c());
        int iOrdinal = c21450d4M141349f.m135222b().m141913a().ordinal();
        if (iOrdinal == 0) {
            this.f161249d.m133806b();
            this.f161247b.m139470a();
            this.f161248c.mo134700c();
            this.f161249d.m133809e();
            return;
        }
        if (iOrdinal == 1) {
            this.f161249d.m133806b();
            this.f161247b.m139470a();
            this.f161248c.mo134700c();
        } else {
            if (iOrdinal == 2) {
                this.f161248c.mo134698a();
                this.f161249d.m133808d();
                return;
            }
            if (iOrdinal != 4 && iOrdinal != 5) {
                if (iOrdinal == 6) {
                    this.f161248c.mo134699b();
                    this.f161249d.m133810f();
                    return;
                } else if (iOrdinal != 8 && iOrdinal != 9) {
                    return;
                }
            }
            m143075a();
        }
    }
}
