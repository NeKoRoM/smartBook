package ru.sberbank.mobile.clickstream.p434db.processor;

import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.p010db.SupportSQLiteDatabase;
import androidx.sqlite.p010db.SupportSQLiteOpenHelper;
import com.kursx.smartbook.p211db.model.BaseEntity;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import ru.yoomoney.sdk.yooprofiler.YooProfilerImpl;

/* JADX INFO: loaded from: classes11.dex */
public final class SberbankAnalyticsDB_Impl extends SberbankAnalyticsDB {

    /* JADX INFO: renamed from: p */
    private volatile SberbankAnalyticsDao f187878p;

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDB
    /* JADX INFO: renamed from: F */
    public SberbankAnalyticsDao mo165661F() {
        SberbankAnalyticsDao sberbankAnalyticsDao;
        if (this.f187878p != null) {
            return this.f187878p;
        }
        synchronized (this) {
            try {
                if (this.f187878p == null) {
                    this.f187878p = new SberbankAnalyticsDao_Impl(this);
                }
                sberbankAnalyticsDao = this.f187878p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sberbankAnalyticsDao;
    }

    @Override // androidx.room.RoomDatabase
    /* JADX INFO: renamed from: g */
    protected InvalidationTracker mo40522g() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "sba_data", "sba_profile", "sba_meta");
    }

    @Override // androidx.room.RoomDatabase
    /* JADX INFO: renamed from: h */
    protected SupportSQLiteOpenHelper mo40523h(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.mo40397a(SupportSQLiteOpenHelper.Configuration.m40724a(databaseConfiguration.context).m40728d(databaseConfiguration.name).m40727c(new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate(6) { // from class: ru.sberbank.mobile.clickstream.db.processor.SberbankAnalyticsDB_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            /* JADX INFO: renamed from: a */
            public void mo40578a(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.mo40331H("CREATE TABLE IF NOT EXISTS `sba_data` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `meta_id` INTEGER NOT NULL, `profile_id` INTEGER NOT NULL, `is_sending` INTEGER NOT NULL, `event_category` TEXT, `event_action` TEXT NOT NULL, `event_type` TEXT, `value` TEXT, `time_stamp` TEXT NOT NULL, `geo_latitude` TEXT, `geo_longitude` TEXT, `cellular_provider` TEXT, `battery_level` TEXT, `connection_type` TEXT, `internal_ip` TEXT, `properties_map` TEXT, FOREIGN KEY(`meta_id`) REFERENCES `sba_meta`(`_id`) ON UPDATE NO ACTION ON DELETE NO ACTION , FOREIGN KEY(`profile_id`) REFERENCES `sba_profile`(`_id`) ON UPDATE NO ACTION ON DELETE NO ACTION )");
                supportSQLiteDatabase.mo40331H("CREATE TABLE IF NOT EXISTS `sba_profile` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `profile_map` TEXT)");
                supportSQLiteDatabase.mo40331H("CREATE TABLE IF NOT EXISTS `sba_meta` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `meta_map` TEXT)");
                supportSQLiteDatabase.mo40331H("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.mo40331H("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b23cddc15267257c4d4b8229264213ba')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            /* JADX INFO: renamed from: b */
            public void mo40579b(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.mo40331H("DROP TABLE IF EXISTS `sba_data`");
                supportSQLiteDatabase.mo40331H("DROP TABLE IF EXISTS `sba_profile`");
                supportSQLiteDatabase.mo40331H("DROP TABLE IF EXISTS `sba_meta`");
                if (((RoomDatabase) SberbankAnalyticsDB_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) SberbankAnalyticsDB_Impl.this).mCallbacks.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) SberbankAnalyticsDB_Impl.this).mCallbacks.get(i3)).m40548b(supportSQLiteDatabase);
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.RoomOpenHelper.Delegate
            /* JADX INFO: renamed from: c */
            public void mo40580c(SupportSQLiteDatabase supportSQLiteDatabase) {
                if (((RoomDatabase) SberbankAnalyticsDB_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) SberbankAnalyticsDB_Impl.this).mCallbacks.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) SberbankAnalyticsDB_Impl.this).mCallbacks.get(i3)).m40547a(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            /* JADX INFO: renamed from: d */
            public void mo40581d(SupportSQLiteDatabase supportSQLiteDatabase) {
                ((RoomDatabase) SberbankAnalyticsDB_Impl.this).mDatabase = supportSQLiteDatabase;
                supportSQLiteDatabase.mo40331H("PRAGMA foreign_keys = ON");
                SberbankAnalyticsDB_Impl.this.m40537x(supportSQLiteDatabase);
                if (((RoomDatabase) SberbankAnalyticsDB_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) SberbankAnalyticsDB_Impl.this).mCallbacks.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((RoomDatabase.Callback) ((RoomDatabase) SberbankAnalyticsDB_Impl.this).mCallbacks.get(i3)).mo40549c(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            /* JADX INFO: renamed from: e */
            public void mo40582e(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            /* JADX INFO: renamed from: f */
            public void mo40583f(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.m40626a(supportSQLiteDatabase);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.RoomOpenHelper.Delegate
            /* JADX INFO: renamed from: g */
            public RoomOpenHelper.ValidationResult mo40584g(SupportSQLiteDatabase supportSQLiteDatabase) {
                HashMap map = new HashMap(16);
                map.put(BaseEntity.f107935ID, new TableInfo.Column(BaseEntity.f107935ID, "INTEGER", true, 1, null, 1));
                map.put("meta_id", new TableInfo.Column("meta_id", "INTEGER", true, 0, null, 1));
                map.put("profile_id", new TableInfo.Column("profile_id", "INTEGER", true, 0, null, 1));
                map.put("is_sending", new TableInfo.Column("is_sending", "INTEGER", true, 0, null, 1));
                map.put("event_category", new TableInfo.Column("event_category", "TEXT", false, 0, null, 1));
                map.put("event_action", new TableInfo.Column("event_action", "TEXT", true, 0, null, 1));
                map.put(YooProfilerImpl.EVENT_TYPE_ATTRIBUTE_NAME, new TableInfo.Column(YooProfilerImpl.EVENT_TYPE_ATTRIBUTE_NAME, "TEXT", false, 0, null, 1));
                map.put("value", new TableInfo.Column("value", "TEXT", false, 0, null, 1));
                map.put("time_stamp", new TableInfo.Column("time_stamp", "TEXT", true, 0, null, 1));
                map.put("geo_latitude", new TableInfo.Column("geo_latitude", "TEXT", false, 0, null, 1));
                map.put("geo_longitude", new TableInfo.Column("geo_longitude", "TEXT", false, 0, null, 1));
                map.put("cellular_provider", new TableInfo.Column("cellular_provider", "TEXT", false, 0, null, 1));
                map.put("battery_level", new TableInfo.Column("battery_level", "TEXT", false, 0, null, 1));
                map.put("connection_type", new TableInfo.Column("connection_type", "TEXT", false, 0, null, 1));
                map.put("internal_ip", new TableInfo.Column("internal_ip", "TEXT", false, 0, null, 1));
                map.put("properties_map", new TableInfo.Column("properties_map", "TEXT", false, 0, null, 1));
                HashSet hashSet = new HashSet(2);
                hashSet.add(new TableInfo.ForeignKey("sba_meta", "NO ACTION", "NO ACTION", Arrays.asList("meta_id"), Arrays.asList(BaseEntity.f107935ID)));
                hashSet.add(new TableInfo.ForeignKey("sba_profile", "NO ACTION", "NO ACTION", Arrays.asList("profile_id"), Arrays.asList(BaseEntity.f107935ID)));
                TableInfo tableInfo = new TableInfo("sba_data", map, hashSet, new HashSet(0));
                TableInfo tableInfoM40632a = TableInfo.m40632a(supportSQLiteDatabase, "sba_data");
                if (!tableInfo.equals(tableInfoM40632a)) {
                    return new RoomOpenHelper.ValidationResult(false, "sba_data(ru.sberbank.mobile.clickstream.db.processor.entities.SberbankAnalyticsDataDBEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfoM40632a);
                }
                HashMap map2 = new HashMap(2);
                map2.put(BaseEntity.f107935ID, new TableInfo.Column(BaseEntity.f107935ID, "INTEGER", true, 1, null, 1));
                map2.put("profile_map", new TableInfo.Column("profile_map", "TEXT", false, 0, null, 1));
                TableInfo tableInfo2 = new TableInfo("sba_profile", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfoM40632a2 = TableInfo.m40632a(supportSQLiteDatabase, "sba_profile");
                if (!tableInfo2.equals(tableInfoM40632a2)) {
                    return new RoomOpenHelper.ValidationResult(false, "sba_profile(ru.sberbank.mobile.clickstream.db.processor.entities.SberbankAnalyticsProfileDBEntity).\n Expected:\n" + tableInfo2 + "\n Found:\n" + tableInfoM40632a2);
                }
                HashMap map3 = new HashMap(2);
                map3.put(BaseEntity.f107935ID, new TableInfo.Column(BaseEntity.f107935ID, "INTEGER", true, 1, null, 1));
                map3.put("meta_map", new TableInfo.Column("meta_map", "TEXT", false, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("sba_meta", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfoM40632a3 = TableInfo.m40632a(supportSQLiteDatabase, "sba_meta");
                if (tableInfo3.equals(tableInfoM40632a3)) {
                    return new RoomOpenHelper.ValidationResult(true, null);
                }
                return new RoomOpenHelper.ValidationResult(false, "sba_meta(ru.sberbank.mobile.clickstream.db.processor.entities.SberbankAnalyticsMetaDBEntity).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfoM40632a3);
            }
        }, "b23cddc15267257c4d4b8229264213ba", "351440fff04a64738be1b1f54ce6649c")).m40726b());
    }
}
