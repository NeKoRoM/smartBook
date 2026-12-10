package com.kursx.smartbook.chapters.statistics.word;

import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.kursx.smartbook.cards.WordCardManagerButtonControllerImpl;
import com.kursx.smartbook.translation.WordCardManagerButtonController;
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

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.chapters.statistics.word.WordStatisticsHolder$bind$1", m151441f = "WordStatisticsHolder.kt", m151442l = {40}, m151443m = "invokeSuspend")
final class WordStatisticsHolder$bind$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107037l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordStatisticsHolder f107038m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordItem f107039n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordStatisticsHolder$bind$1(WordStatisticsHolder wordStatisticsHolder, WordItem wordItem, Continuation continuation) {
        super(2, continuation);
        this.f107038m = wordStatisticsHolder;
        this.f107039n = wordItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordStatisticsHolder$bind$1(this.f107038m, this.f107039n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordStatisticsHolder$bind$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107037l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl = this.f107038m.wordCardManagerButtonController;
            String word = this.f107039n.getWord();
            ImageView add = this.f107038m.binding.f106853b;
            Intrinsics.m151743i(add, "add");
            ProgressBar progress = this.f107038m.binding.f106856e;
            Intrinsics.m151743i(progress, "progress");
            TextView word2 = this.f107038m.binding.f106857f;
            Intrinsics.m151743i(word2, "word");
            this.f107037l = 1;
            if (WordCardManagerButtonController.DefaultImpls.m110181c(wordCardManagerButtonControllerImpl, false, word, null, progress, add, word2, null, null, true, this, PsExtractor.AUDIO_STREAM, null) == objF) {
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
