package com.mbridge.msdk.newreward.function.p302d;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.newreward.function.common.DatabaseUtils;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.d.c */
/* JADX INFO: loaded from: classes8.dex */
public class C16768c {

    /* JADX INFO: renamed from: a */
    private static volatile C16768c f124868a;

    /* JADX INFO: renamed from: b */
    private final a f124869b = new a();

    /* JADX INFO: renamed from: c */
    private C16766a f124870c;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.d.c$a */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class a extends SQLiteOpenHelper {
        public a() {
            super(C16315c.m112030m().m111984c(), MBridgeCommon.Database.DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            if (DatabaseUtils.isDatabaseAvailable(sQLiteDatabase)) {
                sQLiteDatabase.execSQL("create table if not exists campaign(_id integer primary key autoincrement,ad_type integer,app_id text,unit_id text,placement_id text,request_id text,local_id text,bid_token text,header_bidding integer,load_start_time integer,state integer,session_id text,system_id text,backup_id text,parent_session_id text,template integer,invalid_time integer,invalid_time_2 integer,invalid_time_backup integer,ecppv integer,show_count integer,token_rule integer,r_index text,s_show_index text,data text)");
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
            if (DatabaseUtils.isDatabaseAvailable(sQLiteDatabase)) {
                sQLiteDatabase.execSQL("drop table if exists campaign");
                sQLiteDatabase.execSQL("create table if not exists campaign(_id integer primary key autoincrement,ad_type integer,app_id text,unit_id text,placement_id text,request_id text,local_id text,bid_token text,header_bidding integer,load_start_time integer,state integer,session_id text,system_id text,backup_id text,parent_session_id text,template integer,invalid_time integer,invalid_time_2 integer,invalid_time_backup integer,ecppv integer,show_count integer,token_rule integer,r_index text,s_show_index text,data text)");
            }
        }
    }

    private C16768c() {
    }

    /* JADX INFO: renamed from: a */
    public static C16768c m114128a() {
        if (f124868a == null) {
            synchronized (C16768c.class) {
                try {
                    if (f124868a == null) {
                        f124868a = new C16768c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f124868a;
    }

    /* JADX INFO: renamed from: c */
    private SQLiteDatabase m114129c() {
        try {
            return this.f124869b.getWritableDatabase();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C16766a m114130b() {
        if (this.f124870c == null) {
            this.f124870c = new C16766a(m114129c());
        }
        return this.f124870c;
    }
}
