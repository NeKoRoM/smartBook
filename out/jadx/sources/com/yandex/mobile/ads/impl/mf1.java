package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.Player;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class mf1 implements vf1, wc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vf1 f155508a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private bc1 f155509b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private q70 f155510c;

    public mf1(@NotNull vf1 progressProvider) {
        Intrinsics.m151744j(progressProvider, "progressProvider");
        this.f155508a = progressProvider;
        this.f155509b = bc1.C21324a.m134318a();
    }

    @Override // com.yandex.mobile.ads.impl.vf1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final bc1 mo138808a() {
        vf1 vf1Var = this.f155510c;
        if (vf1Var == null) {
            vf1Var = this.f155508a;
        }
        bc1 bc1VarMo138808a = vf1Var.mo138808a();
        this.f155509b = bc1VarMo138808a;
        return bc1VarMo138808a;
    }

    @Override // com.yandex.mobile.ads.impl.wc1
    /* JADX INFO: renamed from: a */
    public final void mo138872a(@Nullable Player player) {
        this.f155510c = player == null ? new q70(this.f155509b) : null;
    }
}
