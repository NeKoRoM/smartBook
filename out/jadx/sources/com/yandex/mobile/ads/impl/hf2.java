package com.yandex.mobile.ads.impl;

import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
final /* synthetic */ class hf2 implements h32, FunctionAdapter {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ if2 f153192a;

    hf2(if2 if2Var) {
        this.f153192a = if2Var;
    }

    @Override // com.yandex.mobile.ads.impl.h32
    /* JADX INFO: renamed from: a */
    public final void mo136896a(@NotNull g32 p2) {
        Intrinsics.m151744j(p2, "p0");
        if2.m137441a(this.f153192a, p2);
    }

    public final boolean equals(@Nullable Object obj) {
        if ((obj instanceof h32) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.m151739e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    @NotNull
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.f153192a, if2.class, "trackVerificationNotExecuted", "trackVerificationNotExecuted(Lcom/yandex/mobile/ads/video/playback/tracker/verification/omsdk/error/VerificationNotExecutedException;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
