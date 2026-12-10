package com.kursx.smartbook.known.words.store;

import com.kursx.smartbook.entities.Direction;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.known.words.store.KnownWordsExecutor$remove$1", m151441f = "KnownWordsExecutor.kt", m151442l = {}, m151443m = "invokeSuspend")
final class KnownWordsExecutor$remove$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110819l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ KnownWordsExecutor f110820m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f110821n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Direction f110822o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsExecutor$remove$1(KnownWordsExecutor knownWordsExecutor, String str, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f110820m = knownWordsExecutor;
        this.f110821n = str;
        this.f110822o = direction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KnownWordsExecutor$remove$1(this.f110820m, this.f110821n, this.f110822o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KnownWordsExecutor$remove$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f110819l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        this.f110820m.repository.mo101300l(this.f110821n, this.f110822o);
        this.f110820m.m55283d(new KnownWordsStore.Message.Remove(this.f110821n));
        return Unit.f175455a;
    }
}
