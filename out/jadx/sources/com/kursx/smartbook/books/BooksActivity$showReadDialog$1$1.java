package com.kursx.smartbook.books;

import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.books.BooksActivity$showReadDialog$1$1", m151441f = "BooksActivity.kt", m151442l = {350}, m151443m = "invokeSuspend")
final class BooksActivity$showReadDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f106176l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BooksActivity f106177m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookEntity f106178n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BooksActivity$showReadDialog$1$1(BooksActivity booksActivity, BookEntity bookEntity, Continuation continuation) {
        super(2, continuation);
        this.f106177m = booksActivity;
        this.f106178n = bookEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BooksActivity$showReadDialog$1$1(this.f106177m, this.f106178n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BooksActivity$showReadDialog$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106176l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BookStatisticsRepository bookStatisticsRepositoryM100481W0 = this.f106177m.m100481W0();
            String filename = this.f106178n.getFilename();
            this.f106176l = 1;
            if (bookStatisticsRepositoryM100481W0.m101549b(filename, this) == objF) {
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
