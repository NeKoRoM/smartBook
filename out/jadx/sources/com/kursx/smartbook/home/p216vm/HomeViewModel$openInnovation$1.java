package com.kursx.smartbook.home.p216vm;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$openInnovation$1", m151441f = "HomeViewModel.kt", m151442l = {IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION}, m151443m = "invokeSuspend")
final class HomeViewModel$openInnovation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110238l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ HomeViewModel f110239m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeViewModel$openInnovation$1(HomeViewModel homeViewModel, Continuation continuation) {
        super(2, continuation);
        this.f110239m = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeViewModel$openInnovation$1(this.f110239m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeViewModel$openInnovation$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110238l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Duration.Companion companion = Duration.INSTANCE;
            long jM158179s = DurationKt.m158179s(1, DurationUnit.SECONDS);
            this.f110238l = 1;
            if (DelayKt.m158439c(jM158179s, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        this.f110239m.updatesFlow.setValue(this.f110239m.updatesPrefs.m104164b());
        return Unit.f175455a;
    }
}
