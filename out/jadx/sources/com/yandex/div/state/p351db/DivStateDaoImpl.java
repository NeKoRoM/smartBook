package com.yandex.div.state.p351db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.internal.Assert;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\n \b*\u0004\u0018\u00010\u00070\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\n \b*\u0004\u0018\u00010\u00070\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\f\u001a\u0004\u0018\u00010\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\r*\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\"¨\u0006$"}, m150671d2 = {"Lcom/yandex/div/state/db/DivStateDaoImpl;", "Lcom/yandex/div/state/db/DivStateDao;", "Landroid/database/sqlite/SQLiteDatabase;", "writableDatabase", "<init>", "(Landroid/database/sqlite/SQLiteDatabase;)V", "Landroid/database/Cursor;", "", "kotlin.jvm.PlatformType", "l", "(Landroid/database/Cursor;)Ljava/lang/String;", "m", C13832nb.f102296q, "", "j", "(Landroid/database/Cursor;)V", "Lkotlin/Function0;", "block", "o", "(Landroid/database/sqlite/SQLiteDatabase;Lkotlin/jvm/functions/Function0;)V", "Lcom/yandex/div/state/db/DivStateEntity;", "state", "a", "(Lcom/yandex/div/state/db/DivStateEntity;)V", "cardId", "c", "(Ljava/lang/String;)V", "", "timestamp", CampaignEx.JSON_KEY_AD_K, "(J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/database/sqlite/SQLiteDatabase;", "Landroid/database/sqlite/SQLiteStatement;", "Landroid/database/sqlite/SQLiteStatement;", "upsertStatement", "div-states_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivStateDaoImpl implements DivStateDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SQLiteDatabase writableDatabase;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SQLiteStatement upsertStatement;

    public DivStateDaoImpl(SQLiteDatabase writableDatabase) {
        Intrinsics.m151744j(writableDatabase, "writableDatabase");
        this.writableDatabase = writableDatabase;
        if (writableDatabase.isReadOnly()) {
            Assert.m123222k(DivStateDaoImpl.class.getName() + " require writable database!");
        }
        SQLiteStatement sQLiteStatementCompileStatement = writableDatabase.compileStatement("INSERT OR REPLACE INTO `div_card_states` (`card_id`,`path`,`state_id`,`modification_time`) VALUES (?,?,?,?)");
        Intrinsics.m151743i(sQLiteStatementCompileStatement, "writableDatabase.compile…QL_UPSERT_QUERY_TEMPLATE)");
        this.upsertStatement = sQLiteStatementCompileStatement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m124242j(Cursor cursor) {
        cursor.moveToLast();
        cursor.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final String m124243l(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndexOrThrow("path"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final String m124244m(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndexOrThrow("state_id"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final String m124245n(Cursor cursor) {
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow("state_id");
        if (cursor.isNull(columnIndexOrThrow)) {
            return null;
        }
        return cursor.getString(columnIndexOrThrow);
    }

    /* JADX INFO: renamed from: o */
    private final void m124246o(SQLiteDatabase sQLiteDatabase, Function0 function0) {
        sQLiteDatabase.beginTransaction();
        try {
            function0.invoke();
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    @Override // com.yandex.div.state.p351db.DivStateDao
    /* JADX INFO: renamed from: a */
    public void mo124233a(final DivStateEntity state) {
        Intrinsics.m151744j(state, "state");
        m124246o(this.writableDatabase, new Function0<Unit>() { // from class: com.yandex.div.state.db.DivStateDaoImpl$updateState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168517invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168517invoke() {
                this.f136407g.upsertStatement.bindString(1, state.getCardId());
                this.f136407g.upsertStatement.bindString(2, state.getPath());
                this.f136407g.upsertStatement.bindString(3, state.getStateId());
                this.f136407g.upsertStatement.bindString(4, String.valueOf(state.getModificationTime()));
                this.f136407g.upsertStatement.execute();
                this.f136407g.upsertStatement.clearBindings();
            }
        });
    }

    @Override // com.yandex.div.state.p351db.DivStateDao
    /* JADX INFO: renamed from: b */
    public void mo124234b(final String cardId) {
        Intrinsics.m151744j(cardId, "cardId");
        m124246o(this.writableDatabase, new Function0<Unit>() { // from class: com.yandex.div.state.db.DivStateDaoImpl$deleteCardRootState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168513invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168513invoke() {
                DivStateDaoImpl divStateDaoImpl = this.f136397g;
                Cursor cursorRawQuery = divStateDaoImpl.writableDatabase.rawQuery("DELETE FROM div_card_states WHERE card_id=? AND path='/'", new String[]{cardId});
                Intrinsics.m151743i(cursorRawQuery, "writableDatabase.rawQuer…yOf(cardId)\n            )");
                divStateDaoImpl.m124242j(cursorRawQuery);
            }
        });
    }

    @Override // com.yandex.div.state.p351db.DivStateDao
    /* JADX INFO: renamed from: c */
    public void mo124235c(final String cardId) {
        Intrinsics.m151744j(cardId, "cardId");
        m124246o(this.writableDatabase, new Function0<Unit>() { // from class: com.yandex.div.state.db.DivStateDaoImpl$deleteByCardId$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168512invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168512invoke() {
                DivStateDaoImpl divStateDaoImpl = this.f136395g;
                Cursor cursorRawQuery = divStateDaoImpl.writableDatabase.rawQuery("DELETE FROM div_card_states WHERE card_id=?", new String[]{cardId});
                Intrinsics.m151743i(cursorRawQuery, "writableDatabase.rawQuer…yOf(cardId)\n            )");
                divStateDaoImpl.m124242j(cursorRawQuery);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public void m124247k(final long timestamp) {
        m124246o(this.writableDatabase, new Function0<Unit>() { // from class: com.yandex.div.state.db.DivStateDaoImpl$deleteModifiedBefore$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168514invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168514invoke() {
                DivStateDaoImpl divStateDaoImpl = this.f136399g;
                Cursor cursorRawQuery = divStateDaoImpl.writableDatabase.rawQuery("DELETE FROM div_card_states WHERE modification_time < ?", new String[]{String.valueOf(timestamp)});
                Intrinsics.m151743i(cursorRawQuery, "writableDatabase.rawQuer…toString())\n            )");
                divStateDaoImpl.m124242j(cursorRawQuery);
            }
        });
    }
}
