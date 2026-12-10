package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public abstract class zh1 extends lc0 implements x92 {

    /* JADX INFO: renamed from: w */
    @NotNull
    private final zk0 f161919w;

    /* JADX INFO: renamed from: x */
    @NotNull
    private final C22232p9 f161920x;

    /* JADX INFO: renamed from: y */
    private boolean f161921y;

    /* JADX INFO: renamed from: z */
    @NotNull
    private final RunnableC22894a f161922z;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zh1$a */
    /* JADX INFO: loaded from: classes10.dex */
    private final class RunnableC22894a implements Runnable {
        public RunnableC22894a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            dl0.m135499d(new Object[0]);
            zh1.this.mo133682b(zh1.this.m134469e().m136541a());
        }
    }

    public /* synthetic */ zh1(Context context, zk0 zk0Var, C22874z4 c22874z4) {
        this(context, zk0Var, c22874z4, new C22232p9(zk0Var));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public zh1(@NotNull Context context, @NotNull zk0 adView, @NotNull C22874z4 adLoadingPhasesManager, @NotNull C22232p9 adViewVisibilityValidator) {
        super(context, adView.getAdConfiguration$mobileads_externalRelease(), adLoadingPhasesManager);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adView, "adView");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(adViewVisibilityValidator, "adViewVisibilityValidator");
        this.f161919w = adView;
        this.f161920x = adViewVisibilityValidator;
        this.f161921y = true;
        this.f161922z = new RunnableC22894a();
        adView.addVisibilityChangeListener(this);
    }

    /* JADX INFO: renamed from: w */
    private final void m143576w() {
        dl0.m135499d(new Object[0]);
        m134475k().removeCallbacks(this.f161922z);
        dl0.m135499d(new Object[0]);
        C21976l7<String> c21976l7M134473i = m134473i();
        if (c21976l7M134473i != null && c21976l7M134473i.m138410P() && this.f161921y && !m134477m() && this.f161920x.mo137678b()) {
            m134475k().postDelayed(this.f161922z, c21976l7M134473i.m138418g());
            dl0.m135499d(Integer.valueOf(c21976l7M134473i.m138419h()));
        }
    }

    @Override // com.yandex.mobile.ads.impl.x92
    /* JADX INFO: renamed from: a */
    public final void mo142687a(int i3) {
        m143576w();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi, com.yandex.mobile.ads.impl.ib1.InterfaceC21783b
    /* JADX INFO: renamed from: a */
    public final void mo133884a(@NotNull fb1 phoneState) {
        Intrinsics.m151744j(phoneState, "phoneState");
        super.mo133884a(phoneState);
        m143576w();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: b */
    public final void mo134465b(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        super.mo134465b(error);
        if (5 == error.m139730b() || 2 == error.m139730b()) {
            return;
        }
        m143576w();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: c */
    public void mo134466c() {
        super.mo134466c();
        this.f161919w.removeVisibilityChangeListener(this);
        dl0.m135499d(new Object[0]);
        this.f161921y = false;
        m134475k().removeCallbacks(this.f161922z);
        dl0.m135499d(new Object[0]);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: q */
    protected final void mo134481q() {
        super.mo134481q();
        m143576w();
    }
}
