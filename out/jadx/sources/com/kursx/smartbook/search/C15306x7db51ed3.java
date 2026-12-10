package com.kursx.smartbook.search;

import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderVMEvent;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderViewModel;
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

/* JADX INFO: renamed from: com.kursx.smartbook.search.SearchFragment$onViewCreated$lambda$8$$inlined$launchAndCollect$1 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.search.SearchFragment$onViewCreated$lambda$8$$inlined$launchAndCollect$1", m151441f = "SearchFragment.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class C15306x7db51ed3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f114339l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f114340m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f114341n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ReaderViewModel f114342o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ int f114343p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ SearchFragment f114344q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15306x7db51ed3(Flow flow, Continuation continuation, ReaderViewModel readerViewModel, int i3, SearchFragment searchFragment) {
        super(2, continuation);
        this.f114341n = flow;
        this.f114342o = readerViewModel;
        this.f114343p = i3;
        this.f114344q = searchFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C15306x7db51ed3 c15306x7db51ed3 = new C15306x7db51ed3(this.f114341n, continuation, this.f114342o, this.f114343p, this.f114344q);
        c15306x7db51ed3.f114340m = obj;
        return c15306x7db51ed3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C15306x7db51ed3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f114339l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f114340m;
            Flow flow = this.f114341n;
            final ReaderViewModel readerViewModel = this.f114342o;
            final int i4 = this.f114343p;
            final SearchFragment searchFragment = this.f114344q;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.search.SearchFragment$onViewCreated$lambda$8$$inlined$launchAndCollect$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    readerViewModel.m108184l(new ReaderVMEvent.ScrollToPosition(i4));
                    searchFragment.dismiss();
                    return Unit.f175455a;
                }
            };
            this.f114339l = 1;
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
