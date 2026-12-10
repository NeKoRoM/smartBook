package com.bytedance.sdk.component.p129vc.YFl.YFl.YFl;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.C6163vc;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.DSW;
import com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.YFl;
import com.bytedance.sdk.component.p129vc.YFl.p136vc.C6176vc;
import com.bytedance.sdk.component.p129vc.YFl.qsH;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class AlY extends SQLiteOpenHelper {
    final Context YFl;

    public AlY(Context context) {
        super(context, "ttadlog.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.YFl = context;
    }

    /* JADX INFO: renamed from: Sg */
    private void m57628Sg(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayListM57629tN = m57629tN(sQLiteDatabase);
        if (arrayListM57629tN == null || arrayListM57629tN.size() <= 0) {
            return;
        }
        Iterator<String> it = arrayListM57629tN.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
        }
    }

    private void YFl(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(YFl.m57639Sg(qsH.DSW().AlY().mo57645Sg()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.AlY.m57631tN(qsH.DSW().AlY().YFl()));
        sQLiteDatabase.execSQL(DSW.m57635tN(qsH.DSW().AlY().AlY()));
        sQLiteDatabase.execSQL(C6163vc.YFl(qsH.DSW().AlY().mo57648wN()));
        sQLiteDatabase.execSQL(C6176vc.m57688Sg());
    }

    /* JADX INFO: renamed from: tN */
    private ArrayList<String> m57629tN(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (cursorRawQuery != null) {
                while (cursorRawQuery.moveToNext()) {
                    String string = cursorRawQuery.getString(0);
                    if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                        arrayList.add(string);
                    }
                }
                cursorRawQuery.close();
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            YFl(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        try {
            if (i3 <= i4) {
                YFl(sQLiteDatabase);
            } else {
                m57628Sg(sQLiteDatabase);
                YFl(sQLiteDatabase);
            }
        } catch (Throwable unused) {
        }
    }
}
