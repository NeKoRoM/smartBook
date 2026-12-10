package com.kursx.smartbook.dictionary.exportchoice;

import com.kursx.smartbook.dictionary.exportchoice.adapters.ExportChoiceAdapter;
import java.util.List;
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

/* JADX INFO: renamed from: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initRecyclerView$$inlined$launchAndCollect$default$1 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$1"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initRecyclerView$$inlined$launchAndCollect$default$1", m151441f = "ExportChoiceDialog.kt", m151442l = {45}, m151443m = "invokeSuspend")
public final class C14625xcd821f64 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f108887l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f108888m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f108889n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ExportChoiceAdapter f108890o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14625xcd821f64(Flow flow, Continuation continuation, ExportChoiceAdapter exportChoiceAdapter) {
        super(2, continuation);
        this.f108889n = flow;
        this.f108890o = exportChoiceAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C14625xcd821f64 c14625xcd821f64 = new C14625xcd821f64(this.f108889n, continuation, this.f108890o);
        c14625xcd821f64.f108888m = obj;
        return c14625xcd821f64;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C14625xcd821f64) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f108887l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f108888m;
            Flow flow = this.f108889n;
            final ExportChoiceAdapter exportChoiceAdapter = this.f108890o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initRecyclerView$$inlined$launchAndCollect$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    exportChoiceAdapter.m102384j((List) obj2);
                    return Unit.f175455a;
                }
            };
            this.f108887l = 1;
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
