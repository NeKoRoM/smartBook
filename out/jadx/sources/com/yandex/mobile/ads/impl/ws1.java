package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ws1 implements h52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vs1 f160636a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final t52 f160637b;

    /* JADX INFO: renamed from: c */
    private boolean f160638c;

    public /* synthetic */ ws1(si0 si0Var, tj0 tj0Var) {
        this(si0Var, tj0Var, new vs1(si0Var), tj0Var.m141115g());
    }

    public ws1(@NotNull si0 viewHolderManager, @NotNull tj0 instreamVideoAd, @NotNull vs1 skipCountDownConfigurator, @Nullable t52 t52Var) {
        Intrinsics.m151744j(viewHolderManager, "viewHolderManager");
        Intrinsics.m151744j(instreamVideoAd, "instreamVideoAd");
        Intrinsics.m151744j(skipCountDownConfigurator, "skipCountDownConfigurator");
        this.f160636a = skipCountDownConfigurator;
        this.f160637b = t52Var;
    }

    @Override // com.yandex.mobile.ads.impl.h52
    /* JADX INFO: renamed from: a */
    public final void mo134281a(long j3, long j4) {
        t52 t52Var;
        if (this.f160638c || (t52Var = this.f160637b) == null) {
            return;
        }
        if (j4 < t52Var.m140988a()) {
            this.f160636a.m142239a(this.f160637b.m140988a(), j4);
        } else {
            this.f160636a.m142238a();
            this.f160638c = true;
        }
    }
}
