package com.bytedance.sdk.openadsdk.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.adexpress.YFl.p117Sg.C5991Sg;
import com.bytedance.sdk.openadsdk.AlY.C6226EH;
import com.bytedance.sdk.openadsdk.AlY.C6227GA;
import com.bytedance.sdk.openadsdk.VOe.C6282Sg;
import com.bytedance.sdk.openadsdk.core.p168eT.YFl.C6698tN;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.vc */
/* JADX INFO: loaded from: classes5.dex */
public class C6821vc {

    /* JADX INFO: renamed from: tN */
    private static final Object f67057tN = new Object();

    /* JADX INFO: renamed from: Sg */
    private Context f67058Sg;
    private tN YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.vc$Sg */
    /* JADX INFO: loaded from: classes8.dex */
    private class Sg extends AbstractCursor {
        private Sg() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i3) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i3) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i3) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i3) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i3) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i3) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i3) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.vc$YFl */
    /* JADX INFO: loaded from: classes10.dex */
    private class YFl extends SQLiteOpenHelper {
        final Context YFl;

        public YFl(Context context) {
            super(context, "ttopensdk.db", (SQLiteDatabase.CursorFactory) null, 11);
            this.YFl = context;
        }

        private ArrayList<String> AlY(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> arrayList = new ArrayList<>();
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
                if (cursorRawQuery != null) {
                    while (cursorRawQuery.moveToNext()) {
                        String string = cursorRawQuery.getString(0);
                        if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                            arrayList.add(string);
                        }
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Exception unused) {
                if (cursorRawQuery != null) {
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: Sg */
        private void m59739Sg(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(C6698tN.AlY());
        }

        private void YFl(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.AlY.AlY.m57820Sg());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.AlY.NjR.AlY());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.AlY.pDU.m57898Sg());
            sQLiteDatabase.execSQL(C6227GA.m57841Sg());
        }

        private void YFl(SQLiteDatabase sQLiteDatabase, Context context) {
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.AlY.AlY.YFl());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.AlY.NjR.m57842tN());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.AlY.pDU.YFl());
            sQLiteDatabase.execSQL(C6227GA.YFl());
            sQLiteDatabase.execSQL(C6282Sg.YFl());
            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.AlY.rkt.m57902tN());
            sQLiteDatabase.execSQL(C5991Sg.m57021tN());
            sQLiteDatabase.execSQL(C6698tN.m59132tN());
            sQLiteDatabase.execSQL(C6226EH.YFl());
        }

        /* JADX INFO: renamed from: tN */
        private void m59740tN(SQLiteDatabase sQLiteDatabase) {
            ArrayList<String> arrayListAlY = AlY(sQLiteDatabase);
            if (arrayListAlY == null || arrayListAlY.size() <= 0) {
                return;
            }
            Iterator<String> it = arrayListAlY.iterator();
            while (it.hasNext()) {
                sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                YFl(sQLiteDatabase, this.YFl);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.YoT.YFl("DBHelper", th.getMessage());
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
            if (i3 > i4) {
                try {
                    m59740tN(sQLiteDatabase);
                    YFl(sQLiteDatabase, C6821vc.this.f67058Sg);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg(th.getMessage());
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0024 A[Catch: all -> 0x0006, TryCatch #1 {all -> 0x0006, blocks: (B:3:0x0002, B:5:0x0008, B:6:0x0011, B:8:0x0015, B:9:0x0019, B:10:0x0024, B:11:0x002f, B:12:0x003a, B:13:0x0043), top: B:23:0x0002 }] */
        /* JADX WARN: Code duplicated, block: B:11:0x002f A[Catch: all -> 0x0006, TryCatch #1 {all -> 0x0006, blocks: (B:3:0x0002, B:5:0x0008, B:6:0x0011, B:8:0x0015, B:9:0x0019, B:10:0x0024, B:11:0x002f, B:12:0x003a, B:13:0x0043), top: B:23:0x0002 }] */
        /* JADX WARN: Code duplicated, block: B:12:0x003a A[Catch: all -> 0x0006, TryCatch #1 {all -> 0x0006, blocks: (B:3:0x0002, B:5:0x0008, B:6:0x0011, B:8:0x0015, B:9:0x0019, B:10:0x0024, B:11:0x002f, B:12:0x003a, B:13:0x0043), top: B:23:0x0002 }] */
        /* JADX WARN: Code duplicated, block: B:13:0x0043 A[Catch: all -> 0x0006, TRY_LEAVE, TryCatch #1 {all -> 0x0006, blocks: (B:3:0x0002, B:5:0x0008, B:6:0x0011, B:8:0x0015, B:9:0x0019, B:10:0x0024, B:11:0x002f, B:12:0x003a, B:13:0x0043), top: B:23:0x0002 }] */
        /* JADX WARN: Code duplicated, block: B:7:0x0014 A[DONT_GENERATE] */
        /* JADX WARN: Code duplicated, block: B:8:0x0015 A[Catch: all -> 0x0006, TryCatch #1 {all -> 0x0006, blocks: (B:3:0x0002, B:5:0x0008, B:6:0x0011, B:8:0x0015, B:9:0x0019, B:10:0x0024, B:11:0x002f, B:12:0x003a, B:13:0x0043), top: B:23:0x0002 }] */
        /* JADX WARN: Code duplicated, block: B:9:0x0019 A[Catch: all -> 0x0006, TryCatch #1 {all -> 0x0006, blocks: (B:3:0x0002, B:5:0x0008, B:6:0x0011, B:8:0x0015, B:9:0x0019, B:10:0x0024, B:11:0x002f, B:12:0x003a, B:13:0x0043), top: B:23:0x0002 }] */
        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
            if (i3 <= i4) {
                YFl(sQLiteDatabase, C6821vc.this.f67058Sg);
                switch (i3) {
                    case 1:
                        YFl(sQLiteDatabase);
                        break;
                    case 2:
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'ad_video_info';");
                        YFl(sQLiteDatabase);
                        break;
                    case 3:
                        sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.AlY.pDU.YFl());
                        YFl(sQLiteDatabase);
                        break;
                    case 4:
                        sQLiteDatabase.execSQL(C5991Sg.m57021tN());
                        YFl(sQLiteDatabase);
                        break;
                    case 5:
                        sQLiteDatabase.execSQL(C6227GA.YFl());
                        YFl(sQLiteDatabase);
                        break;
                    case 6:
                        YFl(sQLiteDatabase);
                        break;
                }
            } else {
                try {
                    m59740tN(sQLiteDatabase);
                    YFl(sQLiteDatabase, C6821vc.this.f67058Sg);
                    switch (i3) {
                        case 1:
                            YFl(sQLiteDatabase);
                            break;
                        case 2:
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'ad_video_info';");
                            YFl(sQLiteDatabase);
                            break;
                        case 3:
                            sQLiteDatabase.execSQL(com.bytedance.sdk.openadsdk.AlY.pDU.YFl());
                            YFl(sQLiteDatabase);
                            break;
                        case 4:
                            sQLiteDatabase.execSQL(C5991Sg.m57021tN());
                            YFl(sQLiteDatabase);
                            break;
                        case 5:
                            sQLiteDatabase.execSQL(C6227GA.YFl());
                            YFl(sQLiteDatabase);
                            break;
                        case 6:
                            YFl(sQLiteDatabase);
                            break;
                    }
                } catch (Throwable unused) {
                }
            }
            if (i3 < 11) {
                try {
                    m59739Sg(sQLiteDatabase);
                    C6282Sg.YFl(sQLiteDatabase);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.YFl("DBHelper", th.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.vc$tN */
    /* JADX INFO: loaded from: classes9.dex */
    public class tN {

        /* JADX INFO: renamed from: Sg */
        private SQLiteDatabase f67060Sg = null;

        public tN() {
        }

        /* JADX INFO: renamed from: vc */
        private synchronized boolean m59741vc() {
            SQLiteDatabase sQLiteDatabase = this.f67060Sg;
            return sQLiteDatabase != null && sQLiteDatabase.inTransaction();
        }

        /* JADX INFO: renamed from: wN */
        private synchronized void m59742wN() {
            try {
                synchronized (C6821vc.f67057tN) {
                    try {
                        SQLiteDatabase sQLiteDatabase = this.f67060Sg;
                        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                            C6821vc c6821vc = C6821vc.this;
                            SQLiteDatabase writableDatabase = c6821vc.new YFl(c6821vc.m59738tN()).getWritableDatabase();
                            this.f67060Sg = writableDatabase;
                            writableDatabase.setLockingEnabled(false);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.YoT.YFl("DBHelper", th2.getMessage());
                if (m59741vc()) {
                    throw th2;
                }
            }
        }

        public synchronized void AlY() {
            m59742wN();
            SQLiteDatabase sQLiteDatabase = this.f67060Sg;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        }

        /* JADX INFO: renamed from: Sg */
        public synchronized void m59743Sg() {
            m59742wN();
            SQLiteDatabase sQLiteDatabase = this.f67060Sg;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.beginTransaction();
        }

        public synchronized int YFl(String str, ContentValues contentValues, String str2, String[] strArr) {
            int iUpdate;
            try {
                m59742wN();
                iUpdate = this.f67060Sg.update(str, contentValues, str2, strArr);
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("DBHelper", e3.getMessage());
                if (m59741vc()) {
                    throw e3;
                }
                iUpdate = 0;
            }
            return iUpdate;
        }

        public synchronized int YFl(String str, String str2, String[] strArr) {
            int iDelete;
            try {
                m59742wN();
                iDelete = this.f67060Sg.delete(str, str2, strArr);
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("DBHelper", e3.getMessage());
                if (m59741vc()) {
                    throw e3;
                }
                iDelete = 0;
            }
            return iDelete;
        }

        public synchronized long YFl(String str, String str2, ContentValues contentValues) {
            long jReplace;
            try {
                m59742wN();
                jReplace = this.f67060Sg.replace(str, str2, contentValues);
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("DBHelper", e3.getMessage());
                if (m59741vc()) {
                    throw e3;
                }
                jReplace = -1;
            }
            return jReplace;
        }

        public synchronized Cursor YFl(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            Cursor cursorQuery;
            try {
                m59742wN();
                cursorQuery = this.f67060Sg.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.YoT.YFl("DBHelper", th.getMessage());
                Sg sg = new Sg();
                if (m59741vc()) {
                    throw th;
                }
                cursorQuery = sg;
            }
            return cursorQuery;
        }

        public SQLiteDatabase YFl() {
            m59742wN();
            return this.f67060Sg;
        }

        public synchronized void YFl(String str) throws SQLException {
            try {
                m59742wN();
                this.f67060Sg.execSQL(str);
            } catch (Throwable th) {
                if (m59741vc()) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: tN */
        public synchronized void m59744tN() {
            m59742wN();
            SQLiteDatabase sQLiteDatabase = this.f67060Sg;
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.setTransactionSuccessful();
        }
    }

    C6821vc(Context context) {
        try {
            this.f67058Sg = context == null ? C6707lG.YFl() : context.getApplicationContext();
            if (this.YFl == null) {
                this.YFl = new tN();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public Context m59738tN() {
        Context context = this.f67058Sg;
        return context == null ? C6707lG.YFl() : context;
    }

    public tN YFl() {
        return this.YFl;
    }
}
