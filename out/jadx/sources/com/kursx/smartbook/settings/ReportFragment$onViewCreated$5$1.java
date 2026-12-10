package com.kursx.smartbook.settings;

import com.google.android.material.textfield.TextInputEditText;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.dto.FeedbackDto;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.ReportFragment$onViewCreated$5$1", m151441f = "ReportFragment.kt", m151442l = {66}, m151443m = "invokeSuspend")
final class ReportFragment$onViewCreated$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f115462l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ReportFragment f115463m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReportFragment$onViewCreated$5$1(ReportFragment reportFragment, Continuation continuation) {
        super(2, continuation);
        this.f115463m = reportFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ReportFragment$onViewCreated$5$1(this.f115463m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReportFragment$onViewCreated$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM106710a;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115462l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            SendFeedbackUseCase sendFeedbackUseCaseM106701d0 = this.f115463m.m106701d0();
            TextInputEditText email = this.f115463m.m106698c0().f116139c;
            Intrinsics.m151743i(email, "email");
            String strM108775H = ViewExtensionsKt.m108775H(email);
            TextInputEditText feedbackEditText = this.f115463m.m106698c0().f116140d;
            Intrinsics.m151743i(feedbackEditText, "feedbackEditText");
            FeedbackDto feedbackDto = new FeedbackDto(strM108775H, ViewExtensionsKt.m108775H(feedbackEditText), this.f115463m.m106702e0().m104944e(SBKey.RATING_SCORE.f112650c, 0));
            this.f115462l = 1;
            objM106710a = sendFeedbackUseCaseM106701d0.m106710a(feedbackDto, this);
            if (objM106710a == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objM106710a = ((Result) obj).getValue();
        }
        ReportFragment reportFragment = this.f115463m;
        if (Result.m150691i(objM106710a)) {
            reportFragment.dismiss();
        }
        ReportFragment reportFragment2 = this.f115463m;
        if (Result.m150688e(objM106710a) != null) {
            reportFragment2.m106698c0().f116143g.setEnabled(true);
            reportFragment2.m106698c0().f116143g.setEnabled(true);
            reportFragment2.m106698c0().f116140d.setEnabled(true);
        }
        return Unit.f175455a;
    }
}
