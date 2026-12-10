package com.kursx.smartbook.reader;

import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.ReaderActivity$processBookModel$3", m151441f = "ReaderActivity.kt", m151442l = {566}, m151443m = "invokeSuspend")
final class ReaderActivity$processBookModel$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f112959l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ReaderActivity f112960m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReaderUIState f112961n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReaderActivity$processBookModel$3(ReaderActivity readerActivity, ReaderUIState readerUIState, Continuation continuation) {
        super(2, continuation);
        this.f112960m = readerActivity;
        this.f112961n = readerUIState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ReaderActivity$processBookModel$3(this.f112960m, this.f112961n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReaderActivity$processBookModel$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112959l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WordsCountViewModel wordsCountViewModelM105076l1 = this.f112960m.m105076l1();
            BookEntity bookEntity = this.f112961n.getChapterModel().getBookEntity();
            this.f112959l = 1;
            if (wordsCountViewModelM105076l1.m111205l(bookEntity, this) == objF) {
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
