package com.kursx.smartbook.statistics.usecase;

import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.statistics.usecase.SendTimeStatisticsToGooglePlayUseCase$invoke$seconds$1", m151441f = "SendTimeStatisticsToGooglePlay.kt", m151442l = {22}, m151443m = "invokeSuspend")
final class SendTimeStatisticsToGooglePlayUseCase$invoke$seconds$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {

    /* JADX INFO: renamed from: l */
    int f118778l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SendTimeStatisticsToGooglePlayUseCase f118779m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SendTimeStatisticsToGooglePlayUseCase$invoke$seconds$1(SendTimeStatisticsToGooglePlayUseCase sendTimeStatisticsToGooglePlayUseCase, Continuation continuation) {
        super(2, continuation);
        this.f118779m = sendTimeStatisticsToGooglePlayUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SendTimeStatisticsToGooglePlayUseCase$invoke$seconds$1(this.f118779m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SendTimeStatisticsToGooglePlayUseCase$invoke$seconds$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118778l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ReadingTimeRepository readingTimeRepository = this.f118779m.readingTimeRepository;
            this.f118778l = 1;
            obj = readingTimeRepository.mo101603i(this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
