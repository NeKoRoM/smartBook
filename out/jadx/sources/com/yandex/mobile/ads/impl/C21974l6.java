package com.yandex.mobile.ads.impl;

import androidx.media3.common.Player;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l6 */
/* JADX INFO: loaded from: classes10.dex */
public final class C21974l6 implements uf1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22113n8 f154897a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final tc1 f154898b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final h30 f154899c;

    @JvmOverloads
    public C21974l6(@NotNull C22113n8 adStateHolder, @NotNull rc1 playerStateController, @NotNull tc1 playerStateHolder, @NotNull h30 playerProvider) {
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        Intrinsics.m151744j(playerProvider, "playerProvider");
        this.f154897a = adStateHolder;
        this.f154898b = playerStateHolder;
        this.f154899c = playerProvider;
    }

    @Override // com.yandex.mobile.ads.impl.uf1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final cc1 mo138392a() {
        tj0 tj0VarM133924d;
        Player playerM136892a;
        ad1 ad1VarM139077c = this.f154897a.m139077c();
        if (ad1VarM139077c == null || (tj0VarM133924d = ad1VarM139077c.m133924d()) == null) {
            return cc1.f150931c;
        }
        boolean zM141049c = this.f154898b.m141049c();
        li0 li0VarM139072a = this.f154897a.m139072a(tj0VarM133924d);
        cc1 cc1Var = cc1.f150931c;
        return (li0.f155133b == li0VarM139072a || !zM141049c || (playerM136892a = this.f154899c.m136892a()) == null) ? cc1Var : new cc1(playerM136892a.getCurrentPosition(), playerM136892a.getDuration());
    }
}
