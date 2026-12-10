package com.json;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.kursx.smartbook.p211db.model.Word;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.s9 */
/* JADX INFO: loaded from: classes11.dex */
public class C14015s9 extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    private static C13978r9 f102984a = new C13978r9();

    public C14015s9(Context context) {
        super(context, "reports", (SQLiteDatabase.CursorFactory) null, 1);
    }

    /* JADX INFO: renamed from: a */
    public static Cursor m97841a(int i3) throws Throwable {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase sQLiteDatabaseM97702a = f102984a.m97702a(new C14015s9(C13582i9.m95343d().m95344a()));
            try {
                Cursor cursorRawQuery = sQLiteDatabaseM97702a.rawQuery("SELECT * FROM REPORTSWHERE id= " + i3 + Word.TAGS_SPLITTER, null);
                sQLiteDatabaseM97702a.close();
                return cursorRawQuery;
            } catch (Throwable th) {
                th = th;
                sQLiteDatabase = sQLiteDatabaseM97702a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m97842a() {
        SQLiteDatabase sQLiteDatabaseM97703a = null;
        try {
            sQLiteDatabaseM97703a = f102984a.m97703a(true, new C14015s9(C13582i9.m95343d().m95344a()));
            sQLiteDatabaseM97703a.execSQL("DELETE FROM REPORTS WHERE id >= 0;");
            sQLiteDatabaseM97703a.close();
        } catch (Throwable th) {
            if (sQLiteDatabaseM97703a != null) {
                sQLiteDatabaseM97703a.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m97843a(C14210wb c14210wb) throws Throwable {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase sQLiteDatabaseM97703a = f102984a.m97703a(true, new C14015s9(C13582i9.m95343d().m95344a()));
            try {
                sQLiteDatabaseM97703a.beginTransaction();
                ContentValues contentValues = new ContentValues();
                String strM98765e = c14210wb.m98765e();
                String strM98762b = c14210wb.m98762b();
                String strM98764d = c14210wb.m98764d();
                contentValues.put("stack_trace", strM98765e);
                contentValues.put("crash_date", strM98762b);
                contentValues.put("crashType", strM98764d);
                sQLiteDatabaseM97703a.insert("REPORTS", null, contentValues);
                sQLiteDatabaseM97703a.setTransactionSuccessful();
                sQLiteDatabaseM97703a.endTransaction();
                sQLiteDatabaseM97703a.close();
            } catch (Throwable th) {
                th = th;
                sQLiteDatabase = sQLiteDatabaseM97703a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                    sQLiteDatabase.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C14210wb m97844b(int i3) throws Throwable {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase sQLiteDatabaseM97702a = f102984a.m97702a(new C14015s9(C13582i9.m95343d().m95344a()));
            try {
                Cursor cursorRawQuery = sQLiteDatabaseM97702a.rawQuery("SELECT * FROM REPORTSWHERE id= " + i3 + Word.TAGS_SPLITTER, null);
                int i4 = cursorRawQuery.getInt(0);
                String string = cursorRawQuery.getString(1);
                String string2 = cursorRawQuery.getString(2);
                String string3 = cursorRawQuery.getString(3);
                cursorRawQuery.close();
                C14210wb c14210wb = new C14210wb(i4, string, string2, string3);
                sQLiteDatabaseM97702a.close();
                return c14210wb;
            } catch (Throwable th) {
                th = th;
                sQLiteDatabase = sQLiteDatabaseM97702a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static List<C14210wb> m97845b() {
        C14015s9 c14015s9 = new C14015s9(C13582i9.m95343d().m95344a());
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase sQLiteDatabaseM97702a = f102984a.m97702a(c14015s9);
            try {
                Cursor cursorRawQuery = sQLiteDatabaseM97702a.rawQuery("SELECT * FROM REPORTS ;", null);
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        arrayList.add(new C14210wb(cursorRawQuery.getInt(0), cursorRawQuery.getString(1), cursorRawQuery.getString(2), cursorRawQuery.getString(3)));
                    } while (cursorRawQuery.moveToNext());
                }
                cursorRawQuery.close();
                sQLiteDatabaseM97702a.close();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                sQLiteDatabase = sQLiteDatabaseM97702a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Cursor m97846c() throws Throwable {
        C14015s9 c14015s9 = new C14015s9(C13582i9.m95343d().m95344a());
        new ArrayList();
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase sQLiteDatabaseM97702a = f102984a.m97702a(c14015s9);
            try {
                Cursor cursorRawQuery = sQLiteDatabaseM97702a.rawQuery("SELECT * FROM REPORTS;", null);
                sQLiteDatabaseM97702a.close();
                return cursorRawQuery;
            } catch (Throwable th) {
                th = th;
                sQLiteDatabase = sQLiteDatabaseM97702a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS REPORTS(id INTEGER PRIMARY KEY AUTOINCREMENT , stack_trace TEXT NOT NULL, crash_date TEXT NOT NULL,crashType TEXT NOT NULL );");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
    }
}
