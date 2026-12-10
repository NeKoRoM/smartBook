package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class ms0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final fq0 f155688a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final u32 f155689b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final List<mf0> f155690c;

    public ms0(@Nullable fq0 fq0Var, @Nullable u32 u32Var, @Nullable List<mf0> list) {
        this.f155688a = fq0Var;
        this.f155689b = u32Var;
        this.f155690c = list;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final List<mf0> m138961a() {
        return this.f155690c;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final fq0 m138962b() {
        return this.f155688a;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final u32 m138963c() {
        return this.f155689b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ms0)) {
            return false;
        }
        ms0 ms0Var = (ms0) obj;
        return Intrinsics.m151739e(this.f155688a, ms0Var.f155688a) && Intrinsics.m151739e(this.f155689b, ms0Var.f155689b) && Intrinsics.m151739e(this.f155690c, ms0Var.f155690c);
    }

    public final int hashCode() {
        fq0 fq0Var = this.f155688a;
        int iHashCode = (fq0Var == null ? 0 : fq0Var.hashCode()) * 31;
        u32 u32Var = this.f155689b;
        int iHashCode2 = (iHashCode + (u32Var == null ? 0 : u32Var.hashCode())) * 31;
        List<mf0> list = this.f155690c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "MediaValue(media=" + this.f155688a + ", video=" + this.f155689b + ", imageValues=" + this.f155690c + ")";
    }
}
