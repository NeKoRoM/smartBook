package com.kursx.smartbook.books;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.server.Server;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, m150671d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.books.BooksPresenter$deleteBook$2$1$1", m151441f = "BooksPresenter.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST, 85}, m151443m = "invokeSuspend")
final class BooksPresenter$deleteBook$2$1$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f106223l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BooksPresenter f106224m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookItem f106225n;

    /* JADX INFO: renamed from: com.kursx.smartbook.books.BooksPresenter$deleteBook$2$1$1$1 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    /* synthetic */ class C144441 extends FunctionReferenceImpl implements Function4<String, Integer, Integer, Integer, Boolean> {
        C144441(Object obj) {
            super(4, obj, Server.class, "sendStatistics", "sendStatistics(Ljava/lang/String;IILjava/lang/Integer;)Z", 0);
        }

        /* JADX INFO: renamed from: M */
        public final Boolean m100552M(String p2, int i3, int i4, Integer num) {
            Intrinsics.m151744j(p2, "p0");
            return Boolean.valueOf(((Server) this.receiver).mo106079g(p2, i3, i4, num));
        }

        @Override // kotlin.jvm.functions.Function4
        /* JADX INFO: renamed from: z */
        public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
            return m100552M((String) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue(), (Integer) obj4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BooksPresenter$deleteBook$2$1$1(BooksPresenter booksPresenter, BookItem bookItem, Continuation continuation) {
        super(2, continuation);
        this.f106224m = booksPresenter;
        this.f106225n = bookItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BooksPresenter$deleteBook$2$1$1(this.f106224m, this.f106225n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((BooksPresenter$deleteBook$2$1$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106223l;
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
        BookStatisticsRepository bookStatisticsRepository = this.f106224m.bookStatisticsRepository;
        String filename = this.f106225n.getBookEntity().getFilename();
        this.f106223l = 1;
        if (bookStatisticsRepository.m101552e(filename, this) == objF) {
            return objF;
        }
        DatabaseHelper databaseHelper = this.f106224m.databaseHelper;
        ReadingTimeRepository readingTimeRepository = this.f106224m.readingTimeRepository;
        C144441 c144441 = new C144441(this.f106224m.com.ironsource.zk.a java.lang.String);
        this.f106223l = 2;
        if (databaseHelper.mo101347a(readingTimeRepository, c144441, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
