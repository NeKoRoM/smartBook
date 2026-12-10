package com.kursx.smartbook.p211db.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.kursx.smartbook.p211db.model.EnWord;
import com.kursx.smartbook.p211db.model.PairWord;
import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/db/dao/SBRelDao;", "Lcom/kursx/smartbook/db/dao/RelDao;", "Landroid/database/sqlite/SQLiteDatabase;", "database", "<init>", "(Landroid/database/sqlite/SQLiteDatabase;)V", "", "query", "", "Lcom/kursx/smartbook/db/model/PairWord;", "f", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/kursx/smartbook/db/dao/WordsDao;", "wordsDao", "", "a", "(Lcom/kursx/smartbook/db/dao/WordsDao;)V", "data", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/db/model/PairWord;)V", "Lcom/kursx/smartbook/db/model/EnWord;", "enWord", "e", "(Lcom/kursx/smartbook/db/model/EnWord;)Ljava/util/List;", "c", "Landroid/database/sqlite/SQLiteDatabase;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SBRelDao implements RelDao {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SQLiteDatabase database;

    public SBRelDao(SQLiteDatabase database) {
        Intrinsics.m151744j(database, "database");
        this.database = database;
    }

    /* JADX INFO: renamed from: f */
    private final List m101467f(String query) {
        Cursor cursorRawQuery = this.database.rawQuery(query, null);
        try {
            Intrinsics.m151741g(cursorRawQuery);
            List listM108737i = ExtensionsKt.m108737i(cursorRawQuery, new Function1() { // from class: com.kursx.smartbook.db.dao.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SBRelDao.m101468g((Cursor) obj);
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
    public static final PairWord m101468g(Cursor map) {
        Intrinsics.m151744j(map, "$this$map");
        return new PairWord(map);
    }

    @Override // com.kursx.smartbook.p211db.dao.RelDao
    /* JADX INFO: renamed from: a */
    public void mo101465a(WordsDao wordsDao) {
        Intrinsics.m151744j(wordsDao, "wordsDao");
        this.database.execSQL("DELETE FROM pairword WHERE english NOT IN (SELECT _id FROM enword) OR russian NOT IN (SELECT _id FROM ruword);");
        this.database.execSQL("DELETE FROM ruword WHERE _id NOT IN (SELECT russian FROM pairword);");
        this.database.execSQL("DELETE FROM enword WHERE _id NOT IN (SELECT english FROM pairword);");
    }

    /* JADX INFO: renamed from: c */
    public final void m101469c(PairWord data) {
        Intrinsics.m151744j(data, "data");
        ContentValues contentValues = new ContentValues();
        contentValues.put("english", Integer.valueOf(data.getEnglish().getId()));
        contentValues.put("russian", Integer.valueOf(data.getRussian().getId()));
        contentValues.put("context", data.getContext());
        data.setId((int) this.database.insert("pairword", null, contentValues));
    }

    /* JADX INFO: renamed from: d */
    public void m101470d(PairWord data) {
        Intrinsics.m151744j(data, "data");
        this.database.execSQL("DELETE FROM pairword WHERE _id = " + data.getId() + Word.TAGS_SPLITTER);
    }

    /* JADX INFO: renamed from: e */
    public List m101471e(EnWord enWord) {
        Intrinsics.m151744j(enWord, "enWord");
        List<PairWord> listM101467f = m101467f("SELECT * FROM pairword WHERE english = " + enWord.getId() + Word.TAGS_SPLITTER);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM101467f, 10));
        for (PairWord pairWord : listM101467f) {
            pairWord.setEnglish(enWord);
            arrayList.add(pairWord);
        }
        return arrayList;
    }
}
