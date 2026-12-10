package com.kursx.smartbook.dictionary.exportchoice;

import com.kursx.smartbook.shared.R;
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

/* JADX INFO: renamed from: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initRecyclerView$$inlined$launchAndCollect$default$2 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$1"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initRecyclerView$$inlined$launchAndCollect$default$2", m151441f = "ExportChoiceDialog.kt", m151442l = {45}, m151443m = "invokeSuspend")
public final class C14626xcd821f65 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f108893l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f108894m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f108895n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ExportChoiceDialog f108896o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14626xcd821f65(Flow flow, Continuation continuation, ExportChoiceDialog exportChoiceDialog) {
        super(2, continuation);
        this.f108895n = flow;
        this.f108896o = exportChoiceDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C14626xcd821f65 c14626xcd821f65 = new C14626xcd821f65(this.f108895n, continuation, this.f108896o);
        c14626xcd821f65.f108894m = obj;
        return c14626xcd821f65;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C14626xcd821f65) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f108893l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f108894m;
            Flow flow = this.f108895n;
            final ExportChoiceDialog exportChoiceDialog = this.f108896o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initRecyclerView$$inlined$launchAndCollect$default$2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    if (((Boolean) obj2).booleanValue()) {
                        exportChoiceDialog.m102330i0().f108809g.setText(R.string.f117613R0);
                    } else {
                        exportChoiceDialog.m102330i0().f108809g.setText(R.string.f117622S0);
                    }
                    return Unit.f175455a;
                }
            };
            this.f108893l = 1;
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
