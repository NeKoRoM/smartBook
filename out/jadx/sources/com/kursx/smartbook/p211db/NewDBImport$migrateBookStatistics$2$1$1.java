package com.kursx.smartbook.p211db;

import android.database.Cursor;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.table.BookStatisticsEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Landroid/database/Cursor;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.NewDBImport$migrateBookStatistics$2$1$1", m151441f = "NewDBImport.kt", m151442l = {91, 94, 97}, m151443m = "invokeSuspend")
final class NewDBImport$migrateBookStatistics$2$1$1 extends SuspendLambda implements Function2<Cursor, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107690l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f107691m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ NewDBImport f107692n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f107693o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ int f107694p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ int f107695q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ int f107696r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ int f107697s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ int f107698t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ int f107699u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ int f107700v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NewDBImport$migrateBookStatistics$2$1$1(NewDBImport newDBImport, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, Continuation continuation) {
        super(2, continuation);
        this.f107692n = newDBImport;
        this.f107693o = i3;
        this.f107694p = i4;
        this.f107695q = i5;
        this.f107696r = i6;
        this.f107697s = i7;
        this.f107698t = i8;
        this.f107699u = i9;
        this.f107700v = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NewDBImport$migrateBookStatistics$2$1$1 newDBImport$migrateBookStatistics$2$1$1 = new NewDBImport$migrateBookStatistics$2$1$1(this.f107692n, this.f107693o, this.f107694p, this.f107695q, this.f107696r, this.f107697s, this.f107698t, this.f107699u, this.f107700v, continuation);
        newDBImport$migrateBookStatistics$2$1$1.f107691m = obj;
        return newDBImport$migrateBookStatistics$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Cursor cursor, Continuation continuation) {
        return ((NewDBImport$migrateBookStatistics$2$1$1) create(cursor, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BookStatisticsEntity bookStatisticsEntity;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107690l;
        if (i3 != 0) {
            if (i3 == 1) {
                bookStatisticsEntity = (BookStatisticsEntity) this.f107691m;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2 && i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        Cursor cursor = (Cursor) this.f107691m;
        bookStatisticsEntity = new BookStatisticsEntity();
        int i4 = this.f107693o;
        int i5 = this.f107694p;
        int i6 = this.f107695q;
        int i7 = this.f107696r;
        int i8 = this.f107697s;
        int i9 = this.f107698t;
        int i10 = this.f107699u;
        int i11 = this.f107700v;
        bookStatisticsEntity.m101738q(cursor.getString(i4));
        bookStatisticsEntity.m101746y(cursor.getInt(i5));
        bookStatisticsEntity.m101742u(cursor.getInt(i6));
        bookStatisticsEntity.m101741t(cursor.getInt(i7));
        bookStatisticsEntity.m101740s(cursor.getInt(i8));
        bookStatisticsEntity.m101737p(cursor.getInt(i9));
        bookStatisticsEntity.m101739r(cursor.getInt(i10) == 1);
        bookStatisticsEntity.m101745x(cursor.getInt(i11) == 1);
        BookStatisticsRepository bookStatisticsRepository = this.f107692n.bookStatisticsRepository;
        String fileName = bookStatisticsEntity.getFileName();
        this.f107691m = bookStatisticsEntity;
        this.f107690l = 1;
        obj = bookStatisticsRepository.m101558k(fileName, this);
        if (obj == objF) {
            return objF;
        }
        BookStatisticsEntity bookStatisticsEntity2 = (BookStatisticsEntity) obj;
        if (bookStatisticsEntity2 == null) {
            BookStatisticsRepository bookStatisticsRepository2 = this.f107692n.bookStatisticsRepository;
            this.f107691m = null;
            this.f107690l = 2;
            if (bookStatisticsRepository2.m101560m(bookStatisticsEntity, this) == objF) {
                return objF;
            }
        } else if (bookStatisticsEntity2.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String() < bookStatisticsEntity.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String()) {
            bookStatisticsEntity.m101747z(bookStatisticsEntity2.getCom.kursx.smartbook.db.model.BaseEntity.ID java.lang.String());
            BookStatisticsRepository bookStatisticsRepository3 = this.f107692n.bookStatisticsRepository;
            this.f107691m = null;
            this.f107690l = 3;
            if (bookStatisticsRepository3.m101562p(bookStatisticsEntity, this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
