package com.yandex.metrica.impl.p356ob;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Oa */
/* JADX INFO: loaded from: classes6.dex */
class C20204Oa implements InterfaceC21152y8 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20127L8 f145820a;

    public C20204Oa(@NonNull InterfaceC20127L8 interfaceC20127L8, @NonNull String str) {
        this.f145820a = interfaceC20127L8;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21152y8
    /* JADX INFO: renamed from: a */
    public void mo130870a(@NonNull String str, @NonNull byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseMo130687a;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseMo130687a = this.f145820a.mo130687a();
            if (sQLiteDatabaseMo130687a != null) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("data_key", str);
                    contentValues.put("value", bArr);
                    sQLiteDatabaseMo130687a.insertWithOnConflict("binary_data", null, contentValues, 5);
                } catch (Throwable unused) {
                    sQLiteDatabase = sQLiteDatabaseMo130687a;
                    sQLiteDatabaseMo130687a = sQLiteDatabase;
                }
            }
        } catch (Throwable unused2) {
        }
        this.f145820a.mo130688a(sQLiteDatabaseMo130687a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e A[Catch: all -> 0x0046, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0046, blocks: (B:8:0x001c, B:10:0x0023, B:12:0x0029, B:16:0x003e), top: B:28:0x001c }] */
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21152y8
    /* JADX INFO: renamed from: a */
    public byte[] mo130871a(@NonNull String str) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseMo130687a;
        try {
            sQLiteDatabaseMo130687a = this.f145820a.mo130687a();
            if (sQLiteDatabaseMo130687a != null) {
                try {
                    cursorQuery = sQLiteDatabaseMo130687a.query("binary_data", null, "data_key = ?", new String[]{str}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.getCount() == 1 && cursorQuery.moveToFirst()) {
                                byte[] blob = cursorQuery.getBlob(cursorQuery.getColumnIndexOrThrow("value"));
                                C20345U2.m131413a(cursorQuery);
                                this.f145820a.mo130688a(sQLiteDatabaseMo130687a);
                                return blob;
                            }
                            if (cursorQuery != null) {
                                cursorQuery.getCount();
                            }
                        } catch (Throwable unused) {
                        }
                    } else if (cursorQuery != null) {
                        cursorQuery.getCount();
                    }
                } catch (Throwable unused2) {
                    cursorQuery = null;
                }
            } else {
                cursorQuery = null;
            }
        } catch (Throwable unused3) {
            cursorQuery = null;
            sQLiteDatabaseMo130687a = null;
        }
        C20345U2.m131413a(cursorQuery);
        this.f145820a.mo130688a(sQLiteDatabaseMo130687a);
        return null;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21152y8
    /* JADX INFO: renamed from: b */
    public void mo130872b(@NonNull String str) {
        SQLiteDatabase sQLiteDatabaseMo130687a;
        try {
            sQLiteDatabaseMo130687a = this.f145820a.mo130687a();
            if (sQLiteDatabaseMo130687a != null) {
                try {
                    new ContentValues().put("data_key", str);
                    sQLiteDatabaseMo130687a.delete("binary_data", "data_key = ?", new String[]{str});
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            sQLiteDatabaseMo130687a = null;
        }
        this.f145820a.mo130688a(sQLiteDatabaseMo130687a);
    }
}
