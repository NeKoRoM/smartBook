package androidx.room.util;

import android.database.Cursor;
import androidx.sqlite.p010db.SupportSQLiteDatabase;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a+\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\n\u001a)\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Landroidx/sqlite/db/SupportSQLiteDatabase;", "database", "", "tableName", "Landroidx/room/util/TableInfo;", "f", "(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)Landroidx/room/util/TableInfo;", "", "Landroidx/room/util/TableInfo$ForeignKey;", "c", "(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)Ljava/util/Set;", "Landroid/database/Cursor;", "cursor", "", "Landroidx/room/util/TableInfo$ForeignKeyWithSequence;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/database/Cursor;)Ljava/util/List;", "", "Landroidx/room/util/TableInfo$Column;", "a", "(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)Ljava/util/Map;", "Landroidx/room/util/TableInfo$Index;", "e", "name", "", "unique", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;Z)Landroidx/room/util/TableInfo$Index;", "room-runtime_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TableInfoKt {
    /* JADX INFO: renamed from: a */
    private static final Map m40641a(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        Cursor cursorMo40338Q1 = supportSQLiteDatabase.mo40338Q1("PRAGMA table_info(`" + str + "`)");
        try {
            if (cursorMo40338Q1.getColumnCount() <= 0) {
                Map mapK = MapsKt.m151206k();
                CloseableKt.m151481a(cursorMo40338Q1, null);
                return mapK;
            }
            int columnIndex = cursorMo40338Q1.getColumnIndex("name");
            int columnIndex2 = cursorMo40338Q1.getColumnIndex("type");
            int columnIndex3 = cursorMo40338Q1.getColumnIndex("notnull");
            int columnIndex4 = cursorMo40338Q1.getColumnIndex("pk");
            int columnIndex5 = cursorMo40338Q1.getColumnIndex("dflt_value");
            Map mapD = MapsKt.m151193d();
            while (cursorMo40338Q1.moveToNext()) {
                String name = cursorMo40338Q1.getString(columnIndex);
                String type = cursorMo40338Q1.getString(columnIndex2);
                boolean z2 = cursorMo40338Q1.getInt(columnIndex3) != 0;
                int i3 = cursorMo40338Q1.getInt(columnIndex4);
                String string = cursorMo40338Q1.getString(columnIndex5);
                Intrinsics.m151743i(name, "name");
                Intrinsics.m151743i(type, "type");
                mapD.put(name, new TableInfo.Column(name, type, z2, i3, string, 2));
            }
            Map mapC = MapsKt.m151192c(mapD);
            CloseableKt.m151481a(cursorMo40338Q1, null);
            return mapC;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursorMo40338Q1, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static final List m40642b(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        List listC = CollectionsKt.m151031c();
        while (cursor.moveToNext()) {
            int i3 = cursor.getInt(columnIndex);
            int i4 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            Intrinsics.m151743i(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            Intrinsics.m151743i(string2, "cursor.getString(toColumnIndex)");
            listC.add(new TableInfo.ForeignKeyWithSequence(i3, i4, string, string2));
        }
        return CollectionsKt.m151115c1(CollectionsKt.m151029a(listC));
    }

    /* JADX INFO: renamed from: c */
    private static final Set m40643c(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        Cursor cursorMo40338Q1 = supportSQLiteDatabase.mo40338Q1("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = cursorMo40338Q1.getColumnIndex("id");
            int columnIndex2 = cursorMo40338Q1.getColumnIndex("seq");
            int columnIndex3 = cursorMo40338Q1.getColumnIndex(C13832nb.f102275Q);
            int columnIndex4 = cursorMo40338Q1.getColumnIndex("on_delete");
            int columnIndex5 = cursorMo40338Q1.getColumnIndex("on_update");
            List listM40642b = m40642b(cursorMo40338Q1);
            cursorMo40338Q1.moveToPosition(-1);
            Set setB = SetsKt.m151239b();
            while (cursorMo40338Q1.moveToNext()) {
                if (cursorMo40338Q1.getInt(columnIndex2) == 0) {
                    int i3 = cursorMo40338Q1.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<TableInfo.ForeignKeyWithSequence> arrayList3 = new ArrayList();
                    for (Object obj : listM40642b) {
                        if (((TableInfo.ForeignKeyWithSequence) obj).getId() == i3) {
                            arrayList3.add(obj);
                        }
                    }
                    for (TableInfo.ForeignKeyWithSequence foreignKeyWithSequence : arrayList3) {
                        arrayList.add(foreignKeyWithSequence.getFrom());
                        arrayList2.add(foreignKeyWithSequence.getTo());
                    }
                    String string = cursorMo40338Q1.getString(columnIndex3);
                    Intrinsics.m151743i(string, "cursor.getString(tableColumnIndex)");
                    String string2 = cursorMo40338Q1.getString(columnIndex4);
                    Intrinsics.m151743i(string2, "cursor.getString(onDeleteColumnIndex)");
                    String string3 = cursorMo40338Q1.getString(columnIndex5);
                    Intrinsics.m151743i(string3, "cursor.getString(onUpdateColumnIndex)");
                    setB.add(new TableInfo.ForeignKey(string, string2, string3, arrayList, arrayList2));
                }
            }
            Set setA = SetsKt.m151238a(setB);
            CloseableKt.m151481a(cursorMo40338Q1, null);
            return setA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursorMo40338Q1, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static final TableInfo.Index m40644d(SupportSQLiteDatabase supportSQLiteDatabase, String str, boolean z2) {
        Cursor cursorMo40338Q1 = supportSQLiteDatabase.mo40338Q1("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorMo40338Q1.getColumnIndex("seqno");
            int columnIndex2 = cursorMo40338Q1.getColumnIndex(BidResponsedEx.KEY_CID);
            int columnIndex3 = cursorMo40338Q1.getColumnIndex("name");
            int columnIndex4 = cursorMo40338Q1.getColumnIndex(CampaignEx.JSON_KEY_DESC);
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorMo40338Q1.moveToNext()) {
                    if (cursorMo40338Q1.getInt(columnIndex2) >= 0) {
                        int i3 = cursorMo40338Q1.getInt(columnIndex);
                        String columnName = cursorMo40338Q1.getString(columnIndex3);
                        String str2 = cursorMo40338Q1.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer numValueOf = Integer.valueOf(i3);
                        Intrinsics.m151743i(columnName, "columnName");
                        treeMap.put(numValueOf, columnName);
                        treeMap2.put(Integer.valueOf(i3), str2);
                    }
                }
                Collection collectionValues = treeMap.values();
                Intrinsics.m151743i(collectionValues, "columnsMap.values");
                List listO1 = CollectionsKt.m151137o1(collectionValues);
                Collection collectionValues2 = treeMap2.values();
                Intrinsics.m151743i(collectionValues2, "ordersMap.values");
                TableInfo.Index index = new TableInfo.Index(str, z2, listO1, CollectionsKt.m151137o1(collectionValues2));
                CloseableKt.m151481a(cursorMo40338Q1, null);
                return index;
            }
            CloseableKt.m151481a(cursorMo40338Q1, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursorMo40338Q1, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private static final Set m40645e(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        Cursor cursorMo40338Q1 = supportSQLiteDatabase.mo40338Q1("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = cursorMo40338Q1.getColumnIndex("name");
            int columnIndex2 = cursorMo40338Q1.getColumnIndex("origin");
            int columnIndex3 = cursorMo40338Q1.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                Set setB = SetsKt.m151239b();
                while (cursorMo40338Q1.moveToNext()) {
                    if (Intrinsics.m151739e("c", cursorMo40338Q1.getString(columnIndex2))) {
                        String name = cursorMo40338Q1.getString(columnIndex);
                        boolean z2 = true;
                        if (cursorMo40338Q1.getInt(columnIndex3) != 1) {
                            z2 = false;
                        }
                        Intrinsics.m151743i(name, "name");
                        TableInfo.Index indexM40644d = m40644d(supportSQLiteDatabase, name, z2);
                        if (indexM40644d == null) {
                            CloseableKt.m151481a(cursorMo40338Q1, null);
                            return null;
                        }
                        setB.add(indexM40644d);
                    }
                }
                Set setA = SetsKt.m151238a(setB);
                CloseableKt.m151481a(cursorMo40338Q1, null);
                return setA;
            }
            CloseableKt.m151481a(cursorMo40338Q1, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(cursorMo40338Q1, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static final TableInfo m40646f(SupportSQLiteDatabase database, String tableName) {
        Intrinsics.m151744j(database, "database");
        Intrinsics.m151744j(tableName, "tableName");
        return new TableInfo(tableName, m40641a(database, tableName), m40643c(database, tableName), m40645e(database, tableName));
    }
}
