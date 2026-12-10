package com.kursx.smartbook.p211db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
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

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.OldDBImport$migrateTime$2", m151441f = "OldDBImport.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class OldDBImport$migrateTime$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f107739l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OldDBImport f107740m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OldDBImport$migrateTime$2(OldDBImport oldDBImport, Continuation continuation) {
        super(2, continuation);
        this.f107740m = oldDBImport;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m101386i(Cursor cursor, int i3, int i4, int i5, OldDBImport oldDBImport, Ref.IntRef intRef, Cursor cursor2) {
        String str;
        String[] strArr = {cursor.getString(i3), String.valueOf(cursor.getInt(i4))};
        Intrinsics.m151741g(cursor);
        String string = cursor.isNull(i5) ? null : cursor.getString(i5);
        SQLiteDatabase sQLiteDatabase = oldDBImport.database;
        String str2 = "null";
        if (string == null) {
            str = "null";
        } else {
            str = "'" + strArr[2] + "'";
        }
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM daytime WHERE date = ? AND time = ? AND book = " + str + Word.TAGS_SPLITTER, strArr);
        try {
            cursorRawQuery.moveToFirst();
            int i6 = cursorRawQuery.getInt(0);
            CloseableKt.m151481a(cursorRawQuery, null);
            if (i6 == 0) {
                SQLiteDatabase sQLiteDatabase2 = oldDBImport.database;
                if (string != null) {
                    str2 = "'" + strArr[2] + "'";
                }
                sQLiteDatabase2.execSQL("INSERT INTO daytime (date, time, book) VALUES (?, ?, " + str2 + ")", strArr);
                int i7 = intRef.f175967b;
                String str3 = strArr[1];
                Intrinsics.m151741g(str3);
                intRef.f175967b = i7 + Integer.parseInt(str3);
            }
            return Unit.f175455a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OldDBImport$migrateTime$2(this.f107740m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OldDBImport$migrateTime$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107739l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        final Ref.IntRef intRef = new Ref.IntRef();
        final Cursor cursorRawQuery = this.f107740m.getReadableDatabase().rawQuery("SELECT * FROM daytime", null);
        final OldDBImport oldDBImport = this.f107740m;
        try {
            final int columnIndex = cursorRawQuery.getColumnIndex("date");
            final int columnIndex2 = cursorRawQuery.getColumnIndex("time");
            final int columnIndex3 = cursorRawQuery.getColumnIndex("book");
            Intrinsics.m151741g(cursorRawQuery);
            ExtensionsKt.m108737i(cursorRawQuery, new Function1() { // from class: com.kursx.smartbook.db.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return OldDBImport$migrateTime$2.m101386i(cursorRawQuery, columnIndex, columnIndex2, columnIndex3, oldDBImport, intRef, (Cursor) obj2);
                }
            });
            CloseableKt.m151481a(cursorRawQuery, null);
            Preferences preferences = this.f107740m.prefs;
            SBKey.READ_TIME read_time = SBKey.READ_TIME.f112654c;
            int iM104944e = preferences.m104944e(read_time, 0);
            if (iM104944e <= intRef.f175967b) {
                return "";
            }
            this.f107740m.prefs.m104929A(read_time, iM104944e - intRef.f175967b);
            return "";
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursorRawQuery, th);
                throw th2;
            }
        }
    }
}
