package com.kursx.smartbook.news;

import androidx.fragment.app.FragmentActivity;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.news.UpdatesFragment$onViewCreated$4$1", m151441f = "UpdatesFragment.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_FAIL}, m151443m = "invokeSuspend")
final class UpdatesFragment$onViewCreated$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f111448l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ UpdatesFragment f111449m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdatesFragment$onViewCreated$4$1(UpdatesFragment updatesFragment, Continuation continuation) {
        super(2, continuation);
        this.f111449m = updatesFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UpdatesFragment$onViewCreated$4$1(this.f111449m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((UpdatesFragment$onViewCreated$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111448l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            UpdateAppUseCase updateAppUseCaseM104151h0 = this.f111449m.m104151h0();
            FragmentActivity fragmentActivityRequireActivity = this.f111449m.requireActivity();
            Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
            this.f111448l = 1;
            if (updateAppUseCaseM104151h0.invoke(fragmentActivityRequireActivity, this) == objF) {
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
