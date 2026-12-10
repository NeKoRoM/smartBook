package com.kursx.smartbook.p211db.repository;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.shared.dto.WordCard;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.WordsRepositoryImpl$refreshWordCard$1", m151441f = "WordsRepository.kt", m151442l = {128, IronSourceConstants.USING_CACHE_FOR_INIT_EVENT}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class WordsRepositoryImpl$refreshWordCard$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f108167l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordsRepositoryImpl f108168m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordCard f108169n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsRepositoryImpl$refreshWordCard$1(WordsRepositoryImpl wordsRepositoryImpl, WordCard wordCard, Continuation continuation) {
        super(2, continuation);
        this.f108168m = wordsRepositoryImpl;
        this.f108169n = wordCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordsRepositoryImpl$refreshWordCard$1(this.f108168m, this.f108169n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordsRepositoryImpl$refreshWordCard$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f108167l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        WordSelector wordSelector = this.f108168m.wordSelector;
        String text = this.f108169n.getText();
        String lang = this.f108169n.getLang();
        this.f108167l = 1;
        if (wordSelector.mo101473b(lang, text, this) == objF) {
            return objF;
        }
        Collection translations = this.f108169n.getTranslations();
        WordsRepositoryImpl wordsRepositoryImpl = this.f108168m;
        WordCard wordCard = this.f108169n;
        Iterator it = translations.iterator();
        while (it.hasNext()) {
            wordsRepositoryImpl.wordSelector.mo101475e(wordCard.getText(), ((WordCard.Translation) it.next()).getText(), wordCard.getLang(), wordCard.m108683d());
        }
        WordsRepositoryImpl wordsRepositoryImpl2 = this.f108168m;
        WordCard wordCard2 = this.f108169n;
        this.f108167l = 2;
        if (wordsRepositoryImpl2.m101664m(wordCard2, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
