package ru.sberbank.mobile.clickstream.p434db.processor;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.p010db.SupportSQLiteStatement;
import com.kursx.smartbook.p211db.model.BaseEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ru.sberbank.mobile.clickstream.p434db.processor.entities.SberbankAnalyticsDataDBEntity;
import ru.sberbank.mobile.clickstream.p434db.processor.entities.SberbankAnalyticsMetaDBEntity;
import ru.sberbank.mobile.clickstream.p434db.processor.entities.SberbankAnalyticsProfileDBEntity;
import ru.sberbank.mobile.clickstream.p434db.processor.entities.converter.AnalyticsPropertiesMapTypeConverter;
import ru.yoomoney.sdk.yooprofiler.YooProfilerImpl;

/* JADX INFO: loaded from: classes10.dex */
public final class SberbankAnalyticsDao_Impl extends SberbankAnalyticsDao {

    /* JADX INFO: renamed from: a */
    private final RoomDatabase f187880a;

    /* JADX INFO: renamed from: b */
    private final EntityInsertionAdapter f187881b;

    /* JADX INFO: renamed from: c */
    private final AnalyticsPropertiesMapTypeConverter f187882c = new AnalyticsPropertiesMapTypeConverter();

    /* JADX INFO: renamed from: d */
    private final EntityInsertionAdapter f187883d;

    /* JADX INFO: renamed from: e */
    private final EntityInsertionAdapter f187884e;

    /* JADX INFO: renamed from: f */
    private final SharedSQLiteStatement f187885f;

    /* JADX INFO: renamed from: g */
    private final SharedSQLiteStatement f187886g;

    /* JADX INFO: renamed from: h */
    private final SharedSQLiteStatement f187887h;

    /* JADX INFO: renamed from: i */
    private final SharedSQLiteStatement f187888i;

    public SberbankAnalyticsDao_Impl(RoomDatabase roomDatabase) {
        this.f187880a = roomDatabase;
        this.f187881b = new EntityInsertionAdapter<SberbankAnalyticsDataDBEntity>(roomDatabase) { // from class: ru.sberbank.mobile.clickstream.db.processor.SberbankAnalyticsDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "INSERT OR ROLLBACK INTO `sba_data` (`_id`,`meta_id`,`profile_id`,`is_sending`,`event_category`,`event_action`,`event_type`,`value`,`time_stamp`,`geo_latitude`,`geo_longitude`,`cellular_provider`,`battery_level`,`connection_type`,`internal_ip`,`properties_map`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public void mo40404i(SupportSQLiteStatement supportSQLiteStatement, SberbankAnalyticsDataDBEntity sberbankAnalyticsDataDBEntity) {
                supportSQLiteStatement.mo40388u0(1, sberbankAnalyticsDataDBEntity.getOwnId());
                supportSQLiteStatement.mo40388u0(2, sberbankAnalyticsDataDBEntity.getMetaId());
                supportSQLiteStatement.mo40388u0(3, sberbankAnalyticsDataDBEntity.getProfileId());
                supportSQLiteStatement.mo40388u0(4, sberbankAnalyticsDataDBEntity.getIsSending() ? 1L : 0L);
                if (sberbankAnalyticsDataDBEntity.getEventCategory() == null) {
                    supportSQLiteStatement.mo40382C0(5);
                } else {
                    supportSQLiteStatement.mo40386f(5, sberbankAnalyticsDataDBEntity.getEventCategory());
                }
                if (sberbankAnalyticsDataDBEntity.getEventAction() == null) {
                    supportSQLiteStatement.mo40382C0(6);
                } else {
                    supportSQLiteStatement.mo40386f(6, sberbankAnalyticsDataDBEntity.getEventAction());
                }
                if (sberbankAnalyticsDataDBEntity.getEventType() == null) {
                    supportSQLiteStatement.mo40382C0(7);
                } else {
                    supportSQLiteStatement.mo40386f(7, sberbankAnalyticsDataDBEntity.getEventType());
                }
                if (sberbankAnalyticsDataDBEntity.getValue() == null) {
                    supportSQLiteStatement.mo40382C0(8);
                } else {
                    supportSQLiteStatement.mo40386f(8, sberbankAnalyticsDataDBEntity.getValue());
                }
                if (sberbankAnalyticsDataDBEntity.getTimeStamp() == null) {
                    supportSQLiteStatement.mo40382C0(9);
                } else {
                    supportSQLiteStatement.mo40386f(9, sberbankAnalyticsDataDBEntity.getTimeStamp());
                }
                if (sberbankAnalyticsDataDBEntity.getGeoLatitude() == null) {
                    supportSQLiteStatement.mo40382C0(10);
                } else {
                    supportSQLiteStatement.mo40386f(10, sberbankAnalyticsDataDBEntity.getGeoLatitude());
                }
                if (sberbankAnalyticsDataDBEntity.getGeoLongitude() == null) {
                    supportSQLiteStatement.mo40382C0(11);
                } else {
                    supportSQLiteStatement.mo40386f(11, sberbankAnalyticsDataDBEntity.getGeoLongitude());
                }
                if (sberbankAnalyticsDataDBEntity.getCellularProvider() == null) {
                    supportSQLiteStatement.mo40382C0(12);
                } else {
                    supportSQLiteStatement.mo40386f(12, sberbankAnalyticsDataDBEntity.getCellularProvider());
                }
                if (sberbankAnalyticsDataDBEntity.getBatteryLevel() == null) {
                    supportSQLiteStatement.mo40382C0(13);
                } else {
                    supportSQLiteStatement.mo40386f(13, sberbankAnalyticsDataDBEntity.getBatteryLevel());
                }
                if (sberbankAnalyticsDataDBEntity.getConnectionType() == null) {
                    supportSQLiteStatement.mo40382C0(14);
                } else {
                    supportSQLiteStatement.mo40386f(14, sberbankAnalyticsDataDBEntity.getConnectionType());
                }
                if (sberbankAnalyticsDataDBEntity.getInternalIP() == null) {
                    supportSQLiteStatement.mo40382C0(15);
                } else {
                    supportSQLiteStatement.mo40386f(15, sberbankAnalyticsDataDBEntity.getInternalIP());
                }
                String strM165747b = SberbankAnalyticsDao_Impl.this.f187882c.m165747b(sberbankAnalyticsDataDBEntity.getPropertiesMap());
                if (strM165747b == null) {
                    supportSQLiteStatement.mo40382C0(16);
                } else {
                    supportSQLiteStatement.mo40386f(16, strM165747b);
                }
            }
        };
        this.f187883d = new EntityInsertionAdapter<SberbankAnalyticsMetaDBEntity>(roomDatabase) { // from class: ru.sberbank.mobile.clickstream.db.processor.SberbankAnalyticsDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "INSERT OR ABORT INTO `sba_meta` (`_id`,`meta_map`) VALUES (nullif(?, 0),?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public void mo40404i(SupportSQLiteStatement supportSQLiteStatement, SberbankAnalyticsMetaDBEntity sberbankAnalyticsMetaDBEntity) {
                supportSQLiteStatement.mo40388u0(1, sberbankAnalyticsMetaDBEntity.getOwnId());
                String strM165747b = SberbankAnalyticsDao_Impl.this.f187882c.m165747b(sberbankAnalyticsMetaDBEntity.getMetaMap());
                if (strM165747b == null) {
                    supportSQLiteStatement.mo40382C0(2);
                } else {
                    supportSQLiteStatement.mo40386f(2, strM165747b);
                }
            }
        };
        this.f187884e = new EntityInsertionAdapter<SberbankAnalyticsProfileDBEntity>(roomDatabase) { // from class: ru.sberbank.mobile.clickstream.db.processor.SberbankAnalyticsDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "INSERT OR ABORT INTO `sba_profile` (`_id`,`profile_map`) VALUES (nullif(?, 0),?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public void mo40404i(SupportSQLiteStatement supportSQLiteStatement, SberbankAnalyticsProfileDBEntity sberbankAnalyticsProfileDBEntity) {
                supportSQLiteStatement.mo40388u0(1, sberbankAnalyticsProfileDBEntity.getOwnId());
                String strM165747b = SberbankAnalyticsDao_Impl.this.f187882c.m165747b(sberbankAnalyticsProfileDBEntity.getProfileMap());
                if (strM165747b == null) {
                    supportSQLiteStatement.mo40382C0(2);
                } else {
                    supportSQLiteStatement.mo40386f(2, strM165747b);
                }
            }
        };
        this.f187885f = new SharedSQLiteStatement(roomDatabase) { // from class: ru.sberbank.mobile.clickstream.db.processor.SberbankAnalyticsDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "UPDATE sba_data SET is_sending = 0";
            }
        };
        this.f187886g = new SharedSQLiteStatement(roomDatabase) { // from class: ru.sberbank.mobile.clickstream.db.processor.SberbankAnalyticsDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "DELETE FROM sba_data WHERE date(time_stamp) <= date(?)";
            }
        };
        this.f187887h = new SharedSQLiteStatement(roomDatabase) { // from class: ru.sberbank.mobile.clickstream.db.processor.SberbankAnalyticsDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "DELETE FROM sba_meta WHERE sba_meta._id NOT IN (SELECT sba_data.meta_id FROM sba_data)";
            }
        };
        this.f187888i = new SharedSQLiteStatement(roomDatabase) { // from class: ru.sberbank.mobile.clickstream.db.processor.SberbankAnalyticsDao_Impl.7
            @Override // androidx.room.SharedSQLiteStatement
            /* JADX INFO: renamed from: e */
            public String mo40610e() {
                return "DELETE FROM sba_profile WHERE sba_profile._id NOT IN (SELECT sba_data.profile_id FROM sba_data)";
            }
        };
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: a */
    public void mo165686a() {
        this.f187880a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f187887h.m40608b();
        this.f187880a.m40520e();
        try {
            supportSQLiteStatementM40608b.mo40383O();
            this.f187880a.m40517D();
        } finally {
            this.f187880a.m40524i();
            this.f187887h.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: b */
    public void mo165687b() {
        this.f187880a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f187888i.m40608b();
        this.f187880a.m40520e();
        try {
            supportSQLiteStatementM40608b.mo40383O();
            this.f187880a.m40517D();
        } finally {
            this.f187880a.m40524i();
            this.f187888i.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: c */
    public void mo165688c(String str) {
        this.f187880a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f187886g.m40608b();
        if (str == null) {
            supportSQLiteStatementM40608b.mo40382C0(1);
        } else {
            supportSQLiteStatementM40608b.mo40386f(1, str);
        }
        this.f187880a.m40520e();
        try {
            supportSQLiteStatementM40608b.mo40383O();
            this.f187880a.m40517D();
        } finally {
            this.f187880a.m40524i();
            this.f187886g.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: d */
    public List mo165689d() {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT * FROM sba_meta", 0);
        this.f187880a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f187880a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, BaseEntity.f107935ID);
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "meta_map");
            ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
            while (cursorM40627b.moveToNext()) {
                arrayList.add(new SberbankAnalyticsMetaDBEntity(cursorM40627b.getInt(iM40625e), this.f187882c.m165748c(cursorM40627b.getString(iM40625e2))));
            }
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
            return arrayList;
        } catch (Throwable th) {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
            throw th;
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: e */
    public List mo165690e() {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT * FROM sba_profile", 0);
        this.f187880a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f187880a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, BaseEntity.f107935ID);
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "profile_map");
            ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
            while (cursorM40627b.moveToNext()) {
                arrayList.add(new SberbankAnalyticsProfileDBEntity(cursorM40627b.getInt(iM40625e), this.f187882c.m165748c(cursorM40627b.getString(iM40625e2))));
            }
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
            return arrayList;
        } catch (Throwable th) {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
            throw th;
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: f */
    public List mo165691f(List list, Integer num, Integer num2, int i3) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        StringBuilder sbM40631b = StringUtil.m40631b();
        sbM40631b.append("SELECT ");
        sbM40631b.append("*");
        sbM40631b.append(" FROM sba_data WHERE _id NOT IN (");
        int size = list.size();
        StringUtil.m40630a(sbM40631b, size);
        sbM40631b.append(") AND meta_id = (");
        sbM40631b.append("?");
        sbM40631b.append(") AND profile_id = (");
        sbM40631b.append("?");
        sbM40631b.append(") AND is_sending= 0  ORDER BY _id DESC LIMIT (");
        sbM40631b.append("?");
        sbM40631b.append(")");
        int i4 = size + 3;
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a(sbM40631b.toString(), i4);
        Iterator it = list.iterator();
        int i5 = 1;
        while (it.hasNext()) {
            Long l2 = (Long) it.next();
            if (l2 == null) {
                roomSQLiteQueryM40586a.mo40382C0(i5);
            } else {
                roomSQLiteQueryM40586a.mo40388u0(i5, l2.longValue());
            }
            i5++;
        }
        int i6 = size + 1;
        if (num == null) {
            roomSQLiteQueryM40586a.mo40382C0(i6);
        } else {
            roomSQLiteQueryM40586a.mo40388u0(i6, num.intValue());
        }
        int i7 = size + 2;
        if (num2 == null) {
            roomSQLiteQueryM40586a.mo40382C0(i7);
        } else {
            roomSQLiteQueryM40586a.mo40388u0(i7, num2.intValue());
        }
        roomSQLiteQueryM40586a.mo40388u0(i4, i3);
        this.f187880a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f187880a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, BaseEntity.f107935ID);
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "meta_id");
            int iM40625e3 = CursorUtil.m40625e(cursorM40627b, "profile_id");
            int iM40625e4 = CursorUtil.m40625e(cursorM40627b, "is_sending");
            int iM40625e5 = CursorUtil.m40625e(cursorM40627b, "event_category");
            int iM40625e6 = CursorUtil.m40625e(cursorM40627b, "event_action");
            int iM40625e7 = CursorUtil.m40625e(cursorM40627b, YooProfilerImpl.EVENT_TYPE_ATTRIBUTE_NAME);
            int iM40625e8 = CursorUtil.m40625e(cursorM40627b, "value");
            int iM40625e9 = CursorUtil.m40625e(cursorM40627b, "time_stamp");
            int iM40625e10 = CursorUtil.m40625e(cursorM40627b, "geo_latitude");
            int iM40625e11 = CursorUtil.m40625e(cursorM40627b, "geo_longitude");
            int iM40625e12 = CursorUtil.m40625e(cursorM40627b, "cellular_provider");
            int iM40625e13 = CursorUtil.m40625e(cursorM40627b, "battery_level");
            roomSQLiteQuery = roomSQLiteQueryM40586a;
            try {
                int iM40625e14 = CursorUtil.m40625e(cursorM40627b, "connection_type");
                try {
                    int iM40625e15 = CursorUtil.m40625e(cursorM40627b, "internal_ip");
                    int iM40625e16 = CursorUtil.m40625e(cursorM40627b, "properties_map");
                    int i8 = iM40625e14;
                    ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                    while (cursorM40627b.moveToNext()) {
                        long j3 = cursorM40627b.getLong(iM40625e);
                        int i9 = cursorM40627b.getInt(iM40625e2);
                        int i10 = cursorM40627b.getInt(iM40625e3);
                        boolean z2 = cursorM40627b.getInt(iM40625e4) != 0;
                        String string = cursorM40627b.getString(iM40625e5);
                        String string2 = cursorM40627b.getString(iM40625e6);
                        String string3 = cursorM40627b.getString(iM40625e7);
                        String string4 = cursorM40627b.getString(iM40625e8);
                        String string5 = cursorM40627b.getString(iM40625e9);
                        String string6 = cursorM40627b.getString(iM40625e10);
                        String string7 = cursorM40627b.getString(iM40625e11);
                        String string8 = cursorM40627b.getString(iM40625e12);
                        String string9 = cursorM40627b.getString(iM40625e13);
                        int i11 = i8;
                        String string10 = cursorM40627b.getString(i11);
                        int i12 = iM40625e;
                        int i13 = iM40625e15;
                        String string11 = cursorM40627b.getString(i13);
                        iM40625e15 = i13;
                        int i14 = iM40625e16;
                        int i15 = iM40625e12;
                        try {
                            arrayList.add(new SberbankAnalyticsDataDBEntity(j3, i9, i10, z2, string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, this.f187882c.m165748c(cursorM40627b.getString(i14))));
                            iM40625e12 = i15;
                            iM40625e = i12;
                            i8 = i11;
                            iM40625e16 = i14;
                        } catch (Throwable th) {
                            th = th;
                            cursorM40627b.close();
                            roomSQLiteQuery.release();
                            throw th;
                        }
                    }
                    cursorM40627b.close();
                    roomSQLiteQuery.release();
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                cursorM40627b.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            roomSQLiteQuery = roomSQLiteQueryM40586a;
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: g */
    public List mo165692g(int i3) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT t1.* FROM sba_data t1 JOIN  (SELECT meta_id, profile_id FROM sba_data GROUP BY meta_id, profile_id ORDER BY meta_id DESC LIMIT 1) t2 ON t1.meta_id=t2.meta_id AND t1.profile_id=t2.profile_id LIMIT (?)", 1);
        roomSQLiteQueryM40586a.mo40388u0(1, i3);
        this.f187880a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f187880a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, BaseEntity.f107935ID);
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "meta_id");
            int iM40625e3 = CursorUtil.m40625e(cursorM40627b, "profile_id");
            int iM40625e4 = CursorUtil.m40625e(cursorM40627b, "is_sending");
            int iM40625e5 = CursorUtil.m40625e(cursorM40627b, "event_category");
            int iM40625e6 = CursorUtil.m40625e(cursorM40627b, "event_action");
            int iM40625e7 = CursorUtil.m40625e(cursorM40627b, YooProfilerImpl.EVENT_TYPE_ATTRIBUTE_NAME);
            int iM40625e8 = CursorUtil.m40625e(cursorM40627b, "value");
            int iM40625e9 = CursorUtil.m40625e(cursorM40627b, "time_stamp");
            int iM40625e10 = CursorUtil.m40625e(cursorM40627b, "geo_latitude");
            int iM40625e11 = CursorUtil.m40625e(cursorM40627b, "geo_longitude");
            int iM40625e12 = CursorUtil.m40625e(cursorM40627b, "cellular_provider");
            int iM40625e13 = CursorUtil.m40625e(cursorM40627b, "battery_level");
            roomSQLiteQuery = roomSQLiteQueryM40586a;
            try {
                int iM40625e14 = CursorUtil.m40625e(cursorM40627b, "connection_type");
                try {
                    int iM40625e15 = CursorUtil.m40625e(cursorM40627b, "internal_ip");
                    int iM40625e16 = CursorUtil.m40625e(cursorM40627b, "properties_map");
                    int i4 = iM40625e14;
                    ArrayList arrayList = new ArrayList(cursorM40627b.getCount());
                    while (cursorM40627b.moveToNext()) {
                        long j3 = cursorM40627b.getLong(iM40625e);
                        int i5 = cursorM40627b.getInt(iM40625e2);
                        int i6 = cursorM40627b.getInt(iM40625e3);
                        boolean z2 = cursorM40627b.getInt(iM40625e4) != 0;
                        String string = cursorM40627b.getString(iM40625e5);
                        String string2 = cursorM40627b.getString(iM40625e6);
                        String string3 = cursorM40627b.getString(iM40625e7);
                        String string4 = cursorM40627b.getString(iM40625e8);
                        String string5 = cursorM40627b.getString(iM40625e9);
                        String string6 = cursorM40627b.getString(iM40625e10);
                        String string7 = cursorM40627b.getString(iM40625e11);
                        String string8 = cursorM40627b.getString(iM40625e12);
                        String string9 = cursorM40627b.getString(iM40625e13);
                        int i7 = i4;
                        String string10 = cursorM40627b.getString(i7);
                        int i8 = iM40625e;
                        int i9 = iM40625e15;
                        String string11 = cursorM40627b.getString(i9);
                        iM40625e15 = i9;
                        int i10 = iM40625e16;
                        int i11 = iM40625e12;
                        try {
                            arrayList.add(new SberbankAnalyticsDataDBEntity(j3, i5, i6, z2, string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, this.f187882c.m165748c(cursorM40627b.getString(i10))));
                            iM40625e12 = i11;
                            iM40625e = i8;
                            i4 = i7;
                            iM40625e16 = i10;
                        } catch (Throwable th) {
                            th = th;
                            cursorM40627b.close();
                            roomSQLiteQuery.release();
                            throw th;
                        }
                    }
                    cursorM40627b.close();
                    roomSQLiteQuery.release();
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                cursorM40627b.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            roomSQLiteQuery = roomSQLiteQueryM40586a;
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: h */
    public SberbankAnalyticsMetaDBEntity mo165693h() {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT * FROM sba_meta WHERE _id = (SELECT MAX(_id) FROM sba_meta)", 0);
        this.f187880a.m40519d();
        SberbankAnalyticsMetaDBEntity sberbankAnalyticsMetaDBEntity = null;
        Cursor cursorM40627b = DBUtil.m40627b(this.f187880a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, BaseEntity.f107935ID);
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "meta_map");
            if (cursorM40627b.moveToFirst()) {
                sberbankAnalyticsMetaDBEntity = new SberbankAnalyticsMetaDBEntity(cursorM40627b.getInt(iM40625e), this.f187882c.m165748c(cursorM40627b.getString(iM40625e2)));
            }
            return sberbankAnalyticsMetaDBEntity;
        } finally {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: i */
    public SberbankAnalyticsProfileDBEntity mo165694i() {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT * FROM sba_profile WHERE _id = (SELECT MAX(_id) FROM sba_profile)", 0);
        this.f187880a.m40519d();
        SberbankAnalyticsProfileDBEntity sberbankAnalyticsProfileDBEntity = null;
        Cursor cursorM40627b = DBUtil.m40627b(this.f187880a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, BaseEntity.f107935ID);
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "profile_map");
            if (cursorM40627b.moveToFirst()) {
                sberbankAnalyticsProfileDBEntity = new SberbankAnalyticsProfileDBEntity(cursorM40627b.getInt(iM40625e), this.f187882c.m165748c(cursorM40627b.getString(iM40625e2)));
            }
            return sberbankAnalyticsProfileDBEntity;
        } finally {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: j */
    public SberbankAnalyticsMetaDBEntity mo165695j(int i3) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT * FROM sba_meta WHERE _id = ? LIMIT 1", 1);
        roomSQLiteQueryM40586a.mo40388u0(1, i3);
        this.f187880a.m40519d();
        SberbankAnalyticsMetaDBEntity sberbankAnalyticsMetaDBEntity = null;
        Cursor cursorM40627b = DBUtil.m40627b(this.f187880a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, BaseEntity.f107935ID);
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "meta_map");
            if (cursorM40627b.moveToFirst()) {
                sberbankAnalyticsMetaDBEntity = new SberbankAnalyticsMetaDBEntity(cursorM40627b.getInt(iM40625e), this.f187882c.m165748c(cursorM40627b.getString(iM40625e2)));
            }
            return sberbankAnalyticsMetaDBEntity;
        } finally {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: k */
    public SberbankAnalyticsProfileDBEntity mo165696k(int i3) {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT * FROM sba_profile WHERE _id = ? LIMIT 1", 1);
        roomSQLiteQueryM40586a.mo40388u0(1, i3);
        this.f187880a.m40519d();
        SberbankAnalyticsProfileDBEntity sberbankAnalyticsProfileDBEntity = null;
        Cursor cursorM40627b = DBUtil.m40627b(this.f187880a, roomSQLiteQueryM40586a, false, null);
        try {
            int iM40625e = CursorUtil.m40625e(cursorM40627b, BaseEntity.f107935ID);
            int iM40625e2 = CursorUtil.m40625e(cursorM40627b, "profile_map");
            if (cursorM40627b.moveToFirst()) {
                sberbankAnalyticsProfileDBEntity = new SberbankAnalyticsProfileDBEntity(cursorM40627b.getInt(iM40625e), this.f187882c.m165748c(cursorM40627b.getString(iM40625e2)));
            }
            return sberbankAnalyticsProfileDBEntity;
        } finally {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: l */
    public int mo165697l() {
        RoomSQLiteQuery roomSQLiteQueryM40586a = RoomSQLiteQuery.m40586a("SELECT COUNT(*) FROM sba_data", 0);
        this.f187880a.m40519d();
        Cursor cursorM40627b = DBUtil.m40627b(this.f187880a, roomSQLiteQueryM40586a, false, null);
        try {
            return cursorM40627b.moveToFirst() ? cursorM40627b.getInt(0) : 0;
        } finally {
            cursorM40627b.close();
            roomSQLiteQueryM40586a.release();
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: m */
    public long mo165698m(SberbankAnalyticsDataDBEntity sberbankAnalyticsDataDBEntity) {
        this.f187880a.m40519d();
        this.f187880a.m40520e();
        try {
            long jM40406k = this.f187881b.m40406k(sberbankAnalyticsDataDBEntity);
            this.f187880a.m40517D();
            return jM40406k;
        } finally {
            this.f187880a.m40524i();
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: n */
    public void mo165699n(SberbankAnalyticsMetaDBEntity sberbankAnalyticsMetaDBEntity) {
        this.f187880a.m40519d();
        this.f187880a.m40520e();
        try {
            this.f187883d.m40405j(sberbankAnalyticsMetaDBEntity);
            this.f187880a.m40517D();
        } finally {
            this.f187880a.m40524i();
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: o */
    public void mo165700o(SberbankAnalyticsProfileDBEntity sberbankAnalyticsProfileDBEntity) {
        this.f187880a.m40519d();
        this.f187880a.m40520e();
        try {
            this.f187884e.m40405j(sberbankAnalyticsProfileDBEntity);
            this.f187880a.m40517D();
        } finally {
            this.f187880a.m40524i();
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: p */
    public void mo165701p() {
        this.f187880a.m40519d();
        SupportSQLiteStatement supportSQLiteStatementM40608b = this.f187885f.m40608b();
        this.f187880a.m40520e();
        try {
            supportSQLiteStatementM40608b.mo40383O();
            this.f187880a.m40517D();
        } finally {
            this.f187880a.m40524i();
            this.f187885f.m40611h(supportSQLiteStatementM40608b);
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: q */
    public void mo165702q(List list) {
        this.f187880a.m40519d();
        StringBuilder sbM40631b = StringUtil.m40631b();
        sbM40631b.append("UPDATE sba_data SET is_sending = 0 WHERE _id IN (");
        StringUtil.m40630a(sbM40631b, list.size());
        sbM40631b.append(")");
        SupportSQLiteStatement supportSQLiteStatementM40521f = this.f187880a.m40521f(sbM40631b.toString());
        Iterator it = list.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            Long l2 = (Long) it.next();
            if (l2 == null) {
                supportSQLiteStatementM40521f.mo40382C0(i3);
            } else {
                supportSQLiteStatementM40521f.mo40388u0(i3, l2.longValue());
            }
            i3++;
        }
        this.f187880a.m40520e();
        try {
            supportSQLiteStatementM40521f.mo40383O();
            this.f187880a.m40517D();
        } finally {
            this.f187880a.m40524i();
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: r */
    public void mo165703r(List list) {
        this.f187880a.m40519d();
        StringBuilder sbM40631b = StringUtil.m40631b();
        sbM40631b.append("UPDATE sba_data SET is_sending = 1 WHERE _id IN (");
        StringUtil.m40630a(sbM40631b, list.size());
        sbM40631b.append(")");
        SupportSQLiteStatement supportSQLiteStatementM40521f = this.f187880a.m40521f(sbM40631b.toString());
        Iterator it = list.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            Long l2 = (Long) it.next();
            if (l2 == null) {
                supportSQLiteStatementM40521f.mo40382C0(i3);
            } else {
                supportSQLiteStatementM40521f.mo40388u0(i3, l2.longValue());
            }
            i3++;
        }
        this.f187880a.m40520e();
        try {
            supportSQLiteStatementM40521f.mo40383O();
            this.f187880a.m40517D();
        } finally {
            this.f187880a.m40524i();
        }
    }

    @Override // ru.sberbank.mobile.clickstream.p434db.processor.SberbankAnalyticsDao
    /* JADX INFO: renamed from: s */
    public void mo165704s(List list) {
        this.f187880a.m40519d();
        StringBuilder sbM40631b = StringUtil.m40631b();
        sbM40631b.append("DELETE FROM sba_data WHERE _id IN (");
        StringUtil.m40630a(sbM40631b, list.size());
        sbM40631b.append(")");
        SupportSQLiteStatement supportSQLiteStatementM40521f = this.f187880a.m40521f(sbM40631b.toString());
        Iterator it = list.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            Long l2 = (Long) it.next();
            if (l2 == null) {
                supportSQLiteStatementM40521f.mo40382C0(i3);
            } else {
                supportSQLiteStatementM40521f.mo40388u0(i3, l2.longValue());
            }
            i3++;
        }
        this.f187880a.m40520e();
        try {
            supportSQLiteStatementM40521f.mo40383O();
            this.f187880a.m40517D();
        } finally {
            this.f187880a.m40524i();
        }
    }
}
