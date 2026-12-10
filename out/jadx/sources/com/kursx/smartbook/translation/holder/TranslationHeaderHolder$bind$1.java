package com.kursx.smartbook.translation.holder;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.kursx.smartbook.translation.WordCardManagerButtonController;
import com.kursx.smartbook.translation.adapter.TranslationHeaderItem;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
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

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.holder.TranslationHeaderHolder$bind$1", m151441f = "TranslationHeaderHolder.kt", m151442l = {88}, m151443m = "invokeSuspend")
final class TranslationHeaderHolder$bind$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f120543l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ TranslationHeaderHolder f120544m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TranslationHeaderItem f120545n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TranslationHeaderHolder$bind$1(TranslationHeaderHolder translationHeaderHolder, TranslationHeaderItem translationHeaderItem, Continuation continuation) {
        super(2, continuation);
        this.f120544m = translationHeaderHolder;
        this.f120545n = translationHeaderItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TranslationHeaderHolder$bind$1(this.f120544m, this.f120545n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TranslationHeaderHolder$bind$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f120543l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WordCardManagerButtonController wordCardManagerButtonController = this.f120544m.wordCardManagerButtonController;
            String text = this.f120545n.getText();
            String pos = this.f120545n.getPos();
            ImageView add = this.f120544m.getAdd();
            ProgressBar progressBar = this.f120544m.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String();
            View itemView = this.f120544m.itemView;
            Intrinsics.m151743i(itemView, "itemView");
            this.f120543l = 1;
            if (WordCardManagerButtonController.DefaultImpls.m110181c(wordCardManagerButtonController, true, text, pos, progressBar, add, itemView, null, null, false, this, PsExtractor.AUDIO_STREAM, null) == objF) {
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
