package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.Player;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m6 */
/* JADX INFO: loaded from: classes10.dex */
public final class C22044m6 implements vf1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22169o8 f155390a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final uc1 f155391b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final i30 f155392c;

    @JvmOverloads
    public C22044m6(@NotNull C22169o8 adStateHolder, @NotNull sc1 playerStateController, @NotNull uc1 playerStateHolder, @NotNull i30 playerProvider) {
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        Intrinsics.m151744j(playerProvider, "playerProvider");
        this.f155390a = adStateHolder;
        this.f155391b = playerStateHolder;
        this.f155392c = playerProvider;
    }

    @Override // com.yandex.mobile.ads.impl.vf1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final bc1 mo138808a() {
        tj0 tj0VarM134353d;
        Player playerM137209a;
        bd1 bd1VarM139383c = this.f155390a.m139383c();
        if (bd1VarM139383c == null || (tj0VarM134353d = bd1VarM139383c.m134353d()) == null) {
            return bc1.f150312c;
        }
        boolean zM141391c = this.f155391b.m141391c();
        mi0 mi0VarM139378a = this.f155390a.m139378a(tj0VarM134353d);
        bc1 bc1Var = bc1.f150312c;
        return (mi0.f155540b == mi0VarM139378a || !zM141391c || (playerM137209a = this.f155392c.m137209a()) == null) ? bc1Var : new bc1(playerM137209a.getCurrentPosition(), playerM137209a.getDuration());
    }
}
