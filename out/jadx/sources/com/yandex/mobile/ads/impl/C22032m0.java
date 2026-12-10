package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.tracker.interaction.model.FalseClick;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C22032m0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f155289a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<?> f155290b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC22102n0 f155291c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Context f155292d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private C21963l0 f155293e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private r21 f155294f;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C22032m0(Context context, C21645g3 c21645g3, C21976l7 c21976l7, m01 m01Var) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, c21645g3, c21976l7, m01Var, applicationContext, new C21963l0(applicationContext, c21645g3, c21976l7, m01Var, null));
    }

    @JvmOverloads
    public C22032m0(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C21976l7 adResponse, @NotNull m01 activityInteractionEventListener, @NotNull Context applicationContext, @NotNull C21963l0 activityInteractionController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(activityInteractionEventListener, "activityInteractionEventListener");
        Intrinsics.m151744j(applicationContext, "applicationContext");
        Intrinsics.m151744j(activityInteractionController, "activityInteractionController");
        this.f155289a = adConfiguration;
        this.f155290b = adResponse;
        this.f155291c = activityInteractionEventListener;
        this.f155292d = applicationContext;
        this.f155293e = activityInteractionController;
    }

    /* JADX INFO: renamed from: a */
    public final void m138686a() {
        this.f155293e.m138339a();
    }

    /* JADX INFO: renamed from: a */
    public final void m138687a(@Nullable FalseClick falseClick) {
        this.f155293e = new C21963l0(this.f155292d, this.f155289a, this.f155290b, this.f155291c, falseClick);
        r21 reportParameterManager = this.f155294f;
        if (reportParameterManager != null) {
            Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
            this.f155294f = reportParameterManager;
            this.f155293e.m138340a(reportParameterManager);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138688a(@NotNull r21 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f155294f = reportParameterManager;
        this.f155293e.m138340a(reportParameterManager);
    }

    /* JADX INFO: renamed from: b */
    public final void m138689b() {
        this.f155293e.m138341b();
    }

    /* JADX INFO: renamed from: c */
    public final void m138690c() {
        this.f155293e.m138342c();
    }

    /* JADX INFO: renamed from: d */
    public final void m138691d() {
        this.f155293e.m138344e();
    }

    /* JADX INFO: renamed from: e */
    public final void m138692e() {
        this.f155293e.m138345f();
    }

    /* JADX INFO: renamed from: f */
    public final void m138693f() {
        this.f155293e.m138346g();
    }
}
