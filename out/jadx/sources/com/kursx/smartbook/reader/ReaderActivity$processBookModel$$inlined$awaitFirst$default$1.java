package com.kursx.smartbook.reader;

import com.kursx.smartbook.shared.routing.Router;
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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$awaitFirst$1"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.ReaderActivity$processBookModel$$inlined$awaitFirst$default$1", m151441f = "ReaderActivity.kt", m151442l = {66}, m151443m = "invokeSuspend")
public final class ReaderActivity$processBookModel$$inlined$awaitFirst$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f112953l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f112954m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f112955n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ReaderActivity f112956o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReaderActivity$processBookModel$$inlined$awaitFirst$default$1(Flow flow, Continuation continuation, ReaderActivity readerActivity) {
        super(2, continuation);
        this.f112955n = flow;
        this.f112956o = readerActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ReaderActivity$processBookModel$$inlined$awaitFirst$default$1 readerActivity$processBookModel$$inlined$awaitFirst$default$1 = new ReaderActivity$processBookModel$$inlined$awaitFirst$default$1(this.f112955n, continuation, this.f112956o);
        readerActivity$processBookModel$$inlined$awaitFirst$default$1.f112954m = obj;
        return readerActivity$processBookModel$$inlined$awaitFirst$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReaderActivity$processBookModel$$inlined$awaitFirst$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112953l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f112954m;
            Flow flow = this.f112955n;
            final ReaderActivity readerActivity = this.f112956o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.reader.ReaderActivity$processBookModel$$inlined$awaitFirst$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    ((Boolean) obj2).booleanValue();
                    Router.DefaultImpls.m108935d(readerActivity.m105111d1(), Router.BottomSheet.AdsOffer.f118289a, null, 2, null);
                    CoroutineScopeKt.m158412f(coroutineScope, null, 1, null);
                    return Unit.f175455a;
                }
            };
            this.f112953l = 1;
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
