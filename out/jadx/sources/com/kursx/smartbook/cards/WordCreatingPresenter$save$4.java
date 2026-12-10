package com.kursx.smartbook.cards;

import com.kursx.smartbook.shared.dto.WordCard;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.cards.WordCreatingPresenter$save$4", m151441f = "WordCreatingPresenter.kt", m151442l = {}, m151443m = "invokeSuspend")
final class WordCreatingPresenter$save$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f106535l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCreatingPresenter f106536m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordCard f106537n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f106538o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ List f106539p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordCreatingPresenter$save$4(WordCreatingPresenter wordCreatingPresenter, WordCard wordCard, String str, List list, Continuation continuation) {
        super(2, continuation);
        this.f106536m = wordCreatingPresenter;
        this.f106537n = wordCard;
        this.f106538o = str;
        this.f106539p = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordCreatingPresenter$save$4(this.f106536m, this.f106537n, this.f106538o, this.f106539p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordCreatingPresenter$save$4) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f106535l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        WordCreatingKit wordCreatingKit = this.f106536m.wordKit;
        if (wordCreatingKit == null) {
            Intrinsics.m151734B("wordKit");
            wordCreatingKit = null;
        }
        for (WordEditingAdapter.TranslationItem translationItem : wordCreatingKit.m100702b()) {
            Iterator it = this.f106537n.getTranslations().iterator();
            while (true) {
                if (!it.hasNext()) {
                    Object objMo101654c = this.f106536m.wordsRepository.mo101654c(new WordCard(this.f106537n.getText(), this.f106537n.getLang(), this.f106537n.getPartOfSpeechIndex(), this.f106538o, CollectionsKt.m151033e(new WordCard.Translation(translationItem.getText(), translationItem.getContext()))), this.f106539p);
                    WordCreatingPresenter wordCreatingPresenter = this.f106536m;
                    if (Result.m150691i(objMo101654c) && !((Boolean) objMo101654c).booleanValue()) {
                        wordCreatingPresenter.mo108887s().mo102079B(com.kursx.smartbook.shared.R.string.f117647U7);
                    }
                    WordCreatingPresenter wordCreatingPresenter2 = this.f106536m;
                    Throwable thM150688e = Result.m150688e(objMo101654c);
                    if (thM150688e == null) {
                        break;
                    }
                    wordCreatingPresenter2.mo108887s().mo102099r(wordCreatingPresenter2.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117647U7, new Object[0]) + "\n" + thM150688e.getMessage());
                    break;
                }
                WordCard.Translation translation = (WordCard.Translation) it.next();
                if (Intrinsics.m151739e(translationItem.getText(), translation.getText()) && Intrinsics.m151739e(translationItem.getContext(), translation.getContext())) {
                    break;
                }
            }
        }
        return Unit.f175455a;
    }
}
