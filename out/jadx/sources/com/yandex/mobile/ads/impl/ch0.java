package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ch0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f151023a;

    /* JADX INFO: renamed from: b */
    private final int f151024b;

    /* JADX INFO: renamed from: c */
    private final int f151025c;

    public ch0(int i3, int i4, @NotNull String name) {
        Intrinsics.m151744j(name, "name");
        this.f151023a = name;
        this.f151024b = i3;
        this.f151025c = i4;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ch0)) {
            return false;
        }
        ch0 ch0Var = (ch0) obj;
        return Intrinsics.m151739e(this.f151023a, ch0Var.f151023a) && this.f151024b == ch0Var.f151024b && this.f151025c == ch0Var.f151025c;
    }

    public final int hashCode() {
        return this.f151025c + jr1.m137827a(this.f151024b, this.f151023a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "InstalledPackage(name=" + this.f151023a + ", minVersion=" + this.f151024b + ", maxVersion=" + this.f151025c + ")";
    }
}
