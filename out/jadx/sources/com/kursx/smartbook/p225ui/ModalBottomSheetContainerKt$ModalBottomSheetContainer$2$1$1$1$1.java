package com.kursx.smartbook.p225ui;

import androidx.compose.material3.SheetState;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.ui.ModalBottomSheetContainerKt$ModalBottomSheetContainer$2$1$1$1$1", m151441f = "ModalBottomSheetContainer.kt", m151442l = {43}, m151443m = "invokeSuspend")
final class ModalBottomSheetContainerKt$ModalBottomSheetContainer$2$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f121323l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SheetState f121324m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function0 f121325n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModalBottomSheetContainerKt$ModalBottomSheetContainer$2$1$1$1$1(SheetState sheetState, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f121324m = sheetState;
        this.f121325n = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ModalBottomSheetContainerKt$ModalBottomSheetContainer$2$1$1$1$1(this.f121324m, this.f121325n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ModalBottomSheetContainerKt$ModalBottomSheetContainer$2$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f121323l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            SheetState sheetState = this.f121324m;
            this.f121323l = 1;
            if (sheetState.m12710k(this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        this.f121325n.invoke();
        return Unit.f175455a;
    }
}
