package com.bytedance.sdk.component.p129vc.YFl.YFl.YFl;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.sdk.component.p129vc.YFl.qsH;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.YFl.YFl.Sg */
/* JADX INFO: loaded from: classes3.dex */
class C6160Sg {

    /* JADX INFO: renamed from: Sg */
    private Context f64747Sg;
    private Sg YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.YFl.YFl.Sg$Sg */
    /* JADX INFO: loaded from: classes11.dex */
    public class Sg {

        /* JADX INFO: renamed from: Sg */
        private volatile SQLiteDatabase f64748Sg = null;

        public Sg() {
        }

        /* JADX INFO: renamed from: Sg */
        private boolean m57630Sg() {
            SQLiteDatabase sQLiteDatabase = this.f64748Sg;
            return sQLiteDatabase != null && sQLiteDatabase.inTransaction();
        }

        private void YFl() {
            try {
                if (this.f64748Sg != null && this.f64748Sg.isOpen()) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (this.f64748Sg == null || !this.f64748Sg.isOpen()) {
                            this.f64748Sg = qsH.DSW().AlY().YFl(qsH.DSW().m57661vc());
                            this.f64748Sg.setLockingEnabled(false);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                if (m57630Sg()) {
                    throw th2;
                }
            }
        }

        public int YFl(String str, ContentValues contentValues, String str2, String[] strArr) throws Exception {
            try {
                YFl();
                return this.f64748Sg.update(str, contentValues, str2, strArr);
            } catch (Exception e3) {
                if (m57630Sg()) {
                    throw e3;
                }
                return 0;
            }
        }

        public int YFl(String str, String str2, String[] strArr) throws Exception {
            try {
                YFl();
                return this.f64748Sg.delete(str, str2, strArr);
            } catch (Exception e3) {
                if (m57630Sg()) {
                    throw e3;
                }
                return 0;
            }
        }

        public long YFl(String str, String str2, ContentValues contentValues) throws Exception {
            try {
                YFl();
                return this.f64748Sg.insert(str, str2, contentValues);
            } catch (Exception e3) {
                if (m57630Sg()) {
                    throw e3;
                }
                return -1L;
            }
        }

        public Cursor YFl(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            try {
                YFl();
                return this.f64748Sg.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                YFl yFl = new YFl();
                if (m57630Sg()) {
                    throw th;
                }
                return yFl;
            }
        }

        public void YFl(String str) throws SQLException {
            try {
                YFl();
                this.f64748Sg.execSQL(str);
            } catch (Throwable th) {
                if (m57630Sg()) {
                    throw th;
                }
            }
        }

        public synchronized void YFl(String str, String str2, List<com.bytedance.sdk.component.p129vc.YFl.AlY.YFl> list) {
            JSONObject jSONObjectDSW;
            try {
                try {
                    YFl();
                    this.f64748Sg.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        com.bytedance.sdk.component.p129vc.YFl.AlY.YFl yFl = list.get(i3);
                        if (yFl != null && (jSONObjectDSW = yFl.DSW()) != null) {
                            contentValues.put("id", yFl.mo57532tN());
                            String strMo57693Sg = qsH.DSW().rkt().mo57693Sg(jSONObjectDSW.toString());
                            if (!TextUtils.isEmpty(strMo57693Sg)) {
                                contentValues.put("value", strMo57693Sg);
                                contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
                                contentValues.put("retry", (Integer) 0);
                                contentValues.put("encrypt", (Integer) 1);
                                if (com.bytedance.sdk.component.p129vc.YFl.p135tN.YFl.AlY() && yFl.mo57531nc() > 0 && (yFl.AlY() == 0 || yFl.AlY() == 3)) {
                                    contentValues.put("channel", Integer.valueOf(yFl.mo57531nc()));
                                }
                                this.f64748Sg.insert(str, str2, contentValues);
                            }
                            contentValues.clear();
                        }
                    }
                    this.f64748Sg.setTransactionSuccessful();
                    list.size();
                    if (this.f64748Sg != null) {
                        this.f64748Sg.endTransaction();
                    }
                } catch (Exception e3) {
                    list.size();
                    if (m57630Sg()) {
                        throw e3;
                    }
                    if (this.f64748Sg != null) {
                        this.f64748Sg.endTransaction();
                    }
                }
            } catch (Throwable th) {
                if (this.f64748Sg != null) {
                    this.f64748Sg.endTransaction();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.YFl.YFl.Sg$YFl */
    /* JADX INFO: loaded from: classes8.dex */
    private class YFl extends AbstractCursor {
        private YFl() {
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

    C6160Sg(Context context) {
        try {
            this.f64747Sg = context.getApplicationContext();
            if (this.YFl == null) {
                this.YFl = new Sg();
            }
        } catch (Throwable unused) {
        }
    }

    public Sg YFl() {
        return this.YFl;
    }
}
