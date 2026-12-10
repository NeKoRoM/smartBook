package com.kursx.smartbook.p211db.dao.p212sb;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.kursx.smartbook.p211db.dao.RuDao;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.p211db.model.RuWord;
import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.sql.SQLException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0014\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/db/dao/sb/SBRuDao;", "Lcom/kursx/smartbook/db/dao/RuDao;", "Landroid/database/sqlite/SQLiteDatabase;", "database", "<init>", "(Landroid/database/sqlite/SQLiteDatabase;)V", "", "query", "", "Lcom/kursx/smartbook/db/model/RuWord;", "f", "(Ljava/lang/String;)Ljava/util/List;", "data", "", "e", "(Lcom/kursx/smartbook/db/model/RuWord;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "", "id", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Lcom/kursx/smartbook/db/model/RuWord;", "a", "Landroid/database/sqlite/SQLiteDatabase;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SBRuDao implements RuDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SQLiteDatabase database;

    public SBRuDao(SQLiteDatabase database) {
        Intrinsics.m151744j(database, "database");
        this.database = database;
    }

    /* JADX INFO: renamed from: f */
    private final List m101490f(String query) {
        final Cursor cursorRawQuery = this.database.rawQuery(query, null);
        try {
            final int columnIndex = cursorRawQuery.getColumnIndex(BaseEntity.f107935ID);
            final int columnIndex2 = cursorRawQuery.getColumnIndex("part_of_speech");
            final int columnIndex3 = cursorRawQuery.getColumnIndex("word");
            final int columnIndex4 = cursorRawQuery.getColumnIndex("added");
            final int columnIndex5 = cursorRawQuery.getColumnIndex("tags");
            Intrinsics.m151741g(cursorRawQuery);
            List listM108737i = ExtensionsKt.m108737i(cursorRawQuery, new Function1() { // from class: com.kursx.smartbook.db.dao.sb.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SBRuDao.m101491g(cursorRawQuery, columnIndex3, columnIndex2, columnIndex5, columnIndex, columnIndex4, (Cursor) obj);
                }
            });
            CloseableKt.m151481a(cursorRawQuery, null);
            return listM108737i;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursorRawQuery, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final RuWord m101491g(Cursor cursor, int i3, int i4, int i5, int i6, int i7, Cursor map) {
        Intrinsics.m151744j(map, "$this$map");
        String string = cursor.getString(i3);
        Intrinsics.m151743i(string, "getString(...)");
        int i8 = cursor.getInt(i4);
        String string2 = cursor.getString(i5);
        List listO0 = string2 != null ? StringsKt.m157995O0(string2, new String[]{Word.TAGS_SPLITTER}, false, 0, 6, null) : null;
        if (listO0 == null) {
            listO0 = CollectionsKt.m151042n();
        }
        RuWord ruWord = new RuWord(string, i8, listO0);
        ruWord.setId(cursor.getInt(i6));
        ruWord.setAdded(cursor.getString(i7));
        return ruWord;
    }

    /* JADX INFO: renamed from: b */
    public final void m101492b(RuWord data) {
        Intrinsics.m151744j(data, "data");
        ContentValues contentValues = new ContentValues();
        contentValues.put("word", data.getWord());
        contentValues.put("part_of_speech", Integer.valueOf(data.getPartOfSpeechIndex()));
        contentValues.put("tags", data.getTags());
        contentValues.put("added", data.getAdded());
        try {
            data.setId((int) this.database.insert("ruword", null, contentValues));
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m101493c(RuWord data) {
        Intrinsics.m151744j(data, "data");
        this.database.execSQL("DELETE FROM ruword WHERE _id = " + data.getId() + Word.TAGS_SPLITTER);
    }

    /* JADX INFO: renamed from: d */
    public final RuWord m101494d(int id) {
        try {
            return (RuWord) CollectionsKt.m151152w0(m101490f("SELECT * FROM ruword WHERE _id = " + id + Word.TAGS_SPLITTER));
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m101495e(RuWord data) {
        Intrinsics.m151744j(data, "data");
        RuWord ruWordM101494d = m101494d(data.getId());
        if (ruWordM101494d == null) {
            return;
        }
        data.setPartOfSpeechIndex(ruWordM101494d.getPartOfSpeechIndex());
        data.setWord(ruWordM101494d.getWord());
        data.setAdded(ruWordM101494d.getAdded());
        data.setTags(ruWordM101494d.getTags());
    }
}
