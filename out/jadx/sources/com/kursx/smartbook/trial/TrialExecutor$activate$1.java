package com.kursx.smartbook.trial;

import com.kursx.smartbook.common.Expects_androidKt;
import com.kursx.smartbook.entities.ActivateTrialUseCase;
import io.appmetrica.analytics.impl.C24020c9;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.trial.TrialExecutor$activate$1", m151441f = "TrialExecutor.kt", m151442l = {C24020c9.f164484K}, m151443m = "invokeSuspend")
final class TrialExecutor$activate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f121091l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f121092m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TrialExecutor f121093n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TrialExecutor$activate$1(TrialExecutor trialExecutor, Continuation continuation) {
        super(2, continuation);
        this.f121093n = trialExecutor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TrialExecutor$activate$1 trialExecutor$activate$1 = new TrialExecutor$activate$1(this.f121093n, continuation);
        trialExecutor$activate$1.f121092m = obj;
        return trialExecutor$activate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TrialExecutor$activate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM150685b;
        TrialExecutor trialExecutor;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f121091l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                this.f121093n.m55283d(TrialStore.Message.StartProgress.f121122a);
                TrialExecutor trialExecutor2 = this.f121093n;
                Result.Companion companion = Result.INSTANCE;
                ActivateTrialUseCase activateTrialUseCase = trialExecutor2.activateTrialUseCase;
                this.f121092m = trialExecutor2;
                this.f121091l = 1;
                if (activateTrialUseCase.invoke(this) == objF) {
                    return objF;
                }
                trialExecutor = trialExecutor2;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                trialExecutor = (TrialExecutor) this.f121092m;
                ResultKt.m150695b(obj);
            }
            trialExecutor.analytics.mo101014a("TRIAL_ACTIVATED", TuplesKt.m150704a("type", "translator"));
            objM150685b = Result.m150685b(Unit.f175455a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        TrialExecutor trialExecutor3 = this.f121093n;
        if (Result.m150691i(objM150685b)) {
            trialExecutor3.m55283d(TrialStore.Message.ShowSuccess.f121121a);
        }
        TrialExecutor trialExecutor4 = this.f121093n;
        Throwable thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null) {
            if (!(thM150688e instanceof IOException)) {
                Expects_androidKt.m101041c(thM150688e, null, 2, null);
            }
            String message = thM150688e.getMessage();
            if (message == null) {
                message = "Error activating trial";
            }
            trialExecutor4.m55283d(new TrialStore.Message.ShowError(message));
        }
        return Unit.f175455a;
    }
}
