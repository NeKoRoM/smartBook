package com.kursx.smartbook.settings.reader;

import com.kursx.smartbook.reader.holder.ReaderHolder;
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
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.reader.InterfaceSettingsActivity$initParagraph$1", m151441f = "InterfaceSettingsActivity.kt", m151442l = {141}, m151443m = "invokeSuspend")
final class InterfaceSettingsActivity$initParagraph$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f116423l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ MutableSharedFlow f116424m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ InterfaceSettingsActivity f116425n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InterfaceSettingsActivity$initParagraph$1(MutableSharedFlow mutableSharedFlow, InterfaceSettingsActivity interfaceSettingsActivity, Continuation continuation) {
        super(2, continuation);
        this.f116424m = mutableSharedFlow;
        this.f116425n = interfaceSettingsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new InterfaceSettingsActivity$initParagraph$1(this.f116424m, this.f116425n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((InterfaceSettingsActivity$initParagraph$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f116423l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Flow flowM159125z = FlowKt.m159125z(this.f116424m);
            final InterfaceSettingsActivity interfaceSettingsActivity = this.f116425n;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.settings.reader.InterfaceSettingsActivity$initParagraph$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(ReaderViewModel.ReaderVMEffect readerVMEffect, Continuation continuation) {
                    if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.HideBookmark) {
                        Object objFindViewHolderForAdapterPosition = interfaceSettingsActivity.m107487L0().f116017e.findViewHolderForAdapterPosition(((ReaderViewModel.ReaderVMEffect.HideBookmark) readerVMEffect).getCom.ironsource.v8.h.L java.lang.String());
                        if (objFindViewHolderForAdapterPosition != null && (objFindViewHolderForAdapterPosition instanceof ReaderHolder)) {
                            ((ReaderHolder) objFindViewHolderForAdapterPosition).mo105518b();
                        }
                    } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.ShowBookmark) {
                        Object objFindViewHolderForAdapterPosition2 = interfaceSettingsActivity.m107487L0().f116017e.findViewHolderForAdapterPosition(((ReaderViewModel.ReaderVMEffect.ShowBookmark) readerVMEffect).getCom.ironsource.v8.h.L java.lang.String());
                        if (objFindViewHolderForAdapterPosition2 instanceof ReaderHolder) {
                            ((ReaderHolder) objFindViewHolderForAdapterPosition2).mo105521d();
                        }
                    }
                    return Unit.f175455a;
                }
            };
            this.f116423l = 1;
            if (flowM159125z.collect(flowCollector, this) == objF) {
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
