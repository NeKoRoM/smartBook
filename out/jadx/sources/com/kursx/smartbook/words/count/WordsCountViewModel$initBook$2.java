package com.kursx.smartbook.words.count;

import com.kursx.smartbook.book.text.BookTextProvider;
import com.kursx.smartbook.book.text.BookTextProviderCreator;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.LoggerKt;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.FilesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.words.count.WordsCountViewModel$initBook$2", m151441f = "WordsCountViewModel.kt", m151442l = {49, 64}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class WordsCountViewModel$initBook$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f121642l;

    /* JADX INFO: renamed from: m */
    int f121643m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordsCountViewModel f121644n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ BookEntity f121645o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordsCountViewModel$initBook$2(WordsCountViewModel wordsCountViewModel, BookEntity bookEntity, Continuation continuation) {
        super(2, continuation);
        this.f121644n = wordsCountViewModel;
        this.f121645o = bookEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordsCountViewModel$initBook$2(this.f121644n, this.f121645o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordsCountViewModel$initBook$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5 A[Catch: IOException -> 0x0018, OutOfMemoryError -> 0x001b, BookException -> 0x001e, TryCatch #3 {BookException -> 0x001e, IOException -> 0x0018, OutOfMemoryError -> 0x001b, blocks: (B:7:0x0013, B:36:0x00a4, B:38:0x00b5, B:40:0x00b8, B:42:0x00c2, B:44:0x00dc, B:45:0x00df, B:32:0x007d), top: B:52:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b8 A[Catch: IOException -> 0x0018, OutOfMemoryError -> 0x001b, BookException -> 0x001e, TryCatch #3 {BookException -> 0x001e, IOException -> 0x0018, OutOfMemoryError -> 0x001b, blocks: (B:7:0x0013, B:36:0x00a4, B:38:0x00b5, B:40:0x00b8, B:42:0x00c2, B:44:0x00dc, B:45:0x00df, B:32:0x007d), top: B:52:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2 A[Catch: IOException -> 0x0018, OutOfMemoryError -> 0x001b, BookException -> 0x001e, TryCatch #3 {BookException -> 0x001e, IOException -> 0x0018, OutOfMemoryError -> 0x001b, blocks: (B:7:0x0013, B:36:0x00a4, B:38:0x00b5, B:40:0x00b8, B:42:0x00c2, B:44:0x00dc, B:45:0x00df, B:32:0x007d), top: B:52:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc A[Catch: IOException -> 0x0018, OutOfMemoryError -> 0x001b, BookException -> 0x001e, TryCatch #3 {BookException -> 0x001e, IOException -> 0x0018, OutOfMemoryError -> 0x001b, blocks: (B:7:0x0013, B:36:0x00a4, B:38:0x00b5, B:40:0x00b8, B:42:0x00c2, B:44:0x00dc, B:45:0x00df, B:32:0x007d), top: B:52:0x0009 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object objM111208a;
        MutableStateFlow mutableStateFlow2;
        BookWordsDto bookWordsDto;
        File fileM101101t;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f121643m;
        try {
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        ResultKt.m150695b(obj);
                    } else {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutableStateFlow2 = (MutableStateFlow) this.f121642l;
                        ResultKt.m150695b(obj);
                    }
                    mutableStateFlow2.setValue(obj);
                    bookWordsDto = (BookWordsDto) this.f121644n.bookWordsDto.getValue();
                    if (bookWordsDto == null) {
                        return Unit.f175455a;
                    }
                    if (!bookWordsDto.getWordsCount().isEmpty()) {
                        fileM101101t = this.f121644n.filesManager.getDirectoriesManager().m101101t(this.f121645o.m101713r());
                        if (!fileM101101t.exists()) {
                            fileM101101t.createNewFile();
                        }
                        Json json = this.f121644n.json;
                        json.getSerializersModule();
                        FilesKt.m151506l(fileM101101t, json.mo159884c(BookWordsDto.INSTANCE.serializer(), bookWordsDto), null, 2, null);
                    }
                    return Unit.f175455a;
                }
                ResultKt.m150695b(obj);
                File fileM101101t2 = this.f121644n.filesManager.getDirectoriesManager().m101101t(this.f121645o.m101713r());
                if (fileM101101t2.exists()) {
                    WordsCountViewModel wordsCountViewModel = this.f121644n;
                    String strM101107j = FilesManager.m101107j(wordsCountViewModel.filesManager, fileM101101t2, null, 2, null);
                    this.f121643m = 1;
                    obj = wordsCountViewModel.m111204n(strM101107j, this);
                    if (obj == objF) {
                        return objF;
                    }
                }
                mutableStateFlow = this.f121644n.bookWordsDto;
                BookTextProvider bookTextProviderM100298a = BookTextProviderCreator.f106016a.m100298a(this.f121645o, this.f121644n.filesManager, this.f121644n.databaseHelper);
                this.f121642l = mutableStateFlow;
                this.f121643m = 2;
                objM111208a = WordsCountViewModelKt.m111208a(bookTextProviderM100298a, this);
                if (objM111208a == objF) {
                    return objF;
                }
                mutableStateFlow2 = mutableStateFlow;
                obj = objM111208a;
                mutableStateFlow2.setValue(obj);
                bookWordsDto = (BookWordsDto) this.f121644n.bookWordsDto.getValue();
                if (bookWordsDto == null) {
                    return Unit.f175455a;
                }
                if (!bookWordsDto.getWordsCount().isEmpty()) {
                    fileM101101t = this.f121644n.filesManager.getDirectoriesManager().m101101t(this.f121645o.m101713r());
                    if (!fileM101101t.exists()) {
                        fileM101101t.createNewFile();
                    }
                    Json json2 = this.f121644n.json;
                    json2.getSerializersModule();
                    FilesKt.m151506l(fileM101101t, json2.mo159884c(BookWordsDto.INSTANCE.serializer(), bookWordsDto), null, 2, null);
                }
                return Unit.f175455a;
                BookWordsDto bookWordsDto2 = (BookWordsDto) obj;
                if (!bookWordsDto2.getWordsCount().isEmpty()) {
                    this.f121644n.bookWordsDto.setValue(bookWordsDto2);
                    return Unit.f175455a;
                }
                mutableStateFlow = this.f121644n.bookWordsDto;
                BookTextProvider bookTextProviderM100298a2 = BookTextProviderCreator.f106016a.m100298a(this.f121645o, this.f121644n.filesManager, this.f121644n.databaseHelper);
                this.f121642l = mutableStateFlow;
                this.f121643m = 2;
                objM111208a = WordsCountViewModelKt.m111208a(bookTextProviderM100298a2, this);
                if (objM111208a == objF) {
                    return objF;
                }
                mutableStateFlow2 = mutableStateFlow;
                obj = objM111208a;
                mutableStateFlow2.setValue(obj);
                bookWordsDto = (BookWordsDto) this.f121644n.bookWordsDto.getValue();
                if (bookWordsDto == null) {
                    return Unit.f175455a;
                }
                if (!bookWordsDto.getWordsCount().isEmpty()) {
                    fileM101101t = this.f121644n.filesManager.getDirectoriesManager().m101101t(this.f121645o.m101713r());
                    if (!fileM101101t.exists()) {
                        fileM101101t.createNewFile();
                    }
                    Json json3 = this.f121644n.json;
                    json3.getSerializersModule();
                    FilesKt.m151506l(fileM101101t, json3.mo159884c(BookWordsDto.INSTANCE.serializer(), bookWordsDto), null, 2, null);
                }
                return Unit.f175455a;
            } catch (OutOfMemoryError e3) {
                e3.printStackTrace();
                return Unit.f175455a;
            }
        } catch (BookException e4) {
            e4.m101338b();
        } catch (IOException e5) {
            e5.printStackTrace();
        } catch (OutOfMemoryError e6) {
            LoggerKt.m108356c(e6, null, 2, null);
        }
    }
}
