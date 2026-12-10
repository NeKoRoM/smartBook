package com.kursx.smartbook.reader;

import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.ReaderActivity$observeState$$inlined$launchAndCollect$default$1", m151441f = "ReaderActivity.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class ReaderActivity$observeState$$inlined$launchAndCollect$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f112910l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f112911m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f112912n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ReaderActivity f112913o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReaderActivity$observeState$$inlined$launchAndCollect$default$1(Flow flow, Continuation continuation, ReaderActivity readerActivity) {
        super(2, continuation);
        this.f112912n = flow;
        this.f112913o = readerActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ReaderActivity$observeState$$inlined$launchAndCollect$default$1 readerActivity$observeState$$inlined$launchAndCollect$default$1 = new ReaderActivity$observeState$$inlined$launchAndCollect$default$1(this.f112912n, continuation, this.f112913o);
        readerActivity$observeState$$inlined$launchAndCollect$default$1.f112911m = obj;
        return readerActivity$observeState$$inlined$launchAndCollect$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReaderActivity$observeState$$inlined$launchAndCollect$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112910l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f112911m;
            Flow flow = this.f112912n;
            final ReaderActivity readerActivity = this.f112913o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.reader.ReaderActivity$observeState$$inlined$launchAndCollect$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    readerActivity.m105096z1((ReaderUIState) obj2);
                    readerActivity.m105078n1();
                    return Unit.f175455a;
                }
            };
            this.f112910l = 1;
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
