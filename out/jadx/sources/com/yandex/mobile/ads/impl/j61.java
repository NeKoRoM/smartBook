package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.TextureView;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@SuppressLint({"ViewConstructor"})
public final class j61 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final c72 f154076a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final TextureView f154077b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final d51 f154078c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private r51 f154079d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private bq0 f154080e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j61(@NotNull Context context, @NotNull c72 placeholderView, @NotNull TextureView textureView, @NotNull d51 actionViewsContainer) {
        super(context);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(placeholderView, "placeholderView");
        Intrinsics.m151744j(textureView, "textureView");
        Intrinsics.m151744j(actionViewsContainer, "actionViewsContainer");
        this.f154076a = placeholderView;
        this.f154077b = textureView;
        this.f154078c = actionViewsContainer;
        this.f154080e = new xr1();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final d51 m137686a() {
        return this.f154078c;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final c72 m137687b() {
        return this.f154076a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final TextureView m137688c() {
        return this.f154077b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        r51 r51Var = this.f154079d;
        if (r51Var != null) {
            r51Var.mo138807b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r51 r51Var = this.f154079d;
        if (r51Var != null) {
            r51Var.mo138806a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i4) {
        bq0.C21359a c21359aMo134078a = this.f154080e.mo134078a(i3, i4);
        super.onMeasure(c21359aMo134078a.f150584a, c21359aMo134078a.f150585b);
    }

    public final void setAspectRatio(float f3) {
        this.f154080e = new eg1(f3);
    }

    public final void setOnAttachStateChangeListener(@Nullable r51 r51Var) {
        this.f154079d = r51Var;
    }
}
