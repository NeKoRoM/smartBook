package com.kursx.smartbook.auth.view;

import com.kursx.smartbook.auth.usecase.SendEmailConfirmationUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.auth.view.ConfirmationFragment$onViewCreated$2$1", m151441f = "ConfirmationFragment.kt", m151442l = {41}, m151443m = "invokeSuspend")
final class ConfirmationFragment$onViewCreated$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f105943l;

    /* JADX INFO: renamed from: m */
    int f105944m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ConfirmationFragment f105945n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConfirmationFragment$onViewCreated$2$1(ConfirmationFragment confirmationFragment, Continuation continuation) {
        super(2, continuation);
        this.f105945n = confirmationFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ConfirmationFragment$onViewCreated$2$1(this.f105945n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ConfirmationFragment$onViewCreated$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ConfirmationFragment confirmationFragment;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f105944m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            String strM100153a = this.f105945n.m100209e0().m100153a();
            if (strM100153a != null) {
                ConfirmationFragment confirmationFragment2 = this.f105945n;
                SendEmailConfirmationUseCase sendEmailConfirmationUseCaseM100207c0 = confirmationFragment2.m100207c0();
                this.f105943l = confirmationFragment2;
                this.f105944m = 1;
                obj = sendEmailConfirmationUseCaseM100207c0.invoke(strM100153a, this);
                if (obj == objF) {
                    return objF;
                }
                confirmationFragment = confirmationFragment2;
            }
            return Unit.f175455a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        confirmationFragment = (ConfirmationFragment) this.f105943l;
        ResultKt.m150695b(obj);
        Object value = ((Result) obj).getValue();
        if (Result.m150691i(value)) {
            confirmationFragment.dismiss();
        }
        return Unit.f175455a;
    }
}
