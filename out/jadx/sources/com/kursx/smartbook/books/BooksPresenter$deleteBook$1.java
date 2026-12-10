package com.kursx.smartbook.books;

import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.table.BookStatisticsEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m150671d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.books.BooksPresenter$deleteBook$1", m151441f = "BooksPresenter.kt", m151442l = {64}, m151443m = "invokeSuspend")
final class BooksPresenter$deleteBook$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super Integer>, Object> {

    /* JADX INFO: renamed from: l */
    int f106220l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BooksPresenter f106221m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookItem f106222n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BooksPresenter$deleteBook$1(BooksPresenter booksPresenter, BookItem bookItem, Continuation continuation) {
        super(2, continuation);
        this.f106221m = booksPresenter;
        this.f106222n = bookItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BooksPresenter$deleteBook$1(this.f106221m, this.f106222n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((BooksPresenter$deleteBook$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106220l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BookStatisticsRepository bookStatisticsRepository = this.f106221m.bookStatisticsRepository;
            String filename = this.f106222n.getBookEntity().getFilename();
            this.f106220l = 1;
            obj = bookStatisticsRepository.m101557j(filename, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Boxing.m151437e(((BookStatisticsEntity) obj).getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String());
    }
}
