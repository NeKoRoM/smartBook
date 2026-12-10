package com.yandex.mobile.ads.impl;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.widget.RelativeLayout;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.d1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21447d1 implements InterfaceC21827j1, InterfaceC22140np {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final RelativeLayout f151252a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC21639g1 f151253b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Window f151254c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final o91 f151255d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final w80 f151256e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C21976l7<?> f151257f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final qo1 f151258g;

    @JvmOverloads
    public C21447d1(@NotNull Context context, @NotNull RelativeLayout rootLayout, @NotNull C22157o1 adActivityListener, @NotNull Window window, @NotNull f90 fullScreenDataHolder, @NotNull o91 orientationConfigurator, @NotNull w80 fullScreenBackButtonController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(rootLayout, "rootLayout");
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        Intrinsics.m151744j(window, "window");
        Intrinsics.m151744j(fullScreenDataHolder, "fullScreenDataHolder");
        Intrinsics.m151744j(orientationConfigurator, "orientationConfigurator");
        Intrinsics.m151744j(fullScreenBackButtonController, "fullScreenBackButtonController");
        this.f151252a = rootLayout;
        this.f151253b = adActivityListener;
        this.f151254c = window;
        this.f151255d = orientationConfigurator;
        this.f151256e = fullScreenBackButtonController;
        this.f151257f = fullScreenDataHolder.m136121a();
        qo1 qo1VarM136122b = fullScreenDataHolder.m136122b();
        this.f151258g = qo1VarM136122b;
        qo1VarM136122b.m140113a(this);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: a */
    public final void mo135192a() {
        this.f151253b.mo136517a(2, null);
        this.f151258g.m140120i();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: b */
    public final void mo135193b() {
        this.f151253b.mo136517a(3, null);
        this.f151258g.m140118g();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: c */
    public final void mo135194c() {
        this.f151258g.m140112a(this.f151252a);
        Bundle bundle = new Bundle();
        Map<String, String> mapM143523a = this.f151258g.m140117f().m143523a();
        bundle.putSerializable("extra_tracking_parameters", mapM143523a instanceof Serializable ? (Serializable) mapM143523a : null);
        this.f151253b.mo136517a(0, bundle);
        this.f151253b.mo136517a(5, null);
        dl0.m135499d(new Object[0]);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: d */
    public final void mo135195d() {
        this.f151258g.m140115d();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: e */
    public final boolean mo135196e() {
        return this.f151256e.m142351a() && !(this.f151258g.m140117f().m143524b() && this.f151257f.m138406L());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22140np
    /* JADX INFO: renamed from: f */
    public final void mo135197f() {
        this.f151253b.mo136515a();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: g */
    public final void mo135198g() {
        this.f151254c.requestFeature(1);
        this.f151254c.addFlags(1024);
        this.f151254c.addFlags(16777216);
        if (C21915k9.m138103a(28)) {
            this.f151254c.setBackgroundDrawableResource(R.color.black);
            this.f151254c.getAttributes().layoutInDisplayCutoutMode = 1;
        }
        this.f151255d.m139389a();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    public final void onAdClosed() {
        this.f151253b.mo136517a(4, null);
    }
}
