package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ii1 implements fi1.InterfaceC21611b {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22040m4 f153787a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ri1 f153788b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final li1 f153789c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final hi1 f153790d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final fi1 f153791e;

    /* JADX INFO: renamed from: f */
    private boolean f153792f;

    @JvmOverloads
    public ii1(@NotNull Context context, @NotNull C22295q6 renderingValidator, @NotNull C21976l7 adResponse, @NotNull C21645g3 adConfiguration, @NotNull EnumC22231p8 adStructureType, @NotNull C22040m4 adIdStorageManager, @NotNull ri1 renderingImpressionTrackingListener, @Nullable li1 li1Var, @NotNull hi1 renderTracker) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(renderingValidator, "renderingValidator");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adStructureType, "adStructureType");
        Intrinsics.m151744j(adIdStorageManager, "adIdStorageManager");
        Intrinsics.m151744j(renderingImpressionTrackingListener, "renderingImpressionTrackingListener");
        Intrinsics.m151744j(renderTracker, "renderTracker");
        this.f153787a = adIdStorageManager;
        this.f153788b = renderingImpressionTrackingListener;
        this.f153789c = li1Var;
        this.f153790d = renderTracker;
        this.f153791e = new fi1(renderingValidator, this);
    }

    public /* synthetic */ ii1(Context context, C22295q6 c22295q6, C21976l7 c21976l7, C21645g3 c21645g3, EnumC22231p8 enumC22231p8, C22040m4 c22040m4, ri1 ri1Var, li1 li1Var, List list) {
        this(context, c22295q6, c21976l7, c21645g3, enumC22231p8, c22040m4, ri1Var, li1Var, new hi1(context, c21976l7, c21645g3, enumC22231p8, list));
    }

    @Override // com.yandex.mobile.ads.impl.fi1.InterfaceC21611b
    /* JADX INFO: renamed from: a */
    public final void mo136191a() {
        li1 li1Var = this.f153789c;
        if (li1Var != null) {
            li1Var.mo138587a();
        }
        this.f153790d.m137028a();
        this.f153787a.m138800b();
        this.f153788b.mo135456f();
    }

    /* JADX INFO: renamed from: a */
    public final void m137490a(@NotNull i41 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f153790d.m137029a(reportParameterManager);
    }

    /* JADX INFO: renamed from: b */
    public final void m137491b() {
        if (this.f153792f) {
            return;
        }
        this.f153792f = true;
        this.f153791e.m136189a();
    }

    /* JADX INFO: renamed from: c */
    public final void m137492c() {
        this.f153792f = false;
        this.f153791e.m136190b();
    }
}
