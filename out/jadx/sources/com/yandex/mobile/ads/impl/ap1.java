package com.yandex.mobile.ads.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@DebugMetadata(m151440c = "com.monetization.ads.core.initializer.SdkInitializer", m151441f = "SdkInitializer.kt", m151442l = {148}, m151443m = "loadSdkConfiguration")
final class ap1 extends ContinuationImpl {

    /* JADX INFO: renamed from: b */
    C22874z4 f150034b;

    /* JADX INFO: renamed from: c */
    EnumC22809y4 f150035c;

    /* JADX INFO: renamed from: d */
    /* synthetic */ Object f150036d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ yo1 f150037e;

    /* JADX INFO: renamed from: f */
    int f150038f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ap1(yo1 yo1Var, Continuation<? super ap1> continuation) {
        super(continuation);
        this.f150037e = yo1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f150036d = obj;
        this.f150038f |= Integer.MIN_VALUE;
        return yo1.m143291b(this.f150037e, this);
    }
}
