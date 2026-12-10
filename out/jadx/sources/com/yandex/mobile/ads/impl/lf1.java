package com.yandex.mobile.ads.impl;

import androidx.media3.common.Player;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class lf1 implements uf1, vc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final uf1 f155091a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private cc1 f155092b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private p70 f155093c;

    public lf1(@NotNull uf1 progressProvider) {
        Intrinsics.m151744j(progressProvider, "progressProvider");
        this.f155091a = progressProvider;
        this.f155092b = cc1.C21401a.m134871a();
    }

    @Override // com.yandex.mobile.ads.impl.uf1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final cc1 mo138392a() {
        uf1 uf1Var = this.f155093c;
        if (uf1Var == null) {
            uf1Var = this.f155091a;
        }
        cc1 cc1VarMo138392a = uf1Var.mo138392a();
        this.f155092b = cc1VarMo138392a;
        return cc1VarMo138392a;
    }

    @Override // com.yandex.mobile.ads.impl.vc1
    /* JADX INFO: renamed from: a */
    public final void mo138569a(@Nullable Player player) {
        this.f155093c = player == null ? new p70(this.f155092b) : null;
    }
}
