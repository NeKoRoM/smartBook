package com.kursx.smartbook.words.count;

import com.kursx.smartbook.book.text.BookTextProvider;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/BookTextProvider;", "Lcom/kursx/smartbook/words/count/BookWordsDto;", "a", "(Lcom/kursx/smartbook/book/text/BookTextProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "words-count_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class WordsCountViewModelKt {
    /* JADX INFO: renamed from: a */
    public static final Object m111208a(BookTextProvider bookTextProvider, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158453a(), new WordsCountViewModelKt$wordsCounts$2(bookTextProvider, null), continuation);
    }
}
