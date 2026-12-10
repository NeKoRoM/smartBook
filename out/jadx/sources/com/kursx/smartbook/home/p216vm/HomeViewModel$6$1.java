package com.kursx.smartbook.home.p216vm;

import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import java.util.ArrayList;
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
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$6$1", m151441f = "HomeViewModel.kt", m151442l = {364}, m151443m = "invokeSuspend")
final class HomeViewModel$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110203l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Flow f110204m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ HomeViewModel f110205n;

    /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$6$1$1 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n"}, m150671d2 = {"<anonymous>", "", "data", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "Lkotlin/collections/ArrayList;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$6$1$1", m151441f = "HomeViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C148171 extends SuspendLambda implements Function2<ArrayList<HomeAdapterItem>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f110206l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f110207m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ HomeViewModel f110208n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C148171(HomeViewModel homeViewModel, Continuation continuation) {
            super(2, continuation);
            this.f110208n = homeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C148171 c148171 = new C148171(this.f110208n, continuation);
            c148171.f110207m = obj;
            return c148171;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ArrayList arrayList, Continuation continuation) {
            return ((C148171) create(arrayList, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f110206l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            this.f110208n.adapter.m103139l0((ArrayList) this.f110207m);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeViewModel$6$1(Flow flow, HomeViewModel homeViewModel, Continuation continuation) {
        super(2, continuation);
        this.f110204m = flow;
        this.f110205n = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeViewModel$6$1(this.f110204m, this.f110205n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeViewModel$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110203l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Flow flow = this.f110204m;
            C148171 c148171 = new C148171(this.f110205n, null);
            this.f110203l = 1;
            if (FlowKt.m159110k(flow, c148171, this) == objF) {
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
