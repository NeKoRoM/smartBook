package com.kursx.smartbook.books;

import androidx.p504lifecycle.LifecycleOwnerKt;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "it", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.books.BooksActivity$showReadDialog$2$1", m151441f = "BooksActivity.kt", m151442l = {355}, m151443m = "invokeSuspend")
final class BooksActivity$showReadDialog$2$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super Job>, Object> {

    /* JADX INFO: renamed from: l */
    int f106179l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BooksActivity f106180m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookEntity f106181n;

    /* JADX INFO: renamed from: com.kursx.smartbook.books.BooksActivity$showReadDialog$2$1$1 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.books.BooksActivity$showReadDialog$2$1$1", m151441f = "BooksActivity.kt", m151442l = {357}, m151443m = "invokeSuspend")
    static final class C144421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f106182l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ BooksActivity f106183m;

        /* JADX INFO: renamed from: com.kursx.smartbook.books.BooksActivity$showReadDialog$2$1$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function4<String, Integer, Integer, Integer, Boolean> {
            AnonymousClass1(Object obj) {
                super(4, obj, Server.class, "sendStatistics", "sendStatistics(Ljava/lang/String;IILjava/lang/Integer;)Z", 0);
            }

            /* JADX INFO: renamed from: M */
            public final Boolean m100499M(String p2, int i3, int i4, Integer num) {
                Intrinsics.m151744j(p2, "p0");
                return Boolean.valueOf(((Server) this.receiver).mo106079g(p2, i3, i4, num));
            }

            @Override // kotlin.jvm.functions.Function4
            /* JADX INFO: renamed from: z */
            public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                return m100499M((String) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue(), (Integer) obj4);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C144421(BooksActivity booksActivity, Continuation continuation) {
            super(2, continuation);
            this.f106183m = booksActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C144421(this.f106183m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C144421) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f106182l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                DatabaseHelper databaseHelperM100483Y0 = this.f106183m.m100483Y0();
                ReadingTimeRepository readingTimeRepositoryM100489e1 = this.f106183m.m100489e1();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f106183m.m100491g1());
                this.f106182l = 1;
                if (databaseHelperM100483Y0.mo101347a(readingTimeRepositoryM100489e1, anonymousClass1, this) == objF) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BooksActivity$showReadDialog$2$1(BooksActivity booksActivity, BookEntity bookEntity, Continuation continuation) {
        super(2, continuation);
        this.f106180m = booksActivity;
        this.f106181n = bookEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BooksActivity$showReadDialog$2$1(this.f106180m, this.f106181n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((BooksActivity$showReadDialog$2$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106179l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BookStatisticsRepository bookStatisticsRepositoryM100481W0 = this.f106180m.m100481W0();
            String filename = this.f106181n.getFilename();
            this.f106179l = 1;
            if (bookStatisticsRepositoryM100481W0.m101552e(filename, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this.f106180m), null, null, new C144421(this.f106180m, null), 3, null);
    }
}
