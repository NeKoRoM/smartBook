package com.kursx.smartbook.words.count;

import java.util.HashMap;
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
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/words/count/BookWordsDto;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.words.count.WordsCountViewModel$parseCache$2", m151441f = "WordsCountViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class WordsCountViewModel$parseCache$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BookWordsDto>, Object> {

    /* JADX INFO: renamed from: l */
    int f121646l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordsCountViewModel f121647m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f121648n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsCountViewModel$parseCache$2(WordsCountViewModel wordsCountViewModel, String str, Continuation continuation) {
        super(2, continuation);
        this.f121647m = wordsCountViewModel;
        this.f121648n = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordsCountViewModel$parseCache$2(this.f121647m, this.f121648n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordsCountViewModel$parseCache$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f121646l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        try {
            Json json = this.f121647m.json;
            String str = this.f121648n;
            json.getSerializersModule();
            return (BookWordsDto) json.mo159885d(BookWordsDto.INSTANCE.serializer(), str);
        } catch (SerializationException e3) {
            e3.printStackTrace();
            return new BookWordsDto(new HashMap());
        }
    }
}
