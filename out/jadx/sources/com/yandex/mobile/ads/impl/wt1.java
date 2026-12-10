package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class wt1 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f160643a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f160644b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f160645c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f160646d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final C22693wg f160647e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final ot1 f160648f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final List<ot1> f160649g;

    public wt1() {
        this(0);
    }

    public /* synthetic */ wt1(int i3) {
        this(null, null, null, null, null, null, null);
    }

    public wt1(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable C22693wg c22693wg, @Nullable ot1 ot1Var, @Nullable List<ot1> list) {
        this.f160643a = str;
        this.f160644b = str2;
        this.f160645c = str3;
        this.f160646d = str4;
        this.f160647e = c22693wg;
        this.f160648f = ot1Var;
        this.f160649g = list;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22693wg m142559a() {
        return this.f160647e;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final ot1 m142560b() {
        return this.f160648f;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final List<ot1> m142561c() {
        return this.f160649g;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wt1)) {
            return false;
        }
        wt1 wt1Var = (wt1) obj;
        return Intrinsics.m151739e(this.f160643a, wt1Var.f160643a) && Intrinsics.m151739e(this.f160644b, wt1Var.f160644b) && Intrinsics.m151739e(this.f160645c, wt1Var.f160645c) && Intrinsics.m151739e(this.f160646d, wt1Var.f160646d) && Intrinsics.m151739e(this.f160647e, wt1Var.f160647e) && Intrinsics.m151739e(this.f160648f, wt1Var.f160648f) && Intrinsics.m151739e(this.f160649g, wt1Var.f160649g);
    }

    public final int hashCode() {
        String str = this.f160643a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f160644b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f160645c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f160646d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C22693wg c22693wg = this.f160647e;
        int iHashCode5 = (iHashCode4 + (c22693wg == null ? 0 : c22693wg.hashCode())) * 31;
        ot1 ot1Var = this.f160648f;
        int iHashCode6 = (iHashCode5 + (ot1Var == null ? 0 : ot1Var.hashCode())) * 31;
        List<ot1> list = this.f160649g;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "SmartCenterSettings(colorWizButton=" + this.f160643a + ", colorWizButtonText=" + this.f160644b + ", colorWizBack=" + this.f160645c + ", colorWizBackRight=" + this.f160646d + ", backgroundColors=" + this.f160647e + ", smartCenter=" + this.f160648f + ", smartCenters=" + this.f160649g + ")";
    }
}
