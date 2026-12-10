package com.yandex.mobile.ads.impl;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@DebugMetadata(m151440c = "com.monetization.ads.core.initializer.SdkInitializer", m151441f = "SdkInitializer.kt", m151442l = {137}, m151443m = "requestAdvertisingInfo")
final class bp1 extends ContinuationImpl {

    /* JADX INFO: renamed from: b */
    yo1 f150571b;

    /* JADX INFO: renamed from: c */
    C22874z4 f150572c;

    /* JADX INFO: renamed from: d */
    EnumC22809y4 f150573d;

    /* JADX INFO: renamed from: e */
    /* synthetic */ Object f150574e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ yo1 f150575f;

    /* JADX INFO: renamed from: g */
    int f150576g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bp1(yo1 yo1Var, Continuation<? super bp1> continuation) {
        super(continuation);
        this.f150575f = yo1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f150574e = obj;
        this.f150576g |= Integer.MIN_VALUE;
        return yo1.m143293c(this.f150575f, this);
    }
}
