package com.kursx.smartbook.reader.provider.reader_model.p218vm;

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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.provider.reader_model.vm.ReaderViewModel$refreshData$$inlined$launchAndCollect$default$1", m151441f = "ReaderViewModel.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class ReaderViewModel$refreshData$$inlined$launchAndCollect$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113920l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f113921m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f113922n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ReaderViewModel f113923o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReaderViewModel$refreshData$$inlined$launchAndCollect$default$1(Flow flow, Continuation continuation, ReaderViewModel readerViewModel) {
        super(2, continuation);
        this.f113922n = flow;
        this.f113923o = readerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ReaderViewModel$refreshData$$inlined$launchAndCollect$default$1 readerViewModel$refreshData$$inlined$launchAndCollect$default$1 = new ReaderViewModel$refreshData$$inlined$launchAndCollect$default$1(this.f113922n, continuation, this.f113923o);
        readerViewModel$refreshData$$inlined$launchAndCollect$default$1.f113921m = obj;
        return readerViewModel$refreshData$$inlined$launchAndCollect$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReaderViewModel$refreshData$$inlined$launchAndCollect$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f113920l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f113921m;
            Flow flow = this.f113922n;
            final ReaderViewModel readerViewModel = this.f113923o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.ReaderViewModel$refreshData$$inlined$launchAndCollect$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    final ReaderViewModel.ReaderVMEffect readerVMEffect = (ReaderViewModel.ReaderVMEffect) obj2;
                    readerViewModel.m108183k(new Function0<ReaderViewModel.ReaderVMEffect>() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.ReaderViewModel$refreshData$1$1
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ReaderViewModel.ReaderVMEffect invoke() {
                            return readerVMEffect;
                        }
                    });
                    return Unit.f175455a;
                }
            };
            this.f113920l = 1;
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
