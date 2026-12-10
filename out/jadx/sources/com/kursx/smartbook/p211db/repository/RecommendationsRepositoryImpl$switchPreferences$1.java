package com.kursx.smartbook.p211db.repository;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl$switchPreferences$1", m151441f = "RecommendationsRepository.kt", m151442l = {95}, m151443m = "invokeSuspend")
final class RecommendationsRepositoryImpl$switchPreferences$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f108140l;

    /* JADX INFO: renamed from: m */
    int f108141m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RecommendationsRepositoryImpl f108142n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommendationsRepositoryImpl$switchPreferences$1(RecommendationsRepositoryImpl recommendationsRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.f108142n = recommendationsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RecommendationsRepositoryImpl$switchPreferences$1(this.f108142n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((RecommendationsRepositoryImpl$switchPreferences$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f108141m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            it = this.f108142n.dataChangedFlow.values().iterator();
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.f108140l;
            ResultKt.m150695b(obj);
        }
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.m151743i(next, "next(...)");
            this.f108140l = it;
            this.f108141m = 1;
            if (((MutableSharedFlow) next).emit("", this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
