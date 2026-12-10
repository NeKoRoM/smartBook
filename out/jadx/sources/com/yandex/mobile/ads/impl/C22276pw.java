package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pw */
/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public class C22276pw<V extends View, T> implements InterfaceC22126ne<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final w82<V, T> f156987a;

    public C22276pw(@NotNull w82<V, T> viewAdapter) {
        Intrinsics.m151744j(viewAdapter, "viewAdapter");
        this.f156987a = viewAdapter;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    /* JADX INFO: renamed from: a */
    public final void mo137570a() {
        View viewM142356b = this.f156987a.m142356b();
        if (viewM142356b == null) {
            return;
        }
        this.f156987a.mo133954a(viewM142356b);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    /* JADX INFO: renamed from: a */
    public final void mo137571a(@NotNull C22061me<T> asset, @NotNull z82 viewConfigurator) {
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(viewConfigurator, "viewConfigurator");
        this.f156987a.mo136782a(asset, viewConfigurator, asset.m138847d());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    /* JADX INFO: renamed from: a */
    public final boolean mo137572a(T t2) {
        View viewM142356b = this.f156987a.m142356b();
        return viewM142356b != null && this.f156987a.mo133955a(viewM142356b, t2);
    }

    /* JADX INFO: renamed from: b */
    public void m139909b(T t2) {
        mo137575c(t2);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    /* JADX INFO: renamed from: b */
    public final boolean mo137573b() {
        return this.f156987a.m142356b() != null;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    @Nullable
    /* JADX INFO: renamed from: c */
    public final l92 mo137574c() {
        View view = this.f156987a.m142356b();
        if (view == null) {
            return null;
        }
        Intrinsics.m151744j(view, "view");
        return new l92(view.getWidth(), view.getHeight());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    /* JADX INFO: renamed from: c */
    public final void mo137575c(T t2) {
        View viewM142356b = this.f156987a.m142356b();
        if (viewM142356b == null) {
            return;
        }
        this.f156987a.mo133956b(viewM142356b, t2);
        viewM142356b.setVisibility(0);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    /* JADX INFO: renamed from: d */
    public final boolean mo137576d() {
        return w92.m142370a(this.f156987a.m142356b(), 100);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    public final void destroy() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22126ne
    /* JADX INFO: renamed from: e */
    public final boolean mo137577e() {
        return this.f156987a.m142357c();
    }
}
