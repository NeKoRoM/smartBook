package com.kursx.smartbook.p211db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.json.C12918ad;
import com.kursx.smartbook.p211db.dao.p212sb.SBWordsDao;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.p211db.model.EnWord;
import com.kursx.smartbook.p211db.model.PairWord;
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
import kotlin.p400io.CloseableKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.OldDBImport$migrateWords$2", m151441f = "OldDBImport.kt", m151442l = {}, m151443m = "invokeSuspend")
final class OldDBImport$migrateWords$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f107741l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OldDBImport f107742m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OldDBImport$migrateWords$2(OldDBImport oldDBImport, Continuation continuation) {
        super(2, continuation);
        this.f107742m = oldDBImport;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m101388i(SBWordsDao sBWordsDao, Cursor cursor, int i3, int i4, int i5, int i6, int i7, int i8, int i9, OldDBImport oldDBImport, Ref.IntRef intRef, Ref.IntRef intRef2, Cursor cursor2) {
        Intrinsics.m151741g(cursor);
        EnWord enWordM101516z = sBWordsDao.m101516z(cursor, i3, i4, i5, i6, i7, i8, i9);
        sBWordsDao.m101505D(enWordM101516z);
        EnWord enWordM101503A = oldDBImport.dbWordsDao.m101503A(enWordM101516z.getLang(), enWordM101516z.getWord(), enWordM101516z.getPartOfSpeechIndex());
        if (enWordM101503A == null) {
            oldDBImport.dbWordsDao.m101509r(enWordM101516z);
            intRef.f175967b++;
        } else {
            if (enWordM101503A.getAdded().compareTo(enWordM101516z.getAdded()) >= 0) {
                return Unit.f175455a;
            }
            oldDBImport.dbWordsDao.m101510s(enWordM101503A);
            oldDBImport.dbWordsDao.m101509r(enWordM101516z);
            intRef2.f175967b++;
        }
        for (PairWord pairWord : enWordM101516z.getWordPairs()) {
            oldDBImport.dbWordsDao.getRuDao().m101492b(pairWord.getRussian());
            oldDBImport.dbWordsDao.getRelDao().m101469c(new PairWord(pairWord.getEnglish(), pairWord.getRussian(), pairWord.getContext()));
        }
        return Unit.f175455a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OldDBImport$migrateWords$2(this.f107742m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OldDBImport$migrateWords$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Cursor cursor;
        IntrinsicsKt.m151432f();
        if (this.f107741l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        SQLiteDatabase readableDatabase = this.f107742m.getReadableDatabase();
        Intrinsics.m151743i(readableDatabase, "getReadableDatabase(...)");
        final SBWordsDao sBWordsDao = new SBWordsDao(readableDatabase);
        final Cursor cursorRawQuery = this.f107742m.getReadableDatabase().rawQuery("SELECT * FROM enword", null);
        final OldDBImport oldDBImport = this.f107742m;
        try {
            final int columnIndex = cursorRawQuery.getColumnIndex(BaseEntity.f107935ID);
            final int columnIndex2 = cursorRawQuery.getColumnIndex("part_of_speech");
            final int columnIndex3 = cursorRawQuery.getColumnIndex("word");
            final int columnIndex4 = cursorRawQuery.getColumnIndex("added");
            final int columnIndex5 = cursorRawQuery.getColumnIndex("tags");
            final int columnIndex6 = cursorRawQuery.getColumnIndex(C12918ad.f95477p);
            final int columnIndex7 = cursorRawQuery.getColumnIndex("en_transcription");
            Intrinsics.m151741g(cursorRawQuery);
            try {
                cursor = cursorRawQuery;
                try {
                    ExtensionsKt.m108737i(cursor, new Function1() { // from class: com.kursx.smartbook.db.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return OldDBImport$migrateWords$2.m101388i(sBWordsDao, cursorRawQuery, columnIndex, columnIndex2, columnIndex3, columnIndex4, columnIndex5, columnIndex6, columnIndex7, oldDBImport, intRef, intRef2, (Cursor) obj2);
                        }
                    });
                    CloseableKt.m151481a(cursor, null);
                    return "Added words: " + intRef.f175967b + "\nUpdated words: " + intRef2.f175967b;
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
