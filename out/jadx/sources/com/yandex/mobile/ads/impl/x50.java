package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DebugMetadata(m151440c = "com.monetization.ads.feed.domain.FeedItemListUseCase$feedStateStateFlow$1", m151441f = "FeedItemListUseCase.kt", m151442l = {}, m151443m = "invokeSuspend")
final class x50 extends SuspendLambda implements Function3<j60, List<? extends s50>, Continuation<? super q60>, Object> {

    /* JADX INFO: renamed from: b */
    /* synthetic */ j60 f160775b;

    /* JADX INFO: renamed from: c */
    /* synthetic */ List f160776c;

    x50(Continuation<? super x50> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        x50 x50Var = new x50((Continuation) obj3);
        x50Var.f160775b = (j60) obj;
        x50Var.f160776c = (List) obj2;
        return x50Var.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.m151432f();
        ResultKt.m150695b(obj);
        return new q60(this.f160775b, this.f160776c);
    }
}
