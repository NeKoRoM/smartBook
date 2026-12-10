package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.res.Configuration;
import android.widget.RelativeLayout;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C22801y0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Activity f161169a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final RelativeLayout f161170b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21827j1 f161171c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21305b1 f161172d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final u92 f161173e;

    @JvmOverloads
    public C22801y0(@NotNull Activity activity, @NotNull RelativeLayout rootLayout, @NotNull InterfaceC21827j1 adActivityPresentController, @NotNull C21305b1 adActivityEventController, @NotNull u92 tagCreator) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(rootLayout, "rootLayout");
        Intrinsics.m151744j(adActivityPresentController, "adActivityPresentController");
        Intrinsics.m151744j(adActivityEventController, "adActivityEventController");
        Intrinsics.m151744j(tagCreator, "tagCreator");
        this.f161169a = activity;
        this.f161170b = rootLayout;
        this.f161171c = adActivityPresentController;
        this.f161172d = adActivityEventController;
        this.f161173e = tagCreator;
    }

    /* JADX INFO: renamed from: a */
    public final void m142939a() {
        this.f161171c.onAdClosed();
        this.f161171c.mo135195d();
        this.f161170b.removeAllViews();
    }

    /* JADX INFO: renamed from: a */
    public final void m142940a(@NotNull Configuration config) {
        Intrinsics.m151744j(config, "config");
        this.f161172d.m134148a(config);
    }

    /* JADX INFO: renamed from: b */
    public final void m142941b() {
        this.f161171c.mo135198g();
        this.f161171c.mo135194c();
        RelativeLayout relativeLayout = this.f161170b;
        this.f161173e.getClass();
        relativeLayout.setTag(u92.m141378a("root_layout"));
        this.f161169a.setContentView(this.f161170b);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m142942c() {
        return this.f161171c.mo135196e();
    }

    /* JADX INFO: renamed from: d */
    public final void m142943d() {
        this.f161171c.mo135193b();
        this.f161172d.m134147a();
    }

    /* JADX INFO: renamed from: e */
    public final void m142944e() {
        this.f161171c.mo135192a();
        this.f161172d.m134150b();
    }
}
