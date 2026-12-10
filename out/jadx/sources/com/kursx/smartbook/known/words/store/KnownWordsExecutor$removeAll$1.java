package com.kursx.smartbook.known.words.store;

import com.kursx.smartbook.database.repository.KnownWordsRepository;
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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.known.words.store.KnownWordsExecutor$removeAll$1", m151441f = "KnownWordsExecutor.kt", m151442l = {33}, m151443m = "invokeSuspend")
final class KnownWordsExecutor$removeAll$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110823l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ KnownWordsExecutor f110824m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Direction f110825n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsExecutor$removeAll$1(KnownWordsExecutor knownWordsExecutor, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f110824m = knownWordsExecutor;
        this.f110825n = direction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KnownWordsExecutor$removeAll$1(this.f110824m, this.f110825n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KnownWordsExecutor$removeAll$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110823l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            KnownWordsRepository knownWordsRepository = this.f110824m.repository;
            Direction direction = this.f110825n;
            this.f110823l = 1;
            if (knownWordsRepository.mo101291c(direction, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        this.f110824m.m55283d(KnownWordsStore.Message.RemoveAll.f110843a);
        return Unit.f175455a;
    }
}
