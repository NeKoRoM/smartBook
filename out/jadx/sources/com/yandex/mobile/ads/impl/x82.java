package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class x82<V extends View, T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final w82<V, T> f160801a;

    public x82(@NotNull w82<V, T> viewAdapter) {
        Intrinsics.m151744j(viewAdapter, "viewAdapter");
        this.f160801a = viewAdapter;
    }

    /* JADX INFO: renamed from: a */
    public final void m142681a() {
        View viewM142356b = this.f160801a.m142356b();
        if (viewM142356b == null) {
            return;
        }
        this.f160801a.mo133954a(viewM142356b);
    }

    /* JADX INFO: renamed from: a */
    public final void m142682a(@NotNull C22061me<?> asset, @NotNull z82 viewConfigurator, @Nullable T t2) {
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(viewConfigurator, "viewConfigurator");
        if (this.f160801a.m142356b() == null) {
            return;
        }
        this.f160801a.mo136782a(asset, viewConfigurator, t2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m142683a(T t2) {
        View viewM142356b = this.f160801a.m142356b();
        return viewM142356b != null && this.f160801a.mo133955a(viewM142356b, t2);
    }

    /* JADX INFO: renamed from: b */
    public final void m142684b() {
        this.f160801a.mo137816a();
    }

    /* JADX INFO: renamed from: b */
    public final void m142685b(T t2) {
        View viewM142356b = this.f160801a.m142356b();
        if (viewM142356b == null) {
            return;
        }
        this.f160801a.mo133956b(viewM142356b, t2);
        viewM142356b.setVisibility(0);
    }
}
