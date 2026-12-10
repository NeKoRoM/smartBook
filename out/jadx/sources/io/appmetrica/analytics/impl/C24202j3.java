package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.j3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C24202j3 implements IBinaryDataHelper {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24595y6 f165080a;

    public C24202j3(C24427rk c24427rk) {
        this.f165080a = c24427rk;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e A[Catch: all -> 0x0046, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0046, blocks: (B:7:0x001c, B:9:0x0023, B:11:0x0029, B:15:0x003e), top: B:27:0x001c }] */
    @Override // io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper
    public final byte[] get(String str) {
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabaseMo144509a;
        try {
            sQLiteDatabaseMo144509a = this.f165080a.mo144509a();
            if (sQLiteDatabaseMo144509a != null) {
                try {
                    cursorQuery = sQLiteDatabaseMo144509a.query("binary_data", null, "data_key = ?", new String[]{str}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.getCount() == 1 && cursorQuery.moveToFirst()) {
                                byte[] blob = cursorQuery.getBlob(cursorQuery.getColumnIndexOrThrow("value"));
                                AbstractC24168hn.m145262a(cursorQuery);
                                this.f165080a.mo144510a(sQLiteDatabaseMo144509a);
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
            sQLiteDatabaseMo144509a = null;
        }
        AbstractC24168hn.m145262a(cursorQuery);
        this.f165080a.mo144510a(sQLiteDatabaseMo144509a);
        return null;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper
    public final void insert(String str, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseMo144509a;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseMo144509a = this.f165080a.mo144509a();
            if (sQLiteDatabaseMo144509a != null) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("data_key", str);
                    contentValues.put("value", bArr);
                    sQLiteDatabaseMo144509a.insertWithOnConflict("binary_data", null, contentValues, 5);
                } catch (Throwable unused) {
                    sQLiteDatabase = sQLiteDatabaseMo144509a;
                    sQLiteDatabaseMo144509a = sQLiteDatabase;
                }
            }
        } catch (Throwable unused2) {
        }
        this.f165080a.mo144510a(sQLiteDatabaseMo144509a);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper
    public final void remove(String str) {
        SQLiteDatabase sQLiteDatabaseMo144509a;
        try {
            sQLiteDatabaseMo144509a = this.f165080a.mo144509a();
            if (sQLiteDatabaseMo144509a != null) {
                try {
                    new ContentValues().put("data_key", str);
                    sQLiteDatabaseMo144509a.delete("binary_data", "data_key = ?", new String[]{str});
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            sQLiteDatabaseMo144509a = null;
        }
        this.f165080a.mo144510a(sQLiteDatabaseMo144509a);
    }
}
