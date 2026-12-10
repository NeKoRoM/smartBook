package com.kursx.smartbook.cards;

import com.kursx.smartbook.p211db.dao.WordsDao;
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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.cards.WordCreatingPresenter$changePartOfSpeech$1", m151441f = "WordCreatingPresenter.kt", m151442l = {40}, m151443m = "invokeSuspend")
final class WordCreatingPresenter$changePartOfSpeech$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f106526l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCreatingPresenter f106527m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f106528n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f106529o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordCreatingPresenter$changePartOfSpeech$1(WordCreatingPresenter wordCreatingPresenter, int i3, String str, Continuation continuation) {
        super(2, continuation);
        this.f106527m = wordCreatingPresenter;
        this.f106528n = i3;
        this.f106529o = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordCreatingPresenter$changePartOfSpeech$1(this.f106527m, this.f106528n, this.f106529o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordCreatingPresenter$changePartOfSpeech$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106526l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WordCreatingKit wordCreatingKit = this.f106527m.wordKit;
            WordCreatingKit wordCreatingKit2 = null;
            if (wordCreatingKit == null) {
                Intrinsics.m151734B("wordKit");
                wordCreatingKit = null;
            }
            if (wordCreatingKit.getPartOfSpeech() != this.f106528n) {
                WordsDao wordsDao = this.f106527m.wordsDao;
                String str = this.f106529o;
                int i4 = this.f106528n;
                WordCreatingKit wordCreatingKit3 = this.f106527m.wordKit;
                if (wordCreatingKit3 == null) {
                    Intrinsics.m151734B("wordKit");
                } else {
                    wordCreatingKit2 = wordCreatingKit3;
                }
                String text = wordCreatingKit2.getText();
                this.f106526l = 1;
                obj = wordsDao.mo101482i(str, i4, text, this);
                if (obj == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        if (obj != null) {
            this.f106527m.mo108887s().mo102079B(com.kursx.smartbook.shared.R.string.f117460A0);
        }
        return Unit.f175455a;
    }
}
