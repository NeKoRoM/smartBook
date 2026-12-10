package com.kursx.smartbook.home.p216vm;

import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$awaitFirst$1"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$openLastBookmark$$inlined$awaitFirst$default$1", m151441f = "HomeViewModel.kt", m151442l = {66}, m151443m = "invokeSuspend")
public final class HomeViewModel$openLastBookmark$$inlined$awaitFirst$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110240l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f110241m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f110242n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HomeViewModel f110243o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$openLastBookmark$$inlined$awaitFirst$default$1(Flow flow, Continuation continuation, HomeViewModel homeViewModel) {
        super(2, continuation);
        this.f110242n = flow;
        this.f110243o = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        HomeViewModel$openLastBookmark$$inlined$awaitFirst$default$1 homeViewModel$openLastBookmark$$inlined$awaitFirst$default$1 = new HomeViewModel$openLastBookmark$$inlined$awaitFirst$default$1(this.f110242n, continuation, this.f110243o);
        homeViewModel$openLastBookmark$$inlined$awaitFirst$default$1.f110241m = obj;
        return homeViewModel$openLastBookmark$$inlined$awaitFirst$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeViewModel$openLastBookmark$$inlined$awaitFirst$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110240l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f110241m;
            Flow flow = this.f110242n;
            final HomeViewModel homeViewModel = this.f110243o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.home.vm.HomeViewModel$openLastBookmark$$inlined$awaitFirst$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    homeViewModel.m103383I0(((HomeAdapterItem.BookmarkItem) obj2).getBookmark());
                    CoroutineScopeKt.m158412f(coroutineScope, null, 1, null);
                    return Unit.f175455a;
                }
            };
            this.f110240l = 1;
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
