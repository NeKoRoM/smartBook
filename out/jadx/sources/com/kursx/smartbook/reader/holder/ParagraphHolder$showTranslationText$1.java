package com.kursx.smartbook.reader.holder;

import android.widget.TextView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.ParagraphHolder$showTranslationText$1", m151441f = "ParagraphHolder.kt", m151442l = {456}, m151443m = "invokeSuspend")
final class ParagraphHolder$showTranslationText$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113484l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ParagraphHolder f113485m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ParagraphHolder$showTranslationText$1(ParagraphHolder paragraphHolder, Continuation continuation) {
        super(2, continuation);
        this.f113485m = paragraphHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ParagraphHolder$showTranslationText$1(this.f113485m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ParagraphHolder$showTranslationText$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f113484l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ParagraphHolder paragraphHolder = this.f113485m;
            TextView ru2 = paragraphHolder.getRu();
            int bionicTranslation = this.f113485m.getAdapter().getParagraphConfigurator().getBionicTranslation();
            this.f113484l = 1;
            if (paragraphHolder.m105499k0(ru2, bionicTranslation, this) == objF) {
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
