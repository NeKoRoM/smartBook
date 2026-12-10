package com.russhwolf.settings.coroutines;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "it"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.BlockingObservableSettings$Listener$job$1", m151441f = "BlockingConverters.kt", m151442l = {}, m151443m = "invokeSuspend")
final class BlockingObservableSettings$Listener$job$1<T> extends SuspendLambda implements Function2<T, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f130638l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f130639m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function1 f130640n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BlockingObservableSettings$Listener$job$1(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f130640n = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BlockingObservableSettings$Listener$job$1 blockingObservableSettings$Listener$job$1 = new BlockingObservableSettings$Listener$job$1(this.f130640n, continuation);
        blockingObservableSettings$Listener$job$1.f130639m = obj;
        return blockingObservableSettings$Listener$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Object obj, Continuation continuation) {
        return ((BlockingObservableSettings$Listener$job$1) create(obj, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f130638l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        this.f130640n.invoke(this.f130639m);
        return Unit.f175455a;
    }
}
