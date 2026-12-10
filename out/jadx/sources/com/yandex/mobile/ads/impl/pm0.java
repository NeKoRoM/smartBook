package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class pm0<V extends ViewGroup> {

    /* JADX INFO: renamed from: a */
    private final int f156793a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Class<V> f156794b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21823iy<V> f156795c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final InterfaceC21891jy f156796d;

    public pm0(@LayoutRes int i3, @NotNull C22258po designComponentBinder, @NotNull InterfaceC21891jy designConstraint) {
        Intrinsics.m151744j(ExtendedNativeAdView.class, "layoutViewClass");
        Intrinsics.m151744j(designComponentBinder, "designComponentBinder");
        Intrinsics.m151744j(designConstraint, "designConstraint");
        this.f156793a = i3;
        this.f156794b = ExtendedNativeAdView.class;
        this.f156795c = designComponentBinder;
        this.f156796d = designConstraint;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC21823iy<V> m139838a() {
        return this.f156795c;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final InterfaceC21891jy m139839b() {
        return this.f156796d;
    }

    /* JADX INFO: renamed from: c */
    public final int m139840c() {
        return this.f156793a;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final Class<V> m139841d() {
        return this.f156794b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pm0)) {
            return false;
        }
        pm0 pm0Var = (pm0) obj;
        return this.f156793a == pm0Var.f156793a && Intrinsics.m151739e(this.f156794b, pm0Var.f156794b) && Intrinsics.m151739e(this.f156795c, pm0Var.f156795c) && Intrinsics.m151739e(this.f156796d, pm0Var.f156796d);
    }

    public final int hashCode() {
        return this.f156796d.hashCode() + ((this.f156795c.hashCode() + ((this.f156794b.hashCode() + (this.f156793a * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "LayoutDesign(layoutId=" + this.f156793a + ", layoutViewClass=" + this.f156794b + ", designComponentBinder=" + this.f156795c + ", designConstraint=" + this.f156796d + ")";
    }
}
