package com.bykv.p040vk.openvk.preload.geckox.p066a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5657a;
import com.bykv.p040vk.openvk.preload.geckox.utils.CloseableUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.b */
/* JADX INFO: loaded from: classes11.dex */
public class C5596b extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    private static volatile C5596b f62711a;

    private C5596b(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
    }

    /* JADX INFO: renamed from: a */
    public static C5596b m56011a(Context context) {
        String strM56118c;
        if (f62711a == null) {
            synchronized (C5596b.class) {
                try {
                    if (f62711a == null) {
                        Context applicationContext = context.getApplicationContext();
                        StringBuilder sb = new StringBuilder("geckox_clean_statistic");
                        if (TextUtils.isEmpty(C5657a.f62889a)) {
                            String strM56114a = C5657a.m56114a();
                            C5657a.f62889a = strM56114a;
                            if (TextUtils.isEmpty(strM56114a)) {
                                String strM56116b = C5657a.m56116b();
                                C5657a.f62889a = strM56116b;
                                if (TextUtils.isEmpty(strM56116b)) {
                                    strM56118c = C5657a.m56118c(context);
                                    C5657a.f62889a = strM56118c;
                                } else {
                                    strM56118c = C5657a.f62889a;
                                }
                            } else {
                                strM56118c = C5657a.f62889a;
                            }
                        } else {
                            strM56118c = C5657a.f62889a;
                        }
                        sb.append(strM56118c);
                        sb.append(".db");
                        f62711a = new C5596b(applicationContext, sb.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f62711a;
    }

    /* JADX INFO: renamed from: a */
    public final List<StatisticModel.PackageStatisticModel> m56012a() {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            Cursor cursorQuery = getWritableDatabase().query("geckox_clean_statistic", null, null, null, null, null, null);
            if (cursorQuery == null) {
                return arrayList;
            }
            while (cursorQuery.moveToNext()) {
                try {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("access_key"));
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("channel"));
                    int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex("clean_type"));
                    int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                    long j3 = cursorQuery.getInt(cursorQuery.getColumnIndex("pkg_id"));
                    int i5 = cursorQuery.getInt(cursorQuery.getColumnIndex("err_code"));
                    String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("err_msg"));
                    int i6 = cursorQuery.getInt(cursorQuery.getColumnIndex("clean_strategy"));
                    long j4 = cursorQuery.getLong(cursorQuery.getColumnIndex("clean_duration"));
                    StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
                    packageStatisticModel.accessKey = string;
                    packageStatisticModel.channel = string2;
                    packageStatisticModel.statsType = Integer.valueOf(i4);
                    packageStatisticModel.f62846id = Long.valueOf(j3);
                    packageStatisticModel.errCode = i5 == 0 ? null : String.valueOf(i5);
                    packageStatisticModel.errMsg = string3;
                    packageStatisticModel.cleanType = Integer.valueOf(i3);
                    packageStatisticModel.cleanDuration = Long.valueOf(j4);
                    packageStatisticModel.cleanStrategy = Integer.valueOf(i6);
                    arrayList.add(packageStatisticModel);
                } catch (Exception e3) {
                    e = e3;
                    cursor = cursorQuery;
                    GeckoLogger.m56090w("clean-channel", "get all statistic failed!", e);
                    cursorQuery = cursor;
                }
            }
            getWritableDatabase().delete("geckox_clean_statistic", null, null);
            CloseableUtils.close(cursorQuery);
            return arrayList;
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: a */
    final void m56013a(String str, String str2, int i3, int i4, long j3, int i5, String str3, long j4) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("access_key", str);
        contentValues.put("channel", str2);
        contentValues.put("clean_type", Integer.valueOf(i3));
        contentValues.put("status", Integer.valueOf(i4));
        contentValues.put("pkg_id", Long.valueOf(j3));
        contentValues.put("err_code", Integer.valueOf(i5));
        contentValues.put("err_msg", str3);
        contentValues.put("clean_duration", Long.valueOf(j4));
        contentValues.put("clean_strategy", (Integer) 1);
        try {
            getWritableDatabase().insert("geckox_clean_statistic", null, contentValues);
        } catch (Exception e3) {
            GeckoLogger.m56090w("clean-channel", "insert failed", e3);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table if not exists geckox_clean_statistic (id integer primary key autoincrement,access_key text,channel text,clean_type integer,status integer,pkg_id integer,err_code integer,clean_strategy integer,clean_duration integer,err_msg text)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
    }
}
