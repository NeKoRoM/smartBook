package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.tracker.interaction.model.FalseClick;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes4.dex */
public final class fn0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final List<InterfaceC22723x> f152469a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final FalseClick f152470b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f152471c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f152472d;

    /* JADX INFO: renamed from: e */
    private final long f152473e;

    /* JADX WARN: Multi-variable type inference failed */
    public fn0(@Nullable List<? extends InterfaceC22723x> list, @Nullable FalseClick falseClick, @Nullable String str, @Nullable String str2, long j3) {
        this.f152469a = list;
        this.f152470b = falseClick;
        this.f152471c = str;
        this.f152472d = str2;
        this.f152473e = j3;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final List<InterfaceC22723x> m136246a() {
        return this.f152469a;
    }

    /* JADX INFO: renamed from: b */
    public final long m136247b() {
        return this.f152473e;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final FalseClick m136248c() {
        return this.f152470b;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m136249d() {
        return this.f152471c;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final String m136250e() {
        return this.f152472d;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fn0)) {
            return false;
        }
        fn0 fn0Var = (fn0) obj;
        return Intrinsics.m151739e(this.f152469a, fn0Var.f152469a) && Intrinsics.m151739e(this.f152470b, fn0Var.f152470b) && Intrinsics.m151739e(this.f152471c, fn0Var.f152471c) && Intrinsics.m151739e(this.f152472d, fn0Var.f152472d) && this.f152473e == fn0Var.f152473e;
    }

    public final int hashCode() {
        List<InterfaceC22723x> list = this.f152469a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        FalseClick falseClick = this.f152470b;
        int iHashCode2 = (iHashCode + (falseClick == null ? 0 : falseClick.hashCode())) * 31;
        String str = this.f152471c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f152472d;
        return AbstractC3742q.m42684a(this.f152473e) + ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        return "Link(actions=" + this.f152469a + ", falseClick=" + this.f152470b + ", trackingUrl=" + this.f152471c + ", url=" + this.f152472d + ", clickableDelay=" + this.f152473e + ")";
    }
}
