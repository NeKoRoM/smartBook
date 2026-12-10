package com.kursx.smartbook.p211db;

import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.Hacker$checkHacker$3", m151441f = "Hacker.kt", m151442l = {44}, m151443m = "invokeSuspend")
final class Hacker$checkHacker$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107676l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Hacker f107677m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function0 f107678n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Hacker$checkHacker$3(Hacker hacker, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f107677m = hacker;
        this.f107678n = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Hacker$checkHacker$3(this.f107677m, this.f107678n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((Hacker$checkHacker$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107676l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BookStatisticsRepository bookStatisticsRepository = this.f107677m.bookStatisticsRepository;
            this.f107676l = 1;
            if (bookStatisticsRepository.m101551d(this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        this.f107678n.invoke();
        return Unit.f175455a;
    }
}
