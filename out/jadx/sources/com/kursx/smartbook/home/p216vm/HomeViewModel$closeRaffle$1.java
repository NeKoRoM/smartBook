package com.kursx.smartbook.home.p216vm;

import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.home.p216vm.processor.RafflesProcessor;
import com.kursx.smartbook.home.raffle.RaffleDto;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$closeRaffle$1", m151441f = "HomeViewModel.kt", m151442l = {739}, m151443m = "invokeSuspend")
final class HomeViewModel$closeRaffle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110214l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ HomeAdapterItem.Raffle f110215m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ HomeViewModel f110216n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeViewModel$closeRaffle$1(HomeAdapterItem.Raffle raffle, HomeViewModel homeViewModel, Continuation continuation) {
        super(2, continuation);
        this.f110215m = raffle;
        this.f110216n = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeViewModel$closeRaffle$1(this.f110215m, this.f110216n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeViewModel$closeRaffle$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110214l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            this.f110215m.m103178d(true);
            RafflesProcessor rafflesProcessor = this.f110216n.rafflesProcessor;
            RaffleDto dto = this.f110215m.getDto();
            this.f110214l = 1;
            if (rafflesProcessor.m103539c(dto, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
