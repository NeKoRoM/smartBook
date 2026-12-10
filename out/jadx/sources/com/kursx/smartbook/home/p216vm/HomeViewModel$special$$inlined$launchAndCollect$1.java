package com.kursx.smartbook.home.p216vm;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$launchAndCollect$1", m151441f = "HomeViewModel.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class HomeViewModel$special$$inlined$launchAndCollect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110258l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f110259m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f110260n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HomeViewModel f110261o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$special$$inlined$launchAndCollect$1(Flow flow, Continuation continuation, HomeViewModel homeViewModel) {
        super(2, continuation);
        this.f110260n = flow;
        this.f110261o = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        HomeViewModel$special$$inlined$launchAndCollect$1 homeViewModel$special$$inlined$launchAndCollect$1 = new HomeViewModel$special$$inlined$launchAndCollect$1(this.f110260n, continuation, this.f110261o);
        homeViewModel$special$$inlined$launchAndCollect$1.f110259m = obj;
        return homeViewModel$special$$inlined$launchAndCollect$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeViewModel$special$$inlined$launchAndCollect$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110258l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f110259m;
            Flow flow = this.f110260n;
            final HomeViewModel homeViewModel = this.f110261o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$launchAndCollect$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Intent intent = (Intent) obj2;
                    homeViewModel.rafflesProcessor.m103540d(intent != null ? intent.getDataString() : null);
                    return Unit.f175455a;
                }
            };
            this.f110258l = 1;
            if (flow.collect(flowCollector, this) == objF) {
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
