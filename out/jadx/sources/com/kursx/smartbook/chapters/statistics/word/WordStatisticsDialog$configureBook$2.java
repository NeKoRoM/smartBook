package com.kursx.smartbook.chapters.statistics.word;

import com.kursx.smartbook.p211db.table.BookEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$configureBook$2", m151441f = "WordStatisticsDialog.kt", m151442l = {}, m151443m = "invokeSuspend")
final class WordStatisticsDialog$configureBook$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f106966l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordStatisticsDialog f106967m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordStatisticsDialog$configureBook$2(WordStatisticsDialog wordStatisticsDialog, Continuation continuation) {
        super(2, continuation);
        this.f106967m = wordStatisticsDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordStatisticsDialog$configureBook$2(this.f106967m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordStatisticsDialog$configureBook$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f106966l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        BookEntity bookEntityMo101436b = this.f106967m.m100966x0().getBooksDao().mo101436b(String.valueOf(this.f106967m.requireArguments().getString("FILE_NAME")));
        if (bookEntityMo101436b == null) {
            this.f106967m.dismiss();
        } else {
            this.f106967m.bookEntity = bookEntityMo101436b;
        }
        return Unit.f175455a;
    }
}
