package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class z71 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final jz1 f161842a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final c22 f161843b;

    public z71(@NotNull jz1 notice, @NotNull c22 validationResult) {
        Intrinsics.m151744j(notice, "notice");
        Intrinsics.m151744j(validationResult, "validationResult");
        this.f161842a = notice;
        this.f161843b = validationResult;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final jz1 m143520a() {
        return this.f161842a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final c22 m143521b() {
        return this.f161843b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z71)) {
            return false;
        }
        z71 z71Var = (z71) obj;
        return Intrinsics.m151739e(this.f161842a, z71Var.f161842a) && Intrinsics.m151739e(this.f161843b, z71Var.f161843b);
    }

    public final int hashCode() {
        return this.f161843b.hashCode() + (this.f161842a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "NoticeValidationHolder(notice=" + this.f161842a + ", validationResult=" + this.f161843b + ")";
    }
}
