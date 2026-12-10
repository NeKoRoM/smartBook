package com.kursx.smartbook.chapters;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.BookStatisticsEntity;
import com.kursx.smartbook.server.Server;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.chapters.ChaptersActivity$processIntent$3", m151441f = "ChaptersActivity.kt", m151442l = {278, 279, 283, 293}, m151443m = "invokeSuspend")
final class ChaptersActivity$processIntent$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f106675l;

    /* JADX INFO: renamed from: m */
    int f106676m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ChaptersActivity f106677n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Ref.ObjectRef f106678o;

    /* JADX INFO: renamed from: com.kursx.smartbook.chapters.ChaptersActivity$processIntent$3$1 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.chapters.ChaptersActivity$processIntent$3$1", m151441f = "ChaptersActivity.kt", m151442l = {280}, m151443m = "invokeSuspend")
    static final class C145061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f106679l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ ChaptersActivity f106680m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Ref.ObjectRef f106681n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C145061(ChaptersActivity chaptersActivity, Ref.ObjectRef objectRef, Continuation continuation) {
            super(2, continuation);
            this.f106680m = chaptersActivity;
            this.f106681n = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C145061(this.f106680m, this.f106681n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C145061) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f106679l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                ChaptersActivity chaptersActivity = this.f106680m;
                BookEntity bookEntity = (BookEntity) this.f106681n.f175969b;
                this.f106679l = 1;
                if (chaptersActivity.m100774m1(bookEntity, this) == objF) {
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

    /* JADX INFO: renamed from: com.kursx.smartbook.chapters.ChaptersActivity$processIntent$3$2 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.chapters.ChaptersActivity$processIntent$3$2", m151441f = "ChaptersActivity.kt", m151442l = {294}, m151443m = "invokeSuspend")
    static final class C145072 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f106682l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ ChaptersActivity f106683m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Ref.ObjectRef f106684n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C145072(ChaptersActivity chaptersActivity, Ref.ObjectRef objectRef, Continuation continuation) {
            super(2, continuation);
            this.f106683m = chaptersActivity;
            this.f106684n = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C145072(this.f106683m, this.f106684n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C145072) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f106682l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                ChaptersActivity chaptersActivity = this.f106683m;
                BookEntity bookEntity = (BookEntity) this.f106684n.f175969b;
                this.f106682l = 1;
                if (chaptersActivity.m100774m1(bookEntity, this) == objF) {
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
    ChaptersActivity$processIntent$3(ChaptersActivity chaptersActivity, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.f106677n = chaptersActivity;
        this.f106678o = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ChaptersActivity$processIntent$3(this.f106677n, this.f106678o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ChaptersActivity$processIntent$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c0 A[Catch: BookException -> 0x0027, TryCatch #0 {BookException -> 0x0027, blocks: (B:11:0x0022, B:30:0x00b8, B:32:0x00c0, B:34:0x00c8), top: B:43:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0109 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MainCoroutineDispatcher mainCoroutineDispatcherM158455c;
        C145072 c145072;
        ChaptersActivity chaptersActivity;
        Boolean boolM106080a;
        BookStatisticsEntity bookStatisticsEntity;
        BookStatisticsEntity bookStatisticsEntity2;
        ReadingTimeRepository readingTimeRepositoryM100797V0;
        BookEntity bookEntity;
        BookStatisticsRepository bookStatisticsRepositoryM100787L0;
        FilesManager filesManagerM100791P0;
        DatabaseHelper databaseHelperM100788M0;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106676m;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    chaptersActivity = (ChaptersActivity) this.f106675l;
                    ResultKt.m150695b(obj);
                } else if (i3 == 2) {
                    ResultKt.m150695b(obj);
                    bookStatisticsEntity = this.f106677n.statistics;
                    if (bookStatisticsEntity == null) {
                        Intrinsics.m151734B("statistics");
                        bookStatisticsEntity2 = null;
                    } else {
                        bookStatisticsEntity2 = bookStatisticsEntity;
                    }
                    readingTimeRepositoryM100797V0 = this.f106677n.m100797V0();
                    bookEntity = (BookEntity) this.f106678o.f175969b;
                    bookStatisticsRepositoryM100787L0 = this.f106677n.m100787L0();
                    filesManagerM100791P0 = this.f106677n.m100791P0();
                    databaseHelperM100788M0 = this.f106677n.m100788M0();
                    this.f106676m = 3;
                    if (ChaptersActivityKt.m100803a(bookStatisticsEntity2, readingTimeRepositoryM100797V0, bookEntity, bookStatisticsRepositoryM100787L0, filesManagerM100791P0, databaseHelperM100788M0, this) == objF) {
                        return objF;
                    }
                    mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
                    c145072 = new C145072(this.f106677n, this.f106678o, null);
                    this.f106676m = 4;
                    if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, c145072, this) == objF) {
                        return objF;
                    }
                } else if (i3 == 3) {
                    ResultKt.m150695b(obj);
                    mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
                    c145072 = new C145072(this.f106677n, this.f106678o, null);
                    this.f106676m = 4;
                    if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, c145072, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            if (this.f106677n.m100793R0().m108359b() && ((BookEntity) this.f106678o.f175969b).getOffline() == null && (boolM106080a = Server.DefaultImpls.m106080a(this.f106677n.m100800Y0(), (BookEntity) this.f106678o.f175969b, null, 2, null)) != null) {
                ((BookEntity) this.f106678o.f175969b).m101690W(boolM106080a);
                this.f106677n.m100788M0().getBooksDao().mo101438d((BookEntity) this.f106678o.f175969b);
            }
            chaptersActivity = this.f106677n;
            BookStatisticsRepository bookStatisticsRepositoryM100787L1 = chaptersActivity.m100787L0();
            String filename = ((BookEntity) this.f106678o.f175969b).getFilename();
            this.f106675l = chaptersActivity;
            this.f106676m = 1;
            obj = bookStatisticsRepositoryM100787L1.m101557j(filename, this);
            if (obj == objF) {
                return objF;
            }
            chaptersActivity.statistics = (BookStatisticsEntity) obj;
            MainCoroutineDispatcher mainCoroutineDispatcherM158455c2 = Dispatchers.m158455c();
            C145061 c145061 = new C145061(this.f106677n, this.f106678o, null);
            this.f106675l = null;
            this.f106676m = 2;
            if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c2, c145061, this) == objF) {
                return objF;
            }
            bookStatisticsEntity = this.f106677n.statistics;
            if (bookStatisticsEntity == null) {
                Intrinsics.m151734B("statistics");
                bookStatisticsEntity2 = null;
            } else {
                bookStatisticsEntity2 = bookStatisticsEntity;
            }
            readingTimeRepositoryM100797V0 = this.f106677n.m100797V0();
            bookEntity = (BookEntity) this.f106678o.f175969b;
            bookStatisticsRepositoryM100787L0 = this.f106677n.m100787L0();
            filesManagerM100791P0 = this.f106677n.m100791P0();
            databaseHelperM100788M0 = this.f106677n.m100788M0();
            this.f106676m = 3;
            if (ChaptersActivityKt.m100803a(bookStatisticsEntity2, readingTimeRepositoryM100797V0, bookEntity, bookStatisticsRepositoryM100787L0, filesManagerM100791P0, databaseHelperM100788M0, this) == objF) {
                return objF;
            }
        } catch (BookException e3) {
            e3.printStackTrace();
        }
        mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
        c145072 = new C145072(this.f106677n, this.f106678o, null);
        this.f106676m = 4;
        if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, c145072, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
