package com.kursx.smartbook.home.p216vm;

import com.kursx.smartbook.home.p216vm.processor.RafflesProcessor;
import com.kursx.smartbook.home.raffle.RaffleDto;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$handleEvent$8", m151441f = "HomeViewModel.kt", m151442l = {784}, m151443m = "invokeSuspend")
final class HomeViewModel$handleEvent$8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110219l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ HomeViewModel f110220m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ HomeViewModelEvent f110221n;

    /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$handleEvent$8$1 */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    /* synthetic */ class C148191 extends FunctionReferenceImpl implements Function1<Function0<? extends HomeViewModelEffect>, Unit> {
        C148191(Object obj) {
            super(1, obj, HomeViewModel.class, "sendEffect", "sendEffect(Lkotlin/jvm/functions/Function0;)V", 0);
        }

        /* JADX INFO: renamed from: M */
        public final void m103492M(Function0 p2) {
            Intrinsics.m151744j(p2, "p0");
            ((HomeViewModel) this.receiver).m108183k(p2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m103492M((Function0) obj);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$handleEvent$8$2 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    /* synthetic */ class C148202 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        C148202(Object obj) {
            super(1, obj, HomeViewModel.class, "processException", "processException(Ljava/lang/Throwable;)V", 0);
        }

        /* JADX INFO: renamed from: M */
        public final void m103493M(Throwable p2) {
            Intrinsics.m151744j(p2, "p0");
            ((HomeViewModel) this.receiver).m103395O0(p2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m103493M((Throwable) obj);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeViewModel$handleEvent$8(HomeViewModel homeViewModel, HomeViewModelEvent homeViewModelEvent, Continuation continuation) {
        super(2, continuation);
        this.f110220m = homeViewModel;
        this.f110221n = homeViewModelEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeViewModel$handleEvent$8(this.f110220m, this.f110221n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeViewModel$handleEvent$8) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110219l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            RafflesProcessor rafflesProcessor = this.f110220m.rafflesProcessor;
            RaffleDto raffle = ((HomeViewModelEvent.OnClickParticipateRaffle) this.f110221n).getRaffle();
            C148191 c148191 = new C148191(this.f110220m);
            C148202 c148202 = new C148202(this.f110220m);
            this.f110219l = 1;
            if (rafflesProcessor.m103544h(raffle, c148191, c148202, this) == objF) {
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
