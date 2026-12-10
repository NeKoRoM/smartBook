package com.kursx.smartbook.p211db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.applovin.sdk.AppLovinEventTypes;
import com.kursx.smartbook.p211db.dao.BooksDaoImpl;
import com.kursx.smartbook.p211db.dao.LangsDao;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.OldDBImport$migrateBooks$2", m151441f = "OldDBImport.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class OldDBImport$migrateBooks$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f107736l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OldDBImport f107737m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function1 f107738n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OldDBImport$migrateBooks$2(OldDBImport oldDBImport, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f107737m = oldDBImport;
        this.f107738n = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final BookEntity m101384i(LangsDao langsDao, Cursor cursor, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, Cursor cursor2) {
        BooksDaoImpl.Companion companion = BooksDaoImpl.INSTANCE;
        Intrinsics.m151741g(cursor);
        return companion.m101457a(langsDao, cursor, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OldDBImport$migrateBooks$2(this.f107737m, this.f107738n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OldDBImport$migrateBooks$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Cursor cursor;
        Ref.IntRef intRef;
        IntrinsicsKt.m151432f();
        if (this.f107736l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Ref.IntRef intRef2 = new Ref.IntRef();
        SQLiteDatabase readableDatabase = this.f107737m.getReadableDatabase();
        Intrinsics.m151743i(readableDatabase, "getReadableDatabase(...)");
        final LangsDao langsDao = new LangsDao(readableDatabase);
        final Cursor cursorRawQuery = this.f107737m.getReadableDatabase().rawQuery("SELECT * FROM book", null);
        OldDBImport oldDBImport = this.f107737m;
        Function1 function1 = this.f107738n;
        try {
            final int columnIndex = cursorRawQuery.getColumnIndex(BaseEntity.f107935ID);
            final int columnIndex2 = cursorRawQuery.getColumnIndex("language");
            final int columnIndex3 = cursorRawQuery.getColumnIndex("translation");
            final int columnIndex4 = cursorRawQuery.getColumnIndex("english_name");
            final int columnIndex5 = cursorRawQuery.getColumnIndex("author");
            final int columnIndex6 = cursorRawQuery.getColumnIndex("config");
            final int columnIndex7 = cursorRawQuery.getColumnIndex("hash");
            final int columnIndex8 = cursorRawQuery.getColumnIndex("thumbnail");
            final int columnIndex9 = cursorRawQuery.getColumnIndex("premium");
            final int columnIndex10 = cursorRawQuery.getColumnIndex("version");
            final int columnIndex11 = cursorRawQuery.getColumnIndex("used");
            final int columnIndex12 = cursorRawQuery.getColumnIndex("wrapped");
            final int columnIndex13 = cursorRawQuery.getColumnIndex("offline");
            final int columnIndex14 = cursorRawQuery.getColumnIndex("filename");
            final int columnIndex15 = cursorRawQuery.getColumnIndex("encoding");
            final int columnIndex16 = cursorRawQuery.getColumnIndex("splitter");
            final int columnIndex17 = cursorRawQuery.getColumnIndex(AppLovinEventTypes.USER_COMPLETED_LEVEL);
            Intrinsics.m151741g(cursorRawQuery);
            Ref.IntRef intRef3 = intRef2;
            try {
                cursor = cursorRawQuery;
                try {
                    for (BookEntity bookEntity : ExtensionsKt.m108737i(cursor, new Function1() { // from class: com.kursx.smartbook.db.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OldDBImport$migrateBooks$2.m101384i(langsDao, cursorRawQuery, columnIndex, columnIndex2, columnIndex3, columnIndex4, columnIndex5, columnIndex6, columnIndex7, columnIndex8, columnIndex9, columnIndex10, columnIndex11, columnIndex12, columnIndex13, columnIndex14, columnIndex15, columnIndex16, columnIndex17, (Cursor) obj2);
                        }
                    })) {
                        if (oldDBImport.booksDao.mo101436b(bookEntity.getFilename()) == null && ((Boolean) function1.invoke(bookEntity.getFilename())).booleanValue()) {
                            oldDBImport.booksDao.mo101449o(bookEntity);
                            intRef = intRef3;
                            intRef.f175967b++;
                        } else {
                            intRef = intRef3;
                        }
                        intRef3 = intRef;
                    }
                    Ref.IntRef intRef4 = intRef3;
                    Unit unit = Unit.f175455a;
                    CloseableKt.m151481a(cursor, null);
                    return "Added books: " + intRef4.f175967b;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.m151481a(cursor, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                cursor = cursorRawQuery;
            }
        } catch (Throwable th5) {
            th = th5;
            cursor = cursorRawQuery;
        }
    }
}
