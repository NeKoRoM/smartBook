package com.kursx.smartbook.cards;

import android.content.Context;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.shared.dto.CardCreatorContractDto;
import com.kursx.smartbook.shared.dto.WordCard;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/shared/dto/WordCard;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.cards.WordCardManagerButtonControllerImpl$saveWord$2", m151441f = "WordCardManagerButtonControllerImpl.kt", m151442l = {328}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class WordCardManagerButtonControllerImpl$saveWord$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WordCard>, Object> {

    /* JADX INFO: renamed from: l */
    int f106437l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCardManagerButtonControllerImpl f106438m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CardCreatorContractDto f106439n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordCardManagerButtonControllerImpl$saveWord$2(WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl, CardCreatorContractDto cardCreatorContractDto, Continuation continuation) {
        super(2, continuation);
        this.f106438m = wordCardManagerButtonControllerImpl;
        this.f106439n = cardCreatorContractDto;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordCardManagerButtonControllerImpl$saveWord$2(this.f106438m, this.f106439n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordCardManagerButtonControllerImpl$saveWord$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM100743a;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106437l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WordCreatingKit wordCreatingKitM100709a = WordCreatingKit.INSTANCE.m100709a(this.f106438m.context, this.f106439n);
            if (wordCreatingKitM100709a == null) {
                return null;
            }
            WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl = this.f106438m;
            CardCreatorContractDto cardCreatorContractDto = this.f106439n;
            Iterator it = wordCreatingKitM100709a.getTranslations().iterator();
            while (it.hasNext()) {
                ((WordEditingAdapter.TranslationItem) it.next()).m100739d(true);
            }
            WordSaver wordSaver = WordSaver.f106566a;
            WordsRepository wordsRepository = wordCardManagerButtonControllerImpl.wordsRepository;
            WordSelector wordSelector = wordCardManagerButtonControllerImpl.wordSelector;
            Context context = wordCardManagerButtonControllerImpl.context;
            String text = wordCreatingKitM100709a.getText();
            int partOfSpeech = wordCreatingKitM100709a.getPartOfSpeech();
            String transcription = wordCreatingKitM100709a.getTranscription();
            String language = cardCreatorContractDto.getLanguage();
            String bookName = cardCreatorContractDto.getBookName();
            String str = cardCreatorContractDto.getBookName() + "::" + cardCreatorContractDto.getChapterName();
            if (cardCreatorContractDto.getBookName() == null || cardCreatorContractDto.getChapterName() == null) {
                str = null;
            }
            List listS = CollectionsKt.m151047s(bookName, str);
            this.f106437l = 1;
            objM100743a = wordSaver.m100743a(wordCreatingKitM100709a, wordsRepository, wordSelector, context, text, partOfSpeech, transcription, language, listS, this);
            if (objM100743a == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objM100743a = obj;
        }
        return (WordCard) objM100743a;
    }
}
