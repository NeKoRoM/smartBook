package com.yandex.mobile.ads.impl;

import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c21 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: d */
    static final /* synthetic */ KProperty<Object>[] f150736d = {C22170o9.m139387a(c21.class, "viewReference", "getViewReference()Landroid/view/View;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final nz1.InterfaceC22154a f150737a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vh1 f150738b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private Integer f150739c;

    public c21(@NotNull View view, @NotNull nz1.InterfaceC22154a trackingListener) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(trackingListener, "trackingListener");
        this.f150737a = trackingListener;
        this.f150738b = wh1.m142438a(view);
    }

    /* JADX INFO: renamed from: a */
    public final void m134689a() {
        ViewTreeObserver viewTreeObserver;
        View view = (View) this.f150738b.getValue(this, f150736d[0]);
        if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(this);
    }

    /* JADX INFO: renamed from: b */
    public final void m134690b() {
        ViewTreeObserver viewTreeObserver;
        View view = (View) this.f150738b.getValue(this, f150736d[0]);
        if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view = (View) this.f150738b.getValue(this, f150736d[0]);
        if (view != null) {
            int visibility = view.getVisibility();
            Integer num = this.f150739c;
            if (num != null && visibility == num.intValue()) {
                return;
            }
            this.f150739c = Integer.valueOf(visibility);
            if (visibility == 0) {
                this.f150737a.mo139296a();
            } else {
                this.f150737a.mo139297b();
            }
        }
    }
}
